package p265t9;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.Window;
import androidx.core.view.L0;
import androidx.core.view.m1;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p291v9.d;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f36016e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactApplicationContext f36017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h f36018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m1 f36019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WeakReference f36020d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public f(ReactApplicationContext mReactContext) {
        q.g(mReactContext, "mReactContext");
        this.f36017a = mReactContext;
        this.f36018b = new h(mReactContext);
        this.f36020d = new WeakReference(null);
    }

    private final m1 g() {
        Activity currentActivity = this.f36017a.getCurrentActivity();
        if (this.f36019c == null || !q.b(currentActivity, this.f36020d.get())) {
            if (currentActivity == null) {
                p213p9.a.d(p213p9.a.f34551a, g.f36021a, "StatusBarManagerCompatModule: can not get `WindowInsetsControllerCompat` because current activity is null.", null, 4, null);
                return this.f36019c;
            }
            Window window = currentActivity.getWindow();
            this.f36020d = new WeakReference(currentActivity);
            this.f36019c = new m1(window, window.getDecorView());
        }
        return this.f36019c;
    }

    private final boolean h() {
        d dVarR = r();
        if (dVarR != null) {
            return dVarR.getActive();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(Activity activity, boolean z10, int i10) {
        final Window window = activity.getWindow();
        if (!z10) {
            window.setStatusBarColor(i10);
            return;
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(window.getStatusBarColor()), Integer.valueOf(i10));
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: t9.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                f.k(window, valueAnimator);
            }
        });
        valueAnimatorOfObject.setDuration(300L).setStartDelay(0L);
        valueAnimatorOfObject.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(Window window, ValueAnimator animator) {
        q.g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        q.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        window.setStatusBarColor(((Integer) animatedValue).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(boolean z10, f fVar) {
        if (z10) {
            m1 m1VarG = fVar.g();
            if (m1VarG != null) {
                m1VarG.c(L0.n.f());
                return;
            }
            return;
        }
        m1 m1VarG2 = fVar.g();
        if (m1VarG2 != null) {
            m1VarG2.g(L0.n.f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(f fVar, String str) {
        m1 m1VarG = fVar.g();
        if (m1VarG != null) {
            m1VarG.e(q.b(str, "dark-content"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(f fVar, boolean z10) {
        d dVarR = fVar.r();
        if (dVarR != null) {
            dVarR.i(z10);
        }
    }

    private final d r() {
        return p291v9.f.f36815a.a();
    }

    public final Map f() {
        return this.f36018b.a();
    }

    public final void i(final int i10, final boolean z10) {
        if (!h()) {
            this.f36018b.b(i10, z10);
            return;
        }
        final Activity currentActivity = this.f36017a.getCurrentActivity();
        if (currentActivity == null) {
            p213p9.a.d(p213p9.a.f34551a, g.f36021a, "StatusBarManagerCompatModule: Ignored status bar change, current activity is null.", null, 4, null);
        } else {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: t9.d
                @Override // java.lang.Runnable
                public final void run() {
                    f.j(currentActivity, z10, i10);
                }
            });
        }
    }

    public final void l(final boolean z10) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: t9.a
            @Override // java.lang.Runnable
            public final void run() {
                f.m(z10, this);
            }
        });
    }

    public final void n(final String style) {
        q.g(style, "style");
        if (h()) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: t9.b
                @Override // java.lang.Runnable
                public final void run() {
                    f.o(this.f36008a, style);
                }
            });
        } else {
            this.f36018b.c(style);
        }
    }

    public final void p(final boolean z10) {
        if (h()) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: t9.c
                @Override // java.lang.Runnable
                public final void run() {
                    f.q(this.f36010a, z10);
                }
            });
        } else {
            this.f36018b.d(z10);
        }
    }
}
