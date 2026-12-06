package H2;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: H2.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0778g implements A2.v, A2.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap f3408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B2.d f3409b;

    public C0778g(Bitmap bitmap, B2.d dVar) {
        this.f3408a = (Bitmap) S2.k.e(bitmap, "Bitmap must not be null");
        this.f3409b = (B2.d) S2.k.e(dVar, "BitmapPool must not be null");
    }

    public static C0778g d(Bitmap bitmap, B2.d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new C0778g(bitmap, dVar);
    }

    @Override // A2.v
    public int a() {
        return S2.l.i(this.f3408a);
    }

    @Override // A2.v
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f3408a;
    }

    @Override // A2.v
    public Class c() {
        return Bitmap.class;
    }

    @Override // A2.r
    public void initialize() {
        this.f3408a.prepareToDraw();
    }

    @Override // A2.v
    public void recycle() {
        this.f3409b.c(this.f3408a);
    }
}
