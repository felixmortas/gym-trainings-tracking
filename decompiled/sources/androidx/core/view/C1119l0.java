package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: androidx.core.view.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1119l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f13004a;

    /* JADX INFO: renamed from: androidx.core.view.l0$a */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC1121m0 f13005a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f13006b;

        a(InterfaceC1121m0 interfaceC1121m0, View view) {
            this.f13005a = interfaceC1121m0;
            this.f13006b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f13005a.a(this.f13006b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f13005a.b(this.f13006b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f13005a.c(this.f13006b);
        }
    }

    C1119l0(View view) {
        this.f13004a = new WeakReference(view);
    }

    private void h(View view, InterfaceC1121m0 interfaceC1121m0) {
        if (interfaceC1121m0 != null) {
            view.animate().setListener(new a(interfaceC1121m0, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public C1119l0 b(float f10) {
        View view = (View) this.f13004a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
        return this;
    }

    public void c() {
        View view = (View) this.f13004a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long d() {
        View view = (View) this.f13004a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public C1119l0 e(long j10) {
        View view = (View) this.f13004a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
        return this;
    }

    public C1119l0 f(Interpolator interpolator) {
        View view = (View) this.f13004a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public C1119l0 g(InterfaceC1121m0 interfaceC1121m0) {
        View view = (View) this.f13004a.get();
        if (view != null) {
            h(view, interfaceC1121m0);
        }
        return this;
    }

    public C1119l0 i(long j10) {
        View view = (View) this.f13004a.get();
        if (view != null) {
            view.animate().setStartDelay(j10);
        }
        return this;
    }

    public C1119l0 j(final InterfaceC1125o0 interfaceC1125o0) {
        final View view = (View) this.f13004a.get();
        if (view != null) {
            view.animate().setUpdateListener(interfaceC1125o0 != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.k0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    interfaceC1125o0.a(view);
                }
            } : null);
        }
        return this;
    }

    public void k() {
        View view = (View) this.f13004a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public C1119l0 l(float f10) {
        View view = (View) this.f13004a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
        return this;
    }
}
