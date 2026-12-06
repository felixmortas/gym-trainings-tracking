package com.google.android.material.chip;

import D6.d;
import E6.b;
import G6.g;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.google.android.material.internal.i;
import com.google.android.material.internal.k;
import com.google.android.material.internal.n;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p210p6.j;
import p223q6.c;

/* JADX INFO: loaded from: classes2.dex */
public class a extends g implements Drawable.Callback, i.b {

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private static final int[] f22206Q0 = {R.attr.state_enabled};

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private static final ShapeDrawable f22207R0 = new ShapeDrawable(new OvalShape());

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ColorStateList f22208A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private int f22209A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private float f22210B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private boolean f22211B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private float f22212C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private int f22213C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private ColorStateList f22214D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private int f22215D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private float f22216E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private ColorFilter f22217E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private ColorStateList f22218F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private PorterDuffColorFilter f22219F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private CharSequence f22220G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private ColorStateList f22221G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f22222H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private PorterDuff.Mode f22223H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private Drawable f22224I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private int[] f22225I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private boolean f22226J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private ColorStateList f22227K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private WeakReference f22228L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    private TextUtils.TruncateAt f22229M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private boolean f22230N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private int f22231O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private boolean f22232P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private ColorStateList f22233Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private float f22234R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f22235S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private boolean f22236T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private Drawable f22237U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private Drawable f22238V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private ColorStateList f22239W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private float f22240X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private CharSequence f22241Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f22242Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f22243a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private Drawable f22244b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private ColorStateList f22245c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private c f22246d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private c f22247e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private float f22248f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private float f22249g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private float f22250h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private float f22251i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private float f22252j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private float f22253k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private float f22254l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private float f22255m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final Context f22256n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final Paint f22257o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final Paint f22258p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final Paint.FontMetrics f22259q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final RectF f22260r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final PointF f22261s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final Path f22262t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final i f22263u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private int f22264v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f22265w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f22266x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f22267y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ColorStateList f22268z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f22269z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    public interface InterfaceC0369a {
        void a();
    }

    private a(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f22212C = -1.0f;
        this.f22257o0 = new Paint(1);
        this.f22259q0 = new Paint.FontMetrics();
        this.f22260r0 = new RectF();
        this.f22261s0 = new PointF();
        this.f22262t0 = new Path();
        this.f22215D0 = SetSpanOperation.SPAN_MAX_PRIORITY;
        this.f22223H0 = PorterDuff.Mode.SRC_IN;
        this.f22228L0 = new WeakReference(null);
        L(context);
        this.f22256n0 = context;
        i iVar = new i(this);
        this.f22263u0 = iVar;
        this.f22220G = "";
        iVar.f().density = context.getResources().getDisplayMetrics().density;
        this.f22258p0 = null;
        int[] iArr = f22206Q0;
        setState(iArr);
        h2(iArr);
        this.f22230N0 = true;
        if (b.f1993a) {
            f22207R0.setTint(-1);
        }
    }

