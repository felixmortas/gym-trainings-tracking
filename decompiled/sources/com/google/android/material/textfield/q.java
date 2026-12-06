package com.google.android.material.textfield;

import M.AbstractC0811c;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.core.view.AbstractC1099b0;

/* JADX INFO: loaded from: classes2.dex */
class q extends t {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final boolean f22797s = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f22798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f22799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final TimeInterpolator f22800g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AutoCompleteTextView f22801h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final View.OnClickListener f22802i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final View.OnFocusChangeListener f22803j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AbstractC0811c.a f22804k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f22805l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f22806m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f22807n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f22808o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AccessibilityManager f22809p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ValueAnimator f22810q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ValueAnimator f22811r;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            q.this.r();
            q.this.f22811r.start();
        }
    }

    q(s sVar) {
        super(sVar);
        this.f22802i = new View.OnClickListener() { // from class: com.google.android.material.textfield.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f22793a.J();
            }
        };
        this.f22803j = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.n
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                q.y(this.f22794a, view, z10);
            }
        };
        this.f22804k = new AbstractC0811c.a() { // from class: com.google.android.material.textfield.o
            @Override // M.AbstractC0811c.a
            public final void onTouchExplorationStateChanged(boolean z10) {
                q.w(this.f22795a, z10);
            }
        };
        this.f22808o = Long.MAX_VALUE;
        this.f22799f = B6.d.f(sVar.getContext(), p210p6.a.f33867F, 67);
        this.f22798e = B6.d.f(sVar.getContext(), p210p6.a.f33867F, 50);
        this.f22800g = B6.d.g(sVar.getContext(), p210p6.a.f33871J, p223q6.a.f34718a);
    }

    public static /* synthetic */ void A(q qVar) {
        qVar.K();
        qVar.H(false);
    }

    private static AutoCompleteTextView D(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    private ValueAnimator E(int i10, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f22800g);
        valueAnimatorOfFloat.setDuration(i10);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.j
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                q.x(this.f22790a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private void F() {
        this.f22811r = E(this.f22799f, 0.0f, 1.0f);
        ValueAnimator valueAnimatorE = E(this.f22798e, 1.0f, 0.0f);
        this.f22810q = valueAnimatorE;
        valueAnimatorE.addListener(new a());
    }

    private boolean G() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f22808o;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }

    private void H(boolean z10) {
        if (this.f22807n != z10) {
            this.f22807n = z10;
            this.f22811r.cancel();
            this.f22810q.start();
        }
    }

    private void I() {
        this.f22801h.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.textfield.k
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return q.z(this.f22791a, view, motionEvent);
            }
        });
        if (f22797s) {
            this.f22801h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: com.google.android.material.textfield.l
                @Override // android.widget.AutoCompleteTextView.OnDismissListener
                public final void onDismiss() {
                    q.A(this.f22792a);
                }
            });
        }
        this.f22801h.setThreshold(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        if (this.f22801h == null) {
            return;
        }
        if (G()) {
            this.f22806m = false;
        }
        if (this.f22806m) {
            this.f22806m = false;
            return;
        }
        if (f22797s) {
            H(!this.f22807n);
        } else {
            this.f22807n = !this.f22807n;
            r();
        }
        if (!this.f22807n) {
            this.f22801h.dismissDropDown();
        } else {
            this.f22801h.requestFocus();
            this.f22801h.showDropDown();
        }
    }

    private void K() {
        this.f22806m = true;
        this.f22808o = System.currentTimeMillis();
    }

    public static /* synthetic */ void v(q qVar) {
        boolean zIsPopupShowing = qVar.f22801h.isPopupShowing();
        qVar.H(zIsPopupShowing);
        qVar.f22806m = zIsPopupShowing;
    }

    public static /* synthetic */ void w(q qVar, boolean z10) {
        AutoCompleteTextView autoCompleteTextView = qVar.f22801h;
        if (autoCompleteTextView == null || r.a(autoCompleteTextView)) {
            return;
        }
        AbstractC1099b0.w0(qVar.f22846d, z10 ? 2 : 1);
    }

    public static /* synthetic */ void x(q qVar, ValueAnimator valueAnimator) {
        qVar.getClass();
        qVar.f22846d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void y(q qVar, View view, boolean z10) {
        qVar.f22805l = z10;
        qVar.r();
        if (z10) {
            return;
        }
        qVar.H(false);
        qVar.f22806m = false;
    }

    public static /* synthetic */ boolean z(q qVar, View view, MotionEvent motionEvent) {
        qVar.getClass();
        if (motionEvent.getAction() == 1) {
            if (qVar.G()) {
                qVar.f22806m = false;
            }
            qVar.J();
            qVar.K();
        }
        return false;
    }

    @Override // com.google.android.material.textfield.t
    public void a(Editable editable) {
        if (this.f22809p.isTouchExplorationEnabled() && r.a(this.f22801h) && !this.f22846d.hasFocus()) {
            this.f22801h.dismissDropDown();
        }
        this.f22801h.post(new Runnable() { // from class: com.google.android.material.textfield.p
            @Override // java.lang.Runnable
            public final void run() {
                q.v(this.f22796a);
            }
        });
    }

    @Override // com.google.android.material.textfield.t
    int c() {
        return p210p6.h.f34080g;
    }

    @Override // com.google.android.material.textfield.t
    int d() {
        return f22797s ? p210p6.d.f33977g : p210p6.d.f33978h;
    }

    @Override // com.google.android.material.textfield.t
    View.OnFocusChangeListener e() {
        return this.f22803j;
    }

    @Override // com.google.android.material.textfield.t
    View.OnClickListener f() {
        return this.f22802i;
    }

    @Override // com.google.android.material.textfield.t
    public AbstractC0811c.a h() {
        return this.f22804k;
    }

    @Override // com.google.android.material.textfield.t
    boolean i(int i10) {
        return i10 != 0;
    }

    @Override // com.google.android.material.textfield.t
    boolean j() {
        return true;
    }

    @Override // com.google.android.material.textfield.t
    boolean k() {
        return this.f22805l;
    }

    @Override // com.google.android.material.textfield.t
    boolean l() {
        return true;
    }

    @Override // com.google.android.material.textfield.t
    boolean m() {
        return this.f22807n;
    }

    @Override // com.google.android.material.textfield.t
    public void n(EditText editText) {
        this.f22801h = D(editText);
        I();
        this.f22843a.setErrorIconDrawable((Drawable) null);
        if (!r.a(editText) && this.f22809p.isTouchExplorationEnabled()) {
            AbstractC1099b0.w0(this.f22846d, 2);
        }
        this.f22843a.setEndIconVisible(true);
    }

    @Override // com.google.android.material.textfield.t
    public void o(View view, M.A a10) {
        if (!r.a(this.f22801h)) {
            a10.r0(Spinner.class.getName());
        }
        if (a10.b0()) {
            a10.B0(null);
        }
    }

    @Override // com.google.android.material.textfield.t
    public void p(View view, AccessibilityEvent accessibilityEvent) {
        if (!this.f22809p.isEnabled() || r.a(this.f22801h)) {
            return;
        }
        boolean z10 = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f22807n && !this.f22801h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z10) {
            J();
            K();
        }
    }

    @Override // com.google.android.material.textfield.t
    void s() {
        F();
        this.f22809p = (AccessibilityManager) this.f22845c.getSystemService("accessibility");
    }

    @Override // com.google.android.material.textfield.t
    boolean t() {
        return true;
    }

    @Override // com.google.android.material.textfield.t
    void u() {
        AutoCompleteTextView autoCompleteTextView = this.f22801h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            if (f22797s) {
                this.f22801h.setOnDismissListener(null);
            }
        }
    }
}
