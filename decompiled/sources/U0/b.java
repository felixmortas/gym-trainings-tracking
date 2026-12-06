package U0;

import S0.G;
import S0.I;
import S0.InterfaceC0884p;
import S0.InterfaceC0885q;
import S0.J;
import S0.O;
import S0.r;
import com.google.common.collect.c0;
import java.util.ArrayList;
import p152l0.C;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.q;
import p205p1.s;
import p205p1.u;

/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC0884p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f7782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f7783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f7784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s.a f7785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r f7787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private U0.c f7788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f7789h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private e[] f7790i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f7791j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e f7792k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f7793l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f7794m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f7795n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f7796o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f7797p;

    /* JADX INFO: renamed from: U0.b$b, reason: collision with other inner class name */
    private class C0167b implements J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f7798a;

        public C0167b(long j10) {
            this.f7798a = j10;
        }

        @Override // S0.J
        public J.a e(long j10) {
            J.a aVarI = b.this.f7790i[0].i(j10);
            for (int i10 = 1; i10 < b.this.f7790i.length; i10++) {
                J.a aVarI2 = b.this.f7790i[i10].i(j10);
                if (aVarI2.f6602a.f6608b < aVarI.f6602a.f6608b) {
                    aVarI = aVarI2;
                }
            }
            return aVarI;
        }

        @Override // S0.J
        public boolean h() {
            return true;
        }

        @Override // S0.J
        public long l() {
            return this.f7798a;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7801b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7802c;

        private c() {
        }

        public void a(B b10) {
            this.f7800a = b10.u();
            this.f7801b = b10.u();
            this.f7802c = 0;
        }

        public void b(B b10) throws C {
            a(b10);
            if (this.f7800a == 1414744396) {
                this.f7802c = b10.u();
                return;
            }
            throw C.a("LIST expected, found: " + this.f7800a, null);
        }
    }

    public b(int i10, s.a aVar) {
        this.f7785d = aVar;
        this.f7784c = (i10 & 1) == 0;
        this.f7782a = new B(12);
        this.f7783b = new c();
        this.f7787f = new G();
        this.f7790i = new e[0];
        this.f7794m = -1L;
        this.f7795n = -1L;
        this.f7793l = -1;
        this.f7789h = -9223372036854775807L;
    }

    private static void e(InterfaceC0885q interfaceC0885q) {
        if ((interfaceC0885q.getPosition() & 1) == 1) {
            interfaceC0885q.j(1);
        }
    }

    private e g(int i10) {
        for (e eVar : this.f7790i) {
            if (eVar.j(i10)) {
                return eVar;
            }
        }
        return null;
    }

    private void h(B b10) throws C {
        f fVarC = f.c(1819436136, b10);
        if (fVarC.getType() != 1819436136) {
            throw C.a("Unexpected header list type " + fVarC.getType(), null);
        }
        U0.c cVar = (U0.c) fVarC.b(U0.c.class);
        if (cVar == null) {
            throw C.a("AviHeader not found", null);
        }
        this.f7788g = cVar;
        this.f7789h = ((long) cVar.f7805c) * ((long) cVar.f7803a);
        ArrayList arrayList = new ArrayList();
        c0 it = fVarC.f7825a.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            U0.a aVar = (U0.a) it.next();
            if (aVar.getType() == 1819440243) {
                int i11 = i10 + 1;
                e eVarM = m((f) aVar, i10);
                if (eVarM != null) {
                    arrayList.add(eVarM);
                }
                i10 = i11;
            }
        }
        this.f7790i = (e[]) arrayList.toArray(new e[0]);
        this.f7787f.r();
    }

    private void k(B b10) {
        long jL = l(b10);
        while (b10.a() >= 16) {
            int iU = b10.u();
            int iU2 = b10.u();
            long jU = ((long) b10.u()) + jL;
            b10.u();
            e eVarG = g(iU);
            if (eVarG != null) {
                if ((iU2 & 16) == 16) {
                    eVarG.b(jU);
                }
                eVarG.k();
            }
        }
        for (e eVar : this.f7790i) {
            eVar.c();
        }
        this.f7797p = true;
        this.f7787f.j(new C0167b(this.f7789h));
    }

    private long l(B b10) {
        if (b10.a() < 16) {
            return 0L;
        }
        int iF = b10.f();
        b10.V(8);
        long jU = b10.u();
        long j10 = this.f7794m;
        long j11 = jU <= j10 ? j10 + 8 : 0L;
        b10.U(iF);
        return j11;
    }

    private e m(f fVar, int i10) {
        d dVar = (d) fVar.b(d.class);
        g gVar = (g) fVar.b(g.class);
        if (dVar == null) {
            q.h("AviExtractor", "Missing Stream Header");
            return null;
        }
        if (gVar == null) {
            q.h("AviExtractor", "Missing Stream Format");
            return null;
        }
        long jA = dVar.a();
        C2212t c2212t = gVar.f7827a;
        C2212t.b bVarA = c2212t.a();
        bVarA.Z(i10);
        int i11 = dVar.f7812f;
        if (i11 != 0) {
            bVarA.f0(i11);
        }
        h hVar = (h) fVar.b(h.class);
        if (hVar != null) {
            bVarA.c0(hVar.f7828a);
        }
        int iK = p152l0.B.k(c2212t.f31420n);
        if (iK != 1 && iK != 2) {
            return null;
        }
        O oB = this.f7787f.b(i10, iK);
        oB.d(bVarA.K());
        e eVar = new e(i10, iK, jA, dVar.f7811e, oB);
        this.f7789h = jA;
        return eVar;
    }

    private int n(InterfaceC0885q interfaceC0885q) {
        if (interfaceC0885q.getPosition() >= this.f7795n) {
            return -1;
        }
        e eVar = this.f7792k;
        if (eVar == null) {
            e(interfaceC0885q);
            interfaceC0885q.n(this.f7782a.e(), 0, 12);
            this.f7782a.U(0);
            int iU = this.f7782a.u();
            if (iU == 1414744396) {
                this.f7782a.U(8);
                interfaceC0885q.j(this.f7782a.u() != 1769369453 ? 8 : 12);
                interfaceC0885q.e();
                return 0;
            }
            int iU2 = this.f7782a.u();
            if (iU == 1263424842) {
                this.f7791j = interfaceC0885q.getPosition() + ((long) iU2) + 8;
                return 0;
            }
            interfaceC0885q.j(8);
            interfaceC0885q.e();
            e eVarG = g(iU);
            if (eVarG == null) {
                this.f7791j = interfaceC0885q.getPosition() + ((long) iU2);
                return 0;
            }
            eVarG.n(iU2);
            this.f7792k = eVarG;
        } else if (eVar.m(interfaceC0885q)) {
            this.f7792k = null;
        }
        return 0;
    }

    private boolean o(InterfaceC0885q interfaceC0885q, I i10) {
        boolean z10;
        if (this.f7791j != -1) {
            long position = interfaceC0885q.getPosition();
            long j10 = this.f7791j;
            if (j10 < position || j10 > 262144 + position) {
                i10.f6601a = j10;
                z10 = true;
            } else {
                interfaceC0885q.j((int) (j10 - position));
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.f7791j = -1L;
        return z10;
    }

    @Override // S0.InterfaceC0884p
    public void a(long j10, long j11) {
        this.f7791j = -1L;
        this.f7792k = null;
        for (e eVar : this.f7790i) {
            eVar.o(j10);
        }
        if (j10 != 0) {
            this.f7786e = 6;
        } else if (this.f7790i.length == 0) {
            this.f7786e = 0;
        } else {
            this.f7786e = 3;
        }
    }

    @Override // S0.InterfaceC0884p
    public void b(r rVar) {
        this.f7786e = 0;
        if (this.f7784c) {
            rVar = new u(rVar, this.f7785d);
        }
        this.f7787f = rVar;
        this.f7791j = -1L;
    }

    @Override // S0.InterfaceC0884p
    public int d(InterfaceC0885q interfaceC0885q, I i10) throws C {
        if (o(interfaceC0885q, i10)) {
            return 1;
        }
        switch (this.f7786e) {
            case 0:
                if (!i(interfaceC0885q)) {
                    throw C.a("AVI Header List not found", null);
                }
                interfaceC0885q.j(12);
                this.f7786e = 1;
                return 0;
            case 1:
                interfaceC0885q.readFully(this.f7782a.e(), 0, 12);
                this.f7782a.U(0);
                this.f7783b.b(this.f7782a);
                c cVar = this.f7783b;
                if (cVar.f7802c == 1819436136) {
                    this.f7793l = cVar.f7801b;
                    this.f7786e = 2;
                    return 0;
                }
                throw C.a("hdrl expected, found: " + this.f7783b.f7802c, null);
            case 2:
                int i11 = this.f7793l - 4;
                B b10 = new B(i11);
                interfaceC0885q.readFully(b10.e(), 0, i11);
                h(b10);
                this.f7786e = 3;
                return 0;
            case 3:
                if (this.f7794m != -1) {
                    long position = interfaceC0885q.getPosition();
                    long j10 = this.f7794m;
                    if (position != j10) {
                        this.f7791j = j10;
                        return 0;
                    }
                }
                interfaceC0885q.n(this.f7782a.e(), 0, 12);
                interfaceC0885q.e();
                this.f7782a.U(0);
                this.f7783b.a(this.f7782a);
                int iU = this.f7782a.u();
                int i12 = this.f7783b.f7800a;
                if (i12 == 1179011410) {
                    interfaceC0885q.j(12);
                    return 0;
                }
                if (i12 != 1414744396 || iU != 1769369453) {
                    this.f7791j = interfaceC0885q.getPosition() + ((long) this.f7783b.f7801b) + 8;
                    return 0;
                }
                long position2 = interfaceC0885q.getPosition();
                this.f7794m = position2;
                this.f7795n = position2 + ((long) this.f7783b.f7801b) + 8;
                if (!this.f7797p) {
                    if (((U0.c) AbstractC2240a.e(this.f7788g)).a()) {
                        this.f7786e = 4;
                        this.f7791j = this.f7795n;
                        return 0;
                    }
                    this.f7787f.j(new J.b(this.f7789h));
                    this.f7797p = true;
                }
                this.f7791j = interfaceC0885q.getPosition() + 12;
                this.f7786e = 6;
                return 0;
            case 4:
                interfaceC0885q.readFully(this.f7782a.e(), 0, 8);
                this.f7782a.U(0);
                int iU2 = this.f7782a.u();
                int iU3 = this.f7782a.u();
                if (iU2 == 829973609) {
                    this.f7786e = 5;
                    this.f7796o = iU3;
                } else {
                    this.f7791j = interfaceC0885q.getPosition() + ((long) iU3);
                }
                return 0;
            case 5:
                B b11 = new B(this.f7796o);
                interfaceC0885q.readFully(b11.e(), 0, this.f7796o);
                k(b11);
                this.f7786e = 6;
                this.f7791j = this.f7794m;
                return 0;
            case 6:
                return n(interfaceC0885q);
            default:
                throw new AssertionError();
        }
    }

    @Override // S0.InterfaceC0884p
    public boolean i(InterfaceC0885q interfaceC0885q) {
        interfaceC0885q.n(this.f7782a.e(), 0, 12);
        this.f7782a.U(0);
        if (this.f7782a.u() != 1179011410) {
            return false;
        }
        this.f7782a.V(4);
        return this.f7782a.u() == 541677121;
    }

    @Override // S0.InterfaceC0884p
    public void release() {
    }
}
