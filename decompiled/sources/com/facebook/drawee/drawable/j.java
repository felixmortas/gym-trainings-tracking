package com.facebook.drawee.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class j extends m {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private static boolean f19438Q = false;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Paint f19439D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Paint f19440E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Bitmap f19441F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private WeakReference f19442G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f19443H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private RectF f19444I;

    public j(Resources resources, Bitmap bitmap, Paint paint, boolean z10) {
        super(new BitmapDrawable(resources, bitmap));
        Paint paint2 = new Paint();
        this.f19439D = paint2;
        Paint paint3 = new Paint(1);
        this.f19440E = paint3;
        this.f19444I = null;
        this.f19441F = bitmap;
        if (paint != null) {
            paint2.set(paint);
        }
        paint2.setFlags(1);
        paint3.setStyle(Paint.Style.STROKE);
        this.f19443H = z10;
    }

    public static boolean n() {
        return f19438Q;
    }

    private void o() {
        Shader shader;
        WeakReference weakReference = this.f19442G;
        if (weakReference == null || weakReference.get() != this.f19441F) {
            this.f19442G = new WeakReference(this.f19441F);
            if (this.f19441F != null) {
                Paint paint = this.f19439D;
                Bitmap bitmap = this.f19441F;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
                this.f19489f = true;
            }
        }
        if (this.f19489f && (shader = this.f19439D.getShader()) != null) {
            shader.setLocalMatrix(this.f19507x);
            this.f19489f = false;
        }
        this.f19439D.setFilterBitmap(i());
    }

    @Override // com.facebook.drawee.drawable.m, com.facebook.drawee.drawable.i
    public void d(boolean z10) {
        this.f19443H = z10;
    }

    @Override // com.facebook.drawee.drawable.m, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (p221q4.b.d()) {
            p221q4.b.a("RoundedBitmapDrawable#draw");
        }
        if (!k()) {
            super.draw(canvas);
            if (p221q4.b.d()) {
                p221q4.b.b();
                return;
            }
            return;
        }
        m();
        l();
        o();
        int iSave = canvas.save();
        canvas.concat(this.f19504u);
        if (this.f19443H || this.f19444I == null) {
            canvas.drawPath(this.f19488e, this.f19439D);
        } else {
            int iSave2 = canvas.save();
            canvas.clipRect(this.f19444I);
            canvas.drawPath(this.f19488e, this.f19439D);
            canvas.restoreToCount(iSave2);
        }
        float f10 = this.f19487d;
        if (f10 > 0.0f) {
            this.f19440E.setStrokeWidth(f10);
            this.f19440E.setColor(C1386e.c(this.f19490g, this.f19439D.getAlpha()));
            canvas.drawPath(this.f19491h, this.f19440E);
        }
        canvas.restoreToCount(iSave);
        if (p221q4.b.d()) {
            p221q4.b.b();
        }
    }

    @Override // com.facebook.drawee.drawable.m
    boolean k() {
        return super.k() && this.f19441F != null;
    }

    @Override // com.facebook.drawee.drawable.m
    protected void m() {
        super.m();
        if (this.f19443H) {
            return;
        }
        if (this.f19444I == null) {
            this.f19444I = new RectF();
        }
        this.f19507x.mapRect(this.f19444I, this.f19497n);
    }

    @Override // com.facebook.drawee.drawable.m, android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        super.setAlpha(i10);
        if (i10 != this.f19439D.getAlpha()) {
            this.f19439D.setAlpha(i10);
            super.setAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.m, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
        this.f19439D.setColorFilter(colorFilter);
    }
}
