package Q9;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.facebook.react.views.text.internal.span.SetSpanOperation;

/* JADX INFO: loaded from: classes2.dex */
public class d extends Drawable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f6196b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6199e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f6195a = new Paint(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6197c = SetSpanOperation.SPAN_MAX_PRIORITY;

    public d(Bitmap bitmap) {
        b(bitmap);
    }

    public Bitmap a() {
        return this.f6196b;
    }

    public void b(Bitmap bitmap) {
        this.f6196b = bitmap;
        if (bitmap != null) {
            this.f6198d = bitmap.getWidth();
            this.f6199e = this.f6196b.getHeight();
        } else {
            this.f6199e = 0;
            this.f6198d = 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f6196b;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.drawBitmap(this.f6196b, (Rect) null, getBounds(), this.f6195a);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f6197c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f6199e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f6198d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f6199e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f6198d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f6197c = i10;
        this.f6195a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f6195a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.f6195a.setFilterBitmap(z10);
    }
}
