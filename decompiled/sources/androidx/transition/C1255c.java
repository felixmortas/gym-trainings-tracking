package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.transition.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1255c extends P {

    /* JADX INFO: renamed from: androidx.transition.c$a */
    private static class a extends AnimatorListenerAdapter implements AbstractC1263k.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f16136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f16137b = false;

        a(View view) {
            this.f16136a = view;
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void d(AbstractC1263k abstractC1263k) {
            this.f16136a.setTag(AbstractC1260h.f16160d, null);
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void f(AbstractC1263k abstractC1263k) {
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void g(AbstractC1263k abstractC1263k) {
            this.f16136a.setTag(AbstractC1260h.f16160d, Float.valueOf(this.f16136a.getVisibility() == 0 ? C.b(this.f16136a) : 0.0f));
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void j(AbstractC1263k abstractC1263k) {
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void l(AbstractC1263k abstractC1263k) {
        }

        @Override // androidx.transition.AbstractC1263k.h
        public void m(AbstractC1263k abstractC1263k, boolean z10) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            C.e(this.f16136a, 1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f16136a.hasOverlappingRendering() && this.f16136a.getLayerType() == 0) {
                this.f16137b = true;
                this.f16136a.setLayerType(2, null);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (this.f16137b) {
                this.f16136a.setLayerType(0, null);
            }
            if (z10) {
                return;
            }
            C.e(this.f16136a, 1.0f);
            C.a(this.f16136a);
        }
    }

    public C1255c(int i10) {
        y0(i10);
    }

    private static float A0(y yVar, float f10) {
        Float f11;
        return (yVar == null || (f11 = (Float) yVar.f16245a.get("android:fade:transitionAlpha")) == null) ? f10 : f11.floatValue();
    }

    private Animator z0(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        C.e(view, f10);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) C.f16075b, f11);
        a aVar = new a(view);
        objectAnimatorOfFloat.addListener(aVar);
        B().c(aVar);
        return objectAnimatorOfFloat;
    }

    @Override // androidx.transition.AbstractC1263k
    public boolean M() {
        return true;
    }

    @Override // androidx.transition.P, androidx.transition.AbstractC1263k
    public void m(y yVar) {
        super.m(yVar);
        Float fValueOf = (Float) yVar.f16246b.getTag(AbstractC1260h.f16160d);
        if (fValueOf == null) {
            fValueOf = yVar.f16246b.getVisibility() == 0 ? Float.valueOf(C.b(yVar.f16246b)) : Float.valueOf(0.0f);
        }
        yVar.f16245a.put("android:fade:transitionAlpha", fValueOf);
    }

    @Override // androidx.transition.P
    public Animator u0(ViewGroup viewGroup, View view, y yVar, y yVar2) {
        C.c(view);
        return z0(view, A0(yVar, 0.0f), 1.0f);
    }

    @Override // androidx.transition.P
    public Animator w0(ViewGroup viewGroup, View view, y yVar, y yVar2) {
        C.c(view);
        Animator animatorZ0 = z0(view, A0(yVar, 1.0f), 0.0f);
        if (animatorZ0 == null) {
            C.e(view, A0(yVar2, 1.0f));
        }
        return animatorZ0;
    }

    public C1255c() {
    }
}
