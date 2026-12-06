package S3;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.drawable.E;
import com.facebook.drawee.drawable.F;
import com.facebook.drawee.drawable.g;

/* JADX INFO: loaded from: classes.dex */
public class d extends g implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Drawable f6942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private F f6943b;

    public d(Drawable drawable) {
        super(drawable);
        this.f6942a = null;
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (isVisible()) {
            F f10 = this.f6943b;
            if (f10 != null) {
                f10.onDraw();
            }
            super.draw(canvas);
            Drawable drawable = this.f6942a;
            if (drawable != null) {
                drawable.setBounds(getBounds());
                this.f6942a.draw(canvas);
            }
        }
    }

    @Override // com.facebook.drawee.drawable.E
    public void g(F f10) {
        this.f6943b = f10;
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return -1;
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return -1;
    }

    public void i(Drawable drawable) {
        this.f6942a = drawable;
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        F f10 = this.f6943b;
        if (f10 != null) {
            f10.j(z10);
        }
        return super.setVisible(z10, z11);
    }
}
