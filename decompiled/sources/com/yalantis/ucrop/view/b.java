package com.yalantis.ucrop.view;

import O9.c;
import Q9.d;
import Q9.g;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final float[] f27281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final float[] f27282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f27283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Matrix f27284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f27285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f27286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected InterfaceC0516b f27287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float[] f27288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float[] f27289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected boolean f27290j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected boolean f27291k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f27292l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f27293m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f27294n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private c f27295o;

    class a implements N9.b {
        a() {
        }

        @Override // N9.b
        public void a(Bitmap bitmap, c cVar, String str, String str2) {
            b.this.f27293m = str;
            b.this.f27294n = str2;
            b.this.f27295o = cVar;
            b bVar = b.this;
            bVar.f27290j = true;
            bVar.setImageBitmap(bitmap);
        }

        @Override // N9.b
        public void onFailure(Exception exc) {
            Log.e("TransformImageView", "onFailure: setImageUri", exc);
            InterfaceC0516b interfaceC0516b = b.this.f27287g;
            if (interfaceC0516b != null) {
                interfaceC0516b.b(exc);
            }
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.view.b$b, reason: collision with other inner class name */
    public interface InterfaceC0516b {
        void a();

        void b(Exception exc);

        void c(float f10);

        void d(float f10);
    }

    public b(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f27281a = new float[8];
        this.f27282b = new float[2];
        this.f27283c = new float[9];
        this.f27284d = new Matrix();
        this.f27290j = false;
        this.f27291k = false;
        this.f27292l = 0;
        i();
    }

    private void o() {
        this.f27284d.mapPoints(this.f27281a, this.f27288h);
        this.f27284d.mapPoints(this.f27282b, this.f27289i);
    }

    public float f(Matrix matrix) {
        return (float) (-(Math.atan2(h(matrix, 1), h(matrix, 0)) * 57.29577951308232d));
    }

    public float g(Matrix matrix) {
        return (float) Math.sqrt(Math.pow(h(matrix, 0), 2.0d) + Math.pow(h(matrix, 3), 2.0d));
    }

    public float getCurrentAngle() {
        return f(this.f27284d);
    }

    public float getCurrentScale() {
        return g(this.f27284d);
    }

    public c getExifInfo() {
        return this.f27295o;
    }

    public String getImageInputPath() {
        return this.f27293m;
    }

    public String getImageOutputPath() {
        return this.f27294n;
    }

    public int getMaxBitmapSize() {
        if (this.f27292l <= 0) {
            this.f27292l = Q9.a.b(getContext());
        }
        return this.f27292l;
    }

    public Bitmap getViewBitmap() {
        if (getDrawable() == null || !(getDrawable() instanceof d)) {
            return null;
        }
        return ((d) getDrawable()).a();
    }

    protected float h(Matrix matrix, int i10) {
        matrix.getValues(this.f27283c);
        return this.f27283c[i10];
    }

    protected void i() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    protected void j() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        Log.d("TransformImageView", String.format("Image size: [%d:%d]", Integer.valueOf((int) intrinsicWidth), Integer.valueOf((int) intrinsicHeight)));
        RectF rectF = new RectF(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
        this.f27288h = g.b(rectF);
        this.f27289i = g.a(rectF);
        this.f27291k = true;
        InterfaceC0516b interfaceC0516b = this.f27287g;
        if (interfaceC0516b != null) {
            interfaceC0516b.a();
        }
    }

    public void k(float f10, float f11, float f12) {
        if (f10 != 0.0f) {
            this.f27284d.postRotate(f10, f11, f12);
            setImageMatrix(this.f27284d);
            InterfaceC0516b interfaceC0516b = this.f27287g;
            if (interfaceC0516b != null) {
                interfaceC0516b.d(f(this.f27284d));
            }
        }
    }

    public void l(float f10, float f11, float f12) {
        if (f10 != 0.0f) {
            this.f27284d.postScale(f10, f10, f11, f12);
            setImageMatrix(this.f27284d);
            InterfaceC0516b interfaceC0516b = this.f27287g;
            if (interfaceC0516b != null) {
                interfaceC0516b.c(g(this.f27284d));
            }
        }
    }

    public void m(float f10, float f11) {
        if (f10 == 0.0f && f11 == 0.0f) {
            return;
        }
        this.f27284d.postTranslate(f10, f11);
        setImageMatrix(this.f27284d);
    }

    public void n(Uri uri, Uri uri2) {
        int maxBitmapSize = getMaxBitmapSize();
        Q9.a.d(getContext(), uri, uri2, maxBitmapSize, maxBitmapSize, new a());
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10 || (this.f27290j && !this.f27291k)) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            this.f27285e = width - paddingLeft;
            this.f27286f = height - paddingTop;
            j();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageDrawable(new d(bitmap));
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        super.setImageMatrix(matrix);
        this.f27284d.set(matrix);
        o();
    }

    public void setMaxBitmapSize(int i10) {
        this.f27292l = i10;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        } else {
            Log.w("TransformImageView", "Invalid ScaleType. Only ScaleType.MATRIX can be used");
        }
    }

    public void setTransformImageListener(InterfaceC0516b interfaceC0516b) {
        this.f27287g = interfaceC0516b;
    }
}
