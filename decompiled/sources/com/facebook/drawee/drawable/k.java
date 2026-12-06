package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class k extends Drawable implements i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float[] f19447c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f19445a = new float[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final float[] f19446b = new float[8];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Paint f19448d = new Paint(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f19449e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f19450f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f19451g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f19452h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f19453i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f19454j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Path f19455k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final Path f19456l = new Path();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f19457m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final RectF f19458n = new RectF();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f19459o = SetSpanOperation.SPAN_MAX_PRIORITY;

    public k(int i10) {
        j(i10);
    }

    public static k g(ColorDrawable colorDrawable) {
        return new k(colorDrawable.getColor());
    }

    private void k() {
        float[] fArr;
        float[] fArr2;
        this.f19455k.reset();
        this.f19456l.reset();
        this.f19458n.set(getBounds());
        RectF rectF = this.f19458n;
        float f10 = this.f19450f;
        rectF.inset(f10 / 2.0f, f10 / 2.0f);
        int i10 = 0;
        if (this.f19449e) {
            this.f19456l.addCircle(this.f19458n.centerX(), this.f19458n.centerY(), Math.min(this.f19458n.width(), this.f19458n.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i11 = 0;
            while (true) {
                fArr = this.f19446b;
                if (i11 >= fArr.length) {
                    break;
                }
                fArr[i11] = (this.f19445a[i11] + this.f19451g) - (this.f19450f / 2.0f);
                i11++;
            }
            this.f19456l.addRoundRect(this.f19458n, fArr, Path.Direction.CW);
        }
        RectF rectF2 = this.f19458n;
        float f11 = this.f19450f;
        rectF2.inset((-f11) / 2.0f, (-f11) / 2.0f);
        float f12 = this.f19451g + (this.f19453i ? this.f19450f : 0.0f);
        this.f19458n.inset(f12, f12);
        if (this.f19449e) {
            this.f19455k.addCircle(this.f19458n.centerX(), this.f19458n.centerY(), Math.min(this.f19458n.width(), this.f19458n.height()) / 2.0f, Path.Direction.CW);
        } else if (this.f19453i) {
            if (this.f19447c == null) {
                this.f19447c = new float[8];
            }
            while (true) {
                fArr2 = this.f19447c;
                if (i10 >= fArr2.length) {
                    break;
                }
                fArr2[i10] = this.f19445a[i10] - this.f19450f;
                i10++;
            }
            this.f19455k.addRoundRect(this.f19458n, fArr2, Path.Direction.CW);
        } else {
            this.f19455k.addRoundRect(this.f19458n, this.f19445a, Path.Direction.CW);
        }
        float f13 = -f12;
        this.f19458n.inset(f13, f13);
    }

    @Override // com.facebook.drawee.drawable.i
    public void a(boolean z10) {
        this.f19449e = z10;
        k();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.i
    public void b(float f10) {
        if (this.f19451g != f10) {
            this.f19451g = f10;
            k();
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.i
    public void c(float f10) {
        p285v3.k.c(f10 >= 0.0f, "radius should be non negative");
        Arrays.fill(this.f19445a, f10);
        k();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.i
    public void d(boolean z10) {
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f19448d.setColor(C1386e.c(this.f19457m, this.f19459o));
        this.f19448d.setStyle(Paint.Style.FILL);
        this.f19448d.setFilterBitmap(i());
        canvas.drawPath(this.f19455k, this.f19448d);
        if (this.f19450f != 0.0f) {
            this.f19448d.setColor(C1386e.c(this.f19452h, this.f19459o));
            this.f19448d.setStyle(Paint.Style.STROKE);
            this.f19448d.setStrokeWidth(this.f19450f);
            canvas.drawPath(this.f19456l, this.f19448d);
        }
    }

    @Override // com.facebook.drawee.drawable.i
    public void e(boolean z10) {
        if (this.f19454j != z10) {
            this.f19454j = z10;
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.i
    public void f(boolean z10) {
        if (this.f19453i != z10) {
            this.f19453i = z10;
            k();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f19459o;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return C1386e.b(C1386e.c(this.f19457m, this.f19459o));
    }

    @Override // com.facebook.drawee.drawable.i
    public void h(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.f19445a, 0.0f);
        } else {
            p285v3.k.c(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.f19445a, 0, 8);
        }
        k();
        invalidateSelf();
    }

    public boolean i() {
        return this.f19454j;
    }

    public void j(int i10) {
        if (this.f19457m != i10) {
            this.f19457m = i10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        k();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (i10 != this.f19459o) {
            this.f19459o = i10;
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.i
    public void setBorder(int i10, float f10) {
        if (this.f19452h != i10) {
            this.f19452h = i10;
            invalidateSelf();
        }
        if (this.f19450f != f10) {
            this.f19450f = f10;
            k();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
