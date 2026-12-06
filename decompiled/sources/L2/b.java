package L2;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class b implements p271u2.a.InterfaceC0633a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B2.d f4436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B2.b f4437b;

    public b(B2.d dVar, B2.b bVar) {
        this.f4436a = dVar;
        this.f4437b = bVar;
    }

    @Override // p271u2.a.InterfaceC0633a
    public void a(Bitmap bitmap) {
        this.f4436a.c(bitmap);
    }

    @Override // p271u2.a.InterfaceC0633a
    public byte[] b(int i10) {
        B2.b bVar = this.f4437b;
        return bVar == null ? new byte[i10] : (byte[]) bVar.d(i10, byte[].class);
    }

    @Override // p271u2.a.InterfaceC0633a
    public Bitmap c(int i10, int i11, Bitmap.Config config) {
        return this.f4436a.e(i10, i11, config);
    }

    @Override // p271u2.a.InterfaceC0633a
    public int[] d(int i10) {
        B2.b bVar = this.f4437b;
        return bVar == null ? new int[i10] : (int[]) bVar.d(i10, int[].class);
    }

    @Override // p271u2.a.InterfaceC0633a
    public void e(byte[] bArr) {
        B2.b bVar = this.f4437b;
        if (bVar == null) {
            return;
        }
        bVar.c(bArr);
    }

    @Override // p271u2.a.InterfaceC0633a
    public void f(int[] iArr) {
        B2.b bVar = this.f4437b;
        if (bVar == null) {
            return;
        }
        bVar.c(iArr);
    }
}
