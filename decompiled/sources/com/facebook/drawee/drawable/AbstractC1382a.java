package com.facebook.drawee.drawable;

import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.facebook.drawee.drawable.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1382a extends Drawable implements Drawable.Callback, D, C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private D f19397a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Drawable[] f19399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC1384c[] f19400d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1385d f19398b = new C1385d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f19401e = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f19402f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f19403g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f19404h = false;

    /* JADX INFO: renamed from: com.facebook.drawee.drawable.a$a, reason: collision with other inner class name */
    class C0349a implements InterfaceC1384c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f19405a;

        C0349a(int i10) {
            this.f19405a = i10;
        }

        @Override // com.facebook.drawee.drawable.InterfaceC1384c
        public Drawable getDrawable() {
            return AbstractC1382a.this.b(this.f19405a);
        }

        @Override // com.facebook.drawee.drawable.InterfaceC1384c
        public Drawable setDrawable(Drawable drawable) {
            return AbstractC1382a.this.e(this.f19405a, drawable);
        }
    }

    public AbstractC1382a(Drawable[] drawableArr) {
        int i10 = 0;
        p285v3.k.g(drawableArr);
        this.f19399c = drawableArr;
        while (true) {
            Drawable[] drawableArr2 = this.f19399c;
            if (i10 >= drawableArr2.length) {
                this.f19400d = new InterfaceC1384c[drawableArr2.length];
                return;
            } else {
                C1386e.d(drawableArr2[i10], this, this);
                i10++;
            }
        }
    }

    private InterfaceC1384c a(int i10) {
        return new C0349a(i10);
    }

    public Drawable b(int i10) {
        p285v3.k.b(Boolean.valueOf(i10 >= 0));
        p285v3.k.b(Boolean.valueOf(i10 < this.f19399c.length));
        return this.f19399c[i10];
    }

    public InterfaceC1384c c(int i10) {
        p285v3.k.b(Boolean.valueOf(i10 >= 0));
        p285v3.k.b(Boolean.valueOf(i10 < this.f19400d.length));
        InterfaceC1384c[] interfaceC1384cArr = this.f19400d;
        if (interfaceC1384cArr[i10] == null) {
            interfaceC1384cArr[i10] = a(i10);
        }
        return this.f19400d[i10];
    }

    public int d() {
        return this.f19399c.length;
    }

    public Drawable e(int i10, Drawable drawable) {
        p285v3.k.b(Boolean.valueOf(i10 >= 0));
        p285v3.k.b(Boolean.valueOf(i10 < this.f19399c.length));
        Drawable drawable2 = this.f19399c[i10];
        if (drawable != drawable2) {
            if (drawable != null && this.f19404h) {
                drawable.mutate();
            }
            C1386e.d(this.f19399c[i10], null, null);
            C1386e.d(drawable, null, null);
            C1386e.e(drawable, this.f19398b);
            C1386e.a(drawable, this);
            C1386e.d(drawable, this, this);
            this.f19403g = false;
            this.f19399c[i10] = drawable;
            invalidateSelf();
        }
        return drawable2;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i10 = 0;
        int iMax = -1;
        while (true) {
            Drawable[] drawableArr = this.f19399c;
            if (i10 >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                iMax = Math.max(iMax, drawable.getIntrinsicHeight());
            }
            i10++;
        }
        if (iMax > 0) {
            return iMax;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int i10 = 0;
        int iMax = -1;
        while (true) {
            Drawable[] drawableArr = this.f19399c;
            if (i10 >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                iMax = Math.max(iMax, drawable.getIntrinsicWidth());
            }
            i10++;
        }
        if (iMax > 0) {
            return iMax;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.f19399c.length == 0) {
            return -2;
        }
        int i10 = 1;
        int iResolveOpacity = -1;
        while (true) {
            Drawable[] drawableArr = this.f19399c;
            if (i10 >= drawableArr.length) {
                return iResolveOpacity;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                iResolveOpacity = Drawable.resolveOpacity(iResolveOpacity, drawable.getOpacity());
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int i10 = 0;
        rect.left = 0;
        rect.top = 0;
        rect.right = 0;
        rect.bottom = 0;
        Rect rect2 = this.f19401e;
        while (true) {
            Drawable[] drawableArr = this.f19399c;
            if (i10 >= drawableArr.length) {
                return true;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.getPadding(rect2);
                rect.left = Math.max(rect.left, rect2.left);
                rect.top = Math.max(rect.top, rect2.top);
                rect.right = Math.max(rect.right, rect2.right);
                rect.bottom = Math.max(rect.bottom, rect2.bottom);
            }
            i10++;
        }
    }

    @Override // com.facebook.drawee.drawable.D
    public void getRootBounds(RectF rectF) {
        D d10 = this.f19397a;
        if (d10 != null) {
            d10.getRootBounds(rectF);
        } else {
            rectF.set(getBounds());
        }
    }

    @Override // com.facebook.drawee.drawable.D
    public void getTransform(Matrix matrix) {
        D d10 = this.f19397a;
        if (d10 != null) {
            d10.getTransform(matrix);
        } else {
            matrix.reset();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (!this.f19403g) {
            this.f19402f = false;
            int i10 = 0;
            while (true) {
                Drawable[] drawableArr = this.f19399c;
                boolean z10 = true;
                if (i10 >= drawableArr.length) {
                    break;
                }
                Drawable drawable = drawableArr[i10];
                boolean z11 = this.f19402f;
                if (drawable == null || !drawable.isStateful()) {
                    z10 = false;
                }
                this.f19402f = z11 | z10;
                i10++;
            }
            this.f19403g = true;
        }
        return this.f19402f;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f19399c;
            if (i10 >= drawableArr.length) {
                this.f19404h = true;
                return this;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.mutate();
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f19399c;
            if (i10 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setBounds(rect);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        int i11 = 0;
        boolean z10 = false;
        while (true) {
            Drawable[] drawableArr = this.f19399c;
            if (i11 >= drawableArr.length) {
                return z10;
            }
            Drawable drawable = drawableArr[i11];
            if (drawable != null && drawable.setLevel(i10)) {
                z10 = true;
            }
            i11++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int i10 = 0;
        boolean z10 = false;
        while (true) {
            Drawable[] drawableArr = this.f19399c;
            if (i10 >= drawableArr.length) {
                return z10;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null && drawable.setState(iArr)) {
                z10 = true;
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        scheduleSelf(runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f19398b.c(colorFilter);
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f19399c;
            if (i10 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        this.f19398b.d(z10);
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f19399c;
            if (i10 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setDither(z10);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.f19398b.e(z10);
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f19399c;
            if (i10 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setFilterBitmap(z10);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f10, float f11) {
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f19399c;
            if (i10 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setHotspot(f10, f11);
            }
            i10++;
        }
    }

    @Override // com.facebook.drawee.drawable.C
    public void setTransformCallback(D d10) {
        this.f19397a = d10;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f19399c;
            if (i10 >= drawableArr.length) {
                return visible;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setVisible(z10, z11);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
