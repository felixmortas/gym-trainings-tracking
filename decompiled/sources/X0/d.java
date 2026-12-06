package X0;

import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.J;
import S0.O;
import S0.r;
import S0.u;
import S0.v;
import S0.w;
import S0.x;
import S0.y;
import p152l0.A;
import p152l0.C;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class d implements InterfaceC0884p {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final u f9288o = new u() { // from class: X0.c
        @Override // S0.u
        public final InterfaceC0884p[] e() {
            return d.c();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f9289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f9290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f9291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v.a f9292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r f9293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f9294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private A f9296h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private y f9297i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9298j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f9299k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f9300l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f9301m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f9302n;

    public d() {
        this(0);
    }

    public static /* synthetic */ InterfaceC0884p[] c() {
        return new InterfaceC0884p[]{new d()};
    }

    private long e(B b10, boolean z10) {
        boolean zD;
        AbstractC2240a.e(this.f9297i);
        int iF = b10.f();
        while (iF <= b10.g() - 16) {
            b10.U(iF);
            if (v.d(b10, this.f9297i, this.f9299k, this.f9292d)) {
                b10.U(iF);
                return this.f9292d.f6772a;
            }
            iF++;
        }
        if (!z10) {
            b10.U(iF);
            return -1L;
        }
        while (iF <= b10.g() - this.f9298j) {
            b10.U(iF);
            try {
                zD = v.d(b10, this.f9297i, this.f9299k, this.f9292d);
            } catch (IndexOutOfBoundsException unused) {
                zD = false;
            }
            if (b10.f() <= b10.g() ? zD : false) {
                b10.U(iF);
                return this.f9292d.f6772a;
            }
            iF++;
        }
        b10.U(b10.g());
        return -1L;
    }

    private void g(InterfaceC0885q interfaceC0885q) {
        this.f9299k = w.b(interfaceC0885q);
        ((r) N.i(this.f9293e)).j(h(interfaceC0885q.getPosition(), interfaceC0885q.getLength()));
        this.f9295g = 5;
    }

    private J h(long j10, long j11) {
        AbstractC2240a.e(this.f9297i);
        y yVar = this.f9297i;
        if (yVar.f6786k != null) {
            return new x(yVar, j10);
        }
        if (j11 == -1 || yVar.f6785j <= 0) {
            return new J.b(yVar.f());
        }
        b bVar = new b(yVar, this.f9299k, j10, j11);
        this.f9300l = bVar;
        return bVar.b();
    }

    private void k(InterfaceC0885q interfaceC0885q) {
        byte[] bArr = this.f9289a;
        interfaceC0885q.n(bArr, 0, bArr.length);
        interfaceC0885q.e();
        this.f9295g = 2;
    }

    private void l() {
        ((O) N.i(this.f9294f)).a((this.f9302n * 1000000) / ((long) ((y) N.i(this.f9297i)).f6780e), 1, this.f9301m, 0, null);
    }

    private int m(InterfaceC0885q interfaceC0885q, I i10) {
        boolean z10;
        AbstractC2240a.e(this.f9294f);
        AbstractC2240a.e(this.f9297i);
        b bVar = this.f9300l;
        if (bVar != null && bVar.d()) {
            return this.f9300l.c(interfaceC0885q, i10);
        }
        if (this.f9302n == -1) {
            this.f9302n = v.i(interfaceC0885q, this.f9297i);
            return 0;
        }
        int iG = this.f9290b.g();
        if (iG < 32768) {
            int i11 = interfaceC0885q.read(this.f9290b.e(), iG, 32768 - iG);
            z10 = i11 == -1;
            if (!z10) {
                this.f9290b.T(iG + i11);
            } else if (this.f9290b.a() == 0) {
                l();
                return -1;
            }
        } else {
            z10 = false;
        }
        int iF = this.f9290b.f();
        int i12 = this.f9301m;
        int i13 = this.f9298j;
        if (i12 < i13) {
            B b10 = this.f9290b;
            b10.V(Math.min(i13 - i12, b10.a()));
        }
        long jE = e(this.f9290b, z10);
        int iF2 = this.f9290b.f() - iF;
        this.f9290b.U(iF);
        this.f9294f.c(this.f9290b, iF2);
        this.f9301m += iF2;
        if (jE != -1) {
            l();
            this.f9301m = 0;
            this.f9302n = jE;
        }
        if (this.f9290b.a() < 16) {
            int iA = this.f9290b.a();
            System.arraycopy(this.f9290b.e(), this.f9290b.f(), this.f9290b.e(), 0, iA);
            this.f9290b.U(0);
            this.f9290b.T(iA);
        }
        return 0;
    }

    private void n(InterfaceC0885q interfaceC0885q) {
        this.f9296h = w.d(interfaceC0885q, !this.f9291c);
        this.f9295g = 1;
    }

    private void o(InterfaceC0885q interfaceC0885q) {
        w.a aVar = new w.a(this.f9297i);
        boolean zE = false;
        while (!zE) {
            zE = w.e(interfaceC0885q, aVar);
            this.f9297i = (y) N.i(aVar.f6773a);
        }
        AbstractC2240a.e(this.f9297i);
        this.f9298j = Math.max(this.f9297i.f6778c, 6);
        ((O) N.i(this.f9294f)).d(this.f9297i.g(this.f9289a, this.f9296h));
        this.f9295g = 4;
    }

    private void p(InterfaceC0885q interfaceC0885q) throws C {
        w.i(interfaceC0885q);
        this.f9295g = 3;
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        if (j10 == 0) {
            this.f9295g = 0;
        } else {
            b bVar = this.f9300l;
            if (bVar != null) {
                bVar.h(j11);
            }
        }
        this.f9302n = j11 != 0 ? -1L : 0L;
        this.f9301m = 0;
        this.f9290b.Q(0);
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        this.f9293e = rVar;
        this.f9294f = rVar.b(0, 1);
        rVar.r();
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) throws C {
        int i11 = this.f9295g;
        if (i11 == 0) {
            n(interfaceC0885q);
            return 0;
        }
        if (i11 == 1) {
            k(interfaceC0885q);
            return 0;
        }
        if (i11 == 2) {
            p(interfaceC0885q);
            return 0;
        }
        if (i11 == 3) {
            o(interfaceC0885q);
            return 0;
        }
        if (i11 == 4) {
            g(interfaceC0885q);
            return 0;
        }
        if (i11 == 5) {
            return m(interfaceC0885q, i10);
        }
        throw new IllegalStateException();
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) throws Throwable {
        w.c(interfaceC0885q, false);
        return w.a(interfaceC0885q);
    }

    public d(int i10) {
        this.f9289a = new byte[42];
        this.f9290b = new B(new byte[32768], 0);
        this.f9291c = (i10 & 1) != 0;
        this.f9292d = new v.a();
        this.f9295g = 0;
    }

    @Override // S0.InterfaceC0884p
    public void release() {
    }
}
