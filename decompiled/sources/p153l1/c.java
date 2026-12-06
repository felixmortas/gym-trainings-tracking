package p153l1;

import S0.J;
import S0.K;
import android.util.Pair;
import p086g1.l;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f31737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f31738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f31739c;

    private c(long[] jArr, long[] jArr2, long j10) {
        this.f31737a = jArr;
        this.f31738b = jArr2;
        this.f31739c = j10 == -9223372036854775807L ? N.U0(jArr2[jArr2.length - 1]) : j10;
    }

    public static c a(long j10, l lVar, long j11) {
        int length = lVar.f28287e.length;
        int i10 = length + 1;
        long[] jArr = new long[i10];
        long[] jArr2 = new long[i10];
        jArr[0] = j10;
        long j12 = 0;
        jArr2[0] = 0;
        for (int i11 = 1; i11 <= length; i11++) {
            int i12 = i11 - 1;
            j10 += (long) (lVar.f28285c + lVar.f28287e[i12]);
            j12 += (long) (lVar.f28286d + lVar.f28288f[i12]);
            jArr[i11] = j10;
            jArr2[i11] = j12;
        }
        return new c(jArr, jArr2, j11);
    }

    private static Pair b(long j10, long[] jArr, long[] jArr2) {
        int iH = N.h(jArr, j10, true, true);
        long j11 = jArr[iH];
        long j12 = jArr2[iH];
        int i10 = iH + 1;
        if (i10 == jArr.length) {
            return Pair.create(Long.valueOf(j11), Long.valueOf(j12));
        }
        long j13 = jArr[i10];
        return Pair.create(Long.valueOf(j10), Long.valueOf(((long) ((j13 == j11 ? 0.0d : (j10 - j11) / (j13 - j11)) * (jArr2[i10] - j12))) + j12));
    }

    @Override // p153l1.g
    public long c(long j10) {
        return N.U0(((Long) b(j10, this.f31737a, this.f31738b).second).longValue());
    }

    @Override // S0.J
    public J.a e(long j10) {
        Pair pairB = b(N.A1(N.q(j10, 0L, this.f31739c)), this.f31738b, this.f31737a);
        return new J.a(new K(N.U0(((Long) pairB.first).longValue()), ((Long) pairB.second).longValue()));
    }

    @Override // p153l1.g
    public long g() {
        return -1L;
    }

    @Override // S0.J
    public boolean h() {
        return true;
    }

    @Override // p153l1.g
    public int k() {
        return -2147483647;
    }

    @Override // S0.J
    public long l() {
        return this.f31739c;
    }
}
