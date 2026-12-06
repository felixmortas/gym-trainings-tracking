package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class o extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    q f19510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f19511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    PointF f19512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f19514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Matrix f19515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Matrix f19516g;

    public o(Drawable drawable, q qVar) {
        super(drawable);
        this.f19512c = null;
        this.f19513d = 0;
        this.f19514e = 0;
        this.f19516g = new Matrix();
        this.f19510a = qVar;
    }

    private void j() {
        Drawable current = getCurrent();
        if (current == null) {
            return;
        }
        if (this.f19513d == current.getIntrinsicWidth() && this.f19514e == current.getIntrinsicHeight()) {
            return;
        }
        i();
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        j();
        if (this.f19515f == null) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipRect(getBounds());
        canvas.concat(this.f19515f);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // com.facebook.drawee.drawable.g, com.facebook.drawee.drawable.D
    public void getTransform(Matrix matrix) {
        getParentTransform(matrix);
        j();
        Matrix matrix2 = this.f19515f;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
    }

    void i() {
        Drawable current = getCurrent();
        if (current == null) {
            this.f19514e = 0;
            this.f19513d = 0;
            this.f19515f = null;
            return;
        }
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        int intrinsicWidth = current.getIntrinsicWidth();
        this.f19513d = intrinsicWidth;
        int intrinsicHeight = current.getIntrinsicHeight();
        this.f19514e = intrinsicHeight;
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            current.setBounds(bounds);
            this.f19515f = null;
            return;
        }
        if (intrinsicWidth == iWidth && intrinsicHeight == iHeight) {
            current.setBounds(bounds);
            this.f19515f = null;
            return;
        }
        if (this.f19510a == q.f19517a) {
            current.setBounds(bounds);
            this.f19515f = null;
            return;
        }
        current.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        this.f19516g.reset();
        q qVar = this.f19510a;
        Matrix matrix = this.f19516g;
        PointF pointF = this.f19512c;
        qVar.getTransform(matrix, bounds, intrinsicWidth, intrinsicHeight, pointF != null ? pointF.x : 0.5f, pointF != null ? pointF.y : 0.5f);
        this.f19515f = this.f19516g;
    }

    public PointF k() {
        return this.f19512c;
    }

    public q l() {
        return this.f19510a;
    }

    public void m(PointF pointF) {
        if (p285v3.i.a(this.f19512c, pointF)) {
            return;
        }
        if (pointF == null) {
            this.f19512c = null;
        } else {
            if (this.f19512c == null) {
                this.f19512c = new PointF();
            }
            this.f19512c.set(pointF);
        }
        i();
        invalidateSelf();
    }

    public void n(q qVar) {
        if (p285v3.i.a(this.f19510a, qVar)) {
            return;
        }
        this.f19510a = qVar;
        this.f19511b = null;
        i();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        i();
    }

    @Override // com.facebook.drawee.drawable.g
    public Drawable setCurrent(Drawable drawable) {
        Drawable current = super.setCurrent(drawable);
        i();
        return current;
    }
}
