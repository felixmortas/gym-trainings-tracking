package com.yalantis.ucrop.view;

import M9.h;
import N9.c;
import O9.d;
import Q9.g;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.util.AttributeSet;
import com.yalantis.ucrop.task.BitmapCropTask;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends com.yalantis.ucrop.view.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f27252A;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final RectF f27253p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Matrix f27254q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f27255r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f27256s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private c f27257t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Runnable f27258u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Runnable f27259v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f27260w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f27261x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f27262y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f27263z;

    /* JADX INFO: renamed from: com.yalantis.ucrop.view.a$a, reason: collision with other inner class name */
    private static class RunnableC0515a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f27264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f27265b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f27266c = System.currentTimeMillis();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f27267d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f27268e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f27269f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float f27270g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final float f27271h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final float f27272i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final boolean f27273j;

        public RunnableC0515a(a aVar, long j10, float f10, float f11, float f12, float f13, float f14, float f15, boolean z10) {
            this.f27264a = new WeakReference(aVar);
            this.f27265b = j10;
            this.f27267d = f10;
            this.f27268e = f11;
            this.f27269f = f12;
            this.f27270g = f13;
            this.f27271h = f14;
            this.f27272i = f15;
            this.f27273j = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = (a) this.f27264a.get();
            if (aVar == null) {
                return;
            }
            float fMin = Math.min(this.f27265b, System.currentTimeMillis() - this.f27266c);
            float fB = Q9.b.b(fMin, 0.0f, this.f27269f, this.f27265b);
            float fB2 = Q9.b.b(fMin, 0.0f, this.f27270g, this.f27265b);
            float fA = Q9.b.a(fMin, 0.0f, this.f27272i, this.f27265b);
            if (fMin < this.f27265b) {
                float[] fArr = aVar.f27282b;
                aVar.m(fB - (fArr[0] - this.f27267d), fB2 - (fArr[1] - this.f27268e));
                if (!this.f27273j) {
                    aVar.D(this.f27271h + fA, aVar.f27253p.centerX(), aVar.f27253p.centerY());
                }
                if (aVar.v()) {
                    return;
                }
                aVar.post(this);
            }
        }
    }

    private static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f27274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f27275b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f27276c = System.currentTimeMillis();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f27277d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f27278e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f27279f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float f27280g;

        public b(a aVar, long j10, float f10, float f11, float f12, float f13) {
            this.f27274a = new WeakReference(aVar);
            this.f27275b = j10;
            this.f27277d = f10;
            this.f27278e = f11;
            this.f27279f = f12;
            this.f27280g = f13;
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = (a) this.f27274a.get();
            if (aVar == null) {
                return;
            }
            float fMin = Math.min(this.f27275b, System.currentTimeMillis() - this.f27276c);
            float fA = Q9.b.a(fMin, 0.0f, this.f27278e, this.f27275b);
            if (fMin >= this.f27275b) {
                aVar.z();
            } else {
                aVar.D(this.f27277d + fA, this.f27279f, this.f27280g);
                aVar.post(this);
            }
        }
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f27253p = new RectF();
        this.f27254q = new Matrix();
        this.f27256s = 10.0f;
        this.f27259v = null;
        this.f27262y = 0;
        this.f27263z = 0;
        this.f27252A = 500L;
    }

    private void A(float f10, float f11) {
        float fWidth = this.f27253p.width();
        float fHeight = this.f27253p.height();
        float fMax = Math.max(this.f27253p.width() / f10, this.f27253p.height() / f11);
        RectF rectF = this.f27253p;
        float f12 = ((fWidth - (f10 * fMax)) / 2.0f) + rectF.left;
        float f13 = ((fHeight - (f11 * fMax)) / 2.0f) + rectF.top;
        this.f27284d.reset();
        this.f27284d.postScale(fMax, fMax);
        this.f27284d.postTranslate(f12, f13);
        setImageMatrix(this.f27284d);
    }

    private float[] q() {
        this.f27254q.reset();
        this.f27254q.setRotate(-getCurrentAngle());
        float[] fArr = this.f27281a;
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        float[] fArrB = g.b(this.f27253p);
        this.f27254q.mapPoints(fArrCopyOf);
        this.f27254q.mapPoints(fArrB);
        RectF rectFD = g.d(fArrCopyOf);
        RectF rectFD2 = g.d(fArrB);
        float f10 = rectFD.left - rectFD2.left;
        float f11 = rectFD.top - rectFD2.top;
        float f12 = rectFD.right - rectFD2.right;
        float f13 = rectFD.bottom - rectFD2.bottom;
        if (f10 <= 0.0f) {
            f10 = 0.0f;
        }
        if (f11 <= 0.0f) {
            f11 = 0.0f;
        }
        if (f12 >= 0.0f) {
            f12 = 0.0f;
        }
        if (f13 >= 0.0f) {
            f13 = 0.0f;
        }
        float[] fArr2 = {f10, f11, f12, f13};
        this.f27254q.reset();
        this.f27254q.setRotate(getCurrentAngle());
        this.f27254q.mapPoints(fArr2);
        return fArr2;
    }

    private void r() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        s(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    private void s(float f10, float f11) {
        float fMin = Math.min(Math.min(this.f27253p.width() / f10, this.f27253p.width() / f11), Math.min(this.f27253p.height() / f11, this.f27253p.height() / f10));
        this.f27261x = fMin;
        this.f27260w = fMin * this.f27256s;
    }

    protected void B(float f10, float f11, float f12, long j10) {
        if (f10 > getMaxScale()) {
            f10 = getMaxScale();
        }
        float currentScale = getCurrentScale();
        b bVar = new b(this, j10, currentScale, f10 - currentScale, f11, f12);
        this.f27259v = bVar;
        post(bVar);
    }

    public void C(float f10) {
        D(f10, this.f27253p.centerX(), this.f27253p.centerY());
    }

    public void D(float f10, float f11, float f12) {
        if (f10 <= getMaxScale()) {
            l(f10 / getCurrentScale(), f11, f12);
        }
    }

    public void E(float f10) {
        F(f10, this.f27253p.centerX(), this.f27253p.centerY());
    }

    public void F(float f10, float f11, float f12) {
        if (f10 >= getMinScale()) {
            l(f10 / getCurrentScale(), f11, f12);
        }
    }

    public c getCropBoundsChangeListener() {
        return this.f27257t;
    }

    public float getMaxScale() {
        return this.f27260w;
    }

    public float getMinScale() {
        return this.f27261x;
    }

    public float getTargetAspectRatio() {
        return this.f27255r;
    }

    @Override // com.yalantis.ucrop.view.b
    protected void j() {
        super.j();
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        if (this.f27255r == 0.0f) {
            this.f27255r = intrinsicWidth / intrinsicHeight;
        }
        int i10 = this.f27285e;
        float f10 = this.f27255r;
        int i11 = (int) (i10 / f10);
        int i12 = this.f27286f;
        if (i11 > i12) {
            int i13 = (int) (i12 * f10);
            int i14 = (i10 - i13) / 2;
            this.f27253p.set(i14, 0.0f, i13 + i14, i12);
        } else {
            int i15 = (i12 - i11) / 2;
            this.f27253p.set(0.0f, i15, i10, i11 + i15);
        }
        s(intrinsicWidth, intrinsicHeight);
        A(intrinsicWidth, intrinsicHeight);
        c cVar = this.f27257t;
        if (cVar != null) {
            cVar.a(this.f27255r);
        }
        com.yalantis.ucrop.view.b.InterfaceC0516b interfaceC0516b = this.f27287g;
        if (interfaceC0516b != null) {
            interfaceC0516b.c(getCurrentScale());
            this.f27287g.d(getCurrentAngle());
        }
    }

    @Override // com.yalantis.ucrop.view.b
    public void l(float f10, float f11, float f12) {
        if (f10 > 1.0f && getCurrentScale() * f10 <= getMaxScale()) {
            super.l(f10, f11, f12);
        } else {
            if (f10 >= 1.0f || getCurrentScale() * f10 < getMinScale()) {
                return;
            }
            super.l(f10, f11, f12);
        }
    }

    public void setCropBoundsChangeListener(c cVar) {
        this.f27257t = cVar;
    }

    public void setCropRect(RectF rectF) {
        this.f27255r = rectF.width() / rectF.height();
        this.f27253p.set(rectF.left - getPaddingLeft(), rectF.top - getPaddingTop(), rectF.right - getPaddingRight(), rectF.bottom - getPaddingBottom());
        r();
        z();
    }

    public void setImageToWrapCropBounds(boolean z10) {
        float f10;
        float fMax;
        if (!this.f27291k || v()) {
            return;
        }
        float[] fArr = this.f27282b;
        float f11 = fArr[0];
        float f12 = fArr[1];
        float currentScale = getCurrentScale();
        float fCenterX = this.f27253p.centerX() - f11;
        float fCenterY = this.f27253p.centerY() - f12;
        this.f27254q.reset();
        this.f27254q.setTranslate(fCenterX, fCenterY);
        float[] fArr2 = this.f27281a;
        float[] fArrCopyOf = Arrays.copyOf(fArr2, fArr2.length);
        this.f27254q.mapPoints(fArrCopyOf);
        boolean zW = w(fArrCopyOf);
        if (zW) {
            float[] fArrQ = q();
            float f13 = -(fArrQ[0] + fArrQ[2]);
            fCenterY = -(fArrQ[1] + fArrQ[3]);
            fMax = 0.0f;
            f10 = f13;
        } else {
            RectF rectF = new RectF(this.f27253p);
            this.f27254q.reset();
            this.f27254q.setRotate(getCurrentAngle());
            this.f27254q.mapRect(rectF);
            float[] fArrC = g.c(this.f27281a);
            f10 = fCenterX;
            fMax = (Math.max(rectF.width() / fArrC[0], rectF.height() / fArrC[1]) * currentScale) - currentScale;
        }
        float f14 = fCenterY;
        if (z10) {
            RunnableC0515a runnableC0515a = new RunnableC0515a(this, this.f27252A, f11, f12, f10, f14, currentScale, fMax, zW);
            this.f27258u = runnableC0515a;
            post(runnableC0515a);
        } else {
            m(f10, f14);
            if (zW) {
                return;
            }
            D(currentScale + fMax, this.f27253p.centerX(), this.f27253p.centerY());
        }
    }

    public void setImageToWrapCropBoundsAnimDuration(long j10) {
        if (j10 <= 0) {
            throw new IllegalArgumentException("Animation duration cannot be negative value.");
        }
        this.f27252A = j10;
    }

    public void setMaxResultImageSizeX(int i10) {
        this.f27262y = i10;
    }

    public void setMaxResultImageSizeY(int i10) {
        this.f27263z = i10;
    }

    public void setMaxScaleMultiplier(float f10) {
        this.f27256s = f10;
    }

    public void setTargetAspectRatio(float f10) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            this.f27255r = f10;
            return;
        }
        if (f10 == 0.0f) {
            this.f27255r = drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
        } else {
            this.f27255r = f10;
        }
        c cVar = this.f27257t;
        if (cVar != null) {
            cVar.a(this.f27255r);
        }
    }

    public void t() {
        removeCallbacks(this.f27258u);
        removeCallbacks(this.f27259v);
    }

    public void u(Bitmap.CompressFormat compressFormat, int i10, N9.a aVar) {
        t();
        setImageToWrapCropBounds(false);
        new BitmapCropTask(getViewBitmap(), new d(this.f27253p, g.d(this.f27281a), getCurrentScale(), getCurrentAngle()), new O9.b(this.f27262y, this.f27263z, compressFormat, i10, getImageInputPath(), getImageOutputPath(), getExifInfo()), aVar).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    protected boolean v() {
        return w(this.f27281a);
    }

    protected boolean w(float[] fArr) {
        this.f27254q.reset();
        this.f27254q.setRotate(-getCurrentAngle());
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        this.f27254q.mapPoints(fArrCopyOf);
        float[] fArrB = g.b(this.f27253p);
        this.f27254q.mapPoints(fArrB);
        return g.d(fArrCopyOf).contains(g.d(fArrB));
    }

    public void x(float f10) {
        k(f10, this.f27253p.centerX(), this.f27253p.centerY());
    }

    protected void y(TypedArray typedArray) {
        float fAbs = Math.abs(typedArray.getFloat(h.f4855f, 0.0f));
        float fAbs2 = Math.abs(typedArray.getFloat(h.f4856g, 0.0f));
        if (fAbs == 0.0f || fAbs2 == 0.0f) {
            this.f27255r = 0.0f;
        } else {
            this.f27255r = fAbs / fAbs2;
        }
    }

    public void z() {
        setImageToWrapCropBounds(true);
    }
}
