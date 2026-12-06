package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class ComponentCallbacks2C1513a implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ComponentCallbacks2C1513a f20964e = new ComponentCallbacks2C1513a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f20965a = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f20966b = new AtomicBoolean();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList f20967c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f20968d = false;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.a$a, reason: collision with other inner class name */
    public interface InterfaceC0367a {
        void a(boolean z10);
    }

    private ComponentCallbacks2C1513a() {
    }

    public static ComponentCallbacks2C1513a b() {
        return f20964e;
    }

    public static void c(Application application) {
        ComponentCallbacks2C1513a componentCallbacks2C1513a = f20964e;
        synchronized (componentCallbacks2C1513a) {
            try {
                if (!componentCallbacks2C1513a.f20968d) {
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C1513a);
                    application.registerComponentCallbacks(componentCallbacks2C1513a);
                    componentCallbacks2C1513a.f20968d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void f(boolean z10) {
        synchronized (f20964e) {
            try {
                Iterator it = this.f20967c.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0367a) it.next()).a(z10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(InterfaceC0367a interfaceC0367a) {
        synchronized (f20964e) {
            this.f20967c.add(interfaceC0367a);
        }
    }

    public boolean d() {
        return this.f20965a.get();
    }

    public boolean e(boolean z10) {
        if (!this.f20966b.get()) {
            if (!X5.j.b()) {
                return z10;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!this.f20966b.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.f20965a.set(true);
            }
        }
        return d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f20966b;
        boolean zCompareAndSet = this.f20965a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AtomicBoolean atomicBoolean = this.f20966b;
        boolean zCompareAndSet = this.f20965a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        if (i10 == 20 && this.f20965a.compareAndSet(false, true)) {
            this.f20966b.set(true);
            f(true);
        }
    }
}
