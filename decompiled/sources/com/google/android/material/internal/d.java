package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.S;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends S {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Drawable f22569p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Rect f22570q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Rect f22571r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f22572s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f22573t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f22574u;

    public d(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f22570q = new Rect();
        this.f22571r = new Rect();
        this.f22572s = 119;
        this.f22573t = true;
        this.f22574u = false;
        TypedArray typedArrayI = k.i(context, attributeSet, p210p6.j.f34184I1, i10, 0, new int[0]);
        this.f22572s = typedArrayI.getInt(p210p6.j.f34200K1, this.f22572s);
        Drawable drawable = typedArrayI.getDrawable(p210p6.j.f34192J1);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f22573t = typedArrayI.getBoolean(p210p6.j.f34208L1, true);
        typedArrayI.recycle();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f22569p;
        if (drawable != null) {
            if (this.f22574u) {
                this.f22574u = false;
                Rect rect = this.f22570q;
                Rect rect2 = this.f22571r;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f22573t) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f22572s, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        Drawable drawable = this.f22569p;
        if (drawable != null) {
            drawable.setHotspot(f10, f11);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f22569p;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f22569p.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f22569p;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f22572s;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f22569p;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.S, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f22574u = z10 | this.f22574u;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f22574u = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f22569p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f22569p);
            }
            this.f22569p = drawable;
            this.f22574u = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f22572s == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i10) {
        if (this.f22572s != i10) {
            if ((8388615 & i10) == 0) {
                i10 |= 8388611;
            }
            if ((i10 & 112) == 0) {
                i10 |= 48;
            }
            this.f22572s = i10;
            if (i10 == 119 && this.f22569p != null) {
                this.f22569p.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f22569p;
    }
}
