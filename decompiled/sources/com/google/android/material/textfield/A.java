package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.g0;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.AbstractC1137v;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes2.dex */
class A extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextInputLayout f22672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextView f22673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CharSequence f22674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CheckableImageButton f22675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ColorStateList f22676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PorterDuff.Mode f22677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView.ScaleType f22679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View.OnLongClickListener f22680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f22681j;

    A(TextInputLayout textInputLayout, g0 g0Var) {
        super(textInputLayout.getContext());
        this.f22672a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(p210p6.g.f34038c, (ViewGroup) this, false);
        this.f22675d = checkableImageButton;
        u.e(checkableImageButton);
        androidx.appcompat.widget.C c10 = new androidx.appcompat.widget.C(getContext());
        this.f22673b = c10;
        j(g0Var);
        i(g0Var);
        addView(checkableImageButton);
        addView(c10);
    }

    private void C() {
        int i10 = (this.f22674c == null || this.f22681j) ? 8 : 0;
        setVisibility((this.f22675d.getVisibility() == 0 || i10 == 0) ? 0 : 8);
        this.f22673b.setVisibility(i10);
        this.f22672a.m0();
    }

    private void i(g0 g0Var) {
        this.f22673b.setVisibility(8);
        this.f22673b.setId(p210p6.e.f34005Y);
        this.f22673b.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        AbstractC1099b0.p0(this.f22673b, 1);
        o(g0Var.n(p210p6.j.f34205K6, 0));
        if (g0Var.s(p210p6.j.f34213L6)) {
            p(g0Var.c(p210p6.j.f34213L6));
        }
        n(g0Var.p(p210p6.j.f34197J6));
    }

    private void j(g0 g0Var) {
        if (D6.c.g(getContext())) {
            AbstractC1137v.c((ViewGroup.MarginLayoutParams) this.f22675d.getLayoutParams(), 0);
        }
        u(null);
        v(null);
        if (g0Var.s(p210p6.j.f34261R6)) {
            this.f22676e = D6.c.b(getContext(), g0Var, p210p6.j.f34261R6);
        }
        if (g0Var.s(p210p6.j.f34269S6)) {
            this.f22677f = com.google.android.material.internal.n.i(g0Var.k(p210p6.j.f34269S6, -1), null);
        }
        if (g0Var.s(p210p6.j.f34237O6)) {
            s(g0Var.g(p210p6.j.f34237O6));
            if (g0Var.s(p210p6.j.f34229N6)) {
                r(g0Var.p(p210p6.j.f34229N6));
            }
            q(g0Var.a(p210p6.j.f34221M6, true));
        }
        t(g0Var.f(p210p6.j.f34245P6, getResources().getDimensionPixelSize(p210p6.c.f33938T)));
        if (g0Var.s(p210p6.j.f34253Q6)) {
            w(u.b(g0Var.k(p210p6.j.f34253Q6, -1)));
        }
    }

    void A(M.A a10) {
        if (this.f22673b.getVisibility() != 0) {
            a10.U0(this.f22675d);
        } else {
            a10.C0(this.f22673b);
            a10.U0(this.f22673b);
        }
    }

    void B() {
        EditText editText = this.f22672a.f22718d;
        if (editText == null) {
            return;
        }
        AbstractC1099b0.C0(this.f22673b, k() ? 0 : AbstractC1099b0.E(editText), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(p210p6.c.f33922D), editText.getCompoundPaddingBottom());
    }

    CharSequence a() {
        return this.f22674c;
    }

    ColorStateList b() {
        return this.f22673b.getTextColors();
    }

    int c() {
        return AbstractC1099b0.E(this) + AbstractC1099b0.E(this.f22673b) + (k() ? this.f22675d.getMeasuredWidth() + AbstractC1137v.a((ViewGroup.MarginLayoutParams) this.f22675d.getLayoutParams()) : 0);
    }

    TextView d() {
        return this.f22673b;
    }

    CharSequence e() {
        return this.f22675d.getContentDescription();
    }

    Drawable f() {
        return this.f22675d.getDrawable();
    }

    int g() {
        return this.f22678g;
    }

    ImageView.ScaleType h() {
        return this.f22679h;
    }

    boolean k() {
        return this.f22675d.getVisibility() == 0;
    }

    void l(boolean z10) {
        this.f22681j = z10;
        C();
    }

    void m() {
        u.d(this.f22672a, this.f22675d, this.f22676e);
    }

    void n(CharSequence charSequence) {
        this.f22674c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f22673b.setText(charSequence);
        C();
    }

    void o(int i10) {
        androidx.core.widget.i.n(this.f22673b, i10);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        B();
    }

    void p(ColorStateList colorStateList) {
        this.f22673b.setTextColor(colorStateList);
    }

    void q(boolean z10) {
        this.f22675d.setCheckable(z10);
    }

    void r(CharSequence charSequence) {
        if (e() != charSequence) {
            this.f22675d.setContentDescription(charSequence);
        }
    }

    void s(Drawable drawable) {
        this.f22675d.setImageDrawable(drawable);
        if (drawable != null) {
            u.a(this.f22672a, this.f22675d, this.f22676e, this.f22677f);
            z(true);
            m();
        } else {
            z(false);
            u(null);
            v(null);
            r(null);
        }
    }

    void t(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i10 != this.f22678g) {
            this.f22678g = i10;
            u.g(this.f22675d, i10);
        }
    }

    void u(View.OnClickListener onClickListener) {
        u.h(this.f22675d, onClickListener, this.f22680i);
    }

    void v(View.OnLongClickListener onLongClickListener) {
        this.f22680i = onLongClickListener;
        u.i(this.f22675d, onLongClickListener);
    }

    void w(ImageView.ScaleType scaleType) {
        this.f22679h = scaleType;
        u.j(this.f22675d, scaleType);
    }

    void x(ColorStateList colorStateList) {
        if (this.f22676e != colorStateList) {
            this.f22676e = colorStateList;
            u.a(this.f22672a, this.f22675d, colorStateList, this.f22677f);
        }
    }

    void y(PorterDuff.Mode mode) {
        if (this.f22677f != mode) {
            this.f22677f = mode;
            u.a(this.f22672a, this.f22675d, this.f22676e, mode);
        }
    }

    void z(boolean z10) {
        if (k() != z10) {
            this.f22675d.setVisibility(z10 ? 0 : 8);
            B();
            C();
        }
    }
}
