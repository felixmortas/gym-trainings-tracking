package S0;

import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class x implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f6774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f6775b;

    public x(y yVar, long j10) {
        this.f6774a = yVar;
        this.f6775b = j10;
    }

    private K a(long j10, long j11) {
        return new K((j10 * 1000000) / ((long) this.f6774a.f6780e), this.f6775b + j11);
    }

    @Override // S0.J
    public J.a e(long j10) {
        AbstractC2240a.i(this.f6774a.f6786k);
        y yVar = this.f6774a;
        y.a aVar = yVar.f6786k;
        long[] jArr = aVar.f6788a;
        long[] jArr2 = aVar.f6789b;
        int iH = p191o0.N.h(jArr, yVar.i(j10), true, false);
        K kA = a(iH == -1 ? 0L : jArr[iH], iH != -1 ? jArr2[iH] : 0L);
        if (kA.f6607a == j10 || iH == jArr.length - 1) {
            return new J.a(kA);
        }
        int i10 = iH + 1;
        return new J.a(kA, a(jArr[i10], jArr2[i10]));
    }

    @Override // S0.J
    public boolean h() {
        return true;
    }

    @Override // S0.J
    public long l() {
        return this.f6774a.f();
    }
}
