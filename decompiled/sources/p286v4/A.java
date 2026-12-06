package p286v4;

import Z2.e;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.AbstractC1208l;
import com.amazon.a.a.o.b.f;
import com.facebook.M;
import com.facebook.Q;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import io.sentry.protocol.App;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p102h3.k;
import p102h3.l;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A f36432a = new A();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f36433b = A.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List f36434c = AbstractC2399p.n("supports_implicit_sdk_logging", "gdpv4_nux_content", "gdpv4_nux_enabled", "android_dialog_configs", "android_sdk_error_categories", "app_events_session_timeout", "app_events_feature_bitmask", "auto_event_mapping_android", "seamless_login", "smart_login_bookmark_icon_url", "smart_login_menu_icon_url", "restrictive_data_filter_params", "aam_rules", "suggested_events_setting", "protected_mode_rules", "auto_log_app_events_default", "auto_log_app_events_enabled", "app_events_config.os_version(" + Build.VERSION.RELEASE + ')');

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f36435d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicReference f36436e = new AtomicReference(a.NOT_LOADED);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ConcurrentLinkedQueue f36437f = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile boolean f36438g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile JSONArray f36439h;

    public enum a {
        NOT_LOADED,
        LOADING,
        SUCCESS,
        ERROR
    }

    public interface b {
        void a();

        void b(C2319w c2319w);
    }

    private A() {
    }

    public static final void d(b callback) {
        q.g(callback, "callback");
        f36437f.add(callback);
        h();
    }

    private final JSONObject e(String str) {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(f36434c);
        bundle.putString("fields", TextUtils.join(f.f17904a, arrayList));
        Q qX = Q.f19280n.x(null, App.TYPE, null);
        qX.F(true);
        qX.J(bundle);
        JSONObject jSONObjectD = qX.k().d();
        return jSONObjectD == null ? new JSONObject() : jSONObjectD;
    }

    public static final C2319w f(String str) {
        if (str != null) {
            return (C2319w) f36435d.get(str);
        }
        return null;
    }

    public static final Map g() {
        JSONObject jSONObject;
        Context contextM = M.m();
        String strN = M.n();
        N n10 = N.f30998a;
        String str = String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{strN}, 1));
        q.f(str, "format(format, *args)");
        String string = contextM.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0).getString(str, null);
        if (!Y.e0(string)) {
            if (string == null) {
                throw new IllegalStateException("Required value was null.");
            }
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e10) {
                Y.k0("FacebookSDK", e10);
                jSONObject = null;
            }
            if (jSONObject != null) {
                return f36432a.p(jSONObject);
            }
        }
        return null;
    }

    public static final void h() {
        final Context contextM = M.m();
        final String strN = M.n();
        if (Y.e0(strN)) {
            f36436e.set(a.ERROR);
            f36432a.s();
            return;
        }
        if (f36435d.containsKey(strN)) {
            f36436e.set(a.SUCCESS);
            f36432a.s();
            return;
        }
        AtomicReference atomicReference = f36436e;
        a aVar = a.NOT_LOADED;
        a aVar2 = a.LOADING;
        if (!AbstractC1208l.a(atomicReference, aVar, aVar2) && !AbstractC1208l.a(atomicReference, a.ERROR, aVar2)) {
            f36432a.s();
            return;
        }
        N n10 = N.f30998a;
        final String str = String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{strN}, 1));
        q.f(str, "format(format, *args)");
        M.u().execute(new Runnable() { // from class: v4.x
            @Override // java.lang.Runnable
            public final void run() {
                A.i(contextM, str, strN);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(Context context, String settingsKey, String applicationId) {
        JSONObject jSONObject;
        q.g(context, "$context");
        q.g(settingsKey, "$settingsKey");
        q.g(applicationId, "$applicationId");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0);
        C2319w c2319wJ = null;
        String string = sharedPreferences.getString(settingsKey, null);
        if (!Y.e0(string)) {
            if (string == null) {
                throw new IllegalStateException("Required value was null.");
            }
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e10) {
                Y.k0("FacebookSDK", e10);
                jSONObject = null;
            }
            if (jSONObject != null) {
                c2319wJ = f36432a.j(applicationId, jSONObject);
            }
        }
        A a10 = f36432a;
        JSONObject jSONObjectE = a10.e(applicationId);
        if (jSONObjectE != null) {
            a10.j(applicationId, jSONObjectE);
            sharedPreferences.edit().putString(settingsKey, jSONObjectE.toString()).apply();
        }
        if (c2319wJ != null) {
            String strU = c2319wJ.u();
            if (!f36438g && strU != null && strU.length() > 0) {
                f36438g = true;
                Log.w(f36433b, strU);
            }
        }
        C2318v.n(applicationId, true);
        k.h();
        f36436e.set(f36435d.containsKey(applicationId) ? a.SUCCESS : a.ERROR);
        a10.s();
    }

    private final List k(JSONObject jSONObject, String str) {
        JSONArray jSONArray;
        if (jSONObject != null) {
            try {
                jSONArray = jSONObject.getJSONArray("iap_manual_and_auto_log_dedup_keys");
            } catch (Exception unused) {
            }
        } else {
            jSONArray = null;
        }
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
            if (q.b(jSONObject2.getString(SubscriberAttributeKt.JSON_NAME_KEY), "prod_keys")) {
                JSONArray jSONArray2 = jSONObject2.getJSONArray("value");
                int length2 = jSONArray2.length();
                for (int i11 = 0; i11 < length2; i11++) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i11);
                    if (q.b(jSONObject3.getString(SubscriberAttributeKt.JSON_NAME_KEY), str)) {
                        JSONArray jSONArray3 = jSONObject3.getJSONArray("value");
                        ArrayList arrayList = new ArrayList();
                        int length3 = jSONArray3.length();
                        for (int i12 = 0; i12 < length3; i12++) {
                            arrayList.add(jSONArray3.getJSONObject(i12).getString("value"));
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.addAll(arrayList);
                        return arrayList2;
                    }
                }
            }
        }
        return null;
    }

    private final ArrayList l(JSONObject jSONObject, boolean z10) {
        JSONArray jSONArray;
        ArrayList arrayList;
        ArrayList arrayList2 = null;
        if (jSONObject != null) {
            try {
                jSONArray = jSONObject.getJSONArray("iap_manual_and_auto_log_dedup_keys");
            } catch (Exception unused) {
                return arrayList2;
            }
        } else {
            jSONArray = null;
        }
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        ArrayList arrayList3 = null;
        int i10 = 0;
        while (i10 < length) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
            String string = jSONObject2.getString(SubscriberAttributeKt.JSON_NAME_KEY);
            if ((!q.b(string, "prod_keys") || !z10) && (!q.b(string, "test_keys") || z10)) {
                JSONArray jSONArray2 = jSONObject2.getJSONArray("value");
                int length2 = jSONArray2.length();
                int i11 = 0;
                while (i11 < length2) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i11);
                    String string2 = jSONObject3.getString(SubscriberAttributeKt.JSON_NAME_KEY);
                    if (q.b(string2, "_valueToSum") || q.b(string2, "fb_currency")) {
                        arrayList = arrayList2;
                    } else {
                        JSONArray jSONArray3 = jSONObject3.getJSONArray("value");
                        ArrayList arrayList4 = new ArrayList();
                        int length3 = jSONArray3.length();
                        int i12 = 0;
                        while (i12 < length3) {
                            ArrayList arrayList5 = arrayList2;
                            try {
                                arrayList4.add(jSONArray3.getJSONObject(i12).getString("value"));
                                i12++;
                                arrayList2 = arrayList5;
                            } catch (Exception unused2) {
                                return arrayList5;
                            }
                        }
                        arrayList = arrayList2;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        arrayList3.add(new p293vb.q(string2, arrayList4));
                    }
                    i11++;
                    arrayList2 = arrayList;
                }
            }
            i10++;
            arrayList2 = arrayList2;
        }
        return arrayList3;
    }

    static /* synthetic */ ArrayList m(A a10, JSONObject jSONObject, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return a10.l(jSONObject, z10);
    }

    private final Long n(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                return Long.valueOf(jSONObject.optLong("iap_manual_and_auto_log_dedup_window_millis"));
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private final Map o(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        HashMap map = new HashMap();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("data")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                C2319w.b.a aVar = C2319w.b.f36743e;
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                q.f(jSONObjectOptJSONObject, "dialogConfigData.optJSONObject(i)");
                C2319w.b bVarA = aVar.a(jSONObjectOptJSONObject);
                if (bVarA != null) {
                    String strA = bVarA.a();
                    Map map2 = (Map) map.get(strA);
                    if (map2 == null) {
                        map2 = new HashMap();
                        map.put(strA, map2);
                    }
                    map2.put(bVarA.b(), bVarA);
                }
            }
        }
        return map;
    }

    private final Map p(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        if (!jSONObject.isNull("auto_log_app_events_default")) {
            try {
                map.put("auto_log_app_events_default", Boolean.valueOf(jSONObject.getBoolean("auto_log_app_events_default")));
            } catch (JSONException e10) {
                Y.k0("FacebookSDK", e10);
            }
        }
        if (!jSONObject.isNull("auto_log_app_events_enabled")) {
            try {
                map.put("auto_log_app_events_enabled", Boolean.valueOf(jSONObject.getBoolean("auto_log_app_events_enabled")));
            } catch (JSONException e11) {
                Y.k0("FacebookSDK", e11);
            }
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    private final JSONArray q(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            return jSONObject.optJSONArray(str);
        }
        return null;
    }

    private final String r(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.isNull("vvp_config")) {
            return null;
        }
        return jSONObject.optString("vvp_config", null);
    }

    private final synchronized void s() {
        a aVar = (a) f36436e.get();
        if (a.NOT_LOADED != aVar && a.LOADING != aVar) {
            final C2319w c2319w = (C2319w) f36435d.get(M.n());
            Handler handler = new Handler(Looper.getMainLooper());
            if (a.ERROR == aVar) {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = f36437f;
                    if (concurrentLinkedQueue.isEmpty()) {
                        return;
                    }
                    final b bVar = (b) concurrentLinkedQueue.poll();
                    handler.post(new Runnable() { // from class: v4.y
                        @Override // java.lang.Runnable
                        public final void run() {
                            A.t(bVar);
                        }
                    });
                }
            } else {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue2 = f36437f;
                    if (concurrentLinkedQueue2.isEmpty()) {
                        return;
                    }
                    final b bVar2 = (b) concurrentLinkedQueue2.poll();
                    handler.post(new Runnable() { // from class: v4.z
                        @Override // java.lang.Runnable
                        public final void run() {
                            A.u(bVar2, c2319w);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(b bVar) {
        bVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(b bVar, C2319w c2319w) {
        bVar.b(c2319w);
    }

    public static final C2319w v(String applicationId, boolean z10) {
        q.g(applicationId, "applicationId");
        if (!z10) {
            Map map = f36435d;
            if (map.containsKey(applicationId)) {
                return (C2319w) map.get(applicationId);
            }
        }
        A a10 = f36432a;
        C2319w c2319wJ = a10.j(applicationId, a10.e(applicationId));
        if (q.b(applicationId, M.n())) {
            f36436e.set(a.SUCCESS);
            a10.s();
        }
        return c2319wJ;
    }

    public final C2319w j(String applicationId, JSONObject settingsJSON) {
        q.g(applicationId, "applicationId");
        q.g(settingsJSON, "settingsJSON");
        JSONArray jSONArrayOptJSONArray = settingsJSON.optJSONArray("android_sdk_error_categories");
        C2312o.a aVar = C2312o.f36627g;
        C2312o c2312oA = aVar.a(jSONArrayOptJSONArray);
        if (c2312oA == null) {
            c2312oA = aVar.b();
        }
        C2312o c2312o = c2312oA;
        int iOptInt = settingsJSON.optInt("app_events_feature_bitmask", 0);
        boolean z10 = (iOptInt & 8) != 0;
        boolean z11 = (iOptInt & 16) != 0;
        boolean z12 = (iOptInt & 32) != 0;
        boolean z13 = (iOptInt & 256) != 0;
        boolean z14 = (iOptInt & 16384) != 0;
        JSONArray jSONArrayOptJSONArray2 = settingsJSON.optJSONArray("auto_event_mapping_android");
        f36439h = jSONArrayOptJSONArray2;
        if (f36439h != null && G.b()) {
            e.c(jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.toString() : null);
        }
        JSONObject jSONObjectOptJSONObject = settingsJSON.optJSONObject("app_events_config");
        boolean zOptBoolean = settingsJSON.optBoolean("supports_implicit_sdk_logging", false);
        String strOptString = settingsJSON.optString("gdpv4_nux_content", "");
        q.f(strOptString, "settingsJSON.optString(A…_SETTING_NUX_CONTENT, \"\")");
        boolean zOptBoolean2 = settingsJSON.optBoolean("gdpv4_nux_enabled", false);
        int iOptInt2 = settingsJSON.optInt("app_events_session_timeout", l.a());
        EnumSet enumSetA = Q.f36506b.a(settingsJSON.optLong("seamless_login"));
        Map mapO = o(settingsJSON.optJSONObject("android_dialog_configs"));
        String strOptString2 = settingsJSON.optString("smart_login_bookmark_icon_url");
        q.f(strOptString2, "settingsJSON.optString(S…_LOGIN_BOOKMARK_ICON_URL)");
        String strOptString3 = settingsJSON.optString("smart_login_menu_icon_url");
        q.f(strOptString3, "settingsJSON.optString(SMART_LOGIN_MENU_ICON_URL)");
        String strOptString4 = settingsJSON.optString("sdk_update_message");
        q.f(strOptString4, "settingsJSON.optString(SDK_UPDATE_MESSAGE)");
        C2319w c2319w = new C2319w(zOptBoolean, strOptString, zOptBoolean2, iOptInt2, enumSetA, mapO, z10, c2312o, strOptString2, strOptString3, z11, z12, jSONArrayOptJSONArray2, strOptString4, z13, z14, settingsJSON.optString("aam_rules"), settingsJSON.optString("suggested_events_setting"), settingsJSON.optString("restrictive_data_filter_params"), q(settingsJSON.optJSONObject("protected_mode_rules"), "standard_params"), q(settingsJSON.optJSONObject("protected_mode_rules"), "maca_rules"), p(settingsJSON), q(settingsJSON.optJSONObject("protected_mode_rules"), "blocklist_events"), q(settingsJSON.optJSONObject("protected_mode_rules"), "redacted_events"), q(settingsJSON.optJSONObject("protected_mode_rules"), "sensitive_params"), q(settingsJSON.optJSONObject("protected_mode_rules"), "standard_params_schema"), q(settingsJSON.optJSONObject("protected_mode_rules"), "standard_params_blocked"), r(settingsJSON.optJSONObject("protected_mode_rules")), k(jSONObjectOptJSONObject, "fb_currency"), k(jSONObjectOptJSONObject, "_valueToSum"), m(this, jSONObjectOptJSONObject, false, 2, null), l(jSONObjectOptJSONObject, true), n(settingsJSON.optJSONObject("app_events_config")));
        f36435d.put(applicationId, c2319w);
        return c2319w;
    }
}
