package p182n4;

import android.graphics.Bitmap;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class r implements i {
    @Override // p324y3.f
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Bitmap get(int i10) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, (int) Math.ceil(((double) i10) / 2.0d), Bitmap.Config.RGB_565);
        q.f(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    @Override // p324y3.f, p337z3.g
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void release(Bitmap value) {
        q.g(value, "value");
        value.recycle();
    }
}
