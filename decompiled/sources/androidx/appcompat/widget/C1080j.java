package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.core.view.AbstractC1099b0;

/* JADX INFO: renamed from: androidx.appcompat.widget.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1080j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CompoundButton f11744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f11745b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f11746c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11747d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11748e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11749f;

    C1080j(CompoundButton compoundButton) {
        this.f11744a = compoundButton;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.c.a(this.f11744a);
        if (drawableA != null) {
            if (this.f11747d || this.f11748e) {
                Drawable drawableMutate = D.a.r(drawableA).mutate();
                if (this.f11747d) {
                    D.a.o(drawableMutate, this.f11745b);
                }
                if (this.f11748e) {
                    D.a.p(drawableMutate, this.f11746c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f11744a.getDrawableState());
                }
                this.f11744a.setButtonDrawable(drawableMutate);
            }
        }
    }

    int b(int i10) {
        return i10;
    }

    ColorStateList c() {
        return this.f11745b;
    }

    PorterDuff.Mode d() {
        return this.f11746c;
    }

    void e(AttributeSet attributeSet, int i10) {
        int iN;
        int iN2;
        g0 g0VarV = g0.v(this.f11744a.getContext(), attributeSet, p098h.j.f29125U0, i10, 0);
        CompoundButton compoundButton = this.f11744a;
        AbstractC1099b0.l0(compoundButton, compoundButton.getContext(), p098h.j.f29125U0, attributeSet, g0VarV.r(), i10, 0);
        try {
            if (g0VarV.s(p098h.j.f29133W0) && (iN2 = g0VarV.n(p098h.j.f29133W0, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f11744a;
                    compoundButton2.setButtonDrawable(p112i.a.b(compoundButton2.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    if (g0VarV.s(p098h.j.f29129V0)) {
                        CompoundButton compoundButton3 = this.f11744a;
                        compoundButton3.setButtonDrawable(p112i.a.b(compoundButton3.getContext(), iN));
                    }
                }
            } else if (g0VarV.s(p098h.j.f29129V0) && (iN = g0VarV.n(p098h.j.f29129V0, 0)) != 0) {
                CompoundButton compoundButton4 = this.f11744a;
                compoundButton4.setButtonDrawable(p112i.a.b(compoundButton4.getContext(), iN));
            }
            if (g0VarV.s(p098h.j.f29137X0)) {
                androidx.core.widget.c.d(this.f11744a, g0VarV.c(p098h.j.f29137X0));
            }
            if (g0VarV.s(p098h.j.f29141Y0)) {
                androidx.core.widget.c.e(this.f11744a, N.e(g0VarV.k(p098h.j.f29141Y0, -1), null));
            }
        } finally {
            g0VarV.w();
        }
    }

    void f() {
        if (this.f11749f) {
            this.f11749f = false;
        } else {
            this.f11749f = true;
            a();
        }
    }

    void g(ColorStateList colorStateList) {
        this.f11745b = colorStateList;
        this.f11747d = true;
        a();
    }

    void h(PorterDuff.Mode mode) {
        this.f11746c = mode;
        this.f11748e = true;
        a();
    }
}
