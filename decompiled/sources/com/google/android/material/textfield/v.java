package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AbstractC1099b0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class v {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ColorStateList f22847A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Typeface f22848B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f22851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TimeInterpolator f22852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TimeInterpolator f22853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TimeInterpolator f22854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f22855g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TextInputLayout f22856h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LinearLayout f22857i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22858j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FrameLayout f22859k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Animator f22860l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f22861m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f22862n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f22863o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f22864p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f22865q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f22866r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f22867s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f22868t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f22869u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ColorStateList f22870v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CharSequence f22871w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f22872x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f22873y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f22874z;

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f22875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextView f22876b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f22877c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TextView f22878d;

        a(int i10, TextView textView, int i11, TextView textView2) {
            this.f22875a = i10;
            this.f22876b = textView;
            this.f22877c = i11;
            this.f22878d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            v.this.f22862n = this.f22875a;
            v.this.f22860l = null;
            TextView textView = this.f22876b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f22877c == 1 && v.this.f22866r != null) {
                    v.this.f22866r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f22878d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f22878d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f22878d;
            if (textView != null) {
                textView.setVisibility(0);
                this.f22878d.setAlpha(0.0f);
            }
        }
    }

    class b extends View.AccessibilityDelegate {
        b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = v.this.f22856h.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public v(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f22855g = context;
        this.f22856h = textInputLayout;
        this.f22861m = context.getResources().getDimensionPixelSize(p210p6.c.f33950f);
        this.f22849a = B6.d.f(context, p210p6.a.f33868G, 217);
        this.f22850b = B6.d.f(context, p210p6.a.f33865D, 167);
        this.f22851c = B6.d.f(context, p210p6.a.f33868G, 167);
        this.f22852d = B6.d.g(context, p210p6.a.f33869H, p223q6.a.f34721d);
        int i10 = p210p6.a.f33869H;
        TimeInterpolator timeInterpolator = p223q6.a.f34718a;
        this.f22853e = B6.d.g(context, i10, timeInterpolator);
        this.f22854f = B6.d.g(context, p210p6.a.f33871J, timeInterpolator);
    }

    private void D(int i10, int i11) {
        TextView textViewM;
        TextView textViewM2;
        if (i10 == i11) {
            return;
        }
        if (i11 != 0 && (textViewM2 = m(i11)) != null) {
            textViewM2.setVisibility(0);
            textViewM2.setAlpha(1.0f);
        }
        if (i10 != 0 && (textViewM = m(i10)) != null) {
            textViewM.setVisibility(4);
            if (i10 == 1) {
                textViewM.setText((CharSequence) null);
            }
        }
        this.f22862n = i11;
    }

    private void M(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    private void O(ViewGroup viewGroup, int i10) {
        if (i10 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    private boolean P(TextView textView, CharSequence charSequence) {
        if (AbstractC1099b0.S(this.f22856h) && this.f22856h.isEnabled()) {
            return (this.f22863o == this.f22862n && textView != null && TextUtils.equals(textView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    private void S(int i10, int i11, boolean z10) {
        v vVar;
        if (i10 == i11) {
            return;
        }
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f22860l = animatorSet;
            ArrayList arrayList = new ArrayList();
            vVar = this;
            vVar.i(arrayList, this.f22872x, this.f22873y, 2, i10, i11);
            vVar.i(arrayList, vVar.f22865q, vVar.f22866r, 1, i10, i11);
            p223q6.b.a(animatorSet, arrayList);
            animatorSet.addListener(vVar.new a(i11, m(i10), i10, m(i11)));
            animatorSet.start();
        } else {
            vVar = this;
            D(i10, i11);
        }
        vVar.f22856h.n0();
        vVar.f22856h.s0(z10);
        vVar.f22856h.y0();
    }

    private boolean g() {
        return (this.f22857i == null || this.f22856h.getEditText() == null) ? false : true;
    }

    private void i(List list, boolean z10, TextView textView, int i10, int i11, int i12) {
        if (textView == null || !z10) {
            return;
        }
        if (i10 == i12 || i10 == i11) {
            ObjectAnimator objectAnimatorJ = j(textView, i12 == i10);
            if (i10 == i12 && i11 != 0) {
                objectAnimatorJ.setStartDelay(this.f22851c);
            }
            list.add(objectAnimatorJ);
            if (i12 != i10 || i11 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorK = k(textView);
            objectAnimatorK.setStartDelay(this.f22851c);
            list.add(objectAnimatorK);
        }
    }

    private ObjectAnimator j(TextView textView, boolean z10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z10 ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(z10 ? this.f22850b : this.f22851c);
        objectAnimatorOfFloat.setInterpolator(z10 ? this.f22853e : this.f22854f);
        return objectAnimatorOfFloat;
    }

    private ObjectAnimator k(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f22861m, 0.0f);
        objectAnimatorOfFloat.setDuration(this.f22849a);
        objectAnimatorOfFloat.setInterpolator(this.f22852d);
        return objectAnimatorOfFloat;
    }

    private TextView m(int i10) {
        if (i10 == 1) {
            return this.f22866r;
        }
        if (i10 != 2) {
            return null;
        }
        return this.f22873y;
    }

    private int v(boolean z10, int i10, int i11) {
        return z10 ? this.f22855g.getResources().getDimensionPixelSize(i10) : i11;
    }

    private boolean y(int i10) {
        return (i10 != 1 || this.f22866r == null || TextUtils.isEmpty(this.f22864p)) ? false : true;
    }

    boolean A() {
        return this.f22865q;
    }

    boolean B() {
        return this.f22872x;
    }

    void C(TextView textView, int i10) {
        FrameLayout frameLayout;
        if (this.f22857i == null) {
            return;
        }
        if (!z(i10) || (frameLayout = this.f22859k) == null) {
            this.f22857i.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i11 = this.f22858j - 1;
        this.f22858j = i11;
        O(this.f22857i, i11);
    }

    void E(int i10) {
        this.f22868t = i10;
        TextView textView = this.f22866r;
        if (textView != null) {
            AbstractC1099b0.p0(textView, i10);
        }
    }

    void F(CharSequence charSequence) {
        this.f22867s = charSequence;
        TextView textView = this.f22866r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    void G(boolean z10) {
        if (this.f22865q == z10) {
            return;
        }
        h();
        if (z10) {
            androidx.appcompat.widget.C c10 = new androidx.appcompat.widget.C(this.f22855g);
            this.f22866r = c10;
            c10.setId(p210p6.e.f34002V);
            this.f22866r.setTextAlignment(5);
            Typeface typeface = this.f22848B;
            if (typeface != null) {
                this.f22866r.setTypeface(typeface);
            }
            H(this.f22869u);
            I(this.f22870v);
            F(this.f22867s);
            E(this.f22868t);
            this.f22866r.setVisibility(4);
            e(this.f22866r, 0);
        } else {
            w();
            C(this.f22866r, 0);
            this.f22866r = null;
            this.f22856h.n0();
            this.f22856h.y0();
        }
        this.f22865q = z10;
    }

    void H(int i10) {
        this.f22869u = i10;
        TextView textView = this.f22866r;
        if (textView != null) {
            this.f22856h.a0(textView, i10);
        }
    }

    void I(ColorStateList colorStateList) {
        this.f22870v = colorStateList;
        TextView textView = this.f22866r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void J(int i10) {
        this.f22874z = i10;
        TextView textView = this.f22873y;
        if (textView != null) {
            androidx.core.widget.i.n(textView, i10);
        }
    }

    void K(boolean z10) {
        if (this.f22872x == z10) {
            return;
        }
        h();
        if (z10) {
            androidx.appcompat.widget.C c10 = new androidx.appcompat.widget.C(this.f22855g);
            this.f22873y = c10;
            c10.setId(p210p6.e.f34003W);
            this.f22873y.setTextAlignment(5);
            Typeface typeface = this.f22848B;
            if (typeface != null) {
                this.f22873y.setTypeface(typeface);
            }
            this.f22873y.setVisibility(4);
            AbstractC1099b0.p0(this.f22873y, 1);
            J(this.f22874z);
            L(this.f22847A);
            e(this.f22873y, 1);
            this.f22873y.setAccessibilityDelegate(new b());
        } else {
            x();
            C(this.f22873y, 1);
            this.f22873y = null;
            this.f22856h.n0();
            this.f22856h.y0();
        }
        this.f22872x = z10;
    }

    void L(ColorStateList colorStateList) {
        this.f22847A = colorStateList;
        TextView textView = this.f22873y;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void N(Typeface typeface) {
        if (typeface != this.f22848B) {
            this.f22848B = typeface;
            M(this.f22866r, typeface);
            M(this.f22873y, typeface);
        }
    }

    void Q(CharSequence charSequence) {
        h();
        this.f22864p = charSequence;
        this.f22866r.setText(charSequence);
        int i10 = this.f22862n;
        if (i10 != 1) {
            this.f22863o = 1;
        }
        S(i10, this.f22863o, P(this.f22866r, charSequence));
    }

    void R(CharSequence charSequence) {
        h();
        this.f22871w = charSequence;
        this.f22873y.setText(charSequence);
        int i10 = this.f22862n;
        if (i10 != 2) {
            this.f22863o = 2;
        }
        S(i10, this.f22863o, P(this.f22873y, charSequence));
    }

    void e(TextView textView, int i10) {
        if (this.f22857i == null && this.f22859k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f22855g);
            this.f22857i = linearLayout;
            linearLayout.setOrientation(0);
            this.f22856h.addView(this.f22857i, -1, -2);
            this.f22859k = new FrameLayout(this.f22855g);
            this.f22857i.addView(this.f22859k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f22856h.getEditText() != null) {
                f();
            }
        }
        if (z(i10)) {
            this.f22859k.setVisibility(0);
            this.f22859k.addView(textView);
        } else {
            this.f22857i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f22857i.setVisibility(0);
        this.f22858j++;
    }

    void f() {
        if (g()) {
            EditText editText = this.f22856h.getEditText();
            boolean zG = D6.c.g(this.f22855g);
            AbstractC1099b0.C0(this.f22857i, v(zG, p210p6.c.f33920B, AbstractC1099b0.E(editText)), v(zG, p210p6.c.f33921C, this.f22855g.getResources().getDimensionPixelSize(p210p6.c.f33919A)), v(zG, p210p6.c.f33920B, AbstractC1099b0.D(editText)), 0);
        }
    }

    void h() {
        Animator animator = this.f22860l;
        if (animator != null) {
            animator.cancel();
        }
    }

    boolean l() {
        return y(this.f22863o);
    }

    int n() {
        return this.f22868t;
    }

    CharSequence o() {
        return this.f22867s;
    }

    CharSequence p() {
        return this.f22864p;
    }

    int q() {
        TextView textView = this.f22866r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    ColorStateList r() {
        TextView textView = this.f22866r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    CharSequence s() {
        return this.f22871w;
    }

    View t() {
        return this.f22873y;
    }

    int u() {
        TextView textView = this.f22873y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    void w() {
        this.f22864p = null;
        h();
        if (this.f22862n == 1) {
            if (!this.f22872x || TextUtils.isEmpty(this.f22871w)) {
                this.f22863o = 0;
            } else {
                this.f22863o = 2;
            }
        }
        S(this.f22862n, this.f22863o, P(this.f22866r, ""));
    }

    void x() {
        h();
        int i10 = this.f22862n;
        if (i10 == 2) {
            this.f22863o = 0;
        }
        S(i10, this.f22863o, P(this.f22873y, ""));
    }

    boolean z(int i10) {
        return i10 == 0 || i10 == 1;
    }
}
