package p335z1;

import S0.J;
import S0.K;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
final class e implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f39099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f39100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f39101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f39102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f39103e;

    public e(c cVar, int i10, long j10, long j11) {
        this.f39099a = cVar;
        this.f39100b = i10;
        this.f39101c = j10;
        long j12 = (j11 - j10) / ((long) cVar.f39094e);
        this.f39102d = j12;
        this.f39103e = a(j12);
    }

    private long a(long j10) {
        return N.h1(j10 * ((long) this.f39100b), 1000000L, this.f39099a.f39092c);
    }

    @Override // S0.J
    public J.a e(long j10) {
        long jQ = N.q((((long) this.f39099a.f39092c) * j10) / (((long) this.f39100b) * 1000000), 0L, this.f39102d - 1);
        long j11 = this.f39101c + (((long) this.f39099a.f39094e) * jQ);
        long jA = a(jQ);
        K k10 = new K(jA, j11);
        if (jA >= j10 || jQ == this.f39102d - 1) {
            return new J.a(k10);
        }
        long j12 = jQ + 1;
        return new J.a(k10, new K(a(j12), this.f39101c + (((long) this.f39099a.f39094e) * j12)));
    }

    @Override // S0.J
    public boolean h() {
        return true;
    }

    @Override // S0.J
    public long l() {
        return this.f39103e;
    }
}
