package com.facebook.react.devsupport;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import com.facebook.react.bridge.Inspector;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import io.sentry.protocol.App;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class InspectorPackagerConnection implements IInspectorPackagerConnection {
    private static final String TAG = "InspectorPackagerConnection";
    private final Connection mConnection;
    private final Map<String, Inspector.LocalConnection> mInspectorConnections = new HashMap();
    private final String mPackageName;

    private class Connection extends nc.I {
        private static final int RECONNECT_DELAY_MS = 2000;
        private boolean mClosed;
        private final Handler mHandler = new Handler(Looper.getMainLooper());
        private nc.z mHttpClient;
        private boolean mSuppressConnectionErrors;
        private final String mUrl;
        private nc.H mWebSocket;

        public Connection(String str) {
            this.mUrl = str;
        }

        private void abort(String str, Throwable th) {
            p298w3.a.n(InspectorPackagerConnection.TAG, "Error occurred, shutting down websocket connection: " + str, th);
            InspectorPackagerConnection.this.closeAllConnections();
            closeWebSocketQuietly();
        }

        private void closeWebSocketQuietly() {
            nc.H h10 = this.mWebSocket;
            if (h10 != null) {
                try {
                    h10.d(1000, "End of session");
                } catch (Exception unused) {
                }
                this.mWebSocket = null;
            }
        }

        private void reconnect() {
            if (this.mClosed) {
                throw new IllegalStateException("Can't reconnect closed client");
            }
            if (!this.mSuppressConnectionErrors) {
                p298w3.a.I(InspectorPackagerConnection.TAG, "Couldn't connect to packager, will silently retry");
                this.mSuppressConnectionErrors = true;
            }
            this.mHandler.postDelayed(new Runnable() { // from class: com.facebook.react.devsupport.InspectorPackagerConnection.Connection.1
                @Override // java.lang.Runnable
                public void run() {
                    if (Connection.this.mClosed) {
                        return;
                    }
                    Connection.this.connect();
                }
            }, HTTPTimeoutManager.REDUCED_TIMEOUT_MS);
        }

        public void close() {
            this.mClosed = true;
            nc.H h10 = this.mWebSocket;
            if (h10 != null) {
                try {
                    h10.d(1000, "End of session");
                } catch (Exception unused) {
                }
                this.mWebSocket = null;
            }
        }

        public void connect() {
            if (this.mClosed) {
                throw new IllegalStateException("Can't connect closed client");
            }
            if (this.mHttpClient == null) {
                nc.z.a aVar = new nc.z.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                this.mHttpClient = aVar.g(10L, timeUnit).W(10L, timeUnit).T(0L, TimeUnit.MINUTES).c();
            }
            this.mHttpClient.A(new nc.B.a().m(this.mUrl).b(), this);
        }

        @Override // nc.I
        public void onClosed(nc.H h10, int i10, String str) {
            this.mWebSocket = null;
            InspectorPackagerConnection.this.closeAllConnections();
            if (this.mClosed) {
                return;
            }
            reconnect();
        }

        @Override // nc.I
        public void onFailure(nc.H h10, Throwable th, nc.D d10) {
            if (this.mWebSocket != null) {
                abort("Websocket exception", th);
            }
            if (this.mClosed) {
                return;
            }
            reconnect();
        }

        @Override // nc.I
        public void onMessage(nc.H h10, String str) {
            try {
                InspectorPackagerConnection.this.handleProxyMessage(new JSONObject(str));
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // nc.I
        public void onOpen(nc.H h10, nc.D d10) {
            this.mWebSocket = h10;
        }

        public void send(final JSONObject jSONObject) {
            new AsyncTask<nc.H, Void, Void>() { // from class: com.facebook.react.devsupport.InspectorPackagerConnection.Connection.2
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.os.AsyncTask
                public Void doInBackground(nc.H... hArr) {
                    if (hArr != null && hArr.length != 0) {
                        try {
                            hArr[0].send(jSONObject.toString());
                        } catch (Exception e10) {
                            p298w3.a.J(InspectorPackagerConnection.TAG, "Couldn't send event to packager", e10);
                        }
                    }
                    return null;
                }
            }.execute(this.mWebSocket);
        }
    }

    public InspectorPackagerConnection(String str, String str2) {
        this.mConnection = new Connection(str);
        this.mPackageName = str2;
    }

    private JSONArray getPages() throws JSONException {
        List<Inspector.Page> pages = Inspector.getPages();
        JSONArray jSONArray = new JSONArray();
        for (Inspector.Page page : pages) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", String.valueOf(page.getId()));
            jSONObject.put("title", page.getTitle());
            jSONObject.put(App.TYPE, this.mPackageName);
            jSONObject.put("vm", page.getVM());
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    private void handleConnect(JSONObject jSONObject) throws JSONException {
        final String string = jSONObject.getString("pageId");
        if (this.mInspectorConnections.remove(string) != null) {
            throw new IllegalStateException("Already connected: " + string);
        }
        try {
            this.mInspectorConnections.put(string, Inspector.connect(Integer.parseInt(string), new Inspector.RemoteConnection() { // from class: com.facebook.react.devsupport.InspectorPackagerConnection.1
                @Override // com.facebook.react.bridge.Inspector.RemoteConnection
                public void onDisconnect() {
                    try {
                        InspectorPackagerConnection.this.mInspectorConnections.remove(string);
                        InspectorPackagerConnection inspectorPackagerConnection = InspectorPackagerConnection.this;
                        inspectorPackagerConnection.sendEvent("disconnect", inspectorPackagerConnection.makePageIdPayload(string));
                    } catch (JSONException e10) {
                        p298w3.a.J(InspectorPackagerConnection.TAG, "Couldn't send event to packager", e10);
                    }
                }

                @Override // com.facebook.react.bridge.Inspector.RemoteConnection
                public void onMessage(String str) {
                    try {
                        InspectorPackagerConnection.this.sendWrappedEvent(string, str);
                    } catch (JSONException e10) {
                        p298w3.a.J(InspectorPackagerConnection.TAG, "Couldn't send event to packager", e10);
                    }
                }
            }));
        } catch (Exception e10) {
            p298w3.a.J(TAG, "Failed to open page: " + string, e10);
            sendEvent("disconnect", makePageIdPayload(string));
        }
    }

    private void handleDisconnect(JSONObject jSONObject) throws JSONException {
        Inspector.LocalConnection localConnectionRemove = this.mInspectorConnections.remove(jSONObject.getString("pageId"));
        if (localConnectionRemove == null) {
            return;
        }
        localConnectionRemove.disconnect();
    }

    private void handleWrappedEvent(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("pageId");
        String string2 = jSONObject.getString("wrappedEvent");
        Inspector.LocalConnection localConnection = this.mInspectorConnections.get(string);
        if (localConnection != null) {
            localConnection.sendMessage(string2);
            return;
        }
        p298w3.a.I(TAG, "PageID " + string + " is disconnected. Dropping event: " + string2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject makePageIdPayload(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pageId", str);
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEvent(String str, Object obj) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", str);
        jSONObject.put("payload", obj);
        this.mConnection.send(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendWrappedEvent(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pageId", str);
        jSONObject.put("wrappedEvent", str2);
        sendEvent("wrappedEvent", jSONObject);
    }

    void closeAllConnections() {
        Iterator<Map.Entry<String, Inspector.LocalConnection>> it = this.mInspectorConnections.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().disconnect();
        }
        this.mInspectorConnections.clear();
    }

    @Override // com.facebook.react.devsupport.IInspectorPackagerConnection
    public void closeQuietly() {
        this.mConnection.close();
    }

    @Override // com.facebook.react.devsupport.IInspectorPackagerConnection
    public void connect() {
        this.mConnection.connect();
    }

    void handleProxyMessage(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("event");
        string.getClass();
        switch (string) {
            case "disconnect":
                handleDisconnect(jSONObject.getJSONObject("payload"));
                return;
            case "connect":
                handleConnect(jSONObject.getJSONObject("payload"));
                return;
            case "wrappedEvent":
                handleWrappedEvent(jSONObject.getJSONObject("payload"));
                return;
            case "getPages":
                sendEvent("getPages", getPages());
                return;
            default:
                throw new IllegalArgumentException("Unknown event: " + string);
        }
    }

    @Override // com.facebook.react.devsupport.IInspectorPackagerConnection
    public void sendEventToAllConnections(String str) {
        Iterator<Map.Entry<String, Inspector.LocalConnection>> it = this.mInspectorConnections.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().sendMessage(str);
        }
    }
}
