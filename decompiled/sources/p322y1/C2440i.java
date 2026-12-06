package p322y1;

import S0.AbstractC0869a;
import S0.C0881m;
import S0.O;
import S0.r;
import java.util.Arrays;
import java.util.Collections;
import p152l0.C2212t;
import p191o0.A;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.N;
import p191o0.q;

/* JADX INFO: renamed from: y1.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2440i implements InterfaceC2444m {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final byte[] f38573w = {73, 68, 51};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f38574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A f38575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B f38576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f38577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f38578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f38579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private O f38580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private O f38581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f38582i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f38583j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f38584k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f38585l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f38586m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f38587n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f38588o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f38589p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f38590q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f38591r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f38592s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f38593t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private O f38594u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f38595v;

    public C2440i(boolean z10) {
        this(z10, null, 0);
    }

    private void a() {
        AbstractC2240a.e(this.f38580g);
        N.i(this.f38594u);
        N.i(this.f38581h);
    }

    private void g(B b10) {
        if (b10.a() == 0) {
            return;
        }
        this.f38575b.f33082a[0] = b10.e()[b10.f()];
        this.f38575b.p(2);
        int iH = this.f38575b.h(4);
        int i10 = this.f38588o;
        if (i10 != -1 && iH != i10) {
            q();
            return;
        }
        if (!this.f38586m) {
            this.f38586m = true;
            this.f38587n = this.f38589p;
            this.f38588o = iH;
        }
        t();
    }

    private boolean h(B b10, int i10) {
        b10.U(i10 + 1);
        if (!w(b10, this.f38575b.f33082a, 1)) {
            return false;
        }
        this.f38575b.p(4);
        int iH = this.f38575b.h(1);
        int i11 = this.f38587n;
        if (i11 != -1 && iH != i11) {
            return false;
        }
        if (this.f38588o != -1) {
            if (!w(b10, this.f38575b.f33082a, 1)) {
                return true;
            }
            this.f38575b.p(2);
            if (this.f38575b.h(4) != this.f38588o) {
                return false;
            }
            b10.U(i10 + 2);
        }
        if (!w(b10, this.f38575b.f33082a, 4)) {
            return true;
        }
        this.f38575b.p(14);
        int iH2 = this.f38575b.h(13);
        if (iH2 < 7) {
            return false;
        }
        byte[] bArrE = b10.e();
        int iG = b10.g();
        int i12 = i10 + iH2;
        if (i12 >= iG) {
            return true;
        }
        byte b11 = bArrE[i12];
        if (b11 == -1) {
            int i13 = i12 + 1;
            if (i13 == iG) {
                return true;
            }
            return l((byte) -1, bArrE[i13]) && ((bArrE[i13] & 8) >> 3) == iH;
        }
        if (b11 != 73) {
            return false;
        }
        int i14 = i12 + 1;
        if (i14 == iG) {
            return true;
        }
        if (bArrE[i14] != 68) {
            return false;
        }
        int i15 = i12 + 2;
        return i15 == iG || bArrE[i15] == 51;
    }

    private boolean i(B b10, byte[] bArr, int i10) {
        int iMin = Math.min(b10.a(), i10 - this.f38583j);
        b10.l(bArr, this.f38583j, iMin);
        int i11 = this.f38583j + iMin;
        this.f38583j = i11;
        return i11 == i10;
    }

    private void j(B b10) {
        byte[] bArrE = b10.e();
        int iF = b10.f();
        int iG = b10.g();
        while (iF < iG) {
            int i10 = iF + 1;
            byte b11 = bArrE[iF];
            int i11 = b11 & 255;
            if (this.f38584k == 512 && l((byte) -1, (byte) i11) && (this.f38586m || h(b10, iF - 1))) {
                this.f38589p = (b11 & 8) >> 3;
                this.f38585l = (b11 & 1) == 0;
                if (this.f38586m) {
                    t();
                } else {
                    r();
                }
                b10.U(i10);
                return;
            }
            int i12 = this.f38584k;
            int i13 = i11 | i12;
            if (i13 == 329) {
                this.f38584k = 768;
            } else if (i13 == 511) {
                this.f38584k = 512;
            } else if (i13 == 836) {
                this.f38584k = 1024;
            } else if (i13 == 1075) {
                u();
                b10.U(i10);
                return;
            } else if (i12 != 256) {
                this.f38584k = 256;
            }
            iF = i10;
        }
        b10.U(iF);
    }

    private boolean l(byte b10, byte b11) {
        return m(((b10 & 255) << 8) | (b11 & 255));
    }

    public static boolean m(int i10) {
        return (i10 & 65526) == 65520;
    }

    private void n() {
        this.f38575b.p(0);
        if (this.f38590q) {
            this.f38575b.r(10);
        } else {
            int i10 = 2;
            int iH = this.f38575b.h(2) + 1;
            if (iH != 2) {
                q.h("AdtsReader", "Detected audio object type: " + iH + ", but assuming AAC LC.");
            } else {
                i10 = iH;
            }
            this.f38575b.r(5);
            byte[] bArrB = AbstractC0869a.b(i10, this.f38588o, this.f38575b.h(3));
            AbstractC0869a.b bVarF = AbstractC0869a.f(bArrB);
            C2212t c2212tK = new C2212t.b().a0(this.f38579f).o0("audio/mp4a-latm").O(bVarF.f6654c).N(bVarF.f6653b).p0(bVarF.f6652a).b0(Collections.singletonList(bArrB)).e0(this.f38577d).m0(this.f38578e).K();
            this.f38591r = 1024000000 / ((long) c2212tK.f31397C);
            this.f38580g.d(c2212tK);
            this.f38590q = true;
        }
        this.f38575b.r(4);
        int iH2 = this.f38575b.h(13);
        int i11 = iH2 - 7;
        if (this.f38585l) {
            i11 = iH2 - 9;
        }
        v(this.f38580g, this.f38591r, 0, i11);
    }

    private void o() {
        this.f38581h.c(this.f38576c, 10);
        this.f38576c.U(6);
        v(this.f38581h, 0L, 10, this.f38576c.G() + 10);
    }

    private void p(B b10) {
        int iMin = Math.min(b10.a(), this.f38592s - this.f38583j);
        this.f38594u.c(b10, iMin);
        int i10 = this.f38583j + iMin;
        this.f38583j = i10;
        if (i10 == this.f38592s) {
            AbstractC2240a.g(this.f38593t != -9223372036854775807L);
            this.f38594u.a(this.f38593t, 1, this.f38592s, 0, null);
            this.f38593t += this.f38595v;
            s();
        }
    }

    private void q() {
        this.f38586m = false;
        s();
    }

    private void r() {
        this.f38582i = 1;
        this.f38583j = 0;
    }

    private void s() {
        this.f38582i = 0;
        this.f38583j = 0;
        this.f38584k = 256;
    }

    private void t() {
        this.f38582i = 3;
        this.f38583j = 0;
    }

    private void u() {
        this.f38582i = 2;
        this.f38583j = f38573w.length;
        this.f38592s = 0;
        this.f38576c.U(0);
    }

    private void v(O o10, long j10, int i10, int i11) {
        this.f38582i = 4;
        this.f38583j = i10;
        this.f38594u = o10;
        this.f38595v = j10;
        this.f38592s = i11;
    }

    private boolean w(B b10, byte[] bArr, int i10) {
        if (b10.a() < i10) {
            return false;
        }
        b10.l(bArr, 0, i10);
        return true;
    }

    @Override // p322y1.InterfaceC2444m
    public void b(B b10) {
        a();
        while (b10.a() > 0) {
            int i10 = this.f38582i;
            if (i10 == 0) {
                j(b10);
            } else if (i10 == 1) {
                g(b10);
            } else if (i10 != 2) {
                if (i10 == 3) {
                    if (i(b10, this.f38575b.f33082a, this.f38585l ? 7 : 5)) {
                        n();
                    }
                } else {
                    if (i10 != 4) {
                        throw new IllegalStateException();
                    }
                    p(b10);
                }
            } else if (i(b10, this.f38576c.e(), 10)) {
                o();
            }
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void c() {
        this.f38593t = -9223372036854775807L;
        q();
    }

    @Override // p322y1.InterfaceC2444m
    public void e(r rVar, K.d dVar) {
        dVar.a();
        this.f38579f = dVar.b();
        O oB = rVar.b(dVar.c(), 1);
        this.f38580g = oB;
        this.f38594u = oB;
        if (!this.f38574a) {
            this.f38581h = new C0881m();
            return;
        }
        dVar.a();
        O oB2 = rVar.b(dVar.c(), 5);
        this.f38581h = oB2;
        oB2.d(new C2212t.b().a0(dVar.b()).o0("application/id3").K());
    }

    @Override // p322y1.InterfaceC2444m
    public void f(long j10, int i10) {
        this.f38593t = j10;
    }

    public long k() {
        return this.f38591r;
    }

    public C2440i(boolean z10, String str, int i10) {
        this.f38575b = new A(new byte[7]);
        this.f38576c = new B(Arrays.copyOf(f38573w, 10));
        s();
        this.f38587n = -1;
        this.f38588o = -1;
        this.f38591r = -9223372036854775807L;
        this.f38593t = -9223372036854775807L;
        this.f38574a = z10;
        this.f38577d = str;
        this.f38578e = i10;
    }

    @Override // p322y1.InterfaceC2444m
    public void d(boolean z10) {
    }
}
