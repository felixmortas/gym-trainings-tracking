package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.AbstractC1131s;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final boolean f22493t0 = false;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final Paint f22494u0 = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Typeface f22495A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Typeface f22496B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Typeface f22497C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private D6.a f22498D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private D6.a f22499E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private CharSequence f22501G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private CharSequence f22502H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f22503I;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f22505K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private Bitmap f22506L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private Paint f22507M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private float f22508N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private float f22509O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private float f22510P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private float f22511Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private float f22512R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f22513S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private int[] f22514T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private boolean f22515U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final TextPaint f22516V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final TextPaint f22517W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private TimeInterpolator f22518X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private TimeInterpolator f22519Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private float f22520Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f22521a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private float f22522a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f22523b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private float f22524b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22525c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private ColorStateList f22526c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f22527d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private float f22528d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f22529e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private float f22530e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22531f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private float f22532f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Rect f22533g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ColorStateList f22534g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Rect f22535h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private float f22536h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final RectF f22537i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private float f22538i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private float f22540j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private StaticLayout f22542k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private float f22544l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private float f22546m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ColorStateList f22547n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private float f22548n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorStateList f22549o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private CharSequence f22550o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f22551p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f22553q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f22555r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f22557s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f22559t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f22560u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f22561v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Typeface f22562w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Typeface f22563x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Typeface f22564y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Typeface f22565z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22539j = 16;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f22541k = 16;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f22543l = 15.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f22545m = 15.0f;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private TextUtils.TruncateAt f22500F = TextUtils.TruncateAt.END;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f22504J = true;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f22552p0 = 1;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private float f22554q0 = 0.0f;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private float f22556r0 = 1.0f;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f22558s0 = g.f22575n;

    /* JADX INFO: renamed from: com.google.android.material.internal.a$a, reason: collision with other inner class name */
    class C0372a implements D6.a.InterfaceC0032a {
        C0372a() {
        }

        @Override // D6.a.InterfaceC0032a
        public void a(Typeface typeface) {
            a.this.T(typeface);
        }
    }

    public a(View view) {
        this.f22521a = view;
        TextPaint textPaint = new TextPaint(129);
        this.f22516V = textPaint;
        this.f22517W = new TextPaint(textPaint);
        this.f22535h = new Rect();
        this.f22533g = new Rect();
        this.f22537i = new RectF();
        this.f22529e = e();
        H(view.getContext().getResources().getConfiguration());
    }

    private void A(TextPaint textPaint) {
        textPaint.setTextSize(this.f22543l);
        textPaint.setTypeface(this.f22565z);
        textPaint.setLetterSpacing(this.f22538i0);
    }

    private void B(float f10) {
        if (this.f22525c) {
            this.f22537i.set(f10 < this.f22529e ? this.f22533g : this.f22535h);
            return;
        }
        this.f22537i.left = G(this.f22533g.left, this.f22535h.left, f10, this.f22518X);
        this.f22537i.top = G(this.f22553q, this.f22555r, f10, this.f22518X);
        this.f22537i.right = G(this.f22533g.right, this.f22535h.right, f10, this.f22518X);
        this.f22537i.bottom = G(this.f22533g.bottom, this.f22535h.bottom, f10, this.f22518X);
    }

    private static boolean C(float f10, float f11) {
        return Math.abs(f10 - f11) < 1.0E-5f;
    }

    private boolean D() {
        return AbstractC1099b0.z(this.f22521a) == 1;
    }

    private boolean F(CharSequence charSequence, boolean z10) {
        return (z10 ? K.o.f4186d : K.o.f4185c).a(charSequence, 0, charSequence.length());
    }

    private static float G(float f10, float f11, float f12, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f12 = timeInterpolator.getInterpolation(f12);
        }
        return p223q6.a.a(f10, f11, f12);
    }

    private float I(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    private static boolean L(Rect rect, int i10, int i11, int i12, int i13) {
        return rect.left == i10 && rect.top == i11 && rect.right == i12 && rect.bottom == i13;
    }

    private void Q(float f10) {
        this.f22546m0 = f10;
        AbstractC1099b0.e0(this.f22521a);
    }

    private boolean U(Typeface typeface) {
        D6.a aVar = this.f22499E;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f22564y == typeface) {
            return false;
        }
        this.f22564y = typeface;
        Typeface typefaceB = D6.i.b(this.f22521a.getContext().getResources().getConfiguration(), typeface);
        this.f22563x = typefaceB;
        if (typefaceB == null) {
            typefaceB = this.f22564y;
        }
        this.f22562w = typefaceB;
        return true;
    }

    private void Y(float f10) {
        this.f22548n0 = f10;
        AbstractC1099b0.e0(this.f22521a);
    }

    private static int a(int i10, int i11, float f10) {
        float f11 = 1.0f - f10;
        return Color.argb(Math.round((Color.alpha(i10) * f11) + (Color.alpha(i11) * f10)), Math.round((Color.red(i10) * f11) + (Color.red(i11) * f10)), Math.round((Color.green(i10) * f11) + (Color.green(i11) * f10)), Math.round((Color.blue(i10) * f11) + (Color.blue(i11) * f10)));
    }

    private void b(boolean z10) {
        StaticLayout staticLayout;
        i(1.0f, z10);
        CharSequence charSequence = this.f22502H;
        if (charSequence != null && (staticLayout = this.f22542k0) != null) {
            this.f22550o0 = TextUtils.ellipsize(charSequence, this.f22516V, staticLayout.getWidth(), this.f22500F);
        }
        CharSequence charSequence2 = this.f22550o0;
        float fI = 0.0f;
        if (charSequence2 != null) {
            this.f22544l0 = I(this.f22516V, charSequence2);
        } else {
            this.f22544l0 = 0.0f;
        }
        int iB = AbstractC1131s.b(this.f22541k, this.f22503I ? 1 : 0);
        int i10 = iB & 112;
        if (i10 == 48) {
            this.f22555r = this.f22535h.top;
        } else if (i10 != 80) {
            this.f22555r = this.f22535h.centerY() - ((this.f22516V.descent() - this.f22516V.ascent()) / 2.0f);
        } else {
            this.f22555r = this.f22535h.bottom + this.f22516V.ascent();
        }
        int i11 = iB & 8388615;
        if (i11 == 1) {
            this.f22559t = this.f22535h.centerX() - (this.f22544l0 / 2.0f);
        } else if (i11 != 5) {
            this.f22559t = this.f22535h.left;
        } else {
            this.f22559t = this.f22535h.right - this.f22544l0;
        }
        i(0.0f, z10);
        StaticLayout staticLayout2 = this.f22542k0;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : 0.0f;
        StaticLayout staticLayout3 = this.f22542k0;
        if (staticLayout3 == null || this.f22552p0 <= 1) {
            CharSequence charSequence3 = this.f22502H;
            if (charSequence3 != null) {
                fI = I(this.f22516V, charSequence3);
            }
        } else {
            fI = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.f22542k0;
        this.f22551p = staticLayout4 != null ? staticLayout4.getLineCount() : 0;
        int iB2 = AbstractC1131s.b(this.f22539j, this.f22503I ? 1 : 0);
        int i12 = iB2 & 112;
        if (i12 == 48) {
            this.f22553q = this.f22533g.top;
        } else if (i12 != 80) {
            this.f22553q = this.f22533g.centerY() - (height / 2.0f);
        } else {
            this.f22553q = (this.f22533g.bottom - height) + this.f22516V.descent();
        }
        int i13 = iB2 & 8388615;
        if (i13 == 1) {
            this.f22557s = this.f22533g.centerX() - (fI / 2.0f);
        } else if (i13 != 5) {
            this.f22557s = this.f22533g.left;
        } else {
            this.f22557s = this.f22533g.right - fI;
        }
        j();
        d0(this.f22523b);
    }

    private boolean b0(Typeface typeface) {
        D6.a aVar = this.f22498D;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f22496B == typeface) {
            return false;
        }
        this.f22496B = typeface;
        Typeface typefaceB = D6.i.b(this.f22521a.getContext().getResources().getConfiguration(), typeface);
        this.f22495A = typefaceB;
        if (typefaceB == null) {
            typefaceB = this.f22496B;
        }
        this.f22565z = typefaceB;
        return true;
    }

    private void c() {
        g(this.f22523b);
    }

    private float d(float f10) {
        float f11 = this.f22529e;
        return f10 <= f11 ? p223q6.a.b(1.0f, 0.0f, this.f22527d, f11, f10) : p223q6.a.b(0.0f, 1.0f, f11, 1.0f, f10);
    }

    private void d0(float f10) {
        h(f10);
        boolean z10 = f22493t0 && this.f22508N != 1.0f;
        this.f22505K = z10;
        if (z10) {
            n();
        }
        AbstractC1099b0.e0(this.f22521a);
    }

    private float e() {
        float f10 = this.f22527d;
        return f10 + ((1.0f - f10) * 0.5f);
    }

    private boolean f(CharSequence charSequence) {
        boolean zD = D();
        return this.f22504J ? F(charSequence, zD) : zD;
    }

    private void g(float f10) {
        float f11;
        B(f10);
        if (!this.f22525c) {
            this.f22560u = G(this.f22557s, this.f22559t, f10, this.f22518X);
            this.f22561v = G(this.f22553q, this.f22555r, f10, this.f22518X);
            d0(f10);
            f11 = f10;
        } else if (f10 < this.f22529e) {
            this.f22560u = this.f22557s;
            this.f22561v = this.f22553q;
            d0(0.0f);
            f11 = 0.0f;
        } else {
            this.f22560u = this.f22559t;
            this.f22561v = this.f22555r - Math.max(0, this.f22531f);
            d0(1.0f);
            f11 = 1.0f;
        }
        TimeInterpolator timeInterpolator = p223q6.a.f34719b;
        Q(1.0f - G(0.0f, 1.0f, 1.0f - f10, timeInterpolator));
        Y(G(1.0f, 0.0f, f10, timeInterpolator));
        if (this.f22549o != this.f22547n) {
            this.f22516V.setColor(a(v(), t(), f11));
        } else {
            this.f22516V.setColor(t());
        }
        int i10 = Build.VERSION.SDK_INT;
        float f12 = this.f22536h0;
        float f13 = this.f22538i0;
        if (f12 != f13) {
            this.f22516V.setLetterSpacing(G(f13, f12, f10, timeInterpolator));
        } else {
            this.f22516V.setLetterSpacing(f12);
        }
        this.f22510P = G(this.f22528d0, this.f22520Z, f10, null);
        this.f22511Q = G(this.f22530e0, this.f22522a0, f10, null);
        this.f22512R = G(this.f22532f0, this.f22524b0, f10, null);
        int iA = a(u(this.f22534g0), u(this.f22526c0), f10);
        this.f22513S = iA;
        this.f22516V.setShadowLayer(this.f22510P, this.f22511Q, this.f22512R, iA);
        if (this.f22525c) {
            this.f22516V.setAlpha((int) (d(f10) * this.f22516V.getAlpha()));
            if (i10 >= 31) {
                TextPaint textPaint = this.f22516V;
                textPaint.setShadowLayer(this.f22510P, this.f22511Q, this.f22512R, p301w6.a.a(this.f22513S, textPaint.getAlpha()));
            }
        }
        AbstractC1099b0.e0(this.f22521a);
    }

    private void h(float f10) {
        i(f10, false);
    }

    private void i(float f10, boolean z10) {
        float f11;
        float f12;
        Typeface typeface;
        if (this.f22501G == null) {
            return;
        }
        float fWidth = this.f22535h.width();
        float fWidth2 = this.f22533g.width();
        if (C(f10, 1.0f)) {
            f11 = this.f22545m;
            f12 = this.f22536h0;
            this.f22508N = 1.0f;
            typeface = this.f22562w;
        } else {
            float f13 = this.f22543l;
            float f14 = this.f22538i0;
            Typeface typeface2 = this.f22565z;
            if (C(f10, 0.0f)) {
                this.f22508N = 1.0f;
            } else {
                this.f22508N = G(this.f22543l, this.f22545m, f10, this.f22519Y) / this.f22543l;
            }
            float f15 = this.f22545m / this.f22543l;
            fWidth = (z10 || this.f22525c || fWidth2 * f15 <= fWidth) ? fWidth2 : Math.min(fWidth / f15, fWidth2);
            f11 = f13;
            f12 = f14;
            typeface = typeface2;
        }
        boolean z11 = false;
        if (fWidth > 0.0f) {
            boolean z12 = this.f22509O != f11;
            boolean z13 = this.f22540j0 != f12;
            boolean z14 = this.f22497C != typeface;
            StaticLayout staticLayout = this.f22542k0;
            boolean z15 = z12 || z13 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z14 || this.f22515U;
            this.f22509O = f11;
            this.f22540j0 = f12;
            this.f22497C = typeface;
            this.f22515U = false;
            this.f22516V.setLinearText(this.f22508N != 1.0f);
            z11 = z15;
        }
        if (this.f22502H == null || z11) {
            this.f22516V.setTextSize(this.f22509O);
            this.f22516V.setTypeface(this.f22497C);
            this.f22516V.setLetterSpacing(this.f22540j0);
            this.f22503I = f(this.f22501G);
            StaticLayout staticLayoutK = k(j0() ? this.f22552p0 : 1, fWidth, this.f22503I);
            this.f22542k0 = staticLayoutK;
            this.f22502H = staticLayoutK.getText();
        }
    }

    private void j() {
        Bitmap bitmap = this.f22506L;
        if (bitmap != null) {
            bitmap.recycle();
            this.f22506L = null;
        }
    }

    private boolean j0() {
        if (this.f22552p0 > 1) {
            return (!this.f22503I || this.f22525c) && !this.f22505K;
        }
        return false;
    }

    private StaticLayout k(int i10, float f10, boolean z10) {
        return (StaticLayout) L.g.g(g.b(this.f22501G, this.f22516V, (int) f10).d(this.f22500F).g(z10).c(i10 == 1 ? Layout.Alignment.ALIGN_NORMAL : y()).f(false).i(i10).h(this.f22554q0, this.f22556r0).e(this.f22558s0).j(null).a());
    }

    private void m(Canvas canvas, float f10, float f11) {
        int alpha = this.f22516V.getAlpha();
        canvas.translate(f10, f11);
        if (!this.f22525c) {
            this.f22516V.setAlpha((int) (this.f22548n0 * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.f22516V;
                textPaint.setShadowLayer(this.f22510P, this.f22511Q, this.f22512R, p301w6.a.a(this.f22513S, textPaint.getAlpha()));
            }
            this.f22542k0.draw(canvas);
        }
        if (!this.f22525c) {
            this.f22516V.setAlpha((int) (this.f22546m0 * alpha));
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            TextPaint textPaint2 = this.f22516V;
            textPaint2.setShadowLayer(this.f22510P, this.f22511Q, this.f22512R, p301w6.a.a(this.f22513S, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f22542k0.getLineBaseline(0);
        CharSequence charSequence = this.f22550o0;
        float f12 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f12, this.f22516V);
        if (i10 >= 31) {
            this.f22516V.setShadowLayer(this.f22510P, this.f22511Q, this.f22512R, this.f22513S);
        }
        if (this.f22525c) {
            return;
        }
        String strTrim = this.f22550o0.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.f22516V.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f22542k0.getLineEnd(0), str.length()), 0.0f, f12, (Paint) this.f22516V);
    }

    private void n() {
        if (this.f22506L != null || this.f22533g.isEmpty() || TextUtils.isEmpty(this.f22502H)) {
            return;
        }
        g(0.0f);
        int width = this.f22542k0.getWidth();
        int height = this.f22542k0.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.f22506L = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.f22542k0.draw(new Canvas(this.f22506L));
        if (this.f22507M == null) {
            this.f22507M = new Paint(3);
        }
    }

    private float r(int i10, int i11) {
        if (i11 == 17 || (i11 & 7) == 1) {
            return (i10 / 2.0f) - (this.f22544l0 / 2.0f);
        }
        if ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) {
            return this.f22503I ? this.f22535h.left : this.f22535h.right - this.f22544l0;
        }
        return this.f22503I ? this.f22535h.right - this.f22544l0 : this.f22535h.left;
    }

    private float s(RectF rectF, int i10, int i11) {
        if (i11 == 17 || (i11 & 7) == 1) {
            return (i10 / 2.0f) + (this.f22544l0 / 2.0f);
        }
        if ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) {
            return this.f22503I ? rectF.left + this.f22544l0 : this.f22535h.right;
        }
        return this.f22503I ? this.f22535h.right : rectF.left + this.f22544l0;
    }

    private int u(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f22514T;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    private int v() {
        return u(this.f22547n);
    }

    private Layout.Alignment y() {
        int iB = AbstractC1131s.b(this.f22539j, this.f22503I ? 1 : 0) & 7;
        if (iB == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (iB != 5) {
            return this.f22503I ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return this.f22503I ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
    }

    private void z(TextPaint textPaint) {
        textPaint.setTextSize(this.f22545m);
        textPaint.setTypeface(this.f22562w);
        textPaint.setLetterSpacing(this.f22536h0);
    }

    public final boolean E() {
        ColorStateList colorStateList = this.f22549o;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f22547n;
        return colorStateList2 != null && colorStateList2.isStateful();
    }

    public void H(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f22564y;
            if (typeface != null) {
                this.f22563x = D6.i.b(configuration, typeface);
            }
            Typeface typeface2 = this.f22496B;
            if (typeface2 != null) {
                this.f22495A = D6.i.b(configuration, typeface2);
            }
            Typeface typeface3 = this.f22563x;
            if (typeface3 == null) {
                typeface3 = this.f22564y;
            }
            this.f22562w = typeface3;
            Typeface typeface4 = this.f22495A;
            if (typeface4 == null) {
                typeface4 = this.f22496B;
            }
            this.f22565z = typeface4;
            K(true);
        }
    }

    public void J() {
        K(false);
    }

    public void K(boolean z10) {
        if ((this.f22521a.getHeight() <= 0 || this.f22521a.getWidth() <= 0) && !z10) {
            return;
        }
        b(z10);
        c();
    }

    public void M(ColorStateList colorStateList) {
        if (this.f22549o == colorStateList && this.f22547n == colorStateList) {
            return;
        }
        this.f22549o = colorStateList;
        this.f22547n = colorStateList;
        J();
    }

    public void N(int i10, int i11, int i12, int i13) {
        if (L(this.f22535h, i10, i11, i12, i13)) {
            return;
        }
        this.f22535h.set(i10, i11, i12, i13);
        this.f22515U = true;
    }

    public void O(Rect rect) {
        N(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void P(int i10) {
        D6.d dVar = new D6.d(this.f22521a.getContext(), i10);
        if (dVar.i() != null) {
            this.f22549o = dVar.i();
        }
        if (dVar.j() != 0.0f) {
            this.f22545m = dVar.j();
        }
        ColorStateList colorStateList = dVar.f1574c;
        if (colorStateList != null) {
            this.f22526c0 = colorStateList;
        }
        this.f22522a0 = dVar.f1579h;
        this.f22524b0 = dVar.f1580i;
        this.f22520Z = dVar.f1581j;
        this.f22536h0 = dVar.f1583l;
        D6.a aVar = this.f22499E;
        if (aVar != null) {
            aVar.c();
        }
        this.f22499E = new D6.a(new C0372a(), dVar.e());
        dVar.g(this.f22521a.getContext(), this.f22499E);
        J();
    }

    public void R(ColorStateList colorStateList) {
        if (this.f22549o != colorStateList) {
            this.f22549o = colorStateList;
            J();
        }
    }

    public void S(int i10) {
        if (this.f22541k != i10) {
            this.f22541k = i10;
            J();
        }
    }

    public void T(Typeface typeface) {
        if (U(typeface)) {
            J();
        }
    }

    public void V(int i10, int i11, int i12, int i13) {
        if (L(this.f22533g, i10, i11, i12, i13)) {
            return;
        }
        this.f22533g.set(i10, i11, i12, i13);
        this.f22515U = true;
    }

    public void W(Rect rect) {
        V(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void X(float f10) {
        if (this.f22538i0 != f10) {
            this.f22538i0 = f10;
            J();
        }
    }

    public void Z(int i10) {
        if (this.f22539j != i10) {
            this.f22539j = i10;
            J();
        }
    }

    public void a0(float f10) {
        if (this.f22543l != f10) {
            this.f22543l = f10;
            J();
        }
    }

    public void c0(float f10) {
        float fA = G.a.a(f10, 0.0f, 1.0f);
        if (fA != this.f22523b) {
            this.f22523b = fA;
            c();
        }
    }

    public void e0(TimeInterpolator timeInterpolator) {
        this.f22518X = timeInterpolator;
        J();
    }

    public final boolean f0(int[] iArr) {
        this.f22514T = iArr;
        if (!E()) {
            return false;
        }
        J();
        return true;
    }

    public void g0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.f22501G, charSequence)) {
            this.f22501G = charSequence;
            this.f22502H = null;
            j();
            J();
        }
    }

    public void h0(TimeInterpolator timeInterpolator) {
        this.f22519Y = timeInterpolator;
        J();
    }

    public void i0(Typeface typeface) {
        boolean zU = U(typeface);
        boolean zB0 = b0(typeface);
        if (zU || zB0) {
            J();
        }
    }

    public void l(Canvas canvas) {
        int iSave = canvas.save();
        if (this.f22502H == null || this.f22537i.width() <= 0.0f || this.f22537i.height() <= 0.0f) {
            return;
        }
        this.f22516V.setTextSize(this.f22509O);
        float f10 = this.f22560u;
        float f11 = this.f22561v;
        boolean z10 = this.f22505K && this.f22506L != null;
        float f12 = this.f22508N;
        if (f12 != 1.0f && !this.f22525c) {
            canvas.scale(f12, f12, f10, f11);
        }
        if (z10) {
            canvas.drawBitmap(this.f22506L, f10, f11, this.f22507M);
            canvas.restoreToCount(iSave);
            return;
        }
        if (!j0() || (this.f22525c && this.f22523b <= this.f22529e)) {
            canvas.translate(f10, f11);
            this.f22542k0.draw(canvas);
        } else {
            m(canvas, this.f22560u - this.f22542k0.getLineStart(0), f11);
        }
        canvas.restoreToCount(iSave);
    }

    public void o(RectF rectF, int i10, int i11) {
        this.f22503I = f(this.f22501G);
        rectF.left = Math.max(r(i10, i11), this.f22535h.left);
        rectF.top = this.f22535h.top;
        rectF.right = Math.min(s(rectF, i10, i11), this.f22535h.right);
        rectF.bottom = this.f22535h.top + q();
    }

    public ColorStateList p() {
        return this.f22549o;
    }

    public float q() {
        z(this.f22517W);
        return -this.f22517W.ascent();
    }

    public int t() {
        return u(this.f22549o);
    }

    public float w() {
        A(this.f22517W);
        return -this.f22517W.ascent();
    }

    public float x() {
        return this.f22523b;
    }
}
