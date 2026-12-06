package p179n1;

import S0.I;
import S0.InterfaceC0885q;
import S0.J;
import S0.O;
import S0.r;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
abstract class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private O f32438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private r f32439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g f32440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f32441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f32442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f32443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f32444h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f32445i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f32447k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f32448l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f32449m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f32437a = new e();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f32446j = new b();

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        C2212t f32450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g f32451b;

        b() {
        }
    }

    private void a() {
        AbstractC2240a.i(this.f32438b);
        N.i(this.f32439c);
    }

    private boolean h(InterfaceC0885q interfaceC0885q) {
        while (this.f32437a.d(interfaceC0885q)) {
            this.f32447k = interfaceC0885q.getPosition() - this.f32442f;
            if (!i(this.f32437a.c(), this.f32442f, this.f32446j)) {
                return true;
            }
            this.f32442f = interfaceC0885q.getPosition();
        }
        this.f32444h = 3;
        return false;
    }

    private int j(InterfaceC0885q interfaceC0885q) {
        if (!h(interfaceC0885q)) {
            return -1;
        }
        C2212t c2212t = this.f32446j.f32450a;
        this.f32445i = c2212t.f31397C;
        if (!this.f32449m) {
            this.f32438b.d(c2212t);
            this.f32449m = true;
        }
        g gVar = this.f32446j.f32451b;
        if (gVar != null) {
            this.f32440d = gVar;
        } else if (interfaceC0885q.getLength() == -1) {
            this.f32440d = new c();
        } else {
            f fVarB = this.f32437a.b();
            this.f32440d = new p179n1.a(this, this.f32442f, interfaceC0885q.getLength(), fVarB.f32430h + fVarB.f32431i, fVarB.f32425c, (fVarB.f32424b & 4) != 0);
        }
        this.f32444h = 2;
        this.f32437a.f();
        return 0;
    }

    private int k(InterfaceC0885q interfaceC0885q, I i10) {
        long jA = this.f32440d.a(interfaceC0885q);
        if (jA >= 0) {
            i10.f6601a = jA;
            return 1;
        }
        if (jA < -1) {
            e(-(jA + 2));
        }
        if (!this.f32448l) {
            this.f32439c.j((J) AbstractC2240a.i(this.f32440d.b()));
            this.f32448l = true;
        }
        if (this.f32447k <= 0 && !this.f32437a.d(interfaceC0885q)) {
            this.f32444h = 3;
            return -1;
        }
        this.f32447k = 0L;
        B bC = this.f32437a.c();
        long jF = f(bC);
        if (jF >= 0) {
            long j10 = this.f32443g;
            if (j10 + jF >= this.f32441e) {
                long jB = b(j10);
                this.f32438b.c(bC, bC.g());
                this.f32438b.a(jB, 1, bC.g(), 0, null);
                this.f32441e = -1L;
            }
        }
        this.f32443g += jF;
        return 0;
    }

    protected long b(long j10) {
        return (j10 * 1000000) / ((long) this.f32445i);
    }

    protected long c(long j10) {
        return (((long) this.f32445i) * j10) / 1000000;
    }

    void d(r rVar, O o10) {
        this.f32439c = rVar;
        this.f32438b = o10;
        l(true);
    }

    protected void e(long j10) {
        this.f32443g = j10;
    }

    protected abstract long f(B b10);

    final int g(InterfaceC0885q interfaceC0885q, I i10) {
        a();
        int i11 = this.f32444h;
        if (i11 == 0) {
            return j(interfaceC0885q);
        }
        if (i11 == 1) {
            interfaceC0885q.j((int) this.f32442f);
            this.f32444h = 2;
            return 0;
        }
        if (i11 == 2) {
            N.i(this.f32440d);
            return k(interfaceC0885q, i10);
        }
        if (i11 == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    protected abstract boolean i(B b10, long j10, b bVar);

    protected void l(boolean z10) {
        if (z10) {
            this.f32446j = new b();
            this.f32442f = 0L;
            this.f32444h = 0;
        } else {
            this.f32444h = 1;
        }
        this.f32441e = -1L;
        this.f32443g = 0L;
    }

    final void m(long j10, long j11) {
        this.f32437a.e();
        if (j10 == 0) {
            l(!this.f32448l);
        } else if (this.f32444h != 0) {
            this.f32441e = c(j11);
            ((g) N.i(this.f32440d)).c(this.f32441e);
            this.f32444h = 2;
        }
    }

    private static final class c implements g {
        private c() {
        }

        @Override // p179n1.g
        public long a(InterfaceC0885q interfaceC0885q) {
            return -1L;
        }

        @Override // p179n1.g
        public J b() {
            return new J.b(-9223372036854775807L);
        }

        @Override // p179n1.g
        public void c(long j10) {
        }
    }
}
