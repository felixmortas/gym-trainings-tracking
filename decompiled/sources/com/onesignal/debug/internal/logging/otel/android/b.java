package com.onesignal.debug.internal.logging.otel.android;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.w;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f24230b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f24231a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(Context context) {
        this.f24231a = context;
    }

    private final String a(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        C0418b c0418b = new w() { // from class: com.onesignal.debug.internal.logging.otel.android.b.b
            @Override // kotlin.jvm.internal.w, Pb.k
            public Object get(Object obj) {
                return ((com.onesignal.core.internal.config.a) obj).getAppId();
            }
        };
        if (!jSONObject.has(c0418b.getName())) {
            return null;
        }
        String string = jSONObject.getString(c0418b.getName());
        if (string.length() == 0) {
            return null;
        }
        return string;
    }

    private final Z7.b b(JSONObject jSONObject) {
        return Z7.b.Companion.b(jSONObject.has("logLevel") ? jSONObject.getString("logLevel") : null);
    }

    private final String c(String str) throws JSONException {
        JSONArray jSONArray = new JSONArray(str);
        if (jSONArray.length() > 0) {
            JSONObject jSONObject = jSONArray.getJSONObject(0);
            if (jSONObject.has("onesignal_id")) {
                String string = jSONObject.getString("onesignal_id");
                q.d(string);
                if (string.length() > 0 && !com.onesignal.common.c.f23648a.b(string)) {
                    return string;
                }
            }
        }
        return null;
    }

    private final SharedPreferences d() {
        Context context = this.f24231a;
        if (context != null) {
            return context.getSharedPreferences("OneSignal", 0);
        }
        return null;
    }

    private final boolean e() {
        try {
            SharedPreferences sharedPreferencesD = d();
            String string = sharedPreferencesD != null ? sharedPreferencesD.getString("MODEL_STORE_config", null) : null;
            return string != null && string.length() > 0 && new JSONArray(string).length() == 0;
        } catch (Exception unused) {
            return false;
        }
    }

    private final JSONObject f() {
        try {
            SharedPreferences sharedPreferencesD = d();
            String string = sharedPreferencesD != null ? sharedPreferencesD.getString("MODEL_STORE_config", null) : null;
            if (string == null || string.length() <= 0) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(string);
            if (jSONArray.length() > 0) {
                return jSONArray.getJSONObject(0);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private final String h(JSONObject jSONObject) {
        String string;
        String str = null;
        try {
            SharedPreferences sharedPreferencesD = d();
            if (sharedPreferencesD != null && (string = sharedPreferencesD.getString("GT_APP_ID", null)) != null && string.length() > 0) {
                str = string;
            }
        } catch (Exception unused) {
        }
        if (str != null) {
            return str;
        }
        if (this.f24231a == null) {
            return "e1100000-0000-4000-a000-000000000004";
        }
        if (e()) {
            return "e1100000-0000-4000-a000-000000000003";
        }
        if (jSONObject == null) {
            return "e1100000-0000-4000-a000-000000000002";
        }
        return !jSONObject.has("appId") ? "e1100000-0000-4000-a000-000000000001" : "e1100000-0000-4000-a000-000000000000";
    }

    public final String g() {
        try {
            JSONObject jSONObjectF = f();
            String strA = a(jSONObjectF);
            return strA == null ? h(jSONObjectF) : strA;
        } catch (Exception e10) {
            com.onesignal.debug.internal.logging.a.f("Trying resolve the app Id" + e10.getMessage(), null, 2, null);
            return "00000000-0000-4000-a000-000000000000";
        }
    }

    public final String i() {
        try {
            SharedPreferences sharedPreferencesD = d();
            String string = sharedPreferencesD != null ? sharedPreferencesD.getString("PREFS_OS_INSTALL_ID", "InstallId-Null") : null;
            return string == null ? "InstallId-Null" : string;
        } catch (Exception unused) {
            return "InstallId-NotFound";
        }
    }

    public final String j() {
        try {
            SharedPreferences sharedPreferencesD = d();
            String string = sharedPreferencesD != null ? sharedPreferencesD.getString("MODEL_STORE_identity", null) : null;
            if (string == null || string.length() <= 0) {
                return null;
            }
            return c(string);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String k() {
        try {
            JSONObject jSONObjectF = f();
            c cVar = new w() { // from class: com.onesignal.debug.internal.logging.otel.android.b.c
                @Override // kotlin.jvm.internal.w, Pb.k
                public Object get(Object obj) {
                    return ((com.onesignal.core.internal.config.a) obj).getPushSubscriptionId();
                }
            };
            if (jSONObjectF != null && jSONObjectF.has(cVar.getName())) {
                String string = jSONObjectF.getString(cVar.getName());
                q.d(string);
                if (string.length() > 0) {
                    com.onesignal.common.c cVar2 = com.onesignal.common.c.f23648a;
                    q.d(string);
                    if (!cVar2.b(string)) {
                        return string;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final Z7.b l() {
        try {
            JSONObject jSONObjectF = f();
            d dVar = new C() { // from class: com.onesignal.debug.internal.logging.otel.android.b.d
                @Override // Pb.k
                public Object get(Object obj) {
                    return ((com.onesignal.core.internal.config.a) obj).getRemoteLoggingParams();
                }
            };
            if (jSONObjectF == null || !jSONObjectF.has(dVar.getName())) {
                return null;
            }
            JSONObject jSONObject = jSONObjectF.getJSONObject(dVar.getName());
            q.f(jSONObject, "getJSONObject(...)");
            return b(jSONObject);
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean m() {
        try {
            Z7.b bVarL = l();
            return (bVarL == null || bVarL == Z7.b.NONE) ? false : true;
        } catch (Exception unused) {
            return false;
        }
    }
}
