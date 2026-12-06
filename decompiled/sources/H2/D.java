package H2;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class D implements A2.v, A2.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f3368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A2.v f3369b;

    private D(Resources resources, A2.v vVar) {
        this.f3368a = (Resources) S2.k.d(resources);
        this.f3369b = (A2.v) S2.k.d(vVar);
    }

    public static A2.v d(Resources resources, A2.v vVar) {
        if (vVar == null) {
            return null;
        }
        return new D(resources, vVar);
    }

    @Override // A2.v
    public int a() {
        return this.f3369b.a();
    }

    @Override // A2.v
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f3368a, (Bitmap) this.f3369b.get());
    }

    @Override // A2.v
    public Class c() {
        return BitmapDrawable.class;
    }

    @Override // A2.r
    public void initialize() {
        A2.v vVar = this.f3369b;
        if (vVar instanceof A2.r) {
            ((A2.r) vVar).initialize();
        }
    }

    @Override // A2.v
    public void recycle() {
        this.f3369b.recycle();
    }
}
