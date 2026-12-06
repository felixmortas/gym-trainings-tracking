package p153l1;

import M6.e;
import S0.C0881m;
import S0.D;
import S0.F;
import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.O;
import S0.r;
import S0.u;
import java.io.EOFException;
import java.math.RoundingMode;
import p086g1.h;
import p086g1.l;
import p086g1.n;
import p152l0.A;
import p152l0.C;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.N;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
public final class f implements InterfaceC0884p {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final u f31740u = new u() { // from class: l1.d
        @Override // S0.u
        public final InterfaceC0884p[] e() {
            return f.c();
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final h.a f31741v = new h.a() { // from class: l1.e
        @Override // g1.h.a
        public final boolean a(int i10, int i11, int i12, int i13, int i14) {
            return f.e(i10, i11, i12, i13, i14);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f31742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f31743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B f31744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final F.a f31745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final S0.B f31746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final D f31747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final O f31748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r f31749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private O f31750i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private O f31751j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f31752k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private A f31753l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f31754m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f31755n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f31756o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f31757p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private g f31758q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f31759r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f31760s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f31761t;

    public f() {
        this(0);
    }

    public static /* synthetic */ InterfaceC0884p[] c() {
        return new InterfaceC0884p[]{new f()};
    }

    public static /* synthetic */ boolean e(int i10, int i11, int i12, int i13, int i14) {
        if (i11 == 67 && i12 == 79 && i13 == 77 && (i14 == 77 || i10 == 2)) {
            return true;
        }
        if (i11 == 77 && i12 == 76 && i13 == 76) {
            return i14 == 84 || i10 == 2;
        }
        return false;
    }

    private void g() {
        AbstractC2240a.i(this.f31750i);
        N.i(this.f31749h);
    }

    private g h(InterfaceC0885q interfaceC0885q) {
        long jO;
        long jG;
        g gVarS = s(interfaceC0885q);
        c cVarR = r(this.f31753l, interfaceC0885q.getPosition());
        if (this.f31759r) {
            return new g.a();
        }
        if ((this.f31742a & 4) != 0) {
            if (cVarR != null) {
                jO = cVarR.l();
                jG = cVarR.g();
            } else if (gVarS != null) {
                jO = gVarS.l();
                jG = gVarS.g();
            } else {
                jO = o(this.f31753l);
                jG = -1;
            }
            gVarS = new b(jO, interfaceC0885q.getPosition(), jG);
        } else if (cVarR != null) {
            gVarS = cVarR;
        } else if (gVarS == null) {
            gVarS = null;
        }
        if (gVarS == null || !(gVarS.h() || (this.f31742a & 1) == 0)) {
            return n(interfaceC0885q, (this.f31742a & 2) != 0);
        }
        return gVarS;
    }

    private long k(long j10) {
        return this.f31754m + ((j10 * 1000000) / ((long) this.f31745d.f6597d));
    }

    private g m(long j10, i iVar, long j11) {
        long j12;
        long j13;
        long jA = iVar.a();
        if (jA == -9223372036854775807L) {
            return null;
        }
        long j14 = iVar.f31769c;
        if (j14 != -1) {
            long j15 = j10 + j14;
            j12 = j14 - ((long) iVar.f31767a.f6596c);
            j13 = j15;
        } else {
            if (j11 == -1) {
                return null;
            }
            j12 = (j11 - j10) - ((long) iVar.f31767a.f6596c);
            j13 = j11;
        }
        long j16 = j12;
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        return new a(j13, j10 + ((long) iVar.f31767a.f6596c), com.google.common.primitives.f.d(N.k1(j16, 8000000L, jA, roundingMode)), com.google.common.primitives.f.d(e.b(j16, iVar.f31768b, roundingMode)), false);
    }

    private g n(InterfaceC0885q interfaceC0885q, boolean z10) {
        interfaceC0885q.n(this.f31744c.e(), 0, 4);
        this.f31744c.U(0);
        this.f31745d.a(this.f31744c.q());
        return new a(interfaceC0885q.getLength(), interfaceC0885q.getPosition(), this.f31745d, z10);
    }

    private static long o(A a10) {
        if (a10 == null) {
            return -9223372036854775807L;
        }
        int iW = a10.w();
        for (int i10 = 0; i10 < iW; i10++) {
            A.b bVarV = a10.v(i10);
            if (bVarV instanceof n) {
                n nVar = (n) bVarV;
                if (nVar.f28279a.equals("TLEN")) {
                    return N.U0(Long.parseLong((String) nVar.f28293d.get(0)));
                }
            }
        }
        return -9223372036854775807L;
    }

    private static int p(B b10, int i10) {
        if (b10.g() >= i10 + 4) {
            b10.U(i10);
            int iQ = b10.q();
            if (iQ == 1483304551 || iQ == 1231971951) {
                return iQ;
            }
        }
        if (b10.g() < 40) {
            return 0;
        }
        b10.U(36);
        return b10.q() == 1447187017 ? 1447187017 : 0;
    }

    private static boolean q(int i10, long j10) {
        return ((long) (i10 & (-128000))) == (j10 & (-128000));
    }

    private static c r(A a10, long j10) {
        if (a10 == null) {
            return null;
        }
        int iW = a10.w();
        for (int i10 = 0; i10 < iW; i10++) {
            A.b bVarV = a10.v(i10);
            if (bVarV instanceof l) {
                return c.a(j10, (l) bVarV, o(a10));
            }
        }
        return null;
    }

    private g s(InterfaceC0885q interfaceC0885q) {
        int i10;
        int i11;
        B b10 = new B(this.f31745d.f6596c);
        interfaceC0885q.n(b10.e(), 0, this.f31745d.f6596c);
        F.a aVar = this.f31745d;
        int i12 = 21;
        if ((aVar.f6594a & 1) != 0) {
            if (aVar.f6598e != 1) {
                i12 = 36;
            }
        } else if (aVar.f6598e == 1) {
            i12 = 13;
        }
        int iP = p(b10, i12);
        if (iP != 1231971951) {
            if (iP == 1447187017) {
                h hVarA = h.a(interfaceC0885q.getLength(), interfaceC0885q.getPosition(), this.f31745d, b10);
                interfaceC0885q.j(this.f31745d.f6596c);
                return hVarA;
            }
            if (iP != 1483304551) {
                interfaceC0885q.e();
                return null;
            }
        }
        i iVarB = i.b(this.f31745d, b10);
        if (!this.f31746e.a() && (i10 = iVarB.f31770d) != -1 && (i11 = iVarB.f31771e) != -1) {
            S0.B b11 = this.f31746e;
            b11.f6568a = i10;
            b11.f6569b = i11;
        }
        long position = interfaceC0885q.getPosition();
        if (interfaceC0885q.getLength() != -1 && iVarB.f31769c != -1 && interfaceC0885q.getLength() != iVarB.f31769c + position) {
            q.f("Mp3Extractor", "Data size mismatch between stream (" + interfaceC0885q.getLength() + ") and Xing frame (" + (iVarB.f31769c + position) + "), using Xing value.");
        }
        interfaceC0885q.j(this.f31745d.f6596c);
        return iP == 1483304551 ? j.a(iVarB, position) : m(position, iVarB, interfaceC0885q.getLength());
    }

    private boolean t(InterfaceC0885q interfaceC0885q) {
        g gVar = this.f31758q;
        if (gVar != null) {
            long jG = gVar.g();
            if (jG != -1 && interfaceC0885q.g() > jG - 4) {
                return true;
            }
        }
        try {
            return !interfaceC0885q.c(this.f31744c.e(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private int u(InterfaceC0885q interfaceC0885q) throws Throwable {
        if (this.f31752k == 0) {
            try {
                w(interfaceC0885q, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f31758q == null) {
            g gVarH = h(interfaceC0885q);
            this.f31758q = gVarH;
            this.f31749h.j(gVarH);
            C2212t.b bVarH0 = new C2212t.b().o0(this.f31745d.f6595b).f0(4096).N(this.f31745d.f6598e).p0(this.f31745d.f6597d).V(this.f31746e.f6568a).W(this.f31746e.f6569b).h0((this.f31742a & 8) != 0 ? null : this.f31753l);
            if (this.f31758q.k() != -2147483647) {
                bVarH0.M(this.f31758q.k());
            }
            this.f31751j.d(bVarH0.K());
            this.f31756o = interfaceC0885q.getPosition();
        } else if (this.f31756o != 0) {
            long position = interfaceC0885q.getPosition();
            long j10 = this.f31756o;
            if (position < j10) {
                interfaceC0885q.j((int) (j10 - position));
            }
        }
        return v(interfaceC0885q);
    }

    private int v(InterfaceC0885q interfaceC0885q) {
        if (this.f31757p == 0) {
            interfaceC0885q.e();
            if (t(interfaceC0885q)) {
                return -1;
            }
            this.f31744c.U(0);
            int iQ = this.f31744c.q();
            if (!q(iQ, this.f31752k) || F.j(iQ) == -1) {
                interfaceC0885q.j(1);
                this.f31752k = 0;
                return 0;
            }
            this.f31745d.a(iQ);
            if (this.f31754m == -9223372036854775807L) {
                this.f31754m = this.f31758q.c(interfaceC0885q.getPosition());
                if (this.f31743b != -9223372036854775807L) {
                    this.f31754m += this.f31743b - this.f31758q.c(0L);
                }
            }
            F.a aVar = this.f31745d;
            this.f31757p = aVar.f6596c;
            g gVar = this.f31758q;
            if (gVar instanceof b) {
                b bVar = (b) gVar;
                bVar.b(k(this.f31755n + ((long) aVar.f6600g)), interfaceC0885q.getPosition() + ((long) this.f31745d.f6596c));
                if (this.f31760s && bVar.a(this.f31761t)) {
                    this.f31760s = false;
                    this.f31751j = this.f31750i;
                }
            }
        }
        int iF = this.f31751j.f(interfaceC0885q, this.f31757p, true);
        if (iF == -1) {
            return -1;
        }
        int i10 = this.f31757p - iF;
        this.f31757p = i10;
        if (i10 > 0) {
            return 0;
        }
        this.f31751j.a(k(this.f31755n), 1, this.f31745d.f6596c, 0, null);
        this.f31755n += (long) this.f31745d.f6600g;
        this.f31757p = 0;
        return 0;
    }

    private boolean w(InterfaceC0885q interfaceC0885q, boolean z10) throws Throwable {
        int iG;
        int i10;
        int iJ;
        int i11 = z10 ? 32768 : 131072;
        interfaceC0885q.e();
        if (interfaceC0885q.getPosition() == 0) {
            A a10 = this.f31747f.a(interfaceC0885q, (this.f31742a & 8) == 0 ? null : f31741v);
            this.f31753l = a10;
            if (a10 != null) {
                this.f31746e.c(a10);
            }
            iG = (int) interfaceC0885q.g();
            if (!z10) {
                interfaceC0885q.j(iG);
            }
            i10 = 0;
        } else {
            iG = 0;
            i10 = 0;
        }
        int i12 = i10;
        int i13 = i12;
        while (true) {
            if (t(interfaceC0885q)) {
                if (i12 > 0) {
                    break;
                }
                throw new EOFException();
            }
            this.f31744c.U(0);
            int iQ = this.f31744c.q();
            if ((i10 == 0 || q(iQ, i10)) && (iJ = F.j(iQ)) != -1) {
                i12++;
                if (i12 != 1) {
                    if (i12 == 4) {
                        break;
                    }
                } else {
                    this.f31745d.a(iQ);
                    i10 = iQ;
                }
                interfaceC0885q.h(iJ - 4);
            } else {
                int i14 = i13 + 1;
                if (i13 == i11) {
                    if (z10) {
                        return false;
                    }
                    throw C.a("Searched too many bytes.", null);
                }
                if (z10) {
                    interfaceC0885q.e();
                    interfaceC0885q.h(iG + i14);
                } else {
                    interfaceC0885q.j(1);
                }
                i12 = 0;
                i13 = i14;
                i10 = 0;
            }
        }
        if (z10) {
            interfaceC0885q.j(iG + i13);
        } else {
            interfaceC0885q.e();
        }
        this.f31752k = i10;
        return true;
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        this.f31752k = 0;
        this.f31754m = -9223372036854775807L;
        this.f31755n = 0L;
        this.f31757p = 0;
        this.f31761t = j11;
        g gVar = this.f31758q;
        if (!(gVar instanceof b) || ((b) gVar).a(j11)) {
            return;
        }
        this.f31760s = true;
        this.f31751j = this.f31748g;
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        this.f31749h = rVar;
        O oB = rVar.b(0, 1);
        this.f31750i = oB;
        this.f31751j = oB;
        this.f31749h.r();
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) throws Throwable {
        g();
        int iU = u(interfaceC0885q);
        if (iU == -1 && (this.f31758q instanceof b)) {
            long jK = k(this.f31755n);
            if (this.f31758q.l() != jK) {
                ((b) this.f31758q).d(jK);
                this.f31749h.j(this.f31758q);
            }
        }
        return iU;
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) {
        return w(interfaceC0885q, true);
    }

    public void l() {
        this.f31759r = true;
    }

    public f(int i10) {
        this(i10, -9223372036854775807L);
    }

    public f(int i10, long j10) {
        this.f31742a = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f31743b = j10;
        this.f31744c = new B(10);
        this.f31745d = new F.a();
        this.f31746e = new S0.B();
        this.f31754m = -9223372036854775807L;
        this.f31747f = new D();
        C0881m c0881m = new C0881m();
        this.f31748g = c0881m;
        this.f31751j = c0881m;
    }

    @Override // S0.InterfaceC0884p
    public void release() {
    }
}
