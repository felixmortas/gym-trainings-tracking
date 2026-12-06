package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.view.AbstractC1099b0;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f11323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e0 f11324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e0 f11325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e0 f11326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e0 f11327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e0 f11328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private e0 f11329g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private e0 f11330h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final D f11331i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11332j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f11333k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Typeface f11334l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f11335m;

    class a extends B.h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f11336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f11337b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f11338c;

        a(int i10, int i11, WeakReference weakReference) {
            this.f11336a = i10;
            this.f11337b = i11;
            this.f11338c = weakReference;
        }

        @Override // B.h.e
        public void f(int i10) {
        }

        @Override // B.h.e
        public void g(Typeface typeface) {
            int i10;
            if (Build.VERSION.SDK_INT >= 28 && (i10 = this.f11336a) != -1) {
                typeface = f.a(typeface, i10, (this.f11337b & 2) != 0);
            }
            B.this.n(this.f11338c, typeface);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f11340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f11341b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f11342c;

        b(TextView textView, Typeface typeface, int i10) {
            this.f11340a = textView;
            this.f11341b = typeface;
            this.f11342c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11340a.setTypeface(this.f11341b, this.f11342c);
        }
    }

    static class c {
        static Drawable[] a(TextView textView) {
            return textView.getCompoundDrawablesRelative();
        }

        static void b(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }

        static void c(TextView textView, Locale locale) {
            textView.setTextLocale(locale);
        }
    }

    static class d {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    static class e {
        static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        static void b(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        static void c(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    static class f {
        static Typeface a(Typeface typeface, int i10, boolean z10) {
            return Typeface.create(typeface, i10, z10);
        }
    }

    B(TextView textView) {
        this.f11323a = textView;
        this.f11331i = new D(textView);
    }

    private void B(int i10, float f10) {
        this.f11331i.t(i10, f10);
    }

    private void C(Context context, g0 g0Var) {
        String strO;
        this.f11332j = g0Var.k(p098h.j.f29131V2, this.f11332j);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            int iK = g0Var.k(p098h.j.f29143Y2, -1);
            this.f11333k = iK;
            if (iK != -1) {
                this.f11332j &= 2;
            }
        }
        if (!g0Var.s(p098h.j.f29139X2) && !g0Var.s(p098h.j.f29147Z2)) {
            if (g0Var.s(p098h.j.f29127U2)) {
                this.f11335m = false;
                int iK2 = g0Var.k(p098h.j.f29127U2, 1);
                if (iK2 == 1) {
                    this.f11334l = Typeface.SANS_SERIF;
                    return;
                } else if (iK2 == 2) {
                    this.f11334l = Typeface.SERIF;
                    return;
                } else {
                    if (iK2 != 3) {
                        return;
                    }
                    this.f11334l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f11334l = null;
        int i11 = g0Var.s(p098h.j.f29147Z2) ? p098h.j.f29147Z2 : p098h.j.f29139X2;
        int i12 = this.f11333k;
        int i13 = this.f11332j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceJ = g0Var.j(i11, this.f11332j, new a(i12, i13, new WeakReference(this.f11323a)));
                if (typefaceJ != null) {
                    if (i10 < 28 || this.f11333k == -1) {
                        this.f11334l = typefaceJ;
                    } else {
                        this.f11334l = f.a(Typeface.create(typefaceJ, 0), this.f11333k, (this.f11332j & 2) != 0);
                    }
                }
                this.f11335m = this.f11334l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f11334l != null || (strO = g0Var.o(i11)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f11333k == -1) {
            this.f11334l = Typeface.create(strO, this.f11332j);
        } else {
            this.f11334l = f.a(Typeface.create(strO, 0), this.f11333k, (this.f11332j & 2) != 0);
        }
    }

    private void a(Drawable drawable, e0 e0Var) {
        if (drawable == null || e0Var == null) {
            return;
        }
        C1081k.i(drawable, e0Var, this.f11323a.getDrawableState());
    }

    private static e0 d(Context context, C1081k c1081k, int i10) {
        ColorStateList colorStateListF = c1081k.f(context, i10);
        if (colorStateListF == null) {
            return null;
        }
        e0 e0Var = new e0();
        e0Var.f11720d = true;
        e0Var.f11717a = colorStateListF;
        return e0Var;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] drawableArrA = c.a(this.f11323a);
            TextView textView = this.f11323a;
            if (drawable5 == null) {
                drawable5 = drawableArrA[0];
            }
            if (drawable2 == null) {
                drawable2 = drawableArrA[1];
            }
            if (drawable6 == null) {
                drawable6 = drawableArrA[2];
            }
            if (drawable4 == null) {
                drawable4 = drawableArrA[3];
            }
            c.b(textView, drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] drawableArrA2 = c.a(this.f11323a);
        Drawable drawable7 = drawableArrA2[0];
        if (drawable7 != null || drawableArrA2[2] != null) {
            TextView textView2 = this.f11323a;
            if (drawable2 == null) {
                drawable2 = drawableArrA2[1];
            }
            Drawable drawable8 = drawableArrA2[2];
            if (drawable4 == null) {
                drawable4 = drawableArrA2[3];
            }
            c.b(textView2, drawable7, drawable2, drawable8, drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f11323a.getCompoundDrawables();
        TextView textView3 = this.f11323a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void z() {
        e0 e0Var = this.f11330h;
        this.f11324b = e0Var;
        this.f11325c = e0Var;
        this.f11326d = e0Var;
        this.f11327e = e0Var;
        this.f11328f = e0Var;
        this.f11329g = e0Var;
    }

    void A(int i10, float f10) {
        if (r0.f11823b || l()) {
            return;
        }
        B(i10, f10);
    }

    void b() {
        if (this.f11324b != null || this.f11325c != null || this.f11326d != null || this.f11327e != null) {
            Drawable[] compoundDrawables = this.f11323a.getCompoundDrawables();
            a(compoundDrawables[0], this.f11324b);
            a(compoundDrawables[1], this.f11325c);
            a(compoundDrawables[2], this.f11326d);
            a(compoundDrawables[3], this.f11327e);
        }
        if (this.f11328f == null && this.f11329g == null) {
            return;
        }
        Drawable[] drawableArrA = c.a(this.f11323a);
        a(drawableArrA[0], this.f11328f);
        a(drawableArrA[2], this.f11329g);
    }

    void c() {
        this.f11331i.a();
    }

    int e() {
        return this.f11331i.f();
    }

    int f() {
        return this.f11331i.g();
    }

    int g() {
        return this.f11331i.h();
    }

    int[] h() {
        return this.f11331i.i();
    }

    int i() {
        return this.f11331i.j();
    }

    ColorStateList j() {
        e0 e0Var = this.f11330h;
        if (e0Var != null) {
            return e0Var.f11717a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        e0 e0Var = this.f11330h;
        if (e0Var != null) {
            return e0Var.f11718b;
        }
        return null;
    }

    boolean l() {
        return this.f11331i.n();
    }

    void m(AttributeSet attributeSet, int i10) {
        boolean zA;
        boolean z10;
        String strO;
        String strO2;
        Context context = this.f11323a.getContext();
        C1081k c1081kB = C1081k.b();
        g0 g0VarV = g0.v(context, attributeSet, p098h.j.f29140Y, i10, 0);
        TextView textView = this.f11323a;
        AbstractC1099b0.l0(textView, textView.getContext(), p098h.j.f29140Y, attributeSet, g0VarV.r(), i10, 0);
        int iN = g0VarV.n(p098h.j.f29144Z, -1);
        if (g0VarV.s(p098h.j.f29159c0)) {
            this.f11324b = d(context, c1081kB, g0VarV.n(p098h.j.f29159c0, 0));
        }
        if (g0VarV.s(p098h.j.f29149a0)) {
            this.f11325c = d(context, c1081kB, g0VarV.n(p098h.j.f29149a0, 0));
        }
        if (g0VarV.s(p098h.j.f29164d0)) {
            this.f11326d = d(context, c1081kB, g0VarV.n(p098h.j.f29164d0, 0));
        }
        if (g0VarV.s(p098h.j.f29154b0)) {
            this.f11327e = d(context, c1081kB, g0VarV.n(p098h.j.f29154b0, 0));
        }
        int i11 = Build.VERSION.SDK_INT;
        if (g0VarV.s(p098h.j.f29169e0)) {
            this.f11328f = d(context, c1081kB, g0VarV.n(p098h.j.f29169e0, 0));
        }
        if (g0VarV.s(p098h.j.f29174f0)) {
            this.f11329g = d(context, c1081kB, g0VarV.n(p098h.j.f29174f0, 0));
        }
        g0VarV.w();
        boolean z11 = this.f11323a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (iN != -1) {
            g0 g0VarT = g0.t(context, iN, p098h.j.f29119S2);
            if (z11 || !g0VarT.s(p098h.j.f29157b3)) {
                zA = false;
                z10 = false;
            } else {
                zA = g0VarT.a(p098h.j.f29157b3, false);
                z10 = true;
            }
            C(context, g0VarT);
            strO2 = g0VarT.s(p098h.j.f29162c3) ? g0VarT.o(p098h.j.f29162c3) : null;
            strO = (i11 < 26 || !g0VarT.s(p098h.j.f29152a3)) ? null : g0VarT.o(p098h.j.f29152a3);
            g0VarT.w();
        } else {
            zA = false;
            z10 = false;
            strO = null;
            strO2 = null;
        }
        g0 g0VarV2 = g0.v(context, attributeSet, p098h.j.f29119S2, i10, 0);
        if (!z11 && g0VarV2.s(p098h.j.f29157b3)) {
            zA = g0VarV2.a(p098h.j.f29157b3, false);
            z10 = true;
        }
        if (g0VarV2.s(p098h.j.f29162c3)) {
            strO2 = g0VarV2.o(p098h.j.f29162c3);
        }
        if (i11 >= 26 && g0VarV2.s(p098h.j.f29152a3)) {
            strO = g0VarV2.o(p098h.j.f29152a3);
        }
        if (i11 >= 28 && g0VarV2.s(p098h.j.f29123T2) && g0VarV2.f(p098h.j.f29123T2, -1) == 0) {
            this.f11323a.setTextSize(0, 0.0f);
        }
        C(context, g0VarV2);
        g0VarV2.w();
        if (!z11 && z10) {
            s(zA);
        }
        Typeface typeface = this.f11334l;
        if (typeface != null) {
            if (this.f11333k == -1) {
                this.f11323a.setTypeface(typeface, this.f11332j);
            } else {
                this.f11323a.setTypeface(typeface);
            }
        }
        if (strO != null) {
            e.d(this.f11323a, strO);
        }
        if (strO2 != null) {
            d.b(this.f11323a, d.a(strO2));
        }
        this.f11331i.o(attributeSet, i10);
        if (r0.f11823b && this.f11331i.j() != 0) {
            int[] iArrI = this.f11331i.i();
            if (iArrI.length > 0) {
                if (e.a(this.f11323a) != -1.0f) {
                    e.b(this.f11323a, this.f11331i.g(), this.f11331i.f(), this.f11331i.h(), 0);
                } else {
                    e.c(this.f11323a, iArrI, 0);
                }
            }
        }
        g0 g0VarU = g0.u(context, attributeSet, p098h.j.f29179g0);
        int iN2 = g0VarU.n(p098h.j.f29219o0, -1);
        Drawable drawableC = iN2 != -1 ? c1081kB.c(context, iN2) : null;
        int iN3 = g0VarU.n(p098h.j.f29244t0, -1);
        Drawable drawableC2 = iN3 != -1 ? c1081kB.c(context, iN3) : null;
        int iN4 = g0VarU.n(p098h.j.f29224p0, -1);
        Drawable drawableC3 = iN4 != -1 ? c1081kB.c(context, iN4) : null;
        int iN5 = g0VarU.n(p098h.j.f29209m0, -1);
        Drawable drawableC4 = iN5 != -1 ? c1081kB.c(context, iN5) : null;
        int iN6 = g0VarU.n(p098h.j.f29229q0, -1);
        Drawable drawableC5 = iN6 != -1 ? c1081kB.c(context, iN6) : null;
        int iN7 = g0VarU.n(p098h.j.f29214n0, -1);
        y(drawableC, drawableC2, drawableC3, drawableC4, drawableC5, iN7 != -1 ? c1081kB.c(context, iN7) : null);
        if (g0VarU.s(p098h.j.f29234r0)) {
            androidx.core.widget.i.g(this.f11323a, g0VarU.c(p098h.j.f29234r0));
        }
        if (g0VarU.s(p098h.j.f29239s0)) {
            androidx.core.widget.i.h(this.f11323a, N.e(g0VarU.k(p098h.j.f29239s0, -1), null));
        }
        int iF = g0VarU.f(p098h.j.f29254v0, -1);
        int iF2 = g0VarU.f(p098h.j.f29259w0, -1);
        int iF3 = g0VarU.f(p098h.j.f29264x0, -1);
        g0VarU.w();
        if (iF != -1) {
            androidx.core.widget.i.j(this.f11323a, iF);
        }
        if (iF2 != -1) {
            androidx.core.widget.i.k(this.f11323a, iF2);
        }
        if (iF3 != -1) {
            androidx.core.widget.i.l(this.f11323a, iF3);
        }
    }

    void n(WeakReference weakReference, Typeface typeface) {
        if (this.f11335m) {
            this.f11334l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                if (AbstractC1099b0.R(textView)) {
                    textView.post(new b(textView, typeface, this.f11332j));
                } else {
                    textView.setTypeface(typeface, this.f11332j);
                }
            }
        }
    }

    void o(boolean z10, int i10, int i11, int i12, int i13) {
        if (r0.f11823b) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(Context context, int i10) {
        String strO;
        g0 g0VarT = g0.t(context, i10, p098h.j.f29119S2);
        if (g0VarT.s(p098h.j.f29157b3)) {
            s(g0VarT.a(p098h.j.f29157b3, false));
        }
        int i11 = Build.VERSION.SDK_INT;
        if (g0VarT.s(p098h.j.f29123T2) && g0VarT.f(p098h.j.f29123T2, -1) == 0) {
            this.f11323a.setTextSize(0, 0.0f);
        }
        C(context, g0VarT);
        if (i11 >= 26 && g0VarT.s(p098h.j.f29152a3) && (strO = g0VarT.o(p098h.j.f29152a3)) != null) {
            e.d(this.f11323a, strO);
        }
        g0VarT.w();
        Typeface typeface = this.f11334l;
        if (typeface != null) {
            this.f11323a.setTypeface(typeface, this.f11332j);
        }
    }

    void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        O.c.f(editorInfo, textView.getText());
    }

    void s(boolean z10) {
        this.f11323a.setAllCaps(z10);
    }

    void t(int i10, int i11, int i12, int i13) {
        this.f11331i.p(i10, i11, i12, i13);
    }

    void u(int[] iArr, int i10) {
        this.f11331i.q(iArr, i10);
    }

    void v(int i10) {
        this.f11331i.r(i10);
    }

    void w(ColorStateList colorStateList) {
        if (this.f11330h == null) {
            this.f11330h = new e0();
        }
        e0 e0Var = this.f11330h;
        e0Var.f11717a = colorStateList;
        e0Var.f11720d = colorStateList != null;
        z();
    }

    void x(PorterDuff.Mode mode) {
        if (this.f11330h == null) {
            this.f11330h = new e0();
        }
        e0 e0Var = this.f11330h;
        e0Var.f11718b = mode;
        e0Var.f11719c = mode != null;
        z();
    }
}
