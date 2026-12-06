package ic;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class F extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f29662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f29663b;

    public F(int[] bufferWithData) {
        kotlin.jvm.internal.q.g(bufferWithData, "bufferWithData");
        this.f29662a = bufferWithData;
        this.f29663b = bufferWithData.length;
        b(10);
    }

    @Override // ic.e0
    public void b(int i10) {
        int[] iArr = this.f29662a;
        if (iArr.length < i10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Ob.k.d(i10, iArr.length * 2));
            kotlin.jvm.internal.q.f(iArrCopyOf, "copyOf(...)");
            this.f29662a = iArrCopyOf;
        }
    }

    @Override // ic.e0
    public int d() {
        return this.f29663b;
    }

    public final void e(int i10) {
        e0.c(this, 0, 1, null);
        int[] iArr = this.f29662a;
        int iD = d();
        this.f29663b = iD + 1;
        iArr[iD] = i10;
    }

    @Override // ic.e0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int[] a() {
        int[] iArrCopyOf = Arrays.copyOf(this.f29662a, d());
        kotlin.jvm.internal.q.f(iArrCopyOf, "copyOf(...)");
        return iArrCopyOf;
    }
}
