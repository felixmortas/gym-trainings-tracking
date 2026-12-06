package p322y1;

import S0.AbstractC0869a;
import S0.O;
import S0.r;
import java.util.Collections;
import p152l0.C;
import p152l0.C2212t;
import p191o0.A;
import p191o0.AbstractC2240a;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
public final class s implements InterfaceC2444m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f38751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f38752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B f38753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final A f38754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private O f38755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f38756f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C2212t f38757g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f38758h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f38759i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f38760j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f38761k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f38762l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f38763m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f38764n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f38765o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f38766p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f38767q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f38768r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f38769s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f38770t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f38771u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f38772v;

    public s(String str, int i10) {
        this.f38751a = str;
        this.f38752b = i10;
        B b10 = new B(1024);
        this.f38753c = b10;
        this.f38754d = new A(b10.e());
        this.f38762l = -9223372036854775807L;
    }

    private static long a(A a10) {
        return a10.h((a10.h(2) + 1) * 8);
    }

    private void g(A a10) throws C {
        if (!a10.g()) {
            this.f38763m = true;
            l(a10);
        } else if (!this.f38763m) {
            return;
        }
        if (this.f38764n != 0) {
            throw C.a(null, null);
        }
        if (this.f38765o != 0) {
            throw C.a(null, null);
        }
        k(a10, j(a10));
        if (this.f38767q) {
            a10.r((int) this.f38768r);
        }
    }

    private int h(A a10) throws C {
        int iB = a10.b();
        AbstractC0869a.b bVarE = AbstractC0869a.e(a10, true);
        this.f38772v = bVarE.f6654c;
        this.f38769s = bVarE.f6652a;
        this.f38771u = bVarE.f6653b;
        return iB - a10.b();
    }

    private void i(A a10) {
        int iH = a10.h(3);
        this.f38766p = iH;
        if (iH == 0) {
            a10.r(8);
            return;
        }
        if (iH == 1) {
            a10.r(9);
            return;
        }
        if (iH == 3 || iH == 4 || iH == 5) {
            a10.r(6);
        } else {
            if (iH != 6 && iH != 7) {
                throw new IllegalStateException();
            }
            a10.r(1);
        }
    }

    private int j(A a10) throws C {
        int iH;
        if (this.f38766p != 0) {
            throw C.a(null, null);
        }
        int i10 = 0;
        do {
            iH = a10.h(8);
            i10 += iH;
        } while (iH == 255);
        return i10;
    }

    private void k(A a10, int i10) {
        int iE = a10.e();
        if ((iE & 7) == 0) {
            this.f38753c.U(iE >> 3);
        } else {
            a10.i(this.f38753c.e(), 0, i10 * 8);
            this.f38753c.U(0);
        }
        this.f38755e.c(this.f38753c, i10);
        AbstractC2240a.g(this.f38762l != -9223372036854775807L);
        this.f38755e.a(this.f38762l, 1, i10, 0, null);
        this.f38762l += this.f38770t;
    }

    private void l(A a10) throws C {
        boolean zG;
        int iH = a10.h(1);
        int iH2 = iH == 1 ? a10.h(1) : 0;
        this.f38764n = iH2;
        if (iH2 != 0) {
            throw C.a(null, null);
        }
        if (iH == 1) {
            a(a10);
        }
        if (!a10.g()) {
            throw C.a(null, null);
        }
        this.f38765o = a10.h(6);
        int iH3 = a10.h(4);
        int iH4 = a10.h(3);
        if (iH3 != 0 || iH4 != 0) {
            throw C.a(null, null);
        }
        if (iH == 0) {
            int iE = a10.e();
            int iH5 = h(a10);
            a10.p(iE);
            byte[] bArr = new byte[(iH5 + 7) / 8];
            a10.i(bArr, 0, iH5);
            C2212t c2212tK = new C2212t.b().a0(this.f38756f).o0("audio/mp4a-latm").O(this.f38772v).N(this.f38771u).p0(this.f38769s).b0(Collections.singletonList(bArr)).e0(this.f38751a).m0(this.f38752b).K();
            if (!c2212tK.equals(this.f38757g)) {
                this.f38757g = c2212tK;
                this.f38770t = 1024000000 / ((long) c2212tK.f31397C);
                this.f38755e.d(c2212tK);
            }
        } else {
            a10.r(((int) a(a10)) - h(a10));
        }
        i(a10);
        boolean zG2 = a10.g();
        this.f38767q = zG2;
        this.f38768r = 0L;
        if (zG2) {
            if (iH == 1) {
                this.f38768r = a(a10);
            } else {
                do {
                    zG = a10.g();
                    this.f38768r = (this.f38768r << 8) + ((long) a10.h(8));
                } while (zG);
            }
        }
        if (a10.g()) {
            a10.r(8);
        }
    }

    private void m(int i10) {
        this.f38753c.Q(i10);
        this.f38754d.n(this.f38753c.e());
    }

    @Override // p322y1.InterfaceC2444m
    public void b(B b10) throws C {
        AbstractC2240a.i(this.f38755e);
        while (b10.a() > 0) {
            int i10 = this.f38758h;
            if (i10 != 0) {
                if (i10 == 1) {
                    int iH = b10.H();
                    if ((iH & 224) == 224) {
                        this.f38761k = iH;
                        this.f38758h = 2;
                    } else if (iH != 86) {
                        this.f38758h = 0;
                    }
                } else if (i10 == 2) {
                    int iH2 = ((this.f38761k & (-225)) << 8) | b10.H();
                    this.f38760j = iH2;
                    if (iH2 > this.f38753c.e().length) {
                        m(this.f38760j);
                    }
                    this.f38759i = 0;
                    this.f38758h = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(b10.a(), this.f38760j - this.f38759i);
                    b10.l(this.f38754d.f33082a, this.f38759i, iMin);
                    int i11 = this.f38759i + iMin;
                    this.f38759i = i11;
                    if (i11 == this.f38760j) {
                        this.f38754d.p(0);
                        g(this.f38754d);
                        this.f38758h = 0;
                    }
                }
            } else if (b10.H() == 86) {
                this.f38758h = 1;
            }
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void c() {
        this.f38758h = 0;
        this.f38762l = -9223372036854775807L;
        this.f38763m = false;
    }

    @Override // p322y1.InterfaceC2444m
    public void e(r rVar, K.d dVar) {
        dVar.a();
        this.f38755e = rVar.b(dVar.c(), 1);
        this.f38756f = dVar.b();
    }

    @Override // p322y1.InterfaceC2444m
    public void f(long j10, int i10) {
        this.f38762l = j10;
    }

    @Override // p322y1.InterfaceC2444m
    public void d(boolean z10) {
    }
}
