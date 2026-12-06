package com.yalantis.ucrop.view;

import M9.h;
import N9.d;
import Q9.g;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.react.views.text.internal.span.SetSpanOperation;

/* JADX INFO: loaded from: classes2.dex */
public class OverlayView extends View {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private d f27220A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f27221B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RectF f27222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f27223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f27224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f27225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected float[] f27226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected float[] f27227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f27228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f27229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f27230i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float[] f27231j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f27232k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f27233l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f27234m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f27235n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Path f27236o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Paint f27237p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Paint f27238q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Paint f27239r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Paint f27240s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f27241t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f27242u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f27243v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f27244w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f27245x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f27246y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f27247z;

    public OverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int c(float f10, float f11) {
        double d10 = this.f27245x;
        int i10 = -1;
        for (int i11 = 0; i11 < 8; i11 += 2) {
            double dSqrt = Math.sqrt(Math.pow(f10 - this.f27226e[i11], 2.0d) + Math.pow(f11 - this.f27226e[i11 + 1], 2.0d));
            if (dSqrt < d10) {
                i10 = i11 / 2;
                d10 = dSqrt;
            }
        }
        if (this.f27241t == 1 && i10 < 0 && this.f27222a.contains(f10, f11)) {
            return 4;
        }
        return i10;
    }

    private void e(TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(h.f4860k, getResources().getDimensionPixelSize(M9.b.f4800a));
        int color = typedArray.getColor(h.f4859j, getResources().getColor(M9.a.f4790c));
        this.f27239r.setStrokeWidth(dimensionPixelSize);
        this.f27239r.setColor(color);
        Paint paint = this.f27239r;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.f27240s.setStrokeWidth(dimensionPixelSize * 3);
        this.f27240s.setColor(color);
        this.f27240s.setStyle(style);
    }

    private void f(TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(h.f4864o, getResources().getDimensionPixelSize(M9.b.f4801b));
        int color = typedArray.getColor(h.f4861l, getResources().getColor(M9.a.f4791d));
        this.f27238q.setStrokeWidth(dimensionPixelSize);
        this.f27238q.setColor(color);
        this.f27228g = typedArray.getInt(h.f4863n, 2);
        this.f27229h = typedArray.getInt(h.f4862m, 2);
    }

    private void i(float f10, float f11) {
        this.f27223b.set(this.f27222a);
        int i10 = this.f27244w;
        if (i10 == 0) {
            RectF rectF = this.f27223b;
            RectF rectF2 = this.f27222a;
            rectF.set(f10, f11, rectF2.right, rectF2.bottom);
        } else if (i10 == 1) {
            RectF rectF3 = this.f27223b;
            RectF rectF4 = this.f27222a;
            rectF3.set(rectF4.left, f11, f10, rectF4.bottom);
        } else if (i10 == 2) {
            RectF rectF5 = this.f27223b;
            RectF rectF6 = this.f27222a;
            rectF5.set(rectF6.left, rectF6.top, f10, f11);
        } else if (i10 == 3) {
            RectF rectF7 = this.f27223b;
            RectF rectF8 = this.f27222a;
            rectF7.set(f10, rectF8.top, rectF8.right, f11);
        } else if (i10 == 4) {
            this.f27223b.offset(f10 - this.f27242u, f11 - this.f27243v);
            if (this.f27223b.left <= getLeft() || this.f27223b.top <= getTop() || this.f27223b.right >= getRight() || this.f27223b.bottom >= getBottom()) {
                return;
            }
            this.f27222a.set(this.f27223b);
            j();
            postInvalidate();
            return;
        }
        boolean z10 = this.f27223b.height() >= ((float) this.f27246y);
        boolean z11 = this.f27223b.width() >= ((float) this.f27246y);
        RectF rectF9 = this.f27222a;
        rectF9.set(z11 ? this.f27223b.left : rectF9.left, z10 ? this.f27223b.top : rectF9.top, z11 ? this.f27223b.right : rectF9.right, z10 ? this.f27223b.bottom : rectF9.bottom);
        if (z10 || z11) {
            j();
            postInvalidate();
        }
    }

    private void j() {
        this.f27226e = g.b(this.f27222a);
        this.f27227f = g.a(this.f27222a);
        this.f27231j = null;
        this.f27236o.reset();
        this.f27236o.addCircle(this.f27222a.centerX(), this.f27222a.centerY(), Math.min(this.f27222a.width(), this.f27222a.height()) / 2.0f, Path.Direction.CW);
    }

