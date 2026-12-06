package com.google.android.material.button;

import D6.c;
import E6.b;
import G6.g;
import G6.k;
import G6.n;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.core.view.AbstractC1099b0;
import p210p6.j;

/* JADX INFO: loaded from: classes2.dex */
class a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final boolean f22091u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final boolean f22092v = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaterialButton f22093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f22094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22098f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22099g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f22100h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PorterDuff.Mode f22101i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f22102j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f22103k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ColorStateList f22104l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Drawable f22105m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f22109q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private LayerDrawable f22111s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f22112t;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f22106n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f22107o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f22108p = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f22110r = true;

    a(MaterialButton materialButton, k kVar) {
        this.f22093a = materialButton;
        this.f22094b = kVar;
    }

    private void G(int i10, int i11) {
        int iE = AbstractC1099b0.E(this.f22093a);
        int paddingTop = this.f22093a.getPaddingTop();
        int iD = AbstractC1099b0.D(this.f22093a);
        int paddingBottom = this.f22093a.getPaddingBottom();
        int i12 = this.f22097e;
        int i13 = this.f22098f;
        this.f22098f = i11;
        this.f22097e = i10;
        if (!this.f22107o) {
            H();
        }
        AbstractC1099b0.C0(this.f22093a, iE, (paddingTop + i10) - i12, iD, (paddingBottom + i11) - i13);
    }

    private void H() {
        this.f22093a.setInternalBackground(a());
        g gVarF = f();
        if (gVarF != null) {
            gVarF.U(this.f22112t);
            gVarF.setState(this.f22093a.getDrawableState());
        }
    }

    private void I(k kVar) {
        if (f22092v && !this.f22107o) {
            int iE = AbstractC1099b0.E(this.f22093a);
            int paddingTop = this.f22093a.getPaddingTop();
            int iD = AbstractC1099b0.D(this.f22093a);
            int paddingBottom = this.f22093a.getPaddingBottom();
            H();
            AbstractC1099b0.C0(this.f22093a, iE, paddingTop, iD, paddingBottom);
            return;
        }
        if (f() != null) {
            f().setShapeAppearanceModel(kVar);
        }
        if (n() != null) {
            n().setShapeAppearanceModel(kVar);
        }
        if (e() != null) {
            e().setShapeAppearanceModel(kVar);
        }
    }

    private void J() {
        g gVarF = f();
        g gVarN = n();
        if (gVarF != null) {
            gVarF.a0(this.f22100h, this.f22103k);
            if (gVarN != null) {
                gVarN.Z(this.f22100h, this.f22106n ? p301w6.a.d(this.f22093a, p210p6.a.f33898l) : 0);
            }
        }
    }

    private InsetDrawable K(Drawable drawable) {
        return new InsetDrawable(drawable, this.f22095c, this.f22097e, this.f22096d, this.f22098f);
    }

    private Drawable a() {
        g gVar = new g(this.f22094b);
        gVar.L(this.f22093a.getContext());
        D.a.o(gVar, this.f22102j);
        PorterDuff.Mode mode = this.f22101i;
        if (mode != null) {
            D.a.p(gVar, mode);
        }
        gVar.a0(this.f22100h, this.f22103k);
        g gVar2 = new g(this.f22094b);
        gVar2.setTint(0);
        gVar2.Z(this.f22100h, this.f22106n ? p301w6.a.d(this.f22093a, p210p6.a.f33898l) : 0);
        if (f22091u) {
            g gVar3 = new g(this.f22094b);
            this.f22105m = gVar3;
            D.a.n(gVar3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(b.a(this.f22104l), K(new LayerDrawable(new Drawable[]{gVar2, gVar})), this.f22105m);
            this.f22111s = rippleDrawable;
            return rippleDrawable;
        }
        E6.a aVar = new E6.a(this.f22094b);
        this.f22105m = aVar;
        D.a.o(aVar, b.a(this.f22104l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gVar2, gVar, this.f22105m});
        this.f22111s = layerDrawable;
        return K(layerDrawable);
    }

    private g g(boolean z10) {
        LayerDrawable layerDrawable = this.f22111s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return f22091u ? (g) ((LayerDrawable) ((InsetDrawable) this.f22111s.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0) : (g) this.f22111s.getDrawable(!z10 ? 1 : 0);
    }

    private g n() {
        return g(true);
    }

    void A(boolean z10) {
        this.f22106n = z10;
        J();
    }

    void B(ColorStateList colorStateList) {
        if (this.f22103k != colorStateList) {
            this.f22103k = colorStateList;
            J();
        }
    }

    void C(int i10) {
        if (this.f22100h != i10) {
            this.f22100h = i10;
            J();
        }
    }

    void D(ColorStateList colorStateList) {
        if (this.f22102j != colorStateList) {
            this.f22102j = colorStateList;
            if (f() != null) {
                D.a.o(f(), this.f22102j);
            }
        }
    }

    void E(PorterDuff.Mode mode) {
        if (this.f22101i != mode) {
            this.f22101i = mode;
            if (f() == null || this.f22101i == null) {
                return;
            }
            D.a.p(f(), this.f22101i);
        }
    }

    void F(boolean z10) {
        this.f22110r = z10;
    }

    int b() {
        return this.f22099g;
    }

    public int c() {
        return this.f22098f;
    }

    public int d() {
        return this.f22097e;
    }

    public n e() {
        LayerDrawable layerDrawable = this.f22111s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f22111s.getNumberOfLayers() > 2 ? (n) this.f22111s.getDrawable(2) : (n) this.f22111s.getDrawable(1);
    }

    g f() {
        return g(false);
    }

    ColorStateList h() {
        return this.f22104l;
    }

    k i() {
        return this.f22094b;
    }

    ColorStateList j() {
        return this.f22103k;
    }

    int k() {
        return this.f22100h;
    }

    ColorStateList l() {
        return this.f22102j;
    }

    PorterDuff.Mode m() {
        return this.f22101i;
    }

    boolean o() {
        return this.f22107o;
    }

    boolean p() {
        return this.f22109q;
    }

    boolean q() {
        return this.f22110r;
    }

    void r(TypedArray typedArray) {
        this.f22095c = typedArray.getDimensionPixelOffset(j.f34450o2, 0);
        this.f22096d = typedArray.getDimensionPixelOffset(j.f34458p2, 0);
        this.f22097e = typedArray.getDimensionPixelOffset(j.f34466q2, 0);
        this.f22098f = typedArray.getDimensionPixelOffset(j.f34474r2, 0);
        if (typedArray.hasValue(j.f34506v2)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(j.f34506v2, -1);
            this.f22099g = dimensionPixelSize;
            z(this.f22094b.w(dimensionPixelSize));
            this.f22108p = true;
        }
        this.f22100h = typedArray.getDimensionPixelSize(j.f34161F2, 0);
        this.f22101i = com.google.android.material.internal.n.i(typedArray.getInt(j.f34498u2, -1), PorterDuff.Mode.SRC_IN);
        this.f22102j = c.a(this.f22093a.getContext(), typedArray, j.f34490t2);
        this.f22103k = c.a(this.f22093a.getContext(), typedArray, j.f34153E2);
        this.f22104l = c.a(this.f22093a.getContext(), typedArray, j.f34145D2);
        this.f22109q = typedArray.getBoolean(j.f34482s2, false);
        this.f22112t = typedArray.getDimensionPixelSize(j.f34514w2, 0);
        this.f22110r = typedArray.getBoolean(j.f34169G2, true);
        int iE = AbstractC1099b0.E(this.f22093a);
        int paddingTop = this.f22093a.getPaddingTop();
        int iD = AbstractC1099b0.D(this.f22093a);
        int paddingBottom = this.f22093a.getPaddingBottom();
        if (typedArray.hasValue(j.f34442n2)) {
            t();
        } else {
            H();
        }
        AbstractC1099b0.C0(this.f22093a, iE + this.f22095c, paddingTop + this.f22097e, iD + this.f22096d, paddingBottom + this.f22098f);
    }

    void s(int i10) {
        if (f() != null) {
            f().setTint(i10);
        }
    }

    void t() {
        this.f22107o = true;
        this.f22093a.setSupportBackgroundTintList(this.f22102j);
        this.f22093a.setSupportBackgroundTintMode(this.f22101i);
    }

    void u(boolean z10) {
        this.f22109q = z10;
    }

    void v(int i10) {
        if (this.f22108p && this.f22099g == i10) {
            return;
        }
        this.f22099g = i10;
        this.f22108p = true;
        z(this.f22094b.w(i10));
    }

    public void w(int i10) {
        G(this.f22097e, i10);
    }

    public void x(int i10) {
        G(i10, this.f22098f);
    }

    void y(ColorStateList colorStateList) {
        if (this.f22104l != colorStateList) {
            this.f22104l = colorStateList;
            boolean z10 = f22091u;
            if (z10 && (this.f22093a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f22093a.getBackground()).setColor(b.a(colorStateList));
            } else {
                if (z10 || !(this.f22093a.getBackground() instanceof E6.a)) {
                    return;
                }
                ((E6.a) this.f22093a.getBackground()).setTintList(b.a(colorStateList));
            }
        }
    }

    void z(k kVar) {
        this.f22094b = kVar;
        I(kVar);
    }
}
