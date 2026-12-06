package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends Drawable implements i, C {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private D f19483C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f19484a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    float[] f19494k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    RectF f19499p;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    Matrix f19505v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Matrix f19506w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f19485b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f19486c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected float f19487d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final Path f19488e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f19489f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f19490g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final Path f19491h = new Path();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float[] f19492i = new float[8];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final float[] f19493j = new float[8];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final RectF f19495l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final RectF f19496m = new RectF();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final RectF f19497n = new RectF();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final RectF f19498o = new RectF();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Matrix f19500q = new Matrix();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final Matrix f19501r = new Matrix();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final Matrix f19502s = new Matrix();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final Matrix f19503t = new Matrix();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final Matrix f19504u = new Matrix();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final Matrix f19507x = new Matrix();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f19508y = 0.0f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f19509z = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f19481A = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f19482B = true;

    m(Drawable drawable) {
        this.f19484a = drawable;
    }

    private static Matrix g(Matrix matrix) {
        if (matrix == null) {
            return null;
        }
        return new Matrix(matrix);
    }

    private static boolean j(Matrix matrix, Matrix matrix2) {
        if (matrix == null && matrix2 == null) {
            return true;
        }
        if (matrix == null || matrix2 == null) {
            return false;
        }
        return matrix.equals(matrix2);
    }

    @Override // com.facebook.drawee.drawable.i
    public void a(boolean z10) {
        this.f19485b = z10;
        this.f19482B = true;
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.i
    public void b(float f10) {
        if (this.f19508y != f10) {
            this.f19508y = f10;
            this.f19482B = true;
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.i
    public void c(float f10) {
        p285v3.k.i(f10 >= 0.0f);
        Arrays.fill(this.f19492i, f10);
        this.f19486c = f10 != 0.0f;
        this.f19482B = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void clearColorFilter() {
        this.f19484a.clearColorFilter();
    }

    public void d(boolean z10) {
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (p221q4.b.d()) {
            p221q4.b.a("RoundedDrawable#draw");
        }
        this.f19484a.draw(canvas);
        if (p221q4.b.d()) {
            p221q4.b.b();
        }
    }

    @Override // com.facebook.drawee.drawable.i
    public void e(boolean z10) {
        if (this.f19481A != z10) {
            this.f19481A = z10;
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.i
    public void f(boolean z10) {
        if (this.f19509z != z10) {
            this.f19509z = z10;
            this.f19482B = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f19484a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f19484a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f19484a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f19484a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f19484a.getOpacity();
    }

    @Override // com.facebook.drawee.drawable.i
    public void h(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.f19492i, 0.0f);
            this.f19486c = false;
        } else {
            p285v3.k.c(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.f19492i, 0, 8);
            this.f19486c = false;
            for (int i10 = 0; i10 < 8; i10++) {
                this.f19486c |= fArr[i10] > 0.0f;
            }
        }
        this.f19482B = true;
        invalidateSelf();
    }

    public boolean i() {
        return this.f19481A;
    }

    boolean k() {
        return this.f19485b || this.f19486c || this.f19487d > 0.0f;
    }

    protected void l() {
        float[] fArr;
        if (this.f19482B) {
            this.f19491h.reset();
            RectF rectF = this.f19495l;
            float f10 = this.f19487d;
            rectF.inset(f10 / 2.0f, f10 / 2.0f);
            if (this.f19485b) {
                this.f19491h.addCircle(this.f19495l.centerX(), this.f19495l.centerY(), Math.min(this.f19495l.width(), this.f19495l.height()) / 2.0f, Path.Direction.CW);
            } else {
                int i10 = 0;
                while (true) {
                    fArr = this.f19493j;
                    if (i10 >= fArr.length) {
                        break;
                    }
                    fArr[i10] = (this.f19492i[i10] + this.f19508y) - (this.f19487d / 2.0f);
                    i10++;
                }
                this.f19491h.addRoundRect(this.f19495l, fArr, Path.Direction.CW);
            }
            RectF rectF2 = this.f19495l;
            float f11 = this.f19487d;
            rectF2.inset((-f11) / 2.0f, (-f11) / 2.0f);
            this.f19488e.reset();
            float f12 = this.f19508y + (this.f19509z ? this.f19487d : 0.0f);
            this.f19495l.inset(f12, f12);
            if (this.f19485b) {
                this.f19488e.addCircle(this.f19495l.centerX(), this.f19495l.centerY(), Math.min(this.f19495l.width(), this.f19495l.height()) / 2.0f, Path.Direction.CW);
            } else if (this.f19509z) {
                if (this.f19494k == null) {
                    this.f19494k = new float[8];
                }
                for (int i11 = 0; i11 < this.f19493j.length; i11++) {
                    this.f19494k[i11] = this.f19492i[i11] - this.f19487d;
                }
                this.f19488e.addRoundRect(this.f19495l, this.f19494k, Path.Direction.CW);
            } else {
                this.f19488e.addRoundRect(this.f19495l, this.f19492i, Path.Direction.CW);
            }
            float f13 = -f12;
            this.f19495l.inset(f13, f13);
            this.f19488e.setFillType(Path.FillType.WINDING);
            this.f19482B = false;
        }
    }

    protected void m() {
        Matrix matrix;
        Matrix matrix2;
        D d10 = this.f19483C;
        if (d10 != null) {
            d10.getTransform(this.f19502s);
            this.f19483C.getRootBounds(this.f19495l);
        } else {
            this.f19502s.reset();
            this.f19495l.set(getBounds());
        }
        this.f19497n.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        this.f19498o.set(this.f19484a.getBounds());
        Matrix matrix3 = this.f19500q;
        RectF rectF = this.f19497n;
        RectF rectF2 = this.f19498o;
        Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
        matrix3.setRectToRect(rectF, rectF2, scaleToFit);
        if (this.f19509z) {
            RectF rectF3 = this.f19499p;
            if (rectF3 == null) {
                this.f19499p = new RectF(this.f19495l);
            } else {
                rectF3.set(this.f19495l);
            }
            RectF rectF4 = this.f19499p;
            float f10 = this.f19487d;
            rectF4.inset(f10, f10);
            if (this.f19505v == null) {
                this.f19505v = new Matrix();
            }
            this.f19505v.setRectToRect(this.f19495l, this.f19499p, scaleToFit);
        } else {
            Matrix matrix4 = this.f19505v;
            if (matrix4 != null) {
                matrix4.reset();
            }
        }
        if (!this.f19502s.equals(this.f19503t) || !this.f19500q.equals(this.f19501r) || ((matrix2 = this.f19505v) != null && !j(matrix2, this.f19506w))) {
            this.f19489f = true;
            this.f19502s.invert(this.f19504u);
            this.f19507x.set(this.f19502s);
            if (this.f19509z && (matrix = this.f19505v) != null) {
                this.f19507x.postConcat(matrix);
            }
            this.f19507x.preConcat(this.f19500q);
            this.f19503t.set(this.f19502s);
            this.f19501r.set(this.f19500q);
            if (this.f19509z) {
                Matrix matrix5 = this.f19506w;
                if (matrix5 == null) {
                    this.f19506w = g(this.f19505v);
                } else {
                    matrix5.set(this.f19505v);
                }
            } else {
                Matrix matrix6 = this.f19506w;
                if (matrix6 != null) {
                    matrix6.reset();
                }
            }
        }
        if (this.f19495l.equals(this.f19496m)) {
            return;
        }
        this.f19482B = true;
        this.f19496m.set(this.f19495l);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f19484a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f19484a.setAlpha(i10);
    }

    @Override // com.facebook.drawee.drawable.i
    public void setBorder(int i10, float f10) {
        if (this.f19490g == i10 && this.f19487d == f10) {
            return;
        }
        this.f19490g = i10;
        this.f19487d = f10;
        this.f19482B = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(int i10, PorterDuff.Mode mode) {
        this.f19484a.setColorFilter(i10, mode);
    }

    @Override // com.facebook.drawee.drawable.C
    public void setTransformCallback(D d10) {
        this.f19483C = d10;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f19484a.setColorFilter(colorFilter);
    }
}
