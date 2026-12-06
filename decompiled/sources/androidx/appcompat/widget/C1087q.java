package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.view.AbstractC1099b0;

/* JADX INFO: renamed from: androidx.appcompat.widget.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1087q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageView f11811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e0 f11812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e0 f11813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e0 f11814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11815e = 0;

    public C1087q(ImageView imageView) {
        this.f11811a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f11814d == null) {
            this.f11814d = new e0();
        }
        e0 e0Var = this.f11814d;
        e0Var.a();
        ColorStateList colorStateListA = androidx.core.widget.e.a(this.f11811a);
        if (colorStateListA != null) {
            e0Var.f11720d = true;
            e0Var.f11717a = colorStateListA;
        }
        PorterDuff.Mode modeB = androidx.core.widget.e.b(this.f11811a);
        if (modeB != null) {
            e0Var.f11719c = true;
            e0Var.f11718b = modeB;
        }
        if (!e0Var.f11720d && !e0Var.f11719c) {
            return false;
        }
        C1081k.i(drawable, e0Var, this.f11811a.getDrawableState());
        return true;
    }

    private boolean l() {
        return this.f11812b != null;
    }

    void b() {
        if (this.f11811a.getDrawable() != null) {
            this.f11811a.getDrawable().setLevel(this.f11815e);
        }
    }

    void c() {
        Drawable drawable = this.f11811a.getDrawable();
        if (drawable != null) {
            N.b(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            e0 e0Var = this.f11813c;
            if (e0Var != null) {
                C1081k.i(drawable, e0Var, this.f11811a.getDrawableState());
                return;
            }
            e0 e0Var2 = this.f11812b;
            if (e0Var2 != null) {
                C1081k.i(drawable, e0Var2, this.f11811a.getDrawableState());
            }
        }
    }

    ColorStateList d() {
        e0 e0Var = this.f11813c;
        if (e0Var != null) {
            return e0Var.f11717a;
        }
        return null;
    }

    PorterDuff.Mode e() {
        e0 e0Var = this.f11813c;
        if (e0Var != null) {
            return e0Var.f11718b;
        }
        return null;
    }

    boolean f() {
        return !(this.f11811a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i10) {
        int iN;
        g0 g0VarV = g0.v(this.f11811a.getContext(), attributeSet, p098h.j.f29101P, i10, 0);
        ImageView imageView = this.f11811a;
        AbstractC1099b0.l0(imageView, imageView.getContext(), p098h.j.f29101P, attributeSet, g0VarV.r(), i10, 0);
        try {
            Drawable drawable = this.f11811a.getDrawable();
            if (drawable == null && (iN = g0VarV.n(p098h.j.f29106Q, -1)) != -1 && (drawable = p112i.a.b(this.f11811a.getContext(), iN)) != null) {
                this.f11811a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                N.b(drawable);
            }
            if (g0VarV.s(p098h.j.f29111R)) {
                androidx.core.widget.e.c(this.f11811a, g0VarV.c(p098h.j.f29111R));
            }
            if (g0VarV.s(p098h.j.f29116S)) {
                androidx.core.widget.e.d(this.f11811a, N.e(g0VarV.k(p098h.j.f29116S, -1), null));
            }
        } finally {
            g0VarV.w();
        }
    }

    void h(Drawable drawable) {
        this.f11815e = drawable.getLevel();
    }

    public void i(int i10) {
        if (i10 != 0) {
            Drawable drawableB = p112i.a.b(this.f11811a.getContext(), i10);
            if (drawableB != null) {
                N.b(drawableB);
            }
            this.f11811a.setImageDrawable(drawableB);
        } else {
            this.f11811a.setImageDrawable(null);
        }
        c();
    }

    void j(ColorStateList colorStateList) {
        if (this.f11813c == null) {
            this.f11813c = new e0();
        }
        e0 e0Var = this.f11813c;
        e0Var.f11717a = colorStateList;
        e0Var.f11720d = true;
        c();
    }

    void k(PorterDuff.Mode mode) {
        if (this.f11813c == null) {
            this.f11813c = new e0();
        }
        e0 e0Var = this.f11813c;
        e0Var.f11718b = mode;
        e0Var.f11719c = true;
        c();
    }
}
