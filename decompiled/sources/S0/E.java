package S0;

import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class E implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f6583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f6584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f6585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f6586d;

    public E(long[] jArr, long[] jArr2, long j10) {
        AbstractC2240a.a(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z10 = length > 0;
        this.f6586d = z10;
        if (!z10 || jArr2[0] <= 0) {
            this.f6583a = jArr;
            this.f6584b = jArr2;
        } else {
            int i10 = length + 1;
            long[] jArr3 = new long[i10];
            this.f6583a = jArr3;
            long[] jArr4 = new long[i10];
            this.f6584b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f6585c = j10;
    }

    @Override // S0.J
    public J.a e(long j10) {
        if (!this.f6586d) {
            return new J.a(K.f6606c);
        }
        int iH = p191o0.N.h(this.f6584b, j10, true, true);
        K k10 = new K(this.f6584b[iH], this.f6583a[iH]);
        if (k10.f6607a == j10 || iH == this.f6584b.length - 1) {
            return new J.a(k10);
        }
        int i10 = iH + 1;
        return new J.a(k10, new K(this.f6584b[i10], this.f6583a[i10]));
    }

    @Override // S0.J
    public boolean h() {
        return this.f6586d;
    }

    @Override // S0.J
    public long l() {
        return this.f6585c;
    }
}
