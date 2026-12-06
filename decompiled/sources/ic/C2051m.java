package ic;

import java.util.Arrays;

/* JADX INFO: renamed from: ic.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2051m extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private char[] f29735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f29736b;

    public C2051m(char[] bufferWithData) {
        kotlin.jvm.internal.q.g(bufferWithData, "bufferWithData");
        this.f29735a = bufferWithData;
        this.f29736b = bufferWithData.length;
        b(10);
    }

    @Override // ic.e0
    public void b(int i10) {
        char[] cArr = this.f29735a;
        if (cArr.length < i10) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, Ob.k.d(i10, cArr.length * 2));
            kotlin.jvm.internal.q.f(cArrCopyOf, "copyOf(...)");
            this.f29735a = cArrCopyOf;
        }
    }

    @Override // ic.e0
    public int d() {
        return this.f29736b;
    }

    public final void e(char c10) {
        e0.c(this, 0, 1, null);
        char[] cArr = this.f29735a;
        int iD = d();
        this.f29736b = iD + 1;
        cArr[iD] = c10;
    }

    @Override // ic.e0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public char[] a() {
        char[] cArrCopyOf = Arrays.copyOf(this.f29735a, d());
        kotlin.jvm.internal.q.f(cArrCopyOf, "copyOf(...)");
        return cArrCopyOf;
    }
}
