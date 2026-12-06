package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class h extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Matrix f19433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Matrix f19436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f19437e;

    public h(Drawable drawable, int i10, int i11) {
        super(drawable);
        this.f19436d = new Matrix();
        this.f19437e = new RectF();
        this.f19433a = new Matrix();
        this.f19434b = i10 - (i10 % 90);
        this.f19435c = (i11 < 0 || i11 > 8) ? 0 : i11;
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i10;
        if (this.f19434b <= 0 && ((i10 = this.f19435c) == 0 || i10 == 1)) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.concat(this.f19433a);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i10 = this.f19435c;
        return (i10 == 5 || i10 == 7 || this.f19434b % 180 != 0) ? super.getIntrinsicWidth() : super.getIntrinsicHeight();
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int i10 = this.f19435c;
        return (i10 == 5 || i10 == 7 || this.f19434b % 180 != 0) ? super.getIntrinsicHeight() : super.getIntrinsicWidth();
    }

    @Override // com.facebook.drawee.drawable.g, com.facebook.drawee.drawable.D
    public void getTransform(Matrix matrix) {
        getParentTransform(matrix);
        if (this.f19433a.isIdentity()) {
            return;
        }
        matrix.preConcat(this.f19433a);
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        int i10;
        Drawable current = getCurrent();
        if (current == null) {
            return;
        }
        int i11 = this.f19434b;
        if (i11 <= 0 && ((i10 = this.f19435c) == 0 || i10 == 1)) {
            current.setBounds(rect);
            return;
        }
        int i12 = this.f19435c;
        if (i12 == 2) {
            this.f19433a.setScale(-1.0f, 1.0f);
        } else if (i12 == 7) {
            this.f19433a.setRotate(270.0f, rect.centerX(), rect.centerY());
            this.f19433a.postScale(-1.0f, 1.0f);
        } else if (i12 == 4) {
            this.f19433a.setScale(1.0f, -1.0f);
        } else if (i12 != 5) {
            this.f19433a.setRotate(i11, rect.centerX(), rect.centerY());
        } else {
            this.f19433a.setRotate(270.0f, rect.centerX(), rect.centerY());
            this.f19433a.postScale(1.0f, -1.0f);
        }
        this.f19436d.reset();
        this.f19433a.invert(this.f19436d);
        this.f19437e.set(rect);
        this.f19436d.mapRect(this.f19437e);
        RectF rectF = this.f19437e;
        current.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }
}
