package com.google.android.material.behavior;

import B6.d;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.support.v4.media.session.b;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f21931j = p210p6.a.f33863B;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f21932k = p210p6.a.f33865D;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f21933l = p210p6.a.f33870I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashSet f21934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TimeInterpolator f21937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TimeInterpolator f21938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f21939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f21940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f21941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ViewPropertyAnimator f21942i;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f21942i = null;
        }
    }

    public HideBottomViewOnScrollBehavior() {
        this.f21934a = new LinkedHashSet();
        this.f21939f = 0;
        this.f21940g = 2;
        this.f21941h = 0;
    }

    private void F(View view, int i10, long j10, TimeInterpolator timeInterpolator) {
        this.f21942i = view.animate().translationY(i10).setInterpolator(timeInterpolator).setDuration(j10).setListener(new a());
    }

    private void M(View view, int i10) {
        this.f21940g = i10;
        Iterator it = this.f21934a.iterator();
        if (it.hasNext()) {
            b.a(it.next());
            throw null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
        return i10 == 2;
    }

    public boolean G() {
        return this.f21940g == 1;
    }

    public boolean H() {
        return this.f21940g == 2;
    }

    public void I(View view) {
        J(view, true);
    }

    public void J(View view, boolean z10) {
        if (G()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f21942i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        M(view, 1);
        int i10 = this.f21939f + this.f21941h;
        if (z10) {
            F(view, i10, this.f21936c, this.f21938e);
        } else {
            view.setTranslationY(i10);
        }
    }

    public void K(View view) {
        L(view, true);
    }

    public void L(View view, boolean z10) {
        if (H()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f21942i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        M(view, 2);
        if (z10) {
            F(view, 0, this.f21935b, this.f21937d);
        } else {
            view.setTranslationY(0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        this.f21939f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f21935b = d.f(view.getContext(), f21931j, 225);
        this.f21936c = d.f(view.getContext(), f21932k, 175);
        Context context = view.getContext();
        int i11 = f21933l;
        this.f21937d = d.g(context, i11, p223q6.a.f34721d);
        this.f21938e = d.g(view.getContext(), i11, p223q6.a.f34720c);
        return super.l(coordinatorLayout, view, i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void t(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (i11 > 0) {
            I(view);
        } else if (i11 < 0) {
            K(view);
        }
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21934a = new LinkedHashSet();
        this.f21939f = 0;
        this.f21940g = 2;
        this.f21941h = 0;
    }
}
