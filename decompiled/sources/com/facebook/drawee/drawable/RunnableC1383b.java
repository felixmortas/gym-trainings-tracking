package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* JADX INFO: renamed from: com.facebook.drawee.drawable.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC1383b extends g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f19408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float f19409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f19410d;

    public RunnableC1383b(Drawable drawable, int i10) {
        this(drawable, i10, true);
    }

    private int i() {
        return (int) ((20.0f / this.f19407a) * 360.0f);
    }

    private void j() {
        if (this.f19410d) {
            return;
        }
        this.f19410d = true;
        scheduleSelf(this, SystemClock.uptimeMillis() + 20);
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iSave = canvas.save();
        Rect bounds = getBounds();
        int i10 = bounds.right;
        int i11 = bounds.left;
        int i12 = i10 - i11;
        int i13 = bounds.bottom;
        int i14 = bounds.top;
        int i15 = i13 - i14;
        float f10 = this.f19409c;
        if (!this.f19408b) {
            f10 = 360.0f - f10;
        }
        canvas.rotate(f10, i11 + (i12 / 2), i14 + (i15 / 2));
        super.draw(canvas);
        canvas.restoreToCount(iSave);
        j();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f19410d = false;
        this.f19409c += i();
        invalidateSelf();
    }

    public RunnableC1383b(Drawable drawable, int i10, boolean z10) {
        super((Drawable) p285v3.k.g(drawable));
        this.f19409c = 0.0f;
        this.f19410d = false;
        this.f19407a = i10;
        this.f19408b = z10;
    }
}
