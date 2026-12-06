package p182n4;

import android.graphics.Bitmap;
import p324y3.d;

/* JADX INFO: loaded from: classes.dex */
public class u implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final B f32537a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f32538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f32539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final G f32540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f32541e;

    public u(int i10, int i11, G g10, d dVar) {
        this.f32538b = i10;
        this.f32539c = i11;
        this.f32540d = g10;
        if (dVar != null) {
            dVar.a(this);
        }
    }

    private Bitmap e(int i10) {
        this.f32540d.d(i10);
        return Bitmap.createBitmap(1, i10, Bitmap.Config.ALPHA_8);
    }

    private synchronized void h(int i10) {
        Bitmap bitmap;
        while (this.f32541e > i10 && (bitmap = (Bitmap) this.f32537a.pop()) != null) {
            int iA = this.f32537a.a(bitmap);
            this.f32541e -= iA;
            this.f32540d.b(iA);
        }
    }

    @Override // p324y3.f
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public synchronized Bitmap get(int i10) {
        try {
            int i11 = this.f32541e;
            int i12 = this.f32538b;
            if (i11 > i12) {
                h(i12);
            }
            Bitmap bitmap = (Bitmap) this.f32537a.get(i10);
            if (bitmap == null) {
                return e(i10);
            }
            int iA = this.f32537a.a(bitmap);
            this.f32541e -= iA;
            this.f32540d.e(iA);
            return bitmap;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p324y3.f, p337z3.g
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void release(Bitmap bitmap) {
        int iA = this.f32537a.a(bitmap);
        if (iA <= this.f32539c) {
            this.f32540d.c(iA);
            this.f32537a.c(bitmap);
            synchronized (this) {
                this.f32541e += iA;
            }
        }
    }
}
