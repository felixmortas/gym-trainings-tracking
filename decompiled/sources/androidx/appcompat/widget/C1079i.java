package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.core.view.AbstractC1099b0;

/* JADX INFO: renamed from: androidx.appcompat.widget.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1079i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CheckedTextView f11737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f11738b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f11739c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11740d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11741e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11742f;

    C1079i(CheckedTextView checkedTextView) {
        this.f11737a = checkedTextView;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.b.a(this.f11737a);
        if (drawableA != null) {
            if (this.f11740d || this.f11741e) {
                Drawable drawableMutate = D.a.r(drawableA).mutate();
                if (this.f11740d) {
                    D.a.o(drawableMutate, this.f11738b);
                }
                if (this.f11741e) {
                    D.a.p(drawableMutate, this.f11739c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f11737a.getDrawableState());
                }
                this.f11737a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f11738b;
    }

    PorterDuff.Mode c() {
        return this.f11739c;
    }

    void d(AttributeSet attributeSet, int i10) {
        int iN;
        int iN2;
        g0 g0VarV = g0.v(this.f11737a.getContext(), attributeSet, p098h.j.f29102P0, i10, 0);
        CheckedTextView checkedTextView = this.f11737a;
        AbstractC1099b0.l0(checkedTextView, checkedTextView.getContext(), p098h.j.f29102P0, attributeSet, g0VarV.r(), i10, 0);
        try {
            if (g0VarV.s(p098h.j.f29112R0) && (iN2 = g0VarV.n(p098h.j.f29112R0, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.f11737a;
                    checkedTextView2.setCheckMarkDrawable(p112i.a.b(checkedTextView2.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    if (g0VarV.s(p098h.j.f29107Q0)) {
                        CheckedTextView checkedTextView3 = this.f11737a;
                        checkedTextView3.setCheckMarkDrawable(p112i.a.b(checkedTextView3.getContext(), iN));
                    }
                }
            } else if (g0VarV.s(p098h.j.f29107Q0) && (iN = g0VarV.n(p098h.j.f29107Q0, 0)) != 0) {
                CheckedTextView checkedTextView4 = this.f11737a;
                checkedTextView4.setCheckMarkDrawable(p112i.a.b(checkedTextView4.getContext(), iN));
            }
            if (g0VarV.s(p098h.j.f29117S0)) {
                androidx.core.widget.b.b(this.f11737a, g0VarV.c(p098h.j.f29117S0));
            }
            if (g0VarV.s(p098h.j.f29121T0)) {
                androidx.core.widget.b.c(this.f11737a, N.e(g0VarV.k(p098h.j.f29121T0, -1), null));
            }
        } finally {
            g0VarV.w();
        }
    }

    void e() {
        if (this.f11742f) {
            this.f11742f = false;
        } else {
            this.f11742f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f11738b = colorStateList;
        this.f11740d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f11739c = mode;
        this.f11741e = true;
        a();
    }
}
