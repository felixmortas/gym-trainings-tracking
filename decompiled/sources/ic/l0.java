package ic;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private short[] f29733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f29734b;

    public l0(short[] bufferWithData) {
        kotlin.jvm.internal.q.g(bufferWithData, "bufferWithData");
        this.f29733a = bufferWithData;
        this.f29734b = bufferWithData.length;
        b(10);
    }

    @Override // ic.e0
    public void b(int i10) {
        short[] sArr = this.f29733a;
        if (sArr.length < i10) {
            short[] sArrCopyOf = Arrays.copyOf(sArr, Ob.k.d(i10, sArr.length * 2));
            kotlin.jvm.internal.q.f(sArrCopyOf, "copyOf(...)");
            this.f29733a = sArrCopyOf;
        }
    }

    @Override // ic.e0
    public int d() {
        return this.f29734b;
    }

    public final void e(short s10) {
        e0.c(this, 0, 1, null);
        short[] sArr = this.f29733a;
        int iD = d();
        this.f29734b = iD + 1;
        sArr[iD] = s10;
    }

    @Override // ic.e0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public short[] a() {
        short[] sArrCopyOf = Arrays.copyOf(this.f29733a, d());
        kotlin.jvm.internal.q.f(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }
}