    private void A0(Canvas canvas, Rect rect) {
        if (this.f22220G != null) {
            Paint.Align alignP0 = p0(rect, this.f22261s0);
            n0(rect, this.f22260r0);
            if (this.f22263u0.e() != null) {
                this.f22263u0.f().drawableState = getState();
                this.f22263u0.l(this.f22256n0);
            }
            this.f22263u0.f().setTextAlign(alignP0);
            int iSave = 0;
            boolean z10 = Math.round(this.f22263u0.g(d1().toString())) > Math.round(this.f22260r0.width());
            if (z10) {
                iSave = canvas.save();
                canvas.clipRect(this.f22260r0);
            }
            CharSequence charSequenceEllipsize = this.f22220G;
            if (z10 && this.f22229M0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f22263u0.f(), this.f22260r0.width(), this.f22229M0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.f22261s0;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.f22263u0.f());
            if (z10) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private boolean J2() {
        return this.f22243a0 && this.f22244b0 != null && this.f22211B0;
    }

    private boolean K2() {
        return this.f22222H && this.f22224I != null;
    }

    private boolean L2() {
        return this.f22236T && this.f22237U != null;
    }

    private void M2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void N2() {
        this.f22227K0 = this.f22226J0 ? b.a(this.f22218F) : null;
    }

    private void O2() {
        this.f22238V = new RippleDrawable(b.a(b1()), this.f22237U, f22207R0);
    }

    private float V0() {
        Drawable drawable = this.f22211B0 ? this.f22244b0 : this.f22224I;
        float fCeil = this.f22234R;
        if (fCeil <= 0.0f && drawable != null) {
            fCeil = (float) Math.ceil(n.c(this.f22256n0, 24));
            if (drawable.getIntrinsicHeight() <= fCeil) {
                return drawable.getIntrinsicHeight();
            }
        }
        return fCeil;
    }

    private float W0() {
        Drawable drawable = this.f22211B0 ? this.f22244b0 : this.f22224I;
        float f10 = this.f22234R;
        return (f10 > 0.0f || drawable == null) ? f10 : drawable.getIntrinsicWidth();
    }

    private void X1(ColorStateList colorStateList) {
        if (this.f22268z != colorStateList) {
            this.f22268z = colorStateList;
            onStateChange(getState());
        }
    }

    private void g0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        D.a.m(drawable, D.a.f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f22237U) {
            if (drawable.isStateful()) {
                drawable.setState(S0());
            }
            D.a.o(drawable, this.f22239W);
            return;
        }
        Drawable drawable2 = this.f22224I;
        if (drawable == drawable2 && this.f22235S) {
            D.a.o(drawable2, this.f22233Q);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    private void h0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (K2() || J2()) {
            float f10 = this.f22248f0 + this.f22249g0;
            float fW0 = W0();
            if (D.a.f(this) == 0) {
                float f11 = rect.left + f10;
                rectF.left = f11;
                rectF.right = f11 + fW0;
            } else {
                float f12 = rect.right - f10;
                rectF.right = f12;
                rectF.left = f12 - fW0;
            }
            float fV0 = V0();
            float fExactCenterY = rect.exactCenterY() - (fV0 / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fV0;
        }
    }

    private ColorFilter h1() {
        ColorFilter colorFilter = this.f22217E0;
        return colorFilter != null ? colorFilter : this.f22219F0;
    }

    private void j0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (L2()) {
            float f10 = this.f22255m0 + this.f22254l0 + this.f22240X + this.f22253k0 + this.f22252j0;
            if (D.a.f(this) == 0) {
                rectF.right = rect.right - f10;
            } else {
                rectF.left = rect.left + f10;
            }
        }
    }

    private static boolean j1(int[] iArr, int i10) {
        if (iArr == null) {
            return false;
        }
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    private void k0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (L2()) {
            float f10 = this.f22255m0 + this.f22254l0;
            if (D.a.f(this) == 0) {
                float f11 = rect.right - f10;
                rectF.right = f11;
                rectF.left = f11 - this.f22240X;
            } else {
                float f12 = rect.left + f10;
                rectF.left = f12;
                rectF.right = f12 + this.f22240X;
            }
            float fExactCenterY = rect.exactCenterY();
            float f13 = this.f22240X;
            float f14 = fExactCenterY - (f13 / 2.0f);
            rectF.top = f14;
            rectF.bottom = f14 + f13;
        }
    }

    private void l0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (L2()) {
            float f10 = this.f22255m0 + this.f22254l0 + this.f22240X + this.f22253k0 + this.f22252j0;
            if (D.a.f(this) == 0) {
                float f11 = rect.right;
                rectF.right = f11;
                rectF.left = f11 - f10;
            } else {
                int i10 = rect.left;
                rectF.left = i10;
                rectF.right = i10 + f10;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private void n0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.f22220G != null) {
            float fI0 = this.f22248f0 + i0() + this.f22251i0;
            float fM0 = this.f22255m0 + m0() + this.f22252j0;
            if (D.a.f(this) == 0) {
                rectF.left = rect.left + fI0;
                rectF.right = rect.right - fM0;
            } else {
                rectF.left = rect.left + fM0;
                rectF.right = rect.right - fI0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private static boolean n1(d dVar) {
        return (dVar == null || dVar.i() == null || !dVar.i().isStateful()) ? false : true;
    }

    private float o0() {
        this.f22263u0.f().getFontMetrics(this.f22259q0);
        Paint.FontMetrics fontMetrics = this.f22259q0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private static boolean o1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    private static boolean p1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    private boolean q0() {
        return this.f22243a0 && this.f22244b0 != null && this.f22242Z;
    }

    private void q1(AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayI = k.i(this.f22256n0, attributeSet, j.f34440n0, i10, i11, new int[0]);
        this.f22232P0 = typedArrayI.hasValue(j.f34311Y0);
        X1(D6.c.a(this.f22256n0, typedArrayI, j.f34207L0));
        B1(D6.c.a(this.f22256n0, typedArrayI, j.f34528y0));
        P1(typedArrayI.getDimension(j.f34167G0, 0.0f));
        if (typedArrayI.hasValue(j.f34536z0)) {
            D1(typedArrayI.getDimension(j.f34536z0, 0.0f));
        }
        T1(D6.c.a(this.f22256n0, typedArrayI, j.f34191J0));
        V1(typedArrayI.getDimension(j.f34199K0, 0.0f));
        u2(D6.c.a(this.f22256n0, typedArrayI, j.f34303X0));
        z2(typedArrayI.getText(j.f34480s0));
        d dVarF = D6.c.f(this.f22256n0, typedArrayI, j.f34448o0);
        dVarF.l(typedArrayI.getDimension(j.f34456p0, dVarF.j()));
        A2(dVarF);
        int i12 = typedArrayI.getInt(j.f34464q0, 0);
        if (i12 == 1) {
            m2(TextUtils.TruncateAt.START);
        } else if (i12 == 2) {
            m2(TextUtils.TruncateAt.MIDDLE);
        } else if (i12 == 3) {
            m2(TextUtils.TruncateAt.END);
        }
        O1(typedArrayI.getBoolean(j.f34159F0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            O1(typedArrayI.getBoolean(j.f34135C0, false));
        }
        H1(D6.c.d(this.f22256n0, typedArrayI, j.f34127B0));
        if (typedArrayI.hasValue(j.f34151E0)) {
            L1(D6.c.a(this.f22256n0, typedArrayI, j.f34151E0));
        }
        J1(typedArrayI.getDimension(j.f34143D0, -1.0f));
        k2(typedArrayI.getBoolean(j.f34263S0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            k2(typedArrayI.getBoolean(j.f34223N0, false));
        }
        Y1(D6.c.d(this.f22256n0, typedArrayI, j.f34215M0));
        i2(D6.c.a(this.f22256n0, typedArrayI, j.f34255R0));
        d2(typedArrayI.getDimension(j.f34239P0, 0.0f));
        t1(typedArrayI.getBoolean(j.f34488t0, false));
        A1(typedArrayI.getBoolean(j.f34520x0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            A1(typedArrayI.getBoolean(j.f34504v0, false));
        }
        v1(D6.c.d(this.f22256n0, typedArrayI, j.f34496u0));
        if (typedArrayI.hasValue(j.f34512w0)) {
            x1(D6.c.a(this.f22256n0, typedArrayI, j.f34512w0));
        }
        x2(c.b(this.f22256n0, typedArrayI, j.f34319Z0));
        n2(c.b(this.f22256n0, typedArrayI, j.f34279U0));
        R1(typedArrayI.getDimension(j.f34183I0, 0.0f));
        r2(typedArrayI.getDimension(j.f34295W0, 0.0f));
        p2(typedArrayI.getDimension(j.f34287V0, 0.0f));
        F2(typedArrayI.getDimension(j.f34337b1, 0.0f));
        C2(typedArrayI.getDimension(j.f34328a1, 0.0f));
        f2(typedArrayI.getDimension(j.f34247Q0, 0.0f));
        a2(typedArrayI.getDimension(j.f34231O0, 0.0f));
        F1(typedArrayI.getDimension(j.f34119A0, 0.0f));
        t2(typedArrayI.getDimensionPixelSize(j.f34472r0, ViewDefaults.NUMBER_OF_LINES));
        typedArrayI.recycle();
    }

    public static a r0(Context context, AttributeSet attributeSet, int i10, int i11) {
        a aVar = new a(context, attributeSet, i10, i11);
        aVar.q1(attributeSet, i10, i11);
        return aVar;
    }

    private void s0(Canvas canvas, Rect rect) {
        if (J2()) {
            h0(rect, this.f22260r0);
            RectF rectF = this.f22260r0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f22244b0.setBounds(0, 0, (int) this.f22260r0.width(), (int) this.f22260r0.height());
            this.f22244b0.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private boolean s1(int[] iArr, int[] iArr2) {
        boolean z10;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f22268z;
        int iL = l(colorStateList != null ? colorStateList.getColorForState(iArr, this.f22264v0) : 0);
        boolean state = true;
        if (this.f22264v0 != iL) {
            this.f22264v0 = iL;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.f22208A;
        int iL2 = l(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f22265w0) : 0);
        if (this.f22265w0 != iL2) {
            this.f22265w0 = iL2;
            zOnStateChange = true;
        }
        int i10 = p301w6.a.i(iL, iL2);
        if ((this.f22266x0 != i10) | (v() == null)) {
            this.f22266x0 = i10;
            V(ColorStateList.valueOf(i10));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f22214D;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f22267y0) : 0;
        if (this.f22267y0 != colorForState) {
            this.f22267y0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.f22227K0 == null || !b.b(iArr)) ? 0 : this.f22227K0.getColorForState(iArr, this.f22269z0);
        if (this.f22269z0 != colorForState2) {
            this.f22269z0 = colorForState2;
            if (this.f22226J0) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.f22263u0.e() == null || this.f22263u0.e().i() == null) ? 0 : this.f22263u0.e().i().getColorForState(iArr, this.f22209A0);
        if (this.f22209A0 != colorForState3) {
            this.f22209A0 = colorForState3;
            zOnStateChange = true;
        }
        boolean z11 = j1(getState(), R.attr.state_checked) && this.f22242Z;
        if (this.f22211B0 == z11 || this.f22244b0 == null) {
            z10 = false;
        } else {
            float fI0 = i0();
            this.f22211B0 = z11;
            if (fI0 != i0()) {
                zOnStateChange = true;
                z10 = true;
            } else {
                z10 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.f22221G0;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f22213C0) : 0;
        if (this.f22213C0 != colorForState4) {
            this.f22213C0 = colorForState4;
            this.f22219F0 = com.google.android.material.drawable.d.j(this, this.f22221G0, this.f22223H0);
        } else {
            state = zOnStateChange;
        }
        if (p1(this.f22224I)) {
            state |= this.f22224I.setState(iArr);
        }
        if (p1(this.f22244b0)) {
            state |= this.f22244b0.setState(iArr);
        }
        if (p1(this.f22237U)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f22237U.setState(iArr3);
        }
        if (b.f1993a && p1(this.f22238V)) {
            state |= this.f22238V.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z10) {
            r1();
        }
        return state;
    }

    private void t0(Canvas canvas, Rect rect) {
        if (this.f22232P0) {
            return;
        }
        this.f22257o0.setColor(this.f22265w0);
        this.f22257o0.setStyle(Paint.Style.FILL);
        this.f22257o0.setColorFilter(h1());
        this.f22260r0.set(rect);
        canvas.drawRoundRect(this.f22260r0, E0(), E0(), this.f22257o0);
    }

    private void u0(Canvas canvas, Rect rect) {
        if (K2()) {
            h0(rect, this.f22260r0);
            RectF rectF = this.f22260r0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f22224I.setBounds(0, 0, (int) this.f22260r0.width(), (int) this.f22260r0.height());
            this.f22224I.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private void v0(Canvas canvas, Rect rect) {
        if (this.f22216E <= 0.0f || this.f22232P0) {
            return;
        }
        this.f22257o0.setColor(this.f22267y0);
        this.f22257o0.setStyle(Paint.Style.STROKE);
        if (!this.f22232P0) {
            this.f22257o0.setColorFilter(h1());
        }
        RectF rectF = this.f22260r0;
        float f10 = rect.left;
        float f11 = this.f22216E;
        rectF.set(f10 + (f11 / 2.0f), rect.top + (f11 / 2.0f), rect.right - (f11 / 2.0f), rect.bottom - (f11 / 2.0f));
        float f12 = this.f22212C - (this.f22216E / 2.0f);
        canvas.drawRoundRect(this.f22260r0, f12, f12, this.f22257o0);
    }

    private void w0(Canvas canvas, Rect rect) {
        if (this.f22232P0) {
            return;
        }
        this.f22257o0.setColor(this.f22264v0);
        this.f22257o0.setStyle(Paint.Style.FILL);
        this.f22260r0.set(rect);
        canvas.drawRoundRect(this.f22260r0, E0(), E0(), this.f22257o0);
    }

    private void x0(Canvas canvas, Rect rect) {
        if (L2()) {
            k0(rect, this.f22260r0);
            RectF rectF = this.f22260r0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f22237U.setBounds(0, 0, (int) this.f22260r0.width(), (int) this.f22260r0.height());
            if (b.f1993a) {
                this.f22238V.setBounds(this.f22237U.getBounds());
                this.f22238V.jumpToCurrentState();
                this.f22238V.draw(canvas);
            } else {
                this.f22237U.draw(canvas);
            }
            canvas.translate(-f10, -f11);
        }
    }

    private void y0(Canvas canvas, Rect rect) {
        this.f22257o0.setColor(this.f22269z0);
        this.f22257o0.setStyle(Paint.Style.FILL);
        this.f22260r0.set(rect);
        if (!this.f22232P0) {
            canvas.drawRoundRect(this.f22260r0, E0(), E0(), this.f22257o0);
        } else {
            h(new RectF(rect), this.f22262t0);
            super.q(canvas, this.f22257o0, this.f22262t0, s());
        }
    }

    private void z0(Canvas canvas, Rect rect) {
        Canvas canvas2;
        Paint paint = this.f22258p0;
        if (paint != null) {
            paint.setColor(C.c.k(-16777216, 127));
            canvas.drawRect(rect, this.f22258p0);
            if (K2() || J2()) {
                h0(rect, this.f22260r0);
                canvas.drawRect(this.f22260r0, this.f22258p0);
            }
            if (this.f22220G != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f22258p0);
            } else {
                canvas2 = canvas;
            }
            if (L2()) {
                k0(rect, this.f22260r0);
                canvas2.drawRect(this.f22260r0, this.f22258p0);
            }
            this.f22258p0.setColor(C.c.k(-65536, 127));
            j0(rect, this.f22260r0);
            canvas2.drawRect(this.f22260r0, this.f22258p0);
            this.f22258p0.setColor(C.c.k(-16711936, 127));
            l0(rect, this.f22260r0);
            canvas2.drawRect(this.f22260r0, this.f22258p0);
        }
    }

    public void A1(boolean z10) {
        if (this.f22243a0 != z10) {
            boolean zJ2 = J2();
            this.f22243a0 = z10;
            boolean zJ3 = J2();
            if (zJ2 != zJ3) {
                if (zJ3) {
                    g0(this.f22244b0);
                } else {
                    M2(this.f22244b0);
                }
                invalidateSelf();
                r1();
            }
        }
    }

    public void A2(d dVar) {
        this.f22263u0.j(dVar, this.f22256n0);
    }

    public Drawable B0() {
        return this.f22244b0;
    }

    public void B1(ColorStateList colorStateList) {
        if (this.f22208A != colorStateList) {
            this.f22208A = colorStateList;
            onStateChange(getState());
        }
    }

    public void B2(int i10) {
        A2(new d(this.f22256n0, i10));
    }

    public ColorStateList C0() {
        return this.f22245c0;
    }

    public void C1(int i10) {
        B1(p112i.a.a(this.f22256n0, i10));
    }

    public void C2(float f10) {
        if (this.f22252j0 != f10) {
            this.f22252j0 = f10;
            invalidateSelf();
            r1();
        }
    }

    public ColorStateList D0() {
        return this.f22208A;
    }

    public void D1(float f10) {
        if (this.f22212C != f10) {
            this.f22212C = f10;
            setShapeAppearanceModel(B().w(f10));
        }
    }

    public void D2(int i10) {
        C2(this.f22256n0.getResources().getDimension(i10));
    }

    public float E0() {
        return this.f22232P0 ? E() : this.f22212C;
    }

    public void E1(int i10) {
        D1(this.f22256n0.getResources().getDimension(i10));
    }

    public void E2(float f10) {
        d dVarE1 = e1();
        if (dVarE1 != null) {
            dVarE1.l(f10);
            this.f22263u0.f().setTextSize(f10);
            a();
        }
    }

    public float F0() {
        return this.f22255m0;
    }

    public void F1(float f10) {
        if (this.f22255m0 != f10) {
            this.f22255m0 = f10;
            invalidateSelf();
            r1();
        }
    }

    public void F2(float f10) {
        if (this.f22251i0 != f10) {
            this.f22251i0 = f10;
            invalidateSelf();
            r1();
        }
    }

    public Drawable G0() {
        Drawable drawable = this.f22224I;
        if (drawable != null) {
            return D.a.q(drawable);
        }
        return null;
    }

    public void G1(int i10) {
        F1(this.f22256n0.getResources().getDimension(i10));
    }

    public void G2(int i10) {
        F2(this.f22256n0.getResources().getDimension(i10));
    }

    public float H0() {
        return this.f22234R;
    }

    public void H1(Drawable drawable) {
        Drawable drawableG0 = G0();
        if (drawableG0 != drawable) {
            float fI0 = i0();
            this.f22224I = drawable != null ? D.a.r(drawable).mutate() : null;
            float fI1 = i0();
            M2(drawableG0);
            if (K2()) {
                g0(this.f22224I);
            }
            invalidateSelf();
            if (fI0 != fI1) {
                r1();
            }
        }
    }

    public void H2(boolean z10) {
        if (this.f22226J0 != z10) {
            this.f22226J0 = z10;
            N2();
            onStateChange(getState());
        }
    }

    public ColorStateList I0() {
        return this.f22233Q;
    }

    public void I1(int i10) {
        H1(p112i.a.b(this.f22256n0, i10));
    }

    boolean I2() {
        return this.f22230N0;
    }

    public float J0() {
        return this.f22210B;
    }

    public void J1(float f10) {
        if (this.f22234R != f10) {
            float fI0 = i0();
            this.f22234R = f10;
            float fI1 = i0();
            invalidateSelf();
            if (fI0 != fI1) {
                r1();
            }
        }
    }

    public float K0() {
        return this.f22248f0;
    }

    public void K1(int i10) {
        J1(this.f22256n0.getResources().getDimension(i10));
    }

    public ColorStateList L0() {
        return this.f22214D;
    }

    public void L1(ColorStateList colorStateList) {
        this.f22235S = true;
        if (this.f22233Q != colorStateList) {
            this.f22233Q = colorStateList;
            if (K2()) {
                D.a.o(this.f22224I, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float M0() {
        return this.f22216E;
    }

    public void M1(int i10) {
        L1(p112i.a.a(this.f22256n0, i10));
    }

    public Drawable N0() {
        Drawable drawable = this.f22237U;
        if (drawable != null) {
            return D.a.q(drawable);
        }
        return null;
    }

    public void N1(int i10) {
        O1(this.f22256n0.getResources().getBoolean(i10));
    }

    public CharSequence O0() {
        return this.f22241Y;
    }

    public void O1(boolean z10) {
        if (this.f22222H != z10) {
            boolean zK2 = K2();
            this.f22222H = z10;
            boolean zK3 = K2();
            if (zK2 != zK3) {
                if (zK3) {
                    g0(this.f22224I);
                } else {
                    M2(this.f22224I);
                }
                invalidateSelf();
                r1();
            }
        }
    }

    public float P0() {
        return this.f22254l0;
    }

    public void P1(float f10) {
        if (this.f22210B != f10) {
            this.f22210B = f10;
            invalidateSelf();
            r1();
        }
    }

    public float Q0() {
        return this.f22240X;
    }

    public void Q1(int i10) {
        P1(this.f22256n0.getResources().getDimension(i10));
    }

    public float R0() {
        return this.f22253k0;
    }

    public void R1(float f10) {
        if (this.f22248f0 != f10) {
            this.f22248f0 = f10;
            invalidateSelf();
            r1();
        }
    }

    public int[] S0() {
        return this.f22225I0;
    }

    public void S1(int i10) {
        R1(this.f22256n0.getResources().getDimension(i10));
    }

    public ColorStateList T0() {
        return this.f22239W;
    }

    public void T1(ColorStateList colorStateList) {
        if (this.f22214D != colorStateList) {
            this.f22214D = colorStateList;
            if (this.f22232P0) {
                b0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void U0(RectF rectF) {
        l0(getBounds(), rectF);
    }

    public void U1(int i10) {
        T1(p112i.a.a(this.f22256n0, i10));
    }

    public void V1(float f10) {
        if (this.f22216E != f10) {
            this.f22216E = f10;
            this.f22257o0.setStrokeWidth(f10);
            if (this.f22232P0) {
                super.c0(f10);
            }
            invalidateSelf();
        }
    }

    public void W1(int i10) {
        V1(this.f22256n0.getResources().getDimension(i10));
    }

    public TextUtils.TruncateAt X0() {
        return this.f22229M0;
    }

    public c Y0() {
        return this.f22247e0;
    }

    public void Y1(Drawable drawable) {
        Drawable drawableN0 = N0();
        if (drawableN0 != drawable) {
            float fM0 = m0();
            this.f22237U = drawable != null ? D.a.r(drawable).mutate() : null;
            if (b.f1993a) {
                O2();
            }
            float fM1 = m0();
            M2(drawableN0);
            if (L2()) {
                g0(this.f22237U);
            }
            invalidateSelf();
            if (fM0 != fM1) {
                r1();
            }
        }
    }

    public float Z0() {
        return this.f22250h0;
    }

    public void Z1(CharSequence charSequence) {
        if (this.f22241Y != charSequence) {
            this.f22241Y = K.a.c().h(charSequence);
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.internal.i.b
    public void a() {
        r1();
        invalidateSelf();
    }

    public float a1() {
        return this.f22249g0;
    }

    public void a2(float f10) {
        if (this.f22254l0 != f10) {
            this.f22254l0 = f10;
            invalidateSelf();
            if (L2()) {
                r1();
            }
        }
    }

    public ColorStateList b1() {
        return this.f22218F;
    }

    public void b2(int i10) {
        a2(this.f22256n0.getResources().getDimension(i10));
    }

    public c c1() {
        return this.f22246d0;
    }

    public void c2(int i10) {
        Y1(p112i.a.b(this.f22256n0, i10));
    }

    public CharSequence d1() {
        return this.f22220G;
    }

    public void d2(float f10) {
        if (this.f22240X != f10) {
            this.f22240X = f10;
            invalidateSelf();
            if (L2()) {
                r1();
            }
        }
    }

    @Override // G6.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        int iA;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i10 = this.f22215D0;
        if (i10 < 255) {
            canvas2 = canvas;
            iA = p249s6.a.a(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i10);
        } else {
            canvas2 = canvas;
            iA = 0;
        }
        w0(canvas2, bounds);
        t0(canvas2, bounds);
        if (this.f22232P0) {
            super.draw(canvas2);
        }
        v0(canvas2, bounds);
        y0(canvas2, bounds);
        u0(canvas2, bounds);
        s0(canvas2, bounds);
        if (this.f22230N0) {
            A0(canvas2, bounds);
        }
        x0(canvas2, bounds);
        z0(canvas2, bounds);
        if (this.f22215D0 < 255) {
            canvas2.restoreToCount(iA);
        }
    }

    public d e1() {
        return this.f22263u0.e();
    }

    public void e2(int i10) {
        d2(this.f22256n0.getResources().getDimension(i10));
    }

    public float f1() {
        return this.f22252j0;
    }

    public void f2(float f10) {
        if (this.f22253k0 != f10) {
            this.f22253k0 = f10;
            invalidateSelf();
            if (L2()) {
                r1();
            }
        }
    }

    public float g1() {
        return this.f22251i0;
    }

    public void g2(int i10) {
        f2(this.f22256n0.getResources().getDimension(i10));
    }

    @Override // G6.g, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f22215D0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f22217E0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f22210B;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f22248f0 + i0() + this.f22251i0 + this.f22263u0.g(d1().toString()) + this.f22252j0 + m0() + this.f22255m0), this.f22231O0);
    }

    @Override // G6.g, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // G6.g, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Outline outline2;
        if (this.f22232P0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f22212C);
        } else {
            outline.setRoundRect(bounds, this.f22212C);
            outline2 = outline;
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    public boolean h2(int[] iArr) {
        if (Arrays.equals(this.f22225I0, iArr)) {
            return false;
        }
        this.f22225I0 = iArr;
        if (L2()) {
            return s1(getState(), iArr);
        }
        return false;
    }

    float i0() {
        if (K2() || J2()) {
            return this.f22249g0 + W0() + this.f22250h0;
        }
        return 0.0f;
    }

    public boolean i1() {
        return this.f22226J0;
    }

    public void i2(ColorStateList colorStateList) {
        if (this.f22239W != colorStateList) {
            this.f22239W = colorStateList;
            if (L2()) {
                D.a.o(this.f22237U, colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // G6.g, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (o1(this.f22268z) || o1(this.f22208A) || o1(this.f22214D)) {
            return true;
        }
        return (this.f22226J0 && o1(this.f22227K0)) || n1(this.f22263u0.e()) || q0() || p1(this.f22224I) || p1(this.f22244b0) || o1(this.f22221G0);
    }

    public void j2(int i10) {
        i2(p112i.a.a(this.f22256n0, i10));
    }

    public boolean k1() {
        return this.f22242Z;
    }

    public void k2(boolean z10) {
        if (this.f22236T != z10) {
            boolean zL2 = L2();
            this.f22236T = z10;
            boolean zL3 = L2();
            if (zL2 != zL3) {
                if (zL3) {
                    g0(this.f22237U);
                } else {
                    M2(this.f22237U);
                }
                invalidateSelf();
                r1();
            }
        }
    }

    public boolean l1() {
        return p1(this.f22237U);
    }

    public void l2(InterfaceC0369a interfaceC0369a) {
        this.f22228L0 = new WeakReference(interfaceC0369a);
    }

    float m0() {
        if (L2()) {
            return this.f22253k0 + this.f22240X + this.f22254l0;
        }
        return 0.0f;
    }

    public boolean m1() {
        return this.f22236T;
    }

    public void m2(TextUtils.TruncateAt truncateAt) {
        this.f22229M0 = truncateAt;
    }

    public void n2(c cVar) {
        this.f22247e0 = cVar;
    }

    public void o2(int i10) {
        n2(c.c(this.f22256n0, i10));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i10) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i10);
        if (K2()) {
            zOnLayoutDirectionChanged |= D.a.m(this.f22224I, i10);
        }
        if (J2()) {
            zOnLayoutDirectionChanged |= D.a.m(this.f22244b0, i10);
        }
        if (L2()) {
            zOnLayoutDirectionChanged |= D.a.m(this.f22237U, i10);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        boolean zOnLevelChange = super.onLevelChange(i10);
        if (K2()) {
            zOnLevelChange |= this.f22224I.setLevel(i10);
        }
        if (J2()) {
            zOnLevelChange |= this.f22244b0.setLevel(i10);
        }
        if (L2()) {
            zOnLevelChange |= this.f22237U.setLevel(i10);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // G6.g, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        if (this.f22232P0) {
            super.onStateChange(iArr);
        }
        return s1(iArr, S0());
    }

    Paint.Align p0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f22220G != null) {
            float fI0 = this.f22248f0 + i0() + this.f22251i0;
            if (D.a.f(this) == 0) {
                pointF.x = rect.left + fI0;
            } else {
                pointF.x = rect.right - fI0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - o0();
        }
        return align;
    }

    public void p2(float f10) {
        if (this.f22250h0 != f10) {
            float fI0 = i0();
            this.f22250h0 = f10;
            float fI1 = i0();
            invalidateSelf();
            if (fI0 != fI1) {
                r1();
            }
        }
    }

    public void q2(int i10) {
        p2(this.f22256n0.getResources().getDimension(i10));
    }

    protected void r1() {
        InterfaceC0369a interfaceC0369a = (InterfaceC0369a) this.f22228L0.get();
        if (interfaceC0369a != null) {
            interfaceC0369a.a();
        }
    }

    public void r2(float f10) {
        if (this.f22249g0 != f10) {
            float fI0 = i0();
            this.f22249g0 = f10;
            float fI1 = i0();
            invalidateSelf();
            if (fI0 != fI1) {
                r1();
            }
        }
    }

    public void s2(int i10) {
        r2(this.f22256n0.getResources().getDimension(i10));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // G6.g, android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f22215D0 != i10) {
            this.f22215D0 = i10;
            invalidateSelf();
        }
    }

    @Override // G6.g, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f22217E0 != colorFilter) {
            this.f22217E0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // G6.g, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f22221G0 != colorStateList) {
            this.f22221G0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // G6.g, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f22223H0 != mode) {
            this.f22223H0 = mode;
            this.f22219F0 = com.google.android.material.drawable.d.j(this, this.f22221G0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (K2()) {
            visible |= this.f22224I.setVisible(z10, z11);
        }
        if (J2()) {
            visible |= this.f22244b0.setVisible(z10, z11);
        }
        if (L2()) {
            visible |= this.f22237U.setVisible(z10, z11);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public void t1(boolean z10) {
        if (this.f22242Z != z10) {
            this.f22242Z = z10;
            float fI0 = i0();
            if (!z10 && this.f22211B0) {
                this.f22211B0 = false;
            }
            float fI1 = i0();
            invalidateSelf();
            if (fI0 != fI1) {
                r1();
            }
        }
    }

    public void t2(int i10) {
        this.f22231O0 = i10;
    }

    public void u1(int i10) {
        t1(this.f22256n0.getResources().getBoolean(i10));
    }

    public void u2(ColorStateList colorStateList) {
        if (this.f22218F != colorStateList) {
            this.f22218F = colorStateList;
            N2();
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public void v1(Drawable drawable) {
        if (this.f22244b0 != drawable) {
            float fI0 = i0();
            this.f22244b0 = drawable;
            float fI1 = i0();
            M2(this.f22244b0);
            g0(this.f22244b0);
            invalidateSelf();
            if (fI0 != fI1) {
                r1();
            }
        }
    }

    public void v2(int i10) {
        u2(p112i.a.a(this.f22256n0, i10));
    }

    public void w1(int i10) {
        v1(p112i.a.b(this.f22256n0, i10));
    }

    void w2(boolean z10) {
        this.f22230N0 = z10;
    }

    public void x1(ColorStateList colorStateList) {
        if (this.f22245c0 != colorStateList) {
            this.f22245c0 = colorStateList;
            if (q0()) {
                D.a.o(this.f22244b0, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void x2(c cVar) {
        this.f22246d0 = cVar;
    }

    public void y1(int i10) {
        x1(p112i.a.a(this.f22256n0, i10));
    }

    public void y2(int i10) {
        x2(c.c(this.f22256n0, i10));
    }

    public void z1(int i10) {
        A1(this.f22256n0.getResources().getBoolean(i10));
    }

    public void z2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.f22220G, charSequence)) {
            return;
        }
        this.f22220G = charSequence;
        this.f22263u0.k(true);
        invalidateSelf();
        r1();
    }
}
