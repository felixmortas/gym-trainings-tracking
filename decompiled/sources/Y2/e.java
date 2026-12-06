package Y2;

import android.app.Activity;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import com.facebook.M;
import com.facebook.Q;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONObject;
import p286v4.A;
import p286v4.C2299b;
import p286v4.C2319w;
import p286v4.Y;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SensorManager f9777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static l f9778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f9779e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile boolean f9782h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f9775a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m f9776b = new m();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicBoolean f9780f = new AtomicBoolean(true);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicBoolean f9781g = new AtomicBoolean(false);

    private e() {
    }

    private final void c(final String str) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (f9782h) {
                return;
            }
            f9782h = true;
            M.u().execute(new Runnable() { // from class: Y2.d
                @Override // java.lang.Runnable
                public final void run() {
                    e.d(str);
                }
            });
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(String str) {
        if (A4.a.c(e.class)) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            C2299b c2299bE = C2299b.f36532f.e(M.m());
            JSONArray jSONArray = new JSONArray();
            String str2 = Build.MODEL;
            if (str2 == null) {
                str2 = "";
            }
            jSONArray.put(str2);
            if ((c2299bE != null ? c2299bE.h() : null) != null) {
                jSONArray.put(c2299bE.h());
            } else {
                jSONArray.put("");
            }
            jSONArray.put("0");
            jSONArray.put(p102h3.h.e() ? "1" : "0");
            Locale localeB = Y.B();
            jSONArray.put(localeB.getLanguage() + '_' + localeB.getCountry());
            String string = jSONArray.toString();
            q.f(string, "extInfoArray.toString()");
            bundle.putString("device_session_id", g());
            bundle.putString("extinfo", string);
            Q.c cVar = Q.f19280n;
            N n10 = N.f30998a;
            boolean z10 = true;
            String str3 = String.format(Locale.US, "%s/app_indexing_session", Arrays.copyOf(new Object[]{str}, 1));
            q.f(str3, "format(locale, format, *args)");
            JSONObject jSONObjectC = cVar.B(null, str3, bundle, null).k().c();
            AtomicBoolean atomicBoolean = f9781g;
            if (jSONObjectC == null || !jSONObjectC.optBoolean("is_app_indexing_enabled", false)) {
                z10 = false;
            }
            atomicBoolean.set(z10);
            if (atomicBoolean.get()) {
                l lVar = f9778d;
                if (lVar != null) {
                    lVar.h();
                }
            } else {
                f9779e = null;
            }
            f9782h = false;
        } catch (Throwable th) {
            A4.a.b(th, e.class);
        }
    }

    public static final void e() {
        if (A4.a.c(e.class)) {
            return;
        }
        try {
            f9780f.set(false);
        } catch (Throwable th) {
            A4.a.b(th, e.class);
        }
    }

    public static final void f() {
        if (A4.a.c(e.class)) {
            return;
        }
        try {
            f9780f.set(true);
        } catch (Throwable th) {
            A4.a.b(th, e.class);
        }
    }

    public static final String g() {
        if (A4.a.c(e.class)) {
            return null;
        }
        try {
            if (f9779e == null) {
                f9779e = UUID.randomUUID().toString();
            }
            String str = f9779e;
            q.e(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        } catch (Throwable th) {
            A4.a.b(th, e.class);
            return null;
        }
    }

    public static final boolean h() {
        if (A4.a.c(e.class)) {
            return false;
        }
        try {
            return f9781g.get();
        } catch (Throwable th) {
            A4.a.b(th, e.class);
            return false;
        }
    }

    private final boolean i() {
        A4.a.c(this);
        return false;
    }

    public static final void j(Activity activity) {
        if (A4.a.c(e.class)) {
            return;
        }
        try {
            q.g(activity, "activity");
            g.f9784f.a().f(activity);
        } catch (Throwable th) {
            A4.a.b(th, e.class);
        }
    }

    public static final void k(Activity activity) {
        if (A4.a.c(e.class)) {
            return;
        }
        try {
            q.g(activity, "activity");
            if (f9780f.get()) {
                g.f9784f.a().h(activity);
                l lVar = f9778d;
                if (lVar != null) {
                    lVar.l();
                }
                SensorManager sensorManager = f9777c;
                if (sensorManager != null) {
                    sensorManager.unregisterListener(f9776b);
                }
            }
        } catch (Throwable th) {
            A4.a.b(th, e.class);
        }
    }

    public static final void l(Activity activity) {
        if (A4.a.c(e.class)) {
            return;
        }
        try {
            q.g(activity, "activity");
            if (f9780f.get()) {
                g.f9784f.a().e(activity);
                Context applicationContext = activity.getApplicationContext();
                final String strN = M.n();
                final C2319w c2319wF = A.f(strN);
                if ((c2319wF != null && c2319wF.d()) || f9775a.i()) {
                    SensorManager sensorManager = (SensorManager) applicationContext.getSystemService("sensor");
                    if (sensorManager == null) {
                        return;
                    }
                    f9777c = sensorManager;
                    Sensor defaultSensor = sensorManager.getDefaultSensor(1);
                    l lVar = new l(activity);
                    f9778d = lVar;
                    m mVar = f9776b;
                    mVar.a(new m.b() { // from class: Y2.c
                        @Override // Y2.m.b
                        public final void onShake() {
                            e.m(c2319wF, strN);
                        }
                    });
                    sensorManager.registerListener(mVar, defaultSensor, 2);
                    if (c2319wF != null && c2319wF.d()) {
                        lVar.h();
                    }
                }
                e eVar = f9775a;
                if (!eVar.i() || f9781g.get()) {
                    return;
                }
                eVar.c(strN);
            }
        } catch (Throwable th) {
            A4.a.b(th, e.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(C2319w c2319w, String appId) {
        if (A4.a.c(e.class)) {
            return;
        }
        try {
            q.g(appId, "$appId");
            boolean z10 = c2319w != null && c2319w.d();
            boolean zT = M.t();
            if (z10 && zT) {
                f9775a.c(appId);
            }
        } catch (Throwable th) {
            A4.a.b(th, e.class);
        }
    }

    public static final void n(boolean z10) {
        if (A4.a.c(e.class)) {
            return;
        }
        try {
            f9781g.set(z10);
        } catch (Throwable th) {
            A4.a.b(th, e.class);
        }
    }
}
