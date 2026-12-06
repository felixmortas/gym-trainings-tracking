package androidx.media3.ui;

import C1.C0705a;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
final class C {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f15118A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f15119B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f15120C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f15121D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private StaticLayout f15122E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private StaticLayout f15123F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f15124G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f15125H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f15126I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private Rect f15127J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f15128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f15129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f15130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f15131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f15132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TextPaint f15133f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Paint f15134g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f15135h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f15136i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Layout.Alignment f15137j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Bitmap f15138k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f15139l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f15140m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f15141n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f15142o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f15143p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f15144q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f15145r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f15146s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f15147t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f15148u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f15149v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f15150w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f15151x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f15152y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f15153z;

    public C(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f15132e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f15131d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f15128a = fRound;
        this.f15129b = fRound;
        this.f15130c = fRound;
        TextPaint textPaint = new TextPaint();
        this.f15133f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f15134g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f15135h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    private static boolean a(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence != charSequence2) {
            return charSequence != null && charSequence.equals(charSequence2);
        }
        return true;
    }

    private void c(Canvas canvas) {
        canvas.drawBitmap(this.f15138k, (Rect) null, this.f15127J, this.f15135h);
    }

    private void d(Canvas canvas, boolean z10) {
        if (z10) {
            e(canvas);
            return;
        }
        AbstractC2240a.e(this.f15127J);
        AbstractC2240a.e(this.f15138k);
        c(canvas);
    }

