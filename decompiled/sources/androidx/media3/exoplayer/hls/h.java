package androidx.media3.exoplayer.hls;

import J0.b0;
import p191o0.AbstractC2240a;
import p282v0.A;

/* JADX INFO: loaded from: classes.dex */
final class h implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f14853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f14854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14855c = -1;

    public h(l lVar, int i10) {
        this.f14854b = lVar;
        this.f14853a = i10;
    }

    private boolean d() {
        int i10 = this.f14855c;
        return (i10 == -1 || i10 == -3 || i10 == -2) ? false : true;
    }

    public void a() {
        AbstractC2240a.a(this.f14855c == -1);
        this.f14855c = this.f14854b.z(this.f14853a);
    }

    @Override // J0.b0
    public boolean b() {
        if (this.f14855c != -3) {
            return d() && this.f14854b.R(this.f14855c);
        }
        return true;
    }

    @Override // J0.b0
    public void c() throws B0.i {
        int i10 = this.f14855c;
        if (i10 == -2) {
            throw new B0.i(this.f14854b.t().b(this.f14853a).a(0).f31420n);
        }
        if (i10 == -1) {
            this.f14854b.V();
        } else if (i10 != -3) {
            this.f14854b.W(i10);
        }
    }

    public void e() {
        if (this.f14855c != -1) {
            this.f14854b.q0(this.f14853a);
            this.f14855c = -1;
        }
    }

    @Override // J0.b0
    public int j(A a10, p269u0.f fVar, int i10) {
        if (this.f14855c == -3) {
            fVar.f(4);
            return -4;
        }
        if (d()) {
            return this.f14854b.f0(this.f14855c, a10, fVar, i10);
        }
        return -3;
    }

    @Override // J0.b0
    public int r(long j10) {
        if (d()) {
            return this.f14854b.p0(this.f14855c, j10);
        }
        return 0;
    }
}
