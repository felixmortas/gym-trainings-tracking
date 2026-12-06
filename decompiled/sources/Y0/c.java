package Y0;

import S0.E;
import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.J;
import S0.r;
import S0.u;
import p191o0.AbstractC2240a;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC0884p {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final u f9634q = new u() { // from class: Y0.b
        @Override // S0.u
        public final InterfaceC0884p[] e() {
            return c.c();
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r f9640f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f9642h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f9643i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9644j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f9645k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f9646l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f9647m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f9648n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f9649o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private f f9650p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f9635a = new B(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f9636b = new B(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B f9637c = new B(11);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final B f9638d = new B();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f9639e = new d();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9641g = 1;

    public static /* synthetic */ InterfaceC0884p[] c() {
        return new InterfaceC0884p[]{new c()};
    }

    private void e() {
        if (this.f9648n) {
            return;
        }
        this.f9640f.j(new J.b(-9223372036854775807L));
        this.f9648n = true;
    }

    private long g() {
        if (this.f9642h) {
            return this.f9643i + this.f9647m;
        }
        if (this.f9639e.d() == -9223372036854775807L) {
            return 0L;
        }
        return this.f9647m;
    }

    private B h(InterfaceC0885q interfaceC0885q) {
        if (this.f9646l > this.f9638d.b()) {
            B b10 = this.f9638d;
            b10.S(new byte[Math.max(b10.b() * 2, this.f9646l)], 0);
        } else {
            this.f9638d.U(0);
        }
        this.f9638d.T(this.f9646l);
        interfaceC0885q.readFully(this.f9638d.e(), 0, this.f9646l);
        return this.f9638d;
    }

    private boolean k(InterfaceC0885q interfaceC0885q) {
        if (!interfaceC0885q.f(this.f9636b.e(), 0, 9, true)) {
            return false;
        }
        this.f9636b.U(0);
        this.f9636b.V(4);
        int iH = this.f9636b.H();
        boolean z10 = (iH & 4) != 0;
        boolean z11 = (iH & 1) != 0;
        if (z10 && this.f9649o == null) {
            this.f9649o = new a(this.f9640f.b(8, 1));
        }
        if (z11 && this.f9650p == null) {
            this.f9650p = new f(this.f9640f.b(9, 2));
        }
        this.f9640f.r();
        this.f9644j = this.f9636b.q() - 5;
        this.f9641g = 2;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    private boolean l(InterfaceC0885q interfaceC0885q) {
        boolean zA;
        boolean z10;
        long j10;
        long jG = g();
        int i10 = this.f9645k;
        if (i10 == 8 && this.f9649o != null) {
            e();
            zA = this.f9649o.a(h(interfaceC0885q), jG);
        } else {
            if (i10 != 9 || this.f9650p == null) {
                if (i10 != 18 || this.f9648n) {
                    interfaceC0885q.j(this.f9646l);
                    zA = false;
                    z10 = false;
                } else {
                    zA = this.f9639e.a(h(interfaceC0885q), jG);
                    long jD = this.f9639e.d();
                    if (jD != -9223372036854775807L) {
                        this.f9640f.j(new E(this.f9639e.e(), this.f9639e.f(), jD));
                        this.f9648n = true;
                    }
                }
                if (!this.f9642h && zA) {
                    this.f9642h = true;
                    if (this.f9639e.d() == -9223372036854775807L) {
                        j10 = -this.f9647m;
                    } else {
                        j10 = 0;
                    }
                    this.f9643i = j10;
                }
                this.f9644j = 4;
                this.f9641g = 2;
                return z10;
            }
            e();
            zA = this.f9650p.a(h(interfaceC0885q), jG);
        }
        z10 = true;
        if (!this.f9642h) {
            this.f9642h = true;
            if (this.f9639e.d() == -9223372036854775807L) {
                j10 = -this.f9647m;
            } else {
                j10 = 0;
            }
            this.f9643i = j10;
        }
        this.f9644j = 4;
        this.f9641g = 2;
        return z10;
    }

    private boolean m(InterfaceC0885q interfaceC0885q) {
        if (!interfaceC0885q.f(this.f9637c.e(), 0, 11, true)) {
            return false;
        }
        this.f9637c.U(0);
        this.f9645k = this.f9637c.H();
        this.f9646l = this.f9637c.K();
        this.f9647m = this.f9637c.K();
        this.f9647m = (((long) (this.f9637c.H() << 24)) | this.f9647m) * 1000;
        this.f9637c.V(3);
        this.f9641g = 4;
        return true;
    }

    private void n(InterfaceC0885q interfaceC0885q) {
        interfaceC0885q.j(this.f9644j);
        this.f9644j = 0;
        this.f9641g = 3;
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        if (j10 == 0) {
            this.f9641g = 1;
            this.f9642h = false;
        } else {
            this.f9641g = 3;
        }
        this.f9644j = 0;
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        this.f9640f = rVar;
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) {
        AbstractC2240a.i(this.f9640f);
        while (true) {
            int i11 = this.f9641g;
            if (i11 != 1) {
                if (i11 == 2) {
                    n(interfaceC0885q);
                } else if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException();
                    }
                    if (l(interfaceC0885q)) {
                        return 0;
                    }
                } else if (!m(interfaceC0885q)) {
                    return -1;
                }
            } else if (!k(interfaceC0885q)) {
                return -1;
            }
        }
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) {
        interfaceC0885q.n(this.f9635a.e(), 0, 3);
        this.f9635a.U(0);
        if (this.f9635a.K() != 4607062) {
            return false;
        }
        interfaceC0885q.n(this.f9635a.e(), 0, 2);
        this.f9635a.U(0);
        if ((this.f9635a.N() & 250) != 0) {
            return false;
        }
        interfaceC0885q.n(this.f9635a.e(), 0, 4);
        this.f9635a.U(0);
        int iQ = this.f9635a.q();
        interfaceC0885q.e();
        interfaceC0885q.h(iQ);
        interfaceC0885q.n(this.f9635a.e(), 0, 4);
        this.f9635a.U(0);
        return this.f9635a.q() == 0;
    }

    @Override // S0.InterfaceC0884p
    public void release() {
    }
}
