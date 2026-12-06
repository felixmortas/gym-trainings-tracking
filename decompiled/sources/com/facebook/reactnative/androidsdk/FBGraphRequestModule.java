package com.facebook.reactnative.androidsdk;

import android.os.Bundle;
import android.util.SparseArray;
import com.facebook.C;
import com.facebook.C1378a;
import com.facebook.Q;
import com.facebook.V;
import com.facebook.W;
import com.facebook.X;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.module.annotations.ReactModule;
import io.sentry.SentryEvent;
import io.sentry.protocol.FeatureFlag;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@ReactModule(name = FBGraphRequestModule.NAME)
public class FBGraphRequestModule extends ReactContextBaseJavaModule {
    public static final String NAME = "FBGraphRequest";
    private SparseArray<WritableMap> mResponses;

    private class a implements V.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f20436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Callback f20437b;

        public a(int i10, Callback callback) {
            this.f20436a = i10;
            this.f20437b = callback;
        }

        @Override // com.facebook.V.a
        public void a(V v10) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString(FeatureFlag.JsonKeys.RESULT, "batch finished executing or timed out");
            this.f20437b.invoke(null, writableMapCreateMap, FBGraphRequestModule.this.mResponses.get(this.f20436a));
            FBGraphRequestModule.this.mResponses.remove(this.f20436a);
        }
    }

    private class b implements Q.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f20439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f20440b;

        public b(int i10, int i11) {
            this.f20439a = String.valueOf(i10);
            this.f20440b = i11;
        }

        @Override // com.facebook.Q.b
        public void a(W w10) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            writableArrayCreateArray.pushMap(FBGraphRequestModule.this.buildFacebookRequestError(w10.b()));
            writableArrayCreateArray.pushMap(FBGraphRequestModule.this.buildGraphResponse(w10));
            ((WritableMap) FBGraphRequestModule.this.mResponses.get(this.f20440b)).putArray(this.f20439a, writableArrayCreateArray);
        }
    }

    public FBGraphRequestModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mResponses = new SparseArray<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WritableMap buildFacebookRequestError(C c10) {
        if (c10 == null) {
            return null;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("requestStatusCode", c10.C());
        writableMapCreateMap.putInt("errorCode", c10.o());
        writableMapCreateMap.putInt("subErrorCode", c10.D());
        if (c10.w() != null) {
            writableMapCreateMap.putString("errorType", c10.w());
        }
        if (c10.v() != null) {
            writableMapCreateMap.putString(com.amazon.a.a.o.b.f17858f, c10.v());
        }
        if (c10.y() != null) {
            writableMapCreateMap.putString("errorUserTitle", c10.y());
        }
        if (c10.x() != null) {
            writableMapCreateMap.putString("errorUserMessage", c10.x());
        }
        if (c10.B() != null) {
            writableMapCreateMap.putString("requestResultBody", c10.B().toString());
        }
        if (c10.A() != null) {
            writableMapCreateMap.putString("requestResult", c10.A().toString());
        }
        if (c10.j() != null) {
            writableMapCreateMap.putString("batchRequestResult", c10.j().toString());
        }
        if (c10.z() != null) {
            writableMapCreateMap.putString(SentryEvent.JsonKeys.EXCEPTION, c10.z().toString());
        }
        return writableMapCreateMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WritableMap buildGraphResponse(W w10) {
        return w10.c() != null ? convertJSONObject(w10.c()) : Arguments.createMap();
    }

    private Bundle buildParameters(ReadableMap readableMap) {
        Bundle bundle = new Bundle();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            ReadableMap map = readableMap.getMap(strNextKey);
            if (map.hasKey("string")) {
                bundle.putString(strNextKey, map.getString("string"));
            }
        }
        return bundle;
    }

    private Q buildRequest(ReadableMap readableMap) {
        Q q10 = new Q();
        q10.H(readableMap.getString("graphPath"));
        setConfig(q10, readableMap.getMap("config"));
        return q10;
    }

    private WritableArray convertJSONArray(JSONArray jSONArray) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                Object obj = jSONArray.get(i10);
                if (obj instanceof JSONObject) {
                    writableArrayCreateArray.pushMap(convertJSONObject((JSONObject) obj));
                } else if (obj instanceof JSONArray) {
                    writableArrayCreateArray.pushArray(convertJSONArray((JSONArray) obj));
                } else if (obj instanceof String) {
                    writableArrayCreateArray.pushString((String) obj);
                } else if (obj instanceof Integer) {
                    writableArrayCreateArray.pushInt(((Integer) obj).intValue());
                } else if (obj instanceof Boolean) {
                    writableArrayCreateArray.pushBoolean(((Boolean) obj).booleanValue());
                } else if (obj instanceof Double) {
                    writableArrayCreateArray.pushDouble(((Double) obj).doubleValue());
                }
            } catch (JSONException unused) {
            }
        }
        return writableArrayCreateArray;
    }

    private WritableMap convertJSONObject(JSONObject jSONObject) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Object obj = jSONObject.get(next);
                if (obj instanceof JSONObject) {
                    writableMapCreateMap.putMap(next, convertJSONObject((JSONObject) obj));
                } else if (obj instanceof JSONArray) {
                    writableMapCreateMap.putArray(next, convertJSONArray((JSONArray) obj));
                } else if (obj instanceof String) {
                    writableMapCreateMap.putString(next, (String) obj);
                } else if (obj instanceof Integer) {
                    writableMapCreateMap.putInt(next, ((Integer) obj).intValue());
                } else if (obj instanceof Boolean) {
                    writableMapCreateMap.putBoolean(next, ((Boolean) obj).booleanValue());
                } else if (obj instanceof Double) {
                    writableMapCreateMap.putDouble(next, ((Double) obj).doubleValue());
                }
            } catch (JSONException unused) {
            }
        }
        return writableMapCreateMap;
    }

    private void setConfig(Q q10, ReadableMap readableMap) {
        if (readableMap == null) {
            q10.D(C1378a.v());
            return;
        }
        if (readableMap.hasKey("parameters")) {
            q10.J(buildParameters(readableMap.getMap("parameters")));
        }
        if (readableMap.hasKey("httpMethod")) {
            q10.I(X.valueOf(readableMap.getString("httpMethod")));
        }
        if (readableMap.hasKey("version")) {
            q10.L(readableMap.getString("version"));
        }
        if (readableMap.hasKey("accessToken")) {
            q10.D(new C1378a(readableMap.getString("accessToken"), C1378a.v().o(), C1378a.v().F(), null, null, null, null, null, null, null));
        } else {
            q10.D(C1378a.v());
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public void start(ReadableArray readableArray, int i10, Callback callback) {
        int i11;
        int i12;
        V v10 = new V();
        synchronized (this) {
            i12 = 0;
            while (true) {
                int i13 = i12 + 1;
                if (this.mResponses.get(i12) == null) {
                    break;
                } else {
                    i12 = i13;
                }
            }
            this.mResponses.put(i12, Arguments.createMap());
        }
        for (i11 = 0; i11 < readableArray.size(); i11++) {
            Q qBuildRequest = buildRequest(readableArray.getMap(i11));
            qBuildRequest.E(new b(i11, i12));
            v10.add(qBuildRequest);
        }
        v10.D(i10);
        v10.e(new a(i12, callback));
        v10.i();
    }
}
