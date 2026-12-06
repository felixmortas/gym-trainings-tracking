package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final Class f12698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final Field f12699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final Field f12700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final Method f12701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final Method f12702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final Method f12703f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Handler f12704g = new Handler(Looper.getMainLooper());

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C0233d f12705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f12706b;

        a(C0233d c0233d, Object obj) {
            this.f12705a = c0233d;
            this.f12706b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f12705a.f12711a = this.f12706b;
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Application f12707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C0233d f12708b;

        b(Application application, C0233d c0233d) {
            this.f12707a = application;
            this.f12708b = c0233d;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f12707a.unregisterActivityLifecycleCallbacks(this.f12708b);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f12709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f12710b;

        c(Object obj, Object obj2) {
            this.f12709a = obj;
            this.f12710b = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = d.f12701d;
                if (method != null) {
                    method.invoke(this.f12709a, this.f12710b, Boolean.FALSE, "AppCompat recreation");
                } else {
                    d.f12702e.invoke(this.f12709a, this.f12710b, Boolean.FALSE);
                }
            } catch (RuntimeException e10) {
                if (e10.getClass() == RuntimeException.class && e10.getMessage() != null && e10.getMessage().startsWith("Unable to stop")) {
                    throw e10;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.d$d, reason: collision with other inner class name */
    private static final class C0233d implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f12711a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Activity f12712b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f12713c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f12714d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f12715e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f12716f = false;

        C0233d(Activity activity) {
            this.f12712b = activity;
            this.f12713c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f12712b == activity) {
                this.f12712b = null;
                this.f12715e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f12715e || this.f12716f || this.f12714d || !d.h(this.f12711a, this.f12713c, activity)) {
                return;
            }
            this.f12716f = true;
            this.f12711a = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f12712b == activity) {
                this.f12714d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class clsA = a();
        f12698a = clsA;
        f12699b = b();
        f12700c = f();
        f12701d = d(clsA);
        f12702e = c(clsA);
        f12703f = e(clsA);
    }

    private static Class a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method c(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method d(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method e(Class cls) {
        if (g() && cls != null) {
            try {
                Class cls2 = Integer.TYPE;
                Class cls3 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, cls2, cls3, Configuration.class, Configuration.class, cls3, cls3);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static Field f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean g() {
        int i10 = Build.VERSION.SDK_INT;
        return i10 == 26 || i10 == 27;
    }

    protected static boolean h(Object obj, int i10, Activity activity) {
        try {
            Object obj2 = f12700c.get(activity);
            if (obj2 == obj && activity.hashCode() == i10) {
                f12704g.postAtFrontOfQueue(new c(f12699b.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
            return false;
        }
    }

    static boolean i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (g() && f12703f == null) {
            return false;
        }
        if (f12702e == null && f12701d == null) {
            return false;
        }
        try {
            Object obj2 = f12700c.get(activity);
            if (obj2 == null || (obj = f12699b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            C0233d c0233d = new C0233d(activity);
            application.registerActivityLifecycleCallbacks(c0233d);
            f12704g.post(new a(c0233d, obj2));
            try {
                if (g()) {
                    Method method = f12703f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                return true;
            } finally {
                f12704g.post(new b(application, c0233d));
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}
