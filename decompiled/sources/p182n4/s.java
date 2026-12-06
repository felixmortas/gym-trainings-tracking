package p182n4;

import android.graphics.Bitmap;
import java.util.Set;
import kotlin.jvm.internal.q;
import p285v3.m;

/* JADX INFO: loaded from: classes.dex */
public final class s implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f32536a;

    public s() {
        Set setB = m.b();
        q.f(setB, "newIdentityHashSet(...)");
        this.f32536a = setB;
    }

    @Override // p324y3.f
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Bitmap get(int i10) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, (int) Math.ceil(((double) i10) / 2.0d), Bitmap.Config.RGB_565);
        q.f(bitmapCreateBitmap, "createBitmap(...)");
        this.f32536a.add(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    @Override // p324y3.f, p337z3.g
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void release(Bitmap value) {
        q.g(value, "value");
        this.f32536a.remove(value);
        value.recycle();
    }
}
