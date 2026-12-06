package com.BV.LinearGradient;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.PixelUtil;

/* JADX INFO: loaded from: classes.dex */
public class b extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f17256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Path f17257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RectF f17258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LinearGradient f17259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f17260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f17261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f17262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int[] f17263h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f17264i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float[] f17265j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f17266k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int[] f17267l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float[] f17268m;

    public b(Context context) {
        super(context);
        this.f17256a = new Paint(1);
        this.f17261f = new float[]{0.0f, 0.0f};
        this.f17262g = new float[]{0.0f, 1.0f};
        this.f17264i = false;
        this.f17265j = new float[]{0.5f, 0.5f};
        this.f17266k = 45.0f;
        this.f17267l = new int[]{0, 0};
        this.f17268m = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    private void a() {
        float[] fArr;
        float[] fArr2;
        int[] iArr = this.f17263h;
        if (iArr != null) {
            float[] fArr3 = this.f17260e;
            if (fArr3 == null || iArr.length == fArr3.length) {
                if (!this.f17264i || this.f17265j == null) {
                    float[] fArr4 = this.f17261f;
                    float f10 = fArr4[0];
                    int[] iArr2 = this.f17267l;
                    int i10 = iArr2[0];
                    float f11 = fArr4[1];
                    int i11 = iArr2[1];
                    fArr = new float[]{f10 * i10, f11 * i11};
                    float[] fArr5 = this.f17262g;
                    fArr2 = new float[]{fArr5[0] * i10, fArr5[1] * i11};
                } else {
                    float[] fArrB = b(90.0f - this.f17266k, this.f17267l);
                    float[] fArr6 = this.f17265j;
                    float f12 = fArr6[0];
                    int[] iArr3 = this.f17267l;
                    float[] fArr7 = {f12 * iArr3[0], fArr6[1] * iArr3[1]};
                    fArr = new float[]{fArr7[0] + fArrB[0], fArr7[1] - fArrB[1]};
                    fArr2 = new float[]{fArr7[0] - fArrB[0], fArr7[1] + fArrB[1]};
                }
                LinearGradient linearGradient = new LinearGradient(fArr[0], fArr[1], fArr2[0], fArr2[1], this.f17263h, this.f17260e, Shader.TileMode.CLAMP);
                this.f17259d = linearGradient;
                this.f17256a.setShader(linearGradient);
                invalidate();
            }
        }
    }

    private static float[] b(float f10, int[] iArr) {
        float f11 = f10 % 360.0f;
        if (f11 < 0.0f) {
            f11 += 360.0f;
        }
        if (f11 % 90.0f == 0.0f) {
            return c(f11, iArr);
        }
        float fTan = (float) Math.tan((((double) f11) * 3.141592653589793d) / 180.0d);
        float f12 = (-1.0f) / fTan;
        float[] fArrD = d(f11, iArr);
        float f13 = (fArrD[1] - (fArrD[0] * f12)) / (fTan - f12);
        return new float[]{f13, fTan * f13};
    }

    private static float[] c(float f10, int[] iArr) {
        float f11 = iArr[0] / 2.0f;
        float f12 = iArr[1] / 2.0f;
        if (f10 == 0.0f) {
            return new float[]{-f11, 0.0f};
        }
        if (f10 == 90.0f) {
            return new float[]{0.0f, -f12};
        }
        return f10 == 180.0f ? new float[]{f11, 0.0f} : new float[]{0.0f, f12};
    }

    private static float[] d(float f10, int[] iArr) {
        float f11 = iArr[0] / 2.0f;
        float f12 = iArr[1] / 2.0f;
        if (f10 < 90.0f) {
            return new float[]{-f11, -f12};
        }
        if (f10 < 180.0f) {
            return new float[]{f11, -f12};
        }
        return f10 < 270.0f ? new float[]{f11, f12} : new float[]{-f11, f12};
    }

    private void e() {
        if (this.f17257b == null) {
            this.f17257b = new Path();
            this.f17258c = new RectF();
        }
        this.f17257b.reset();
        RectF rectF = this.f17258c;
        int[] iArr = this.f17267l;
        rectF.set(0.0f, 0.0f, iArr[0], iArr[1]);
        this.f17257b.addRoundRect(this.f17258c, this.f17268m, Path.Direction.CW);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Path path = this.f17257b;
        if (path == null) {
            canvas.drawPaint(this.f17256a);
        } else {
            canvas.drawPath(path, this.f17256a);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        this.f17267l = new int[]{i10, i11};
        e();
        a();
    }

    public void setAngle(float f10) {
        this.f17266k = f10;
        a();
    }

    public void setAngleCenter(ReadableArray readableArray) {
        this.f17265j = new float[]{(float) readableArray.getDouble(0), (float) readableArray.getDouble(1)};
        a();
    }

    public void setBorderRadii(ReadableArray readableArray) {
        int size = readableArray.size();
        float[] fArr = new float[size];
        for (int i10 = 0; i10 < size; i10++) {
            fArr[i10] = PixelUtil.toPixelFromDIP((float) readableArray.getDouble(i10));
        }
        this.f17268m = fArr;
        e();
        a();
    }

    public void setColors(ReadableArray readableArray) {
        int size = readableArray.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = readableArray.getType(i10) == ReadableType.Map ? ColorPropConverter.getColor(readableArray.getMap(i10), getContext()).intValue() : readableArray.getInt(i10);
        }
        this.f17263h = iArr;
        a();
    }

    public void setEndPoint(ReadableArray readableArray) {
        this.f17262g = new float[]{(float) readableArray.getDouble(0), (float) readableArray.getDouble(1)};
        a();
    }

    public void setLocations(ReadableArray readableArray) {
        int size = readableArray.size();
        float[] fArr = new float[size];
        for (int i10 = 0; i10 < size; i10++) {
            fArr[i10] = (float) readableArray.getDouble(i10);
        }
        this.f17260e = fArr;
        a();
    }

    public void setStartPoint(ReadableArray readableArray) {
        this.f17261f = new float[]{(float) readableArray.getDouble(0), (float) readableArray.getDouble(1)};
        a();
    }

    public void setUseAngle(boolean z10) {
        this.f17264i = z10;
        a();
    }
}
