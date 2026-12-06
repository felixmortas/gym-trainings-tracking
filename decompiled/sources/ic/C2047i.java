package ic;

import java.util.Arrays;

/* JADX INFO: renamed from: ic.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2047i extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f29724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f29725b;

    public C2047i(byte[] bufferWithData) {
        kotlin.jvm.internal.q.g(bufferWithData, "bufferWithData");
        this.f29724a = bufferWithData;
        this.f29725b = bufferWithData.length;
        b(10);
    }

    @Override // ic.e0
    public void b(int i10) {
        byte[] bArr = this.f29724a;
        if (bArr.length < i10) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, Ob.k.d(i10, bArr.length * 2));
            kotlin.jvm.internal.q.f(bArrCopyOf, "copyOf(...)");
            this.f29724a = bArrCopyOf;
        }
    }

    @Override // ic.e0
    public int d() {
        return this.f29725b;
    }

    public final void e(byte b10) {
        e0.c(this, 0, 1, null);
        byte[] bArr = this.f29724a;
        int iD = d();
        this.f29725b = iD + 1;
        bArr[iD] = b10;
    }

    @Override // ic.e0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public byte[] a() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f29724a, d());
        kotlin.jvm.internal.q.f(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }
}
