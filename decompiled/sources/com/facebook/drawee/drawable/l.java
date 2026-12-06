package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class l extends g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b f19460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f19461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RectF f19462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Matrix f19463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float[] f19464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final float[] f19465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Paint f19466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f19467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f19468i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f19469j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f19470k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f19471l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f19472m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f19473n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Path f19474o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Path f19475p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final RectF f19476q;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19477a;

        static {
            int[] iArr = new int[b.values().length];
            f19477a = iArr;
            try {
                iArr[b.CLIPPING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19477a[b.OVERLAY_COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum b {
        OVERLAY_COLOR,
        CLIPPING
    }

    public l(Drawable drawable) {
        super((Drawable) p285v3.k.g(drawable));
        this.f19460a = b.OVERLAY_COLOR;
        this.f19461b = new RectF();
        this.f19464e = new float[8];
        this.f19465f = new float[8];
        this.f19466g = new Paint(1);
        this.f19467h = false;
        this.f19468i = 0.0f;
        this.f19469j = 0;
        this.f19470k = 0;
        this.f19471l = 0.0f;
        this.f19472m = false;
        this.f19473n = false;
        this.f19474o = new Path();
        this.f19475p = new Path();
        this.f19476q = new RectF();
    }

    private void k() {
        float[] fArr;
        this.f19474o.reset();
        this.f19475p.reset();
        this.f19476q.set(getBounds());
        RectF rectF = this.f19476q;
        float f10 = this.f19471l;
        rectF.inset(f10, f10);
        if (this.f19460a == b.OVERLAY_COLOR) {
            this.f19474o.addRect(this.f19476q, Path.Direction.CW);
        }
        if (this.f19467h) {
            this.f19474o.addCircle(this.f19476q.centerX(), this.f19476q.centerY(), Math.min(this.f19476q.width(), this.f19476q.height()) / 2.0f, Path.Direction.CW);
        } else {
            this.f19474o.addRoundRect(this.f19476q, this.f19464e, Path.Direction.CW);
        }
        RectF rectF2 = this.f19476q;
        float f11 = this.f19471l;
        rectF2.inset(-f11, -f11);
        RectF rectF3 = this.f19476q;
        float f12 = this.f19468i;
        rectF3.inset(f12 / 2.0f, f12 / 2.0f);
        if (this.f19467h) {
            this.f19475p.addCircle(this.f19476q.centerX(), this.f19476q.centerY(), Math.min(this.f19476q.width(), this.f19476q.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i10 = 0;
            while (true) {
                fArr = this.f19465f;
                if (i10 >= fArr.length) {
                    break;
                }
                fArr[i10] = (this.f19464e[i10] + this.f19471l) - (this.f19468i / 2.0f);
                i10++;
            }
            this.f19475p.addRoundRect(this.f19476q, fArr, Path.Direction.CW);
        }
        RectF rectF4 = this.f19476q;
        float f13 = this.f19468i;
        rectF4.inset((-f13) / 2.0f, (-f13) / 2.0f);
    }

    @Override // com.facebook.drawee.drawable.i
    public void a(boolean z10) {
        this.f19467h = z10;
        k();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.i
    public void b(float f10) {
        this.f19471l = f10;
        k();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.i
    public void c(float f10) {
        Arrays.fill(this.f19464e, f10);
        k();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.i
    public void d(boolean z10) {
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f19461b.set(getBounds());
        int i10 = a.f19477a[this.f19460a.ordinal()];
        if (i10 == 1) {
            int iSave = canvas.save();
            canvas.clipPath(this.f19474o);
            super.draw(canvas);
            canvas.restoreToCount(iSave);
        } else if (i10 == 2) {
            if (this.f19472m) {
                RectF rectF = this.f19462c;
                if (rectF == null) {
                    this.f19462c = new RectF(this.f19461b);
                    this.f19463d = new Matrix();
                } else {
                    rectF.set(this.f19461b);
                }
                RectF rectF2 = this.f19462c;
                float f10 = this.f19468i;
                rectF2.inset(f10, f10);
                Matrix matrix = this.f19463d;
                if (matrix != null) {
                    matrix.setRectToRect(this.f19461b, this.f19462c, Matrix.ScaleToFit.FILL);
                }
                int iSave2 = canvas.save();
                canvas.clipRect(this.f19461b);
                canvas.concat(this.f19463d);
                super.draw(canvas);
                canvas.restoreToCount(iSave2);
            } else {
                super.draw(canvas);
            }
            this.f19466g.setStyle(Paint.Style.FILL);
            this.f19466g.setColor(this.f19470k);
            this.f19466g.setStrokeWidth(0.0f);
            this.f19466g.setFilterBitmap(i());
            this.f19474o.setFillType(Path.FillType.EVEN_ODD);
            canvas.drawPath(this.f19474o, this.f19466g);
            if (this.f19467h) {
                float fWidth = ((this.f19461b.width() - this.f19461b.height()) + this.f19468i) / 2.0f;
                float fHeight = ((this.f19461b.height() - this.f19461b.width()) + this.f19468i) / 2.0f;
                if (fWidth > 0.0f) {
                    RectF rectF3 = this.f19461b;
                    float f11 = rectF3.left;
                    canvas.drawRect(f11, rectF3.top, f11 + fWidth, rectF3.bottom, this.f19466g);
                    RectF rectF4 = this.f19461b;
                    float f12 = rectF4.right;
                    canvas.drawRect(f12 - fWidth, rectF4.top, f12, rectF4.bottom, this.f19466g);
                }
                if (fHeight > 0.0f) {
                    RectF rectF5 = this.f19461b;
                    float f13 = rectF5.left;
                    float f14 = rectF5.top;
                    canvas.drawRect(f13, f14, rectF5.right, f14 + fHeight, this.f19466g);
                    RectF rectF6 = this.f19461b;
                    float f15 = rectF6.left;
                    float f16 = rectF6.bottom;
                    canvas.drawRect(f15, f16 - fHeight, rectF6.right, f16, this.f19466g);
                }
            }
        }
        if (this.f19469j != 0) {
            this.f19466g.setStyle(Paint.Style.STROKE);
            this.f19466g.setColor(this.f19469j);
            this.f19466g.setStrokeWidth(this.f19468i);
            this.f19474o.setFillType(Path.FillType.EVEN_ODD);
            canvas.drawPath(this.f19475p, this.f19466g);
        }
    }

    @Override // com.facebook.drawee.drawable.i
    public void e(boolean z10) {
        if (this.f19473n != z10) {
            this.f19473n = z10;
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.i
    public void f(boolean z10) {
        this.f19472m = z10;
        k();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.i
    public void h(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.f19464e, 0.0f);
        } else {
            p285v3.k.c(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.f19464e, 0, 8);
        }
        k();
        invalidateSelf();
    }

    public boolean i() {
        return this.f19473n;
    }

    public void j(int i10) {
        this.f19470k = i10;
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        k();
    }

    @Override // com.facebook.drawee.drawable.i
    public void setBorder(int i10, float f10) {
        this.f19469j = i10;
        this.f19468i = f10;
        k();
        invalidateSelf();
    }
}
