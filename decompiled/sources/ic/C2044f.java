package ic;

import java.util.Arrays;

/* JADX INFO: renamed from: ic.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2044f extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean[] f29715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f29716b;

    public C2044f(boolean[] bufferWithData) {
        kotlin.jvm.internal.q.g(bufferWithData, "bufferWithData");
        this.f29715a = bufferWithData;
        this.f29716b = bufferWithData.length;
        b(10);
    }

    @Override // ic.e0
    public void b(int i10) {
        boolean[] zArr = this.f29715a;
        if (zArr.length < i10) {
            boolean[] zArrCopyOf = Arrays.copyOf(zArr, Ob.k.d(i10, zArr.length * 2));
            kotlin.jvm.internal.q.f(zArrCopyOf, "copyOf(...)");
            this.f29715a = zArrCopyOf;
        }
    }

    @Override // ic.e0
    public int d() {
        return this.f29716b;
    }

    public final void e(boolean z10) {
        e0.c(this, 0, 1, null);
        boolean[] zArr = this.f29715a;
        int iD = d();
        this.f29716b = iD + 1;
        zArr[iD] = z10;
    }

    @Override // ic.e0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean[] a() {
        boolean[] zArrCopyOf = Arrays.copyOf(this.f29715a, d());
        kotlin.jvm.internal.q.f(zArrCopyOf, "copyOf(...)");
        return zArrCopyOf;
    }
}
