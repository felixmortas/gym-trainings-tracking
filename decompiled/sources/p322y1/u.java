package p322y1;

import S0.O;
import S0.r;
import com.google.common.collect.AbstractC1768x;
import p152l0.C;
import p152l0.C2212t;
import p191o0.A;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class u implements InterfaceC2444m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f38790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f38791f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f38794i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f38796k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f38797l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f38799n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f38800o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f38804s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f38806u;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f38789d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f38786a = new B(new byte[15], 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A f38787b = new A();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B f38788c = new B();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private v.b f38801p = new v.b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f38802q = -2147483647;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f38803r = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f38805t = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f38795j = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f38798m = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private double f38792g = -9.223372036854776E18d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private double f38793h = -9.223372036854776E18d;

    private void a(B b10, B b11, boolean z10) {
        int iF = b10.f();
        int iMin = Math.min(b10.a(), b11.a());
        b10.l(b11.e(), b11.f(), iMin);
        b11.V(iMin);
        if (z10) {
            b10.U(iF);
        }
    }

    private void g() {
        int i10;
        if (this.f38806u) {
            this.f38795j = false;
            i10 = 1;
        } else {
            i10 = 0;
        }
        double d10 = (((double) (this.f38803r - this.f38804s)) * 1000000.0d) / ((double) this.f38802q);
        long jRound = Math.round(this.f38792g);
        if (this.f38794i) {
            this.f38794i = false;
            this.f38792g = this.f38793h;
        } else {
            this.f38792g += d10;
        }
        this.f38791f.a(jRound, i10, this.f38800o, 0, null);
        this.f38806u = false;
        this.f38804s = 0;
        this.f38800o = 0;
    }

    private void h(A a10) throws C {
        v.c cVarH = v.h(a10);
        this.f38802q = cVarH.f38811b;
        this.f38803r = cVarH.f38812c;
        long j10 = this.f38805t;
        long j11 = this.f38801p.f38808b;
        if (j10 != j11) {
            this.f38805t = j11;
            String str = "mhm1";
            if (cVarH.f38810a != -1) {
                str = "mhm1" + String.format(".%02X", Integer.valueOf(cVarH.f38810a));
            }
            byte[] bArr = cVarH.f38813d;
            this.f38791f.d(new C2212t.b().a0(this.f38790e).o0("audio/mhm1").p0(this.f38802q).O(str).b0((bArr == null || bArr.length <= 0) ? null : AbstractC1768x.y(N.f33114f, bArr)).K());
        }
        this.f38806u = true;
    }

    private boolean i() throws C {
        int iG = this.f38786a.g();
        this.f38787b.o(this.f38786a.e(), iG);
        boolean zG = v.g(this.f38787b, this.f38801p);
        if (zG) {
            this.f38799n = 0;
            this.f38800o += this.f38801p.f38809c + iG;
        }
        return zG;
    }

    private boolean j(int i10) {
        return i10 == 1 || i10 == 17;
    }

    private boolean k(B b10) {
        int i10 = this.f38796k;
        if ((i10 & 2) == 0) {
            b10.U(b10.g());
            return false;
        }
        if ((i10 & 4) != 0) {
            return true;
        }
        while (b10.a() > 0) {
            int i11 = this.f38797l << 8;
            this.f38797l = i11;
            int iH = i11 | b10.H();
            this.f38797l = iH;
            if (v.e(iH)) {
                b10.U(b10.f() - 3);
                this.f38797l = 0;
                return true;
            }
        }
        return false;
    }

    private void l(B b10) {
        int iMin = Math.min(b10.a(), this.f38801p.f38809c - this.f38799n);
        this.f38791f.c(b10, iMin);
        this.f38799n += iMin;
    }

    @Override // p322y1.InterfaceC2444m
    public void b(B b10) throws C {
        AbstractC2240a.i(this.f38791f);
        while (b10.a() > 0) {
            int i10 = this.f38789d;
            if (i10 != 0) {
                if (i10 == 1) {
                    a(b10, this.f38786a, false);
                    if (this.f38786a.a() != 0) {
                        this.f38798m = false;
                    } else if (i()) {
                        this.f38786a.U(0);
                        O o10 = this.f38791f;
                        B b11 = this.f38786a;
                        o10.c(b11, b11.g());
                        this.f38786a.Q(2);
                        this.f38788c.Q(this.f38801p.f38809c);
                        this.f38798m = true;
                        this.f38789d = 2;
                    } else if (this.f38786a.g() < 15) {
                        B b12 = this.f38786a;
                        b12.T(b12.g() + 1);
                        this.f38798m = false;
                    }
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException();
                    }
                    if (j(this.f38801p.f38807a)) {
                        a(b10, this.f38788c, true);
                    }
                    l(b10);
                    int i11 = this.f38799n;
                    v.b bVar = this.f38801p;
                    if (i11 == bVar.f38809c) {
                        int i12 = bVar.f38807a;
                        if (i12 == 1) {
                            h(new A(this.f38788c.e()));
                        } else if (i12 == 17) {
                            this.f38804s = v.f(new A(this.f38788c.e()));
                        } else if (i12 == 2) {
                            g();
                        }
                        this.f38789d = 1;
                    }
                }
            } else if (k(b10)) {
                this.f38789d = 1;
            }
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void c() {
        this.f38789d = 0;
        this.f38797l = 0;
        this.f38786a.Q(2);
        this.f38799n = 0;
        this.f38800o = 0;
        this.f38802q = -2147483647;
        this.f38803r = -1;
        this.f38804s = 0;
        this.f38805t = -1L;
        this.f38806u = false;
        this.f38794i = false;
        this.f38798m = true;
        this.f38795j = true;
        this.f38792g = -9.223372036854776E18d;
        this.f38793h = -9.223372036854776E18d;
    }

    @Override // p322y1.InterfaceC2444m
    public void e(r rVar, K.d dVar) {
        dVar.a();
        this.f38790e = dVar.b();
        this.f38791f = rVar.b(dVar.c(), 1);
    }

    @Override // p322y1.InterfaceC2444m
    public void f(long j10, int i10) {
        this.f38796k = i10;
        if (!this.f38795j && (this.f38800o != 0 || !this.f38798m)) {
            this.f38794i = true;
        }
        if (j10 != -9223372036854775807L) {
            if (this.f38794i) {
                this.f38793h = j10;
            } else {
                this.f38792g = j10;
            }
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void d(boolean z10) {
    }
}
