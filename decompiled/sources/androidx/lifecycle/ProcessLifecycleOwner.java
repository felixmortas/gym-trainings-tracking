package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleOwner implements InterfaceC1211o {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f14091i = new b(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ProcessLifecycleOwner f14092j = new ProcessLifecycleOwner();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14094b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f14097e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14095c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f14096d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C1213q f14098f = new C1213q(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f14099g = new Runnable() { // from class: androidx.lifecycle.x
        @Override // java.lang.Runnable
        public final void run() {
            ProcessLifecycleOwner.i(this.f14163a);
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final y.a f14100h = new d();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f14101a = new a();

        private a() {
        }

        public static final void a(Activity activity, Application.ActivityLifecycleCallbacks callback) {
            kotlin.jvm.internal.q.g(activity, "activity");
            kotlin.jvm.internal.q.g(callback, "callback");
            activity.registerActivityLifecycleCallbacks(callback);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final InterfaceC1211o a() {
            return ProcessLifecycleOwner.f14092j;
        }

        public final void b(Context context) {
            kotlin.jvm.internal.q.g(context, "context");
            ProcessLifecycleOwner.f14092j.h(context);
        }

        private b() {
        }
    }

    public static final class c extends AbstractC1200d {

        public static final class a extends AbstractC1200d {
            final /* synthetic */ ProcessLifecycleOwner this$0;

            a(ProcessLifecycleOwner processLifecycleOwner) {
                this.this$0 = processLifecycleOwner;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                kotlin.jvm.internal.q.g(activity, "activity");
                this.this$0.e();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity) {
                kotlin.jvm.internal.q.g(activity, "activity");
                this.this$0.f();
            }
        }

        c() {
        }

        @Override // androidx.lifecycle.AbstractC1200d, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            kotlin.jvm.internal.q.g(activity, "activity");
            if (Build.VERSION.SDK_INT < 29) {
                y.f14164b.b(activity).e(ProcessLifecycleOwner.this.f14100h);
            }
        }

        @Override // androidx.lifecycle.AbstractC1200d, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            kotlin.jvm.internal.q.g(activity, "activity");
            ProcessLifecycleOwner.this.d();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            kotlin.jvm.internal.q.g(activity, "activity");
            a.a(activity, new a(ProcessLifecycleOwner.this));
        }

        @Override // androidx.lifecycle.AbstractC1200d, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            kotlin.jvm.internal.q.g(activity, "activity");
            ProcessLifecycleOwner.this.g();
        }
    }

    public static final class d implements y.a {
        d() {
        }

        @Override // androidx.lifecycle.y.a
        public void onCreate() {
        }

        @Override // androidx.lifecycle.y.a
        public void onResume() {
            ProcessLifecycleOwner.this.e();
        }

        @Override // androidx.lifecycle.y.a
        public void onStart() {
            ProcessLifecycleOwner.this.f();
        }
    }

    private ProcessLifecycleOwner() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(ProcessLifecycleOwner this$0) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        this$0.j();
        this$0.k();
    }

    public static final InterfaceC1211o l() {
        return f14091i.a();
    }

    public final void d() {
        int i10 = this.f14094b - 1;
        this.f14094b = i10;
        if (i10 == 0) {
            Handler handler = this.f14097e;
            kotlin.jvm.internal.q.d(handler);
            handler.postDelayed(this.f14099g, 700L);
        }
    }

    public final void e() {
        int i10 = this.f14094b + 1;
        this.f14094b = i10;
        if (i10 == 1) {
            if (this.f14095c) {
                this.f14098f.i(AbstractC1203g.a.ON_RESUME);
                this.f14095c = false;
            } else {
                Handler handler = this.f14097e;
                kotlin.jvm.internal.q.d(handler);
                handler.removeCallbacks(this.f14099g);
            }
        }
    }

    public final void f() {
        int i10 = this.f14093a + 1;
        this.f14093a = i10;
        if (i10 == 1 && this.f14096d) {
            this.f14098f.i(AbstractC1203g.a.ON_START);
            this.f14096d = false;
        }
    }

    public final void g() {
        this.f14093a--;
        k();
    }

    @Override // androidx.lifecycle.InterfaceC1211o
    public AbstractC1203g getLifecycle() {
        return this.f14098f;
    }

    public final void h(Context context) {
        kotlin.jvm.internal.q.g(context, "context");
        this.f14097e = new Handler();
        this.f14098f.i(AbstractC1203g.a.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.q.e(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new c());
    }

    public final void j() {
        if (this.f14094b == 0) {
            this.f14095c = true;
            this.f14098f.i(AbstractC1203g.a.ON_PAUSE);
        }
    }

    public final void k() {
        if (this.f14093a == 0 && this.f14095c) {
            this.f14098f.i(AbstractC1203g.a.ON_STOP);
            this.f14096d = true;
        }
    }
}
