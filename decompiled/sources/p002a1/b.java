package p002a1;

import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.J;
import S0.r;
import p100h1.a;
import p152l0.A;
import p152l0.C2212t;
import p166m1.m;
import p191o0.AbstractC2240a;
import p191o0.B;
import p205p1.s;

/* JADX INFO: loaded from: classes.dex */
final class b implements InterfaceC0884p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private r f10198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10201e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f10203g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC0885q f10204h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f10205i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private m f10206j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f10197a = new B(6);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f10202f = -1;

    private void c(InterfaceC0885q interfaceC0885q) {
        this.f10197a.Q(2);
        interfaceC0885q.n(this.f10197a.e(), 0, 2);
        interfaceC0885q.h(this.f10197a.N() - 2);
    }

    private void e() {
        ((r) AbstractC2240a.e(this.f10198b)).r();
        this.f10198b.j(new J.b(-9223372036854775807L));
        this.f10199c = 6;
    }

    private static a g(String str, long j10) {
        c cVarA;
        if (j10 == -1 || (cVarA = f.a(str)) == null) {
            return null;
        }
        return cVarA.a(j10);
    }

    private void h(a aVar) {
        ((r) AbstractC2240a.e(this.f10198b)).b(1024, 4).d(new C2212t.b().Q("image/jpeg").h0(new A(aVar)).K());
    }

    private int k(InterfaceC0885q interfaceC0885q) {
        this.f10197a.Q(2);
        interfaceC0885q.n(this.f10197a.e(), 0, 2);
        return this.f10197a.N();
    }

    private void l(InterfaceC0885q interfaceC0885q) {
        this.f10197a.Q(2);
        interfaceC0885q.readFully(this.f10197a.e(), 0, 2);
        int iN = this.f10197a.N();
        this.f10200d = iN;
        if (iN == 65498) {
            if (this.f10202f != -1) {
                this.f10199c = 4;
                return;
            } else {
                e();
                return;
            }
        }
        if ((iN < 65488 || iN > 65497) && iN != 65281) {
            this.f10199c = 1;
        }
    }

    private void m(InterfaceC0885q interfaceC0885q) {
        String strB;
        if (this.f10200d == 65505) {
            B b10 = new B(this.f10201e);
            interfaceC0885q.readFully(b10.e(), 0, this.f10201e);
            if (this.f10203g == null && "http://ns.adobe.com/xap/1.0/".equals(b10.B()) && (strB = b10.B()) != null) {
                a aVarG = g(strB, interfaceC0885q.getLength());
                this.f10203g = aVarG;
                if (aVarG != null) {
                    this.f10202f = aVarG.f29282d;
                }
            }
        } else {
            interfaceC0885q.j(this.f10201e);
        }
        this.f10199c = 0;
    }

    private void n(InterfaceC0885q interfaceC0885q) {
        this.f10197a.Q(2);
        interfaceC0885q.readFully(this.f10197a.e(), 0, 2);
        this.f10201e = this.f10197a.N() - 2;
        this.f10199c = 2;
    }

    private void o(InterfaceC0885q interfaceC0885q) {
        if (!interfaceC0885q.c(this.f10197a.e(), 0, 1, true)) {
            e();
            return;
        }
        interfaceC0885q.e();
        if (this.f10206j == null) {
            this.f10206j = new m(s.a.f33609a, 8);
        }
        d dVar = new d(interfaceC0885q, this.f10202f);
        this.f10205i = dVar;
        if (!this.f10206j.i(dVar)) {
            e();
        } else {
            this.f10206j.b(new e(this.f10202f, (r) AbstractC2240a.e(this.f10198b)));
            p();
        }
    }

    private void p() {
        h((a) AbstractC2240a.e(this.f10203g));
        this.f10199c = 5;
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        if (j10 == 0) {
            this.f10199c = 0;
            this.f10206j = null;
        } else if (this.f10199c == 5) {
            ((m) AbstractC2240a.e(this.f10206j)).a(j10, j11);
        }
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        this.f10198b = rVar;
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) {
        int i11 = this.f10199c;
        if (i11 == 0) {
            l(interfaceC0885q);
            return 0;
        }
        if (i11 == 1) {
            n(interfaceC0885q);
            return 0;
        }
        if (i11 == 2) {
            m(interfaceC0885q);
            return 0;
        }
        if (i11 == 4) {
            long position = interfaceC0885q.getPosition();
            long j10 = this.f10202f;
            if (position != j10) {
                i10.f6601a = j10;
                return 1;
            }
            o(interfaceC0885q);
            return 0;
        }
        if (i11 != 5) {
            if (i11 == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.f10205i == null || interfaceC0885q != this.f10204h) {
            this.f10204h = interfaceC0885q;
            this.f10205i = new d(interfaceC0885q, this.f10202f);
        }
        int iD = ((m) AbstractC2240a.e(this.f10206j)).d(this.f10205i, i10);
        if (iD == 1) {
            i10.f6601a += this.f10202f;
        }
        return iD;
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) {
        if (k(interfaceC0885q) != 65496) {
            return false;
        }
        int iK = k(interfaceC0885q);
        this.f10200d = iK;
        if (iK == 65504) {
            c(interfaceC0885q);
            this.f10200d = k(interfaceC0885q);
        }
        if (this.f10200d != 65505) {
            return false;
        }
        interfaceC0885q.h(2);
        this.f10197a.Q(6);
        interfaceC0885q.n(this.f10197a.e(), 0, 6);
        return this.f10197a.J() == 1165519206 && this.f10197a.N() == 0;
    }

    @Override // S0.InterfaceC0884p
    public void release() {
        m mVar = this.f10206j;
        if (mVar != null) {
            mVar.release();
        }
    }
}
