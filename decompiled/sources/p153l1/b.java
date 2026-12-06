package p153l1;

import S0.J;
import S0.K;
import java.math.RoundingMode;
import p191o0.N;
import p191o0.r;

/* JADX INFO: loaded from: classes.dex */
final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f31732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f31733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f31734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f31735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f31736e;

    public b(long j10, long j11, long j12) {
        this.f31736e = j10;
        this.f31732a = j12;
        r rVar = new r();
        this.f31733b = rVar;
        r rVar2 = new r();
        this.f31734c = rVar2;
        rVar.a(0L);
        rVar2.a(j11);
        int i10 = -2147483647;
        if (j10 == -9223372036854775807L) {
            this.f31735d = -2147483647;
            return;
        }
        long jK1 = N.k1(j11 - j12, 8L, j10, RoundingMode.HALF_UP);
        if (jK1 > 0 && jK1 <= 2147483647L) {
            i10 = (int) jK1;
        }
        this.f31735d = i10;
    }

    public boolean a(long j10) {
        r rVar = this.f31733b;
        return j10 - rVar.b(rVar.c() - 1) < 100000;
    }

    public void b(long j10, long j11) {
        if (a(j10)) {
            return;
        }
        this.f31733b.a(j10);
        this.f31734c.a(j11);
    }

    @Override // p153l1.g
    public long c(long j10) {
        return this.f31733b.b(N.f(this.f31734c, j10, true, true));
    }

    void d(long j10) {
        this.f31736e = j10;
    }

    @Override // S0.J
    public J.a e(long j10) {
        int iF = N.f(this.f31733b, j10, true, true);
        K k10 = new K(this.f31733b.b(iF), this.f31734c.b(iF));
        if (k10.f6607a == j10 || iF == this.f31733b.c() - 1) {
            return new J.a(k10);
        }
        int i10 = iF + 1;
        return new J.a(k10, new K(this.f31733b.b(i10), this.f31734c.b(i10)));
    }

    @Override // p153l1.g
    public long g() {
        return this.f31732a;
    }

    @Override // S0.J
    public boolean h() {
        return true;
    }

    @Override // p153l1.g
    public int k() {
        return this.f31735d;
    }

    @Override // S0.J
    public long l() {
        return this.f31736e;
    }
}