    private void e(Canvas canvas) {
        Canvas canvas2;
        StaticLayout staticLayout = this.f15122E;
        StaticLayout staticLayout2 = this.f15123F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.f15124G, this.f15125H);
        if (Color.alpha(this.f15148u) > 0) {
            this.f15134g.setColor(this.f15148u);
            canvas2 = canvas;
            canvas2.drawRect(-this.f15126I, 0.0f, staticLayout.getWidth() + this.f15126I, staticLayout.getHeight(), this.f15134g);
        } else {
            canvas2 = canvas;
        }
        int i10 = this.f15150w;
        if (i10 == 1) {
            this.f15133f.setStrokeJoin(Paint.Join.ROUND);
            this.f15133f.setStrokeWidth(this.f15128a);
            this.f15133f.setColor(this.f15149v);
            this.f15133f.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas2);
        } else if (i10 == 2) {
            TextPaint textPaint = this.f15133f;
            float f10 = this.f15129b;
            float f11 = this.f15130c;
            textPaint.setShadowLayer(f10, f11, f11, this.f15149v);
        } else if (i10 == 3 || i10 == 4) {
            boolean z10 = i10 == 3;
            int i11 = z10 ? -1 : this.f15149v;
            int i12 = z10 ? this.f15149v : -1;
            float f12 = this.f15129b / 2.0f;
            this.f15133f.setColor(this.f15146s);
            this.f15133f.setStyle(Paint.Style.FILL);
            float f13 = -f12;
            this.f15133f.setShadowLayer(this.f15129b, f13, f13, i11);
            staticLayout2.draw(canvas2);
            this.f15133f.setShadowLayer(this.f15129b, f12, f12, i12);
        }
        this.f15133f.setColor(this.f15146s);
        this.f15133f.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas2);
        this.f15133f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas2.restoreToCount(iSave);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0056  */
    /* JADX WARN: Code duplicated, block: B:16:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    private void f() {
        float f10;
        int i10;
        float f11;
        Bitmap bitmap = this.f15138k;
        int i11 = this.f15120C;
        int i12 = this.f15118A;
        int i13 = this.f15121D;
        int i14 = this.f15119B;
        float f12 = i11 - i12;
        float f13 = i12 + (this.f15142o * f12);
        float f14 = i13 - i14;
        float f15 = i14 + (this.f15139l * f14);
        int iRound = Math.round(f12 * this.f15144q);
        float f16 = this.f15145r;
        int iRound2 = f16 != -3.4028235E38f ? Math.round(f14 * f16) : Math.round(iRound * (bitmap.getHeight() / bitmap.getWidth()));
        int i15 = this.f15143p;
        if (i15 != 2) {
            if (i15 == 1) {
                f10 = iRound / 2;
            }
            int iRound3 = Math.round(f13);
            i10 = this.f15141n;
            if (i10 == 2) {
                if (i10 == 1) {
                    f11 = iRound2 / 2;
                }
                int iRound4 = Math.round(f15);
                this.f15127J = new Rect(iRound3, iRound4, iRound + iRound3, iRound2 + iRound4);
            }
            f11 = iRound2;
            f15 -= f11;
            int iRound5 = Math.round(f15);
            this.f15127J = new Rect(iRound3, iRound5, iRound + iRound3, iRound2 + iRound5);
        }
        f10 = iRound;
        f13 -= f10;
        int iRound6 = Math.round(f13);
        i10 = this.f15141n;
        if (i10 == 2) {
            if (i10 == 1) {
                f11 = iRound2 / 2;
            }
            int iRound7 = Math.round(f15);
            this.f15127J = new Rect(iRound6, iRound7, iRound + iRound6, iRound2 + iRound7);
        }
        f11 = iRound2;
        f15 -= f11;
        int iRound8 = Math.round(f15);
        this.f15127J = new Rect(iRound6, iRound8, iRound + iRound6, iRound2 + iRound8);
    }

    private void g() {
        int iMax;
        int iMin;
        int iRound;
        CharSequence charSequence = this.f15136i;
        SpannableStringBuilder spannableStringBuilder = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(this.f15136i);
        int i10 = this.f15120C - this.f15118A;
        int i11 = this.f15121D - this.f15119B;
        this.f15133f.setTextSize(this.f15151x);
        int i12 = (int) ((this.f15151x * 0.125f) + 0.5f);
        int i13 = i12 * 2;
        int i14 = i10 - i13;
        float f10 = this.f15144q;
        float f11 = -3.4028235E38f;
        if (f10 != -3.4028235E38f) {
            i14 = (int) (i14 * f10);
        }
        int i15 = i14;
        String str = "SubtitlePainter";
        if (i15 <= 0) {
            p191o0.q.h("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        if (this.f15152y > 0.0f) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) this.f15152y), 0, spannableStringBuilder.length(), 16711680);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        if (this.f15150w == 1) {
            ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ForegroundColorSpan.class);
            int length = foregroundColorSpanArr.length;
            int i16 = 0;
            while (i16 < length) {
                spannableStringBuilder2.removeSpan(foregroundColorSpanArr[i16]);
                i16++;
                f11 = f11;
            }
        }
        float f12 = f11;
        if (Color.alpha(this.f15147t) > 0) {
            int i17 = this.f15150w;
            if (i17 == 0 || i17 == 2) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f15147t), 0, spannableStringBuilder.length(), 16711680);
            } else {
                spannableStringBuilder2.setSpan(new BackgroundColorSpan(this.f15147t), 0, spannableStringBuilder2.length(), 16711680);
            }
        }
        Layout.Alignment alignment = this.f15137j;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        Layout.Alignment alignment2 = alignment;
        StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, this.f15133f, i15, alignment2, this.f15131d, this.f15132e, true);
        this.f15122E = staticLayout;
        int height = staticLayout.getHeight();
        int lineCount = this.f15122E.getLineCount();
        int iMax2 = 0;
        int i18 = 0;
        while (i18 < lineCount) {
            iMax2 = Math.max((int) Math.ceil(this.f15122E.getLineWidth(i18)), iMax2);
            i18++;
            str = str;
        }
        String str2 = str;
        if (this.f15144q == f12 || iMax2 >= i15) {
            i15 = iMax2;
        }
        int i19 = i15 + i13;
        float f13 = this.f15142o;
        if (f13 != f12) {
            int iRound2 = Math.round(i10 * f13);
            int i20 = this.f15118A;
            int i21 = iRound2 + i20;
            int i22 = this.f15143p;
            if (i22 == 1) {
                i21 = ((i21 * 2) - i19) / 2;
            } else if (i22 == 2) {
                i21 -= i19;
            }
            iMax = Math.max(i21, i20);
            iMin = Math.min(i19 + iMax, this.f15120C);
        } else {
            iMax = ((i10 - i19) / 2) + this.f15118A;
            iMin = iMax + i19;
        }
        int i23 = iMin - iMax;
        if (i23 <= 0) {
            p191o0.q.h(str2, "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f14 = this.f15139l;
        if (f14 != f12) {
            if (this.f15140m == 0) {
                iRound = Math.round(i11 * f14) + this.f15119B;
                int i24 = this.f15141n;
                if (i24 == 2) {
                    iRound -= height;
                } else if (i24 == 1) {
                    iRound = ((iRound * 2) - height) / 2;
                }
            } else {
                int lineBottom = this.f15122E.getLineBottom(0) - this.f15122E.getLineTop(0);
                float f15 = this.f15139l;
                if (f15 >= 0.0f) {
                    iRound = Math.round(f15 * lineBottom) + this.f15119B;
                } else {
                    iRound = Math.round((f15 + 1.0f) * lineBottom) + this.f15121D;
                    iRound -= height;
                }
            }
            int i25 = iRound + height;
            int i26 = this.f15121D;
            if (i25 > i26) {
                iRound = i26 - height;
            } else {
                int i27 = this.f15119B;
                if (iRound < i27) {
                    iRound = i27;
                }
            }
        } else {
            iRound = (this.f15121D - height) - ((int) (i11 * this.f15153z));
        }
        this.f15122E = new StaticLayout(spannableStringBuilder, this.f15133f, i23, alignment2, this.f15131d, this.f15132e, true);
        this.f15123F = new StaticLayout(spannableStringBuilder2, this.f15133f, i23, alignment2, this.f15131d, this.f15132e, true);
        this.f15124G = iMax;
        this.f15125H = iRound;
        this.f15126I = i12;
    }

    public void b(p178n0.a aVar, C0705a c0705a, float f10, float f11, float f12, Canvas canvas, int i10, int i11, int i12, int i13) {
        int i14;
        boolean z10 = aVar.f32344d == null;
        if (!z10) {
            i14 = -16777216;
        } else if (TextUtils.isEmpty(aVar.f32341a)) {
            return;
        } else {
            i14 = aVar.f32352l ? aVar.f32353m : c0705a.f1195c;
        }
        if (a(this.f15136i, aVar.f32341a) && N.c(this.f15137j, aVar.f32342b) && this.f15138k == aVar.f32344d && this.f15139l == aVar.f32345e && this.f15140m == aVar.f32346f && N.c(Integer.valueOf(this.f15141n), Integer.valueOf(aVar.f32347g)) && this.f15142o == aVar.f32348h && N.c(Integer.valueOf(this.f15143p), Integer.valueOf(aVar.f32349i)) && this.f15144q == aVar.f32350j && this.f15145r == aVar.f32351k && this.f15146s == c0705a.f1193a && this.f15147t == c0705a.f1194b && this.f15148u == i14 && this.f15150w == c0705a.f1196d && this.f15149v == c0705a.f1197e && N.c(this.f15133f.getTypeface(), c0705a.f1198f) && this.f15151x == f10 && this.f15152y == f11 && this.f15153z == f12 && this.f15118A == i10 && this.f15119B == i11 && this.f15120C == i12 && this.f15121D == i13) {
            d(canvas, z10);
            return;
        }
        this.f15136i = aVar.f32341a;
        this.f15137j = aVar.f32342b;
        this.f15138k = aVar.f32344d;
        this.f15139l = aVar.f32345e;
        this.f15140m = aVar.f32346f;
        this.f15141n = aVar.f32347g;
        this.f15142o = aVar.f32348h;
        this.f15143p = aVar.f32349i;
        this.f15144q = aVar.f32350j;
        this.f15145r = aVar.f32351k;
        this.f15146s = c0705a.f1193a;
        this.f15147t = c0705a.f1194b;
        this.f15148u = i14;
        this.f15150w = c0705a.f1196d;
        this.f15149v = c0705a.f1197e;
        this.f15133f.setTypeface(c0705a.f1198f);
        this.f15151x = f10;
        this.f15152y = f11;
        this.f15153z = f12;
        this.f15118A = i10;
        this.f15119B = i11;
        this.f15120C = i12;
        this.f15121D = i13;
        if (z10) {
            AbstractC2240a.e(this.f15136i);
            g();
        } else {
            AbstractC2240a.e(this.f15138k);
            f();
        }
        d(canvas, z10);
    }
}
