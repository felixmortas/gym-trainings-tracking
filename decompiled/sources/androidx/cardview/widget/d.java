package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
class d extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f12007a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RectF f12009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f12010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f12011e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ColorStateList f12014h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PorterDuffColorFilter f12015i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f12016j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f12012f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f12013g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PorterDuff.Mode f12017k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f12008b = new Paint(5);

    d(ColorStateList colorStateList, float f10) {
        this.f12007a = f10;
        e(colorStateList);
        this.f12009c = new RectF();
        this.f12010d = new Rect();
    }

    private PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    private void e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f12014h = colorStateList;
        this.f12008b.setColor(colorStateList.getColorForState(getState(), this.f12014h.getDefaultColor()));
    }

    private void i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f12009c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f12010d.set(rect);
        if (this.f12012f) {
            this.f12010d.inset((int) Math.ceil(e.a(this.f12011e, this.f12007a, this.f12013g)), (int) Math.ceil(e.b(this.f12011e, this.f12007a, this.f12013g)));
            this.f12009c.set(this.f12010d);
        }
    }

    public ColorStateList b() {
        return this.f12014h;
    }

    float c() {
        return this.f12011e;
    }

    public float d() {
        return this.f12007a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.f12008b;
        if (this.f12015i == null || paint.getColorFilter() != null) {
            z10 = false;
        } else {
            paint.setColorFilter(this.f12015i);
            z10 = true;
        }
        RectF rectF = this.f12009c;
        float f10 = this.f12007a;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        if (z10) {
            paint.setColorFilter(null);
        }
    }

    public void f(ColorStateList colorStateList) {
        e(colorStateList);
        invalidateSelf();
    }

    void g(float f10, boolean z10, boolean z11) {
        if (f10 == this.f12011e && this.f12012f == z10 && this.f12013g == z11) {
            return;
        }
        this.f12011e = f10;
        this.f12012f = z10;
        this.f12013g = z11;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f12010d, this.f12007a);
    }

    void h(float f10) {
        if (f10 == this.f12007a) {
            return;
        }
        this.f12007a = f10;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f12016j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f12014h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f12014h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z10 = colorForState != this.f12008b.getColor();
        if (z10) {
            this.f12008b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f12016j;
        if (colorStateList2 == null || (mode = this.f12017k) == null) {
            return z10;
        }
        this.f12015i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f12008b.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f12008b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f12016j = colorStateList;
        this.f12015i = a(colorStateList, this.f12017k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f12017k = mode;
        this.f12015i = a(this.f12016j, mode);
        invalidateSelf();
    }
}
