package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.AbstractC1099b0;

/* JADX INFO: renamed from: androidx.appcompat.widget.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1075e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f11711a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e0 f11714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e0 f11715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e0 f11716f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11713c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1081k f11712b = C1081k.b();

    C1075e(View view) {
        this.f11711a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f11716f == null) {
            this.f11716f = new e0();
        }
        e0 e0Var = this.f11716f;
        e0Var.a();
        ColorStateList colorStateListR = AbstractC1099b0.r(this.f11711a);
        if (colorStateListR != null) {
            e0Var.f11720d = true;
            e0Var.f11717a = colorStateListR;
        }
        PorterDuff.Mode modeS = AbstractC1099b0.s(this.f11711a);
        if (modeS != null) {
            e0Var.f11719c = true;
            e0Var.f11718b = modeS;
        }
        if (!e0Var.f11720d && !e0Var.f11719c) {
            return false;
        }
        C1081k.i(drawable, e0Var, this.f11711a.getDrawableState());
        return true;
    }

    private boolean k() {
        return this.f11714d != null;
    }

    void b() {
        Drawable background = this.f11711a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            e0 e0Var = this.f11715e;
            if (e0Var != null) {
                C1081k.i(background, e0Var, this.f11711a.getDrawableState());
                return;
            }
            e0 e0Var2 = this.f11714d;
            if (e0Var2 != null) {
                C1081k.i(background, e0Var2, this.f11711a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        e0 e0Var = this.f11715e;
        if (e0Var != null) {
            return e0Var.f11717a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        e0 e0Var = this.f11715e;
        if (e0Var != null) {
            return e0Var.f11718b;
        }
        return null;
    }

    void e(AttributeSet attributeSet, int i10) {
        g0 g0VarV = g0.v(this.f11711a.getContext(), attributeSet, p098h.j.f29080K3, i10, 0);
        View view = this.f11711a;
        AbstractC1099b0.l0(view, view.getContext(), p098h.j.f29080K3, attributeSet, g0VarV.r(), i10, 0);
        try {
            if (g0VarV.s(p098h.j.f29085L3)) {
                this.f11713c = g0VarV.n(p098h.j.f29085L3, -1);
                ColorStateList colorStateListF = this.f11712b.f(this.f11711a.getContext(), this.f11713c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            if (g0VarV.s(p098h.j.f29090M3)) {
                AbstractC1099b0.s0(this.f11711a, g0VarV.c(p098h.j.f29090M3));
            }
            if (g0VarV.s(p098h.j.f29095N3)) {
                AbstractC1099b0.t0(this.f11711a, N.e(g0VarV.k(p098h.j.f29095N3, -1), null));
            }
        } finally {
            g0VarV.w();
        }
    }

    void f(Drawable drawable) {
        this.f11713c = -1;
        h(null);
        b();
    }

    void g(int i10) {
        this.f11713c = i10;
        C1081k c1081k = this.f11712b;
        h(c1081k != null ? c1081k.f(this.f11711a.getContext(), i10) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f11714d == null) {
                this.f11714d = new e0();
            }
            e0 e0Var = this.f11714d;
            e0Var.f11717a = colorStateList;
            e0Var.f11720d = true;
        } else {
            this.f11714d = null;
        }
        b();
    }

    void i(ColorStateList colorStateList) {
        if (this.f11715e == null) {
            this.f11715e = new e0();
        }
        e0 e0Var = this.f11715e;
        e0Var.f11717a = colorStateList;
        e0Var.f11720d = true;
        b();
    }

    void j(PorterDuff.Mode mode) {
        if (this.f11715e == null) {
            this.f11715e = new e0();
        }
        e0 e0Var = this.f11715e;
        e0Var.f11718b = mode;
        e0Var.f11719c = true;
        b();
    }
}
