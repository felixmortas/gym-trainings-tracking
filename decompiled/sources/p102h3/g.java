package p102h3;

import Rb.m;
import V2.C1012p;
import W2.b;
import Y2.e;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.facebook.M;
import com.facebook.Z;
import java.lang.ref.WeakReference;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.q;
import p074f3.s;
import p286v4.A;
import p286v4.C2315s;
import p286v4.C2319w;
import p286v4.J;
import p286v4.Y;
import p293vb.H;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f29317a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f29318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ScheduledExecutorService f29319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ScheduledExecutorService f29320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile ScheduledFuture f29321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f29322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicInteger f29323g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile n f29324h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final AtomicBoolean f29325i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f29326j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static long f29327k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int f29328l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static WeakReference f29329m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static String f29330n;

    public static final class a implements Application.ActivityLifecycleCallbacks {
        a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            q.g(activity, "activity");
            J.f36463e.b(Z.APP_EVENTS, g.f29318b, "onActivityCreated");
            h.a();
            g.q(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            q.g(activity, "activity");
            J.f36463e.b(Z.APP_EVENTS, g.f29318b, "onActivityDestroyed");
            g.f29317a.s(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            q.g(activity, "activity");
            J.f36463e.b(Z.APP_EVENTS, g.f29318b, "onActivityPaused");
            h.a();
            g.f29317a.t(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            q.g(activity, "activity");
            J.f36463e.b(Z.APP_EVENTS, g.f29318b, "onActivityResumed");
            h.a();
            g.w(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            q.g(activity, "activity");
            q.g(outState, "outState");
            J.f36463e.b(Z.APP_EVENTS, g.f29318b, "onActivitySaveInstanceState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            q.g(activity, "activity");
            g.f29328l++;
            J.f36463e.b(Z.APP_EVENTS, g.f29318b, "onActivityStarted");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            q.g(activity, "activity");
            J.f36463e.b(Z.APP_EVENTS, g.f29318b, "onActivityStopped");
            C1012p.f8694b.i();
            g.f29328l--;
        }
    }

    static {
        String canonicalName = g.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.internal.ActivityLifecycleTracker";
        }
        f29318b = canonicalName;
        f29319c = Executors.newSingleThreadScheduledExecutor();
        f29320d = Executors.newSingleThreadScheduledExecutor();
        f29322f = new Object();
        f29323g = new AtomicInteger(0);
        f29325i = new AtomicBoolean(false);
    }

    private g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(boolean z10) {
        if (z10) {
            e.f();
        } else {
            e.e();
        }
    }

    private final void l() {
        ScheduledFuture scheduledFuture;
        synchronized (f29322f) {
            try {
                if (f29321e != null && (scheduledFuture = f29321e) != null) {
                    scheduledFuture.cancel(false);
                }
                f29321e = null;
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final Activity m() {
        WeakReference weakReference = f29329m;
        if (weakReference == null || weakReference == null) {
            return null;
        }
        return (Activity) weakReference.get();
    }

    public static final UUID n() {
        n nVar;
        if (f29324h == null || (nVar = f29324h) == null) {
            return null;
        }
        return nVar.d();
    }

    private final int o() {
        C2319w c2319wF = A.f(M.n());
        return c2319wF == null ? l.a() : c2319wF.w();
    }

    public static final boolean p() {
        return f29328l == 0;
    }

    public static final void q(Activity activity) {
        f29319c.execute(new Runnable() { // from class: h3.e
            @Override // java.lang.Runnable
            public final void run() {
                g.r();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r() {
        if (f29324h == null) {
            f29324h = n.f29352g.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(Activity activity) {
        e.j(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(Activity activity) {
        AtomicInteger atomicInteger = f29323g;
        if (atomicInteger.decrementAndGet() < 0) {
            atomicInteger.set(0);
            Log.w(f29318b, "Unexpected activity pause without a matching activity resume. Logging data may be incorrect. Make sure you call activateApp from your Application's onCreate method");
        }
        l();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final String strU = Y.u(activity);
        e.k(activity);
        f29319c.execute(new Runnable() { // from class: h3.d
            @Override // java.lang.Runnable
            public final void run() {
                g.u(jCurrentTimeMillis, strU);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(final long j10, final String activityName) {
        q.g(activityName, "$activityName");
        if (f29324h == null) {
            f29324h = new n(Long.valueOf(j10), null, null, 4, null);
        }
        n nVar = f29324h;
        if (nVar != null) {
            nVar.k(Long.valueOf(j10));
        }
        if (f29323g.get() <= 0) {
            Runnable runnable = new Runnable() { // from class: h3.f
                @Override // java.lang.Runnable
                public final void run() {
                    g.v(j10, activityName);
                }
            };
            synchronized (f29322f) {
                f29321e = f29319c.schedule(runnable, f29317a.o(), TimeUnit.SECONDS);
                H h10 = H.f36859a;
            }
        }
        long j11 = f29327k;
        k.i(activityName, j11 > 0 ? (j10 - j11) / ((long) 1000) : 0L);
        n nVar2 = f29324h;
        if (nVar2 != null) {
            nVar2.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(long j10, String activityName) {
        q.g(activityName, "$activityName");
        if (f29324h == null) {
            f29324h = new n(Long.valueOf(j10), null, null, 4, null);
        }
        if (f29323g.get() <= 0) {
            o.d(activityName, f29324h, f29326j);
            n.f29352g.a();
            f29324h = null;
        }
        synchronized (f29322f) {
            f29321e = null;
            H h10 = H.f36859a;
        }
    }

    public static final void w(Activity activity) {
        q.g(activity, "activity");
        f29329m = new WeakReference(activity);
        f29323g.incrementAndGet();
        f29317a.l();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        f29327k = jCurrentTimeMillis;
        final String strU = Y.u(activity);
        e.l(activity);
        b.d(activity);
        p155l3.e.h(activity);
        String str = f29330n;
        if (str != null && m.N(str, "ProxyBillingActivity", false, 2, null) && !q.b(strU, "ProxyBillingActivity")) {
            f29320d.execute(new Runnable() { // from class: h3.b
                @Override // java.lang.Runnable
                public final void run() {
                    g.x();
                }
            });
        }
        final Context applicationContext = activity.getApplicationContext();
        f29319c.execute(new Runnable() { // from class: h3.c
            @Override // java.lang.Runnable
            public final void run() {
                g.y(jCurrentTimeMillis, strU, applicationContext);
            }
        });
        f29330n = strU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x() {
        s.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(long j10, String activityName, Context appContext) {
        n nVar;
        q.g(activityName, "$activityName");
        n nVar2 = f29324h;
        Long lE = nVar2 != null ? nVar2.e() : null;
        if (f29324h == null) {
            f29324h = new n(Long.valueOf(j10), null, null, 4, null);
            String str = f29326j;
            q.f(appContext, "appContext");
            o.b(activityName, null, str, appContext);
        } else if (lE != null) {
            long jLongValue = j10 - lE.longValue();
            if (jLongValue > f29317a.o() * 1000) {
                o.d(activityName, f29324h, f29326j);
                String str2 = f29326j;
                q.f(appContext, "appContext");
                o.b(activityName, null, str2, appContext);
                f29324h = new n(Long.valueOf(j10), null, null, 4, null);
            } else if (jLongValue > 1000 && (nVar = f29324h) != null) {
                nVar.h();
            }
        }
        n nVar3 = f29324h;
        if (nVar3 != null) {
            nVar3.k(Long.valueOf(j10));
        }
        n nVar4 = f29324h;
        if (nVar4 != null) {
            nVar4.m();
        }
    }

    public static final void z(Application application, String str) {
        q.g(application, "application");
        if (f29325i.compareAndSet(false, true)) {
            C2315s.a(C2315s.b.CodelessEvents, new C2315s.a() { // from class: h3.a
                @Override // p286v4.C2315s.a
                public final void a(boolean z10) {
                    g.A(z10);
                }
            });
            f29326j = str;
            application.registerActivityLifecycleCallbacks(new a());
        }
    }
}
