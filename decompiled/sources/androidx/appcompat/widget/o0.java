package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.AbstractC1105e0;

/* JADX INFO: loaded from: classes.dex */
class o0 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static o0 f11789k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static o0 f11790l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f11791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f11792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f11794d = new Runnable() { // from class: androidx.appcompat.widget.m0
        @Override // java.lang.Runnable
        public final void run() {
            this.f11785a.h(false);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Runnable f11795e = new Runnable() { // from class: androidx.appcompat.widget.n0
        @Override // java.lang.Runnable
        public final void run() {
            this.f11788a.d();
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11796f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11797g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p0 f11798h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f11799i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f11800j;

    private o0(View view, CharSequence charSequence) {
        this.f11791a = view;
        this.f11792b = charSequence;
        this.f11793c = AbstractC1105e0.g(ViewConfiguration.get(view.getContext()));
        c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void b() {
        this.f11791a.removeCallbacks(this.f11794d);
    }

    private void c() {
        this.f11800j = true;
    }

    private void e() {
        this.f11791a.postDelayed(this.f11794d, ViewConfiguration.getLongPressTimeout());
    }

    private static void f(o0 o0Var) {
        o0 o0Var2 = f11789k;
        if (o0Var2 != null) {
            o0Var2.b();
        }
        f11789k = o0Var;
        if (o0Var != null) {
            o0Var.e();
        }
    }

    public static void g(View view, CharSequence charSequence) {
        o0 o0Var = f11789k;
        if (o0Var != null && o0Var.f11791a == view) {
            f(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new o0(view, charSequence);
            return;
        }
        o0 o0Var2 = f11790l;
        if (o0Var2 != null && o0Var2.f11791a == view) {
            o0Var2.d();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    private boolean i(MotionEvent motionEvent) {
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        if (!this.f11800j && Math.abs(x10 - this.f11796f) <= this.f11793c && Math.abs(y10 - this.f11797g) <= this.f11793c) {
            return false;
        }
        this.f11796f = x10;
        this.f11797g = y10;
        this.f11800j = false;
        return true;
    }

    void d() {
        if (f11790l == this) {
            f11790l = null;
            p0 p0Var = this.f11798h;
            if (p0Var != null) {
                p0Var.c();
                this.f11798h = null;
                c();
                this.f11791a.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f11789k == this) {
            f(null);
        }
        this.f11791a.removeCallbacks(this.f11795e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(boolean z10) {
        long longPressTimeout;
        long j10;
        long j11;
        if (AbstractC1099b0.R(this.f11791a)) {
            f(null);
            o0 o0Var = f11790l;
            if (o0Var != null) {
                o0Var.d();
            }
            f11790l = this;
            this.f11799i = z10;
            p0 p0Var = new p0(this.f11791a.getContext());
            this.f11798h = p0Var;
            p0Var.e(this.f11791a, this.f11796f, this.f11797g, this.f11799i, this.f11792b);
            this.f11791a.addOnAttachStateChangeListener(this);
            if (this.f11799i) {
                j11 = 2500;
            } else {
                if ((AbstractC1099b0.L(this.f11791a) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j10 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j10 = 15000;
                }
                j11 = j10 - longPressTimeout;
            }
            this.f11791a.removeCallbacks(this.f11795e);
            this.f11791a.postDelayed(this.f11795e, j11);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f11798h != null && this.f11799i) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f11791a.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                c();
                d();
            }
        } else if (this.f11791a.isEnabled() && this.f11798h == null && i(motionEvent)) {
            f(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f11796f = view.getWidth() / 2;
        this.f11797g = view.getHeight() / 2;
        h(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        d();
    }
}
