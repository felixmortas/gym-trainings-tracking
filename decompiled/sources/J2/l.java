package J2;

import A2.v;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
final class l extends j {
    private l(Drawable drawable) {
        super(drawable);
    }

    static v d(Drawable drawable) {
        if (drawable != null) {
            return new l(drawable);
        }
        return null;
    }

    @Override // A2.v
    public int a() {
        return Math.max(1, this.f4147a.getIntrinsicWidth() * this.f4147a.getIntrinsicHeight() * 4);
    }

    @Override // A2.v
    public Class c() {
        return this.f4147a.getClass();
    }

    @Override // A2.v
    public void recycle() {
    }
}
