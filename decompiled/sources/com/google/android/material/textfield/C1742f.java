package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: renamed from: com.google.android.material.textfield.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C1742f extends t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f22777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f22778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final TimeInterpolator f22779g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TimeInterpolator f22780h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private EditText f22781i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View.OnClickListener f22782j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnFocusChangeListener f22783k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private AnimatorSet f22784l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ValueAnimator f22785m;

    /* JADX INFO: renamed from: com.google.android.material.textfield.f$a */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1742f.this.f22844b.a0(true);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.f$b */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C1742f.this.f22844b.a0(false);
        }
    }

    C1742f(s sVar) {
        super(sVar);
        this.f22782j = new View.OnClickListener() { // from class: com.google.android.material.textfield.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1742f.v(this.f22772a, view);
            }
        };
        this.f22783k = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                C1742f c1742f = this.f22773a;
                c1742f.A(c1742f.E());
            }
        };
        this.f22777e = B6.d.f(sVar.getContext(), p210p6.a.f33867F, 100);
        this.f22778f = B6.d.f(sVar.getContext(), p210p6.a.f33867F, 150);
        this.f22779g = B6.d.g(sVar.getContext(), p210p6.a.f33871J, p223q6.a.f34718a);
        this.f22780h = B6.d.g(sVar.getContext(), p210p6.a.f33870I, p223q6.a.f34721d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(boolean z10) {
        boolean z11 = this.f22844b.F() == z10;
        if (z10 && !this.f22784l.isRunning()) {
            this.f22785m.cancel();
            this.f22784l.start();
            if (z11) {
                this.f22784l.end();
                return;
            }
            return;
        }
        if (z10) {
            return;
        }
        this.f22784l.cancel();
        this.f22785m.start();
        if (z11) {
            this.f22785m.end();
        }
    }

    private ValueAnimator B(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f22779g);
        valueAnimatorOfFloat.setDuration(this.f22777e);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C1742f.x(this.f22774a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private ValueAnimator C() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f22780h);
        valueAnimatorOfFloat.setDuration(this.f22778f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C1742f.y(this.f22776a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private void D() {
        ValueAnimator valueAnimatorC = C();
        ValueAnimator valueAnimatorB = B(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f22784l = animatorSet;
        animatorSet.playTogether(valueAnimatorC, valueAnimatorB);
        this.f22784l.addListener(new a());
        ValueAnimator valueAnimatorB2 = B(1.0f, 0.0f);
        this.f22785m = valueAnimatorB2;
        valueAnimatorB2.addListener(new b());
    }

    private boolean E() {
        EditText editText = this.f22781i;
        if (editText != null) {
            return (editText.hasFocus() || this.f22846d.hasFocus()) && this.f22781i.getText().length() > 0;
        }
        return false;
    }

    public static /* synthetic */ void v(C1742f c1742f, View view) {
        EditText editText = c1742f.f22781i;
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (text != null) {
            text.clear();
        }
        c1742f.r();
    }

    public static /* synthetic */ void x(C1742f c1742f, ValueAnimator valueAnimator) {
        c1742f.getClass();
        c1742f.f22846d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void y(C1742f c1742f, ValueAnimator valueAnimator) {
        c1742f.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c1742f.f22846d.setScaleX(fFloatValue);
        c1742f.f22846d.setScaleY(fFloatValue);
    }

    @Override // com.google.android.material.textfield.t
    void a(Editable editable) {
        if (this.f22844b.w() != null) {
            return;
        }
        A(E());
    }

    @Override // com.google.android.material.textfield.t
    int c() {
        return p210p6.h.f34078e;
    }

    @Override // com.google.android.material.textfield.t
    int d() {
        return p210p6.d.f33979i;
    }

    @Override // com.google.android.material.textfield.t
    View.OnFocusChangeListener e() {
        return this.f22783k;
    }

    @Override // com.google.android.material.textfield.t
    View.OnClickListener f() {
        return this.f22782j;
    }

    @Override // com.google.android.material.textfield.t
    View.OnFocusChangeListener g() {
        return this.f22783k;
    }

    @Override // com.google.android.material.textfield.t
    public void n(EditText editText) {
        this.f22781i = editText;
        this.f22843a.setEndIconVisible(E());
    }

    @Override // com.google.android.material.textfield.t
    void q(boolean z10) {
        if (this.f22844b.w() == null) {
            return;
        }
        A(z10);
    }

    @Override // com.google.android.material.textfield.t
    void s() {
        D();
    }

    @Override // com.google.android.material.textfield.t
    void u() {
        EditText editText = this.f22781i;
        if (editText != null) {
            editText.post(new Runnable() { // from class: com.google.android.material.textfield.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f22775a.A(true);
                }
            });
        }
    }
}
