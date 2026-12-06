package p153l1;

import S0.C0876h;
import S0.F;

/* JADX INFO: loaded from: classes.dex */
final class a extends C0876h implements g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f31730h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f31731i;

    public a(long j10, long j11, F.a aVar, boolean z10) {
        this(j10, j11, aVar.f6599f, aVar.f6596c, z10);
    }

    @Override // p153l1.g
    public long c(long j10) {
        return b(j10);
    }

    @Override // p153l1.g
    public long g() {
        return this.f31731i;
    }

    @Override // p153l1.g
    public int k() {
        return this.f31730h;
    }

    public a(long j10, long j11, int i10, int i11, boolean z10) {
        super(j10, j11, i10, i11, z10);
        long j12 = j10;
        this.f31730h = i10;
        this.f31731i = j12 == -1 ? -1L : j12;
    }
}
