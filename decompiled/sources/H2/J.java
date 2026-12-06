package H2;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class J implements p323y2.k {
    @Override // p323y2.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public A2.v b(Bitmap bitmap, int i10, int i11, p323y2.i iVar) {
        return new a(bitmap);
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(Bitmap bitmap, p323y2.i iVar) {
        return true;
    }

    private static final class a implements A2.v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bitmap f3388a;

        a(Bitmap bitmap) {
            this.f3388a = bitmap;
        }

        @Override // A2.v
        public int a() {
            return S2.l.i(this.f3388a);
        }

        @Override // A2.v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Bitmap get() {
            return this.f3388a;
        }

        @Override // A2.v
        public Class c() {
            return Bitmap.class;
        }

        @Override // A2.v
        public void recycle() {
        }
    }
}
