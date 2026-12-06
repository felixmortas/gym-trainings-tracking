package J2;

import A2.r;
import A2.v;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class j implements v, r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Drawable f4147a;

    public j(Drawable drawable) {
        this.f4147a = (Drawable) S2.k.d(drawable);
    }

    @Override // A2.v
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Drawable get() {
        Drawable.ConstantState constantState = this.f4147a.getConstantState();
        return constantState == null ? this.f4147a : constantState.newDrawable();
    }

    @Override // A2.r
    public void initialize() {
        Drawable drawable = this.f4147a;
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
        } else if (drawable instanceof L2.c) {
            ((L2.c) drawable).e().prepareToDraw();
        }
    }
}
