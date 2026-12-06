package p153l1;

import S0.F;
import p191o0.B;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.a f31767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f31768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f31769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f31772f;

    private i(F.a aVar, long j10, long j11, long[] jArr, int i10, int i11) {
        this.f31767a = new F.a(aVar);
        this.f31768b = j10;
        this.f31769c = j11;
        this.f31772f = jArr;
        this.f31770d = i10;
        this.f31771e = i11;
    }

    public static i b(F.a aVar, B b10) {
        long[] jArr;
        int i10;
        int i11;
        int iQ = b10.q();
        int iL = (iQ & 1) != 0 ? b10.L() : -1;
        long J10 = (iQ & 2) != 0 ? b10.J() : -1L;
        if ((iQ & 4) == 4) {
            jArr = new long[100];
            for (int i12 = 0; i12 < 100; i12++) {
                jArr[i12] = b10.H();
            }
        } else {
            jArr = null;
        }
        long[] jArr2 = jArr;
        if ((iQ & 8) != 0) {
            b10.V(4);
        }
        if (b10.a() >= 24) {
            b10.V(21);
            int iK = b10.K();
            i11 = iK & 4095;
            i10 = (16773120 & iK) >> 12;
        } else {
            i10 = -1;
            i11 = -1;
        }
        return new i(aVar, iL, J10, jArr2, i10, i11);
    }

    public long a() {
        long j10 = this.f31768b;
        if (j10 == -1 || j10 == 0) {
            return -9223372036854775807L;
        }
        F.a aVar = this.f31767a;
        return N.g1((j10 * ((long) aVar.f6600g)) - 1, aVar.f6597d);
    }
}