    protected void a(Canvas canvas) {
        if (this.f27233l) {
            if (this.f27231j == null && !this.f27222a.isEmpty()) {
                this.f27231j = new float[(this.f27228g * 4) + (this.f27229h * 4)];
                int i10 = 0;
                for (int i11 = 0; i11 < this.f27228g; i11++) {
                    float[] fArr = this.f27231j;
                    RectF rectF = this.f27222a;
                    fArr[i10] = rectF.left;
                    float f10 = i11 + 1.0f;
                    float fHeight = rectF.height() * (f10 / (this.f27228g + 1));
                    RectF rectF2 = this.f27222a;
                    fArr[i10 + 1] = fHeight + rectF2.top;
                    float[] fArr2 = this.f27231j;
                    int i12 = i10 + 3;
                    fArr2[i10 + 2] = rectF2.right;
                    i10 += 4;
                    fArr2[i12] = (rectF2.height() * (f10 / (this.f27228g + 1))) + this.f27222a.top;
                }
                for (int i13 = 0; i13 < this.f27229h; i13++) {
                    float[] fArr3 = this.f27231j;
                    float f11 = i13 + 1.0f;
                    float fWidth = this.f27222a.width() * (f11 / (this.f27229h + 1));
                    RectF rectF3 = this.f27222a;
                    fArr3[i10] = fWidth + rectF3.left;
                    float[] fArr4 = this.f27231j;
                    fArr4[i10 + 1] = rectF3.top;
                    int i14 = i10 + 3;
                    float fWidth2 = rectF3.width() * (f11 / (this.f27229h + 1));
                    RectF rectF4 = this.f27222a;
                    fArr4[i10 + 2] = fWidth2 + rectF4.left;
                    i10 += 4;
                    this.f27231j[i14] = rectF4.bottom;
                }
            }
            float[] fArr5 = this.f27231j;
            if (fArr5 != null) {
                canvas.drawLines(fArr5, this.f27238q);
            }
        }
        if (this.f27232k) {
            canvas.drawRect(this.f27222a, this.f27239r);
        }
        if (this.f27241t != 0) {
            canvas.save();
            this.f27223b.set(this.f27222a);
            RectF rectF5 = this.f27223b;
            int i15 = this.f27247z;
            rectF5.inset(i15, -i15);
            RectF rectF6 = this.f27223b;
            Region.Op op = Region.Op.DIFFERENCE;
            canvas.clipRect(rectF6, op);
            this.f27223b.set(this.f27222a);
            RectF rectF7 = this.f27223b;
            int i16 = this.f27247z;
            rectF7.inset(-i16, i16);
            canvas.clipRect(this.f27223b, op);
            canvas.drawRect(this.f27222a, this.f27240s);
            canvas.restore();
        }
    }

    protected void b(Canvas canvas) {
        canvas.save();
        if (this.f27234m) {
            canvas.clipPath(this.f27236o, Region.Op.DIFFERENCE);
        } else {
            canvas.clipRect(this.f27222a, Region.Op.DIFFERENCE);
        }
        canvas.drawColor(this.f27235n);
        canvas.restore();
        if (this.f27234m) {
            canvas.drawCircle(this.f27222a.centerX(), this.f27222a.centerY(), Math.min(this.f27222a.width(), this.f27222a.height()) / 2.0f, this.f27237p);
        }
    }

    protected void d() {
    }

    protected void g(TypedArray typedArray) {
        this.f27234m = typedArray.getBoolean(h.f4857h, false);
        int color = typedArray.getColor(h.f4858i, getResources().getColor(M9.a.f4792e));
        this.f27235n = color;
        this.f27237p.setColor(color);
        this.f27237p.setStyle(Paint.Style.STROKE);
        this.f27237p.setStrokeWidth(1.0f);
        e(typedArray);
        this.f27232k = typedArray.getBoolean(h.f4865p, true);
        f(typedArray);
        this.f27233l = typedArray.getBoolean(h.f4866q, true);
    }

    public RectF getCropViewRect() {
        return this.f27222a;
    }

    public int getFreestyleCropMode() {
        return this.f27241t;
    }

    public d getOverlayViewChangeListener() {
        return this.f27220A;
    }

