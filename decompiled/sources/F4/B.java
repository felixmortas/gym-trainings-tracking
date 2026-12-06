package F4;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import io.sentry.protocol.App;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.Y;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f2304d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ScheduledExecutorService f2305e = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final V2.P f2307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2308c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bundle b(String str) {
            Bundle bundle = new Bundle();
            bundle.putLong("1_timestamp_ms", System.currentTimeMillis());
            bundle.putString("0_auth_logger_id", str);
            bundle.putString("3_method", "");
            bundle.putString("2_result", "");
            bundle.putString("5_error_message", "");
            bundle.putString("4_error_code", "");
            bundle.putString("6_extras", "");
            return bundle;
        }

        private a() {
        }
    }

    public B(Context context, String applicationId) {
        PackageInfo packageInfo;
        kotlin.jvm.internal.q.g(context, "context");
        kotlin.jvm.internal.q.g(applicationId, "applicationId");
        this.f2306a = applicationId;
        this.f2307b = new V2.P(context, applicationId);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (packageInfo = packageManager.getPackageInfo("com.facebook.katana", 0)) == null) {
                return;
            }
            this.f2308c = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    private final void c(String str, Bundle bundle) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            Y.l0("LoginLogger", "Event: " + str + " | auth_logger_id=" + bundle.getString("0_auth_logger_id") + " | result=" + bundle.getString("2_result") + " | method=" + bundle.getString("3_method") + " | extras=" + bundle.getString("6_extras"));
            this.f2307b.g(str, bundle);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private final void h(String str) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            final Bundle bundleB = f2304d.b(str);
            f2305e.schedule(new Runnable() { // from class: F4.A
                @Override // java.lang.Runnable
                public final void run() {
                    B.i(this.f2302a, bundleB);
                }
            }, 5L, TimeUnit.SECONDS);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(B this$0, Bundle bundle) {
        if (A4.a.c(B.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(this$0, "this$0");
            kotlin.jvm.internal.q.g(bundle, "$bundle");
            this$0.c("fb_mobile_login_heartbeat", bundle);
        } catch (Throwable th) {
            A4.a.b(th, B.class);
        }
    }

    public static /* synthetic */ void l(B b10, String str, String str2, String str3, int i10, Object obj) {
        if (A4.a.c(B.class)) {
            return;
        }
        if ((i10 & 4) != 0) {
            str3 = "";
        }
        try {
            b10.k(str, str2, str3);
        } catch (Throwable th) {
            A4.a.b(th, B.class);
        }
    }

    public final String b() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            return this.f2306a;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public final void d(String str, String str2, String str3, String str4, String str5, Map map, String str6) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            Bundle bundleB = f2304d.b(str);
            if (str3 != null) {
                bundleB.putString("2_result", str3);
            }
            if (str4 != null) {
                bundleB.putString("5_error_message", str4);
            }
            if (str5 != null) {
                bundleB.putString("4_error_code", str5);
            }
            if (map != null && !map.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (((String) entry.getKey()) != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                bundleB.putString("6_extras", new JSONObject(linkedHashMap).toString());
            }
            bundleB.putString("3_method", str2);
            c(str6, bundleB);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void e(String str, String str2, String str3) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            Bundle bundleB = f2304d.b(str);
            bundleB.putString("3_method", str2);
            c(str3, bundleB);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void f(String str, String str2, String str3) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            Bundle bundleB = f2304d.b(str);
            bundleB.putString("3_method", str2);
            c(str3, bundleB);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void g(String str, Map loggingExtras, C0767v.f.a aVar, Map map, Exception exc, String str2) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(loggingExtras, "loggingExtras");
            Bundle bundleB = f2304d.b(str);
            if (aVar != null) {
                bundleB.putString("2_result", aVar.b());
            }
            if ((exc != null ? exc.getMessage() : null) != null) {
                bundleB.putString("5_error_message", exc.getMessage());
            }
            JSONObject jSONObject = loggingExtras.isEmpty() ? null : new JSONObject(loggingExtras);
            if (map != null) {
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                try {
                    for (Map.Entry entry : map.entrySet()) {
                        String str3 = (String) entry.getKey();
                        String str4 = (String) entry.getValue();
                        if (str3 != null) {
                            jSONObject.put(str3, str4);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
            if (jSONObject != null) {
                bundleB.putString("6_extras", jSONObject.toString());
            }
            c(str2, bundleB);
            if (aVar == C0767v.f.a.SUCCESS) {
                h(str);
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void j(C0767v.e pendingLoginRequest, String str) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(pendingLoginRequest, "pendingLoginRequest");
            Bundle bundleB = f2304d.b(pendingLoginRequest.o());
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("login_behavior", pendingLoginRequest.E().toString());
                jSONObject.put("request_code", C0767v.f2546m.b());
                jSONObject.put(App.JsonKeys.APP_PERMISSIONS, TextUtils.join(com.amazon.a.a.o.b.f.f17904a, pendingLoginRequest.I()));
                jSONObject.put("default_audience", pendingLoginRequest.z().toString());
                jSONObject.put("isReauthorize", pendingLoginRequest.O());
                String str2 = this.f2308c;
                if (str2 != null) {
                    jSONObject.put("facebookVersion", str2);
                }
                if (pendingLoginRequest.F() != null) {
                    jSONObject.put("target_app", pendingLoginRequest.F().toString());
                }
                bundleB.putString("6_extras", jSONObject.toString());
            } catch (JSONException unused) {
            }
            c(str, bundleB);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void k(String str, String str2, String str3) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            Bundle bundleB = f2304d.b("");
            bundleB.putString("2_result", C0767v.f.a.ERROR.b());
            bundleB.putString("5_error_message", str2);
            bundleB.putString("3_method", str3);
            c(str, bundleB);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }
}
