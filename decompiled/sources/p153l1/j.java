package p153l1;

import S0.F;
import S0.J;
import S0.K;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
final class j implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f31773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f31774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f31775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f31776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f31777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f31778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long[] f31779g;

    private j(long j10, int i10, long j11, int i11) {
        this(j10, i10, j11, i11, -1L, null);
    }

    public static j a(i iVar, long j10) {
        long[] jArr;
        long jA = iVar.a();
        if (jA == -9223372036854775807L) {
            return null;
        }
        long j11 = iVar.f31769c;
        if (j11 == -1 || (jArr = iVar.f31772f) == null) {
            F.a aVar = iVar.f31767a;
            return new j(j10, aVar.f6596c, jA, aVar.f6599f);
        }
        F.a aVar2 = iVar.f31767a;
        return new j(j10, aVar2.f6596c, jA, aVar2.f6599f, j11, jArr);
    }

    private long b(int i10) {
        return (this.f31775c * ((long) i10)) / 100;
    }

    @Override // p153l1.g
    public long c(long j10) {
        long j11 = j10 - this.f31773a;
        if (!h() || j11 <= this.f31774b) {
            return 0L;
        }
        long[] jArr = (long[]) AbstractC2240a.i(this.f31779g);
        double d10 = (j11 * 256.0d) / this.f31777e;
        int iH = N.h(jArr, (long) d10, true, true);
        long jB = b(iH);
        long j12 = jArr[iH];
        int i10 = iH + 1;
        long jB2 = b(i10);
        long j13 = iH == 99 ? 256L : jArr[i10];
        return jB + Math.round((j12 == j13 ? 0.0d : (d10 - j12) / (j13 - j12)) * (jB2 - jB));
    }

    @Override // S0.J
    public J.a e(long j10) {
        if (!h()) {
            return new J.a(new K(0L, this.f31773a + ((long) this.f31774b)));
        }
        long jQ = N.q(j10, 0L, this.f31775c);
        double d10 = (jQ * 100.0d) / this.f31775c;
        double d11 = 0.0d;
        if (d10 > 0.0d) {
            if (d10 >= 100.0d) {
                d11 = 256.0d;
            } else {
                int i10 = (int) d10;
                long[] jArr = (long[]) AbstractC2240a.i(this.f31779g);
                double d12 = jArr[i10];
                d11 = d12 + ((d10 - ((double) i10)) * ((i10 == 99 ? 256.0d : jArr[i10 + 1]) - d12));
            }
        }
        return new J.a(new K(jQ, this.f31773a + N.q(Math.round((d11 / 256.0d) * this.f31777e), this.f31774b, this.f31777e - 1)));
    }

    @Override // p153l1.g
    public long g() {
        return this.f31778f;
    }

    @Override // S0.J
    public boolean h() {
        return this.f31779g != null;
    }

    @Override // p153l1.g
    public int k() {
        return this.f31776d;
    }

    @Override // S0.J
    public long l() {
        return this.f31775c;
    }

    private j(long j10, int i10, long j11, int i11, long j12, long[] jArr) {
        this.f31773a = j10;
        this.f31774b = i10;
        this.f31775c = j11;
        this.f31776d = i11;
        this.f31777e = j12;
        this.f31779g = jArr;
        this.f31778f = j12 != -1 ? j10 + j12 : -1L;
    }
}