    public void h() {
        int i10 = this.f27224c;
        float f10 = this.f27230i;
        int i11 = (int) (i10 / f10);
        int i12 = this.f27225d;
        if (i11 > i12) {
            int i13 = (int) (i12 * f10);
            int i14 = (i10 - i13) / 2;
            this.f27222a.set(getPaddingLeft() + i14, getPaddingTop(), getPaddingLeft() + i13 + i14, getPaddingTop() + this.f27225d);
        } else {
            int i15 = (i12 - i11) / 2;
            this.f27222a.set(getPaddingLeft(), getPaddingTop() + i15, getPaddingLeft() + this.f27224c, getPaddingTop() + i11 + i15);
        }
        d dVar = this.f27220A;
        if (dVar != null) {
            dVar.a(this.f27222a);
        }
        j();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        b(canvas);
        a(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            this.f27224c = width - paddingLeft;
            this.f27225d = height - paddingTop;
            if (this.f27221B) {
                this.f27221B = false;
                setTargetAspectRatio(this.f27230i);
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f27222a.isEmpty() && this.f27241t != 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            if ((motionEvent.getAction() & SetSpanOperation.SPAN_MAX_PRIORITY) == 0) {
                int iC = c(x10, y10);
                this.f27244w = iC;
                boolean z10 = iC != -1;
                if (!z10) {
                    this.f27242u = -1.0f;
                    this.f27243v = -1.0f;
                    return z10;
                }
                if (this.f27242u < 0.0f) {
                    this.f27242u = x10;
                    this.f27243v = y10;
                }
                return z10;
            }
            if ((motionEvent.getAction() & SetSpanOperation.SPAN_MAX_PRIORITY) == 2 && motionEvent.getPointerCount() == 1 && this.f27244w != -1) {
                float fMin = Math.min(Math.max(x10, getPaddingLeft()), getWidth() - getPaddingRight());
                float fMin2 = Math.min(Math.max(y10, getPaddingTop()), getHeight() - getPaddingBottom());
                i(fMin, fMin2);
                this.f27242u = fMin;
                this.f27243v = fMin2;
                return true;
            }
            if ((motionEvent.getAction() & SetSpanOperation.SPAN_MAX_PRIORITY) == 1) {
                this.f27242u = -1.0f;
                this.f27243v = -1.0f;
                this.f27244w = -1;
                d dVar = this.f27220A;
                if (dVar != null) {
                    dVar.a(this.f27222a);
                }
            }
        }
        return false;
    }

    public void setCircleDimmedLayer(boolean z10) {
        this.f27234m = z10;
    }

    public void setCropFrameColor(int i10) {
        this.f27239r.setColor(i10);
    }

    public void setCropFrameStrokeWidth(int i10) {
        this.f27239r.setStrokeWidth(i10);
    }

    public void setCropGridColor(int i10) {
        this.f27238q.setColor(i10);
    }

    public void setCropGridColumnCount(int i10) {
        this.f27229h = i10;
        this.f27231j = null;
    }

    public void setCropGridCornerColor(int i10) {
        this.f27240s.setColor(i10);
    }

    public void setCropGridRowCount(int i10) {
        this.f27228g = i10;
        this.f27231j = null;
    }

    public void setCropGridStrokeWidth(int i10) {
        this.f27238q.setStrokeWidth(i10);
    }

    public void setDimmedColor(int i10) {
        this.f27235n = i10;
    }

    @Deprecated
    public void setFreestyleCropEnabled(boolean z10) {
        this.f27241t = z10 ? 1 : 0;
    }

    public void setFreestyleCropMode(int i10) {
        this.f27241t = i10;
        postInvalidate();
    }

    public void setOverlayViewChangeListener(d dVar) {
        this.f27220A = dVar;
    }

    public void setShowCropFrame(boolean z10) {
        this.f27232k = z10;
    }

    public void setShowCropGrid(boolean z10) {
        this.f27233l = z10;
    }

    public void setTargetAspectRatio(float f10) {
        this.f27230i = f10;
        if (this.f27224c <= 0) {
            this.f27221B = true;
        } else {
            h();
            postInvalidate();
        }
    }

    public OverlayView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f27222a = new RectF();
        this.f27223b = new RectF();
        this.f27231j = null;
        this.f27236o = new Path();
        this.f27237p = new Paint(1);
        this.f27238q = new Paint(1);
        this.f27239r = new Paint(1);
        this.f27240s = new Paint(1);
        this.f27241t = 0;
        this.f27242u = -1.0f;
        this.f27243v = -1.0f;
        this.f27244w = -1;
        this.f27245x = getResources().getDimensionPixelSize(M9.b.f4803d);
        this.f27246y = getResources().getDimensionPixelSize(M9.b.f4804e);
        this.f27247z = getResources().getDimensionPixelSize(M9.b.f4802c);
        d();
    }
}
