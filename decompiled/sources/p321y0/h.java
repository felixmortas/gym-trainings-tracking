package p321y0;

import S0.C0875g;
import p334z0.i;

/* JADX INFO: loaded from: classes.dex */
public final class h implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0875g f38430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f38431b;

    public h(C0875g c0875g, long j10) {
        this.f38430a = c0875g;
        this.f38431b = j10;
    }

    @Override // p321y0.f
    public long a(long j10, long j11) {
        return this.f38430a.f6712d[(int) j10];
    }

    @Override // p321y0.f
    public long b(long j10, long j11) {
        return 0L;
    }

    @Override // p321y0.f
    public long c(long j10) {
        return this.f38430a.f6713e[(int) j10] - this.f38431b;
    }

    @Override // p321y0.f
    public long d(long j10, long j11) {
        return -9223372036854775807L;
    }

    @Override // p321y0.f
    public i e(long j10) {
        C0875g c0875g = this.f38430a;
        int i10 = (int) j10;
        return new i(null, c0875g.f6711c[i10], c0875g.f6710b[i10]);
    }

    @Override // p321y0.f
    public long f(long j10, long j11) {
        return this.f38430a.a(j10 + this.f38431b);
    }

    @Override // p321y0.f
    public long g(long j10) {
        return this.f38430a.f6709a;
    }

    @Override // p321y0.f
    public boolean h() {
        return true;
    }

    @Override // p321y0.f
    public long i() {
        return 0L;
    }

    @Override // p321y0.f
    public long j(long j10, long j11) {
        return this.f38430a.f6709a;
    }
}
