package p153l1;

import S0.F;
import S0.J;
import S0.K;
import p191o0.B;
import p191o0.N;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f31762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f31763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f31764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f31765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f31766e;

    private h(long[] jArr, long[] jArr2, long j10, long j11, int i10) {
        this.f31762a = jArr;
        this.f31763b = jArr2;
        this.f31764c = j10;
        this.f31765d = j11;
        this.f31766e = i10;
    }

    public static h a(long j10, long j11, F.a aVar, B b10) {
        int iH;
        B b11 = b10;
        b11.V(10);
        int iQ = b11.q();
        h hVar = null;
        if (iQ <= 0) {
            return null;
        }
        int i10 = aVar.f6597d;
        long jH1 = N.h1(iQ, ((long) (i10 >= 32000 ? 1152 : 576)) * 1000000, i10);
        int iN = b11.N();
        int iN2 = b11.N();
        int iN3 = b11.N();
        b11.V(2);
        long j12 = j11 + ((long) aVar.f6596c);
        long[] jArr = new long[iN];
        long[] jArr2 = new long[iN];
        int i11 = 0;
        long j13 = j11;
        while (i11 < iN) {
            h hVar2 = hVar;
            int i12 = iN2;
            long j14 = j12;
            jArr[i11] = (((long) i11) * jH1) / ((long) iN);
            jArr2[i11] = Math.max(j13, j14);
            if (iN3 == 1) {
                iH = b11.H();
            } else if (iN3 == 2) {
                iH = b11.N();
            } else if (iN3 == 3) {
                iH = b11.K();
            } else {
                if (iN3 != 4) {
                    return hVar2;
                }
                iH = b11.L();
            }
            j13 += ((long) iH) * ((long) i12);
            i11++;
            b11 = b10;
            j12 = j14;
            iN2 = i12;
            hVar = hVar2;
            iN = iN;
        }
        if (j10 != -1 && j10 != j13) {
            q.h("VbriSeeker", "VBRI data size mismatch: " + j10 + ", " + j13);
        }
        return new h(jArr, jArr2, jH1, j13, aVar.f6599f);
    }

    @Override // p153l1.g
    public long c(long j10) {
        return this.f31762a[N.h(this.f31763b, j10, true, true)];
    }

    @Override // S0.J
    public J.a e(long j10) {
        int iH = N.h(this.f31762a, j10, true, true);
        K k10 = new K(this.f31762a[iH], this.f31763b[iH]);
        if (k10.f6607a >= j10 || iH == this.f31762a.length - 1) {
            return new J.a(k10);
        }
        int i10 = iH + 1;
        return new J.a(k10, new K(this.f31762a[i10], this.f31763b[i10]));
    }

    @Override // p153l1.g
    public long g() {
        return this.f31765d;
    }

    @Override // S0.J
    public boolean h() {
        return true;
    }

    @Override // p153l1.g
    public int k() {
        return this.f31766e;
    }

    @Override // S0.J
    public long l() {
        return this.f31764c;
    }
}
