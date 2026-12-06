package com.facebook.react.devsupport;

import android.util.JsonReader;
import android.util.JsonToken;
import android.util.JsonWriter;
import app.notifee.core.event.LogEvent;
import com.facebook.react.common.JavascriptException;
import com.facebook.react.common.annotations.VisibleForTesting;
import io.sentry.protocol.FeatureFlag;
import io.sentry.protocol.Request;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class JSDebuggerWebSocketClient extends nc.I {
    private static final String TAG = "JSDebuggerWebSocketClient";
    private JSDebuggerCallback mConnectCallback;
    private nc.z mHttpClient;
    private nc.H mWebSocket;
    private final AtomicInteger mRequestID = new AtomicInteger();
    private final ConcurrentHashMap<Integer, JSDebuggerCallback> mCallbacks = new ConcurrentHashMap<>();

    public interface JSDebuggerCallback {
        void onFailure(Throwable th);

        void onSuccess(String str);
    }

    @VisibleForTesting
    void abort(String str, Throwable th) {
        p298w3.a.n(TAG, "Error occurred, shutting down websocket connection: " + str, th);
        closeQuietly();
        JSDebuggerCallback jSDebuggerCallback = this.mConnectCallback;
        if (jSDebuggerCallback != null) {
            jSDebuggerCallback.onFailure(th);
            this.mConnectCallback = null;
        }
        Iterator<JSDebuggerCallback> it = this.mCallbacks.values().iterator();
        while (it.hasNext()) {
            it.next().onFailure(th);
        }
        this.mCallbacks.clear();
    }

    public void closeQuietly() {
        nc.H h10 = this.mWebSocket;
        if (h10 != null) {
            try {
                h10.d(1000, "End of session");
            } catch (Exception unused) {
            }
            this.mWebSocket = null;
        }
    }

    public void connect(String str, JSDebuggerCallback jSDebuggerCallback) {
        if (this.mHttpClient != null) {
            throw new IllegalStateException("JSDebuggerWebSocketClient is already initialized.");
        }
        this.mConnectCallback = jSDebuggerCallback;
        nc.z.a aVar = new nc.z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.mHttpClient = aVar.g(10L, timeUnit).W(10L, timeUnit).T(0L, TimeUnit.MINUTES).c();
        this.mHttpClient.A(new nc.B.a().m(str).b(), this);
    }

    public void executeJSCall(String str, String str2, JSDebuggerCallback jSDebuggerCallback) {
        int andIncrement = this.mRequestID.getAndIncrement();
        this.mCallbacks.put(Integer.valueOf(andIncrement), jSDebuggerCallback);
        try {
            StringWriter stringWriter = new StringWriter();
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            jsonWriter.beginObject().name("id").value(andIncrement).name(Request.JsonKeys.METHOD).value(str);
            stringWriter.append((CharSequence) ",\"arguments\":").append((CharSequence) str2);
            jsonWriter.endObject().close();
            sendMessage(andIncrement, stringWriter.toString());
        } catch (IOException e10) {
            triggerRequestFailure(andIncrement, e10);
        }
    }

    public void loadBundle(String str, HashMap<String, String> map, JSDebuggerCallback jSDebuggerCallback) {
        int andIncrement = this.mRequestID.getAndIncrement();
        this.mCallbacks.put(Integer.valueOf(andIncrement), jSDebuggerCallback);
        try {
            StringWriter stringWriter = new StringWriter();
            JsonWriter jsonWriterBeginObject = new JsonWriter(stringWriter).beginObject().name("id").value(andIncrement).name(Request.JsonKeys.METHOD).value("executeApplicationScript").name("url").value(str).name("inject").beginObject();
            for (String str2 : map.keySet()) {
                jsonWriterBeginObject.name(str2).value(map.get(str2));
            }
            jsonWriterBeginObject.endObject().endObject().close();
            sendMessage(andIncrement, stringWriter.toString());
        } catch (IOException e10) {
            triggerRequestFailure(andIncrement, e10);
        }
    }

    @Override // nc.I
    public void onClosed(nc.H h10, int i10, String str) {
        this.mWebSocket = null;
    }

    @Override // nc.I
    public void onFailure(nc.H h10, Throwable th, nc.D d10) {
        abort("Websocket exception", th);
    }

    @Override // nc.I
    public void onMessage(nc.H h10, String str) {
        Integer numValueOf = null;
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            jsonReader.beginObject();
            String strNextString = null;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (JsonToken.NULL == jsonReader.peek()) {
                    jsonReader.skipValue();
                } else if ("replyID".equals(strNextName)) {
                    numValueOf = Integer.valueOf(jsonReader.nextInt());
                } else if (FeatureFlag.JsonKeys.RESULT.equals(strNextName)) {
                    strNextString = jsonReader.nextString();
                } else if (LogEvent.LEVEL_ERROR.equals(strNextName)) {
                    String strNextString2 = jsonReader.nextString();
                    abort(strNextString2, new JavascriptException(strNextString2));
                }
            }
            if (numValueOf != null) {
                triggerRequestSuccess(numValueOf.intValue(), strNextString);
            }
        } catch (IOException e10) {
            if (numValueOf != null) {
                triggerRequestFailure(numValueOf.intValue(), e10);
            } else {
                abort("Parsing response message from websocket failed", e10);
            }
        }
    }

    @Override // nc.I
    public void onOpen(nc.H h10, nc.D d10) {
        this.mWebSocket = h10;
        ((JSDebuggerCallback) p273u4.a.c(this.mConnectCallback)).onSuccess(null);
        this.mConnectCallback = null;
    }

    public void prepareJSRuntime(JSDebuggerCallback jSDebuggerCallback) {
        int andIncrement = this.mRequestID.getAndIncrement();
        this.mCallbacks.put(Integer.valueOf(andIncrement), jSDebuggerCallback);
        try {
            StringWriter stringWriter = new StringWriter();
            new JsonWriter(stringWriter).beginObject().name("id").value(andIncrement).name(Request.JsonKeys.METHOD).value("prepareJSRuntime").endObject().close();
            sendMessage(andIncrement, stringWriter.toString());
        } catch (IOException e10) {
            triggerRequestFailure(andIncrement, e10);
        }
    }

    @VisibleForTesting
    void sendMessage(int i10, String str) {
        nc.H h10 = this.mWebSocket;
        if (h10 == null) {
            triggerRequestFailure(i10, new IllegalStateException("WebSocket connection no longer valid"));
            return;
        }
        try {
            h10.send(str);
        } catch (Exception e10) {
            triggerRequestFailure(i10, e10);
        }
    }

    @VisibleForTesting
    void triggerRequestFailure(int i10, Throwable th) {
        JSDebuggerCallback jSDebuggerCallback = this.mCallbacks.get(Integer.valueOf(i10));
        if (jSDebuggerCallback != null) {
            this.mCallbacks.remove(Integer.valueOf(i10));
            jSDebuggerCallback.onFailure(th);
        }
    }

    @VisibleForTesting
    void triggerRequestSuccess(int i10, String str) {
        JSDebuggerCallback jSDebuggerCallback = this.mCallbacks.get(Integer.valueOf(i10));
        if (jSDebuggerCallback != null) {
            this.mCallbacks.remove(Integer.valueOf(i10));
            jSDebuggerCallback.onSuccess(str);
        }
    }
}
