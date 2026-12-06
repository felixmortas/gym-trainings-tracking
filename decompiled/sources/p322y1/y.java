package p322y1;

import S0.r;
import p191o0.A;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.H;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
public final class y implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2444m f38822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A f38823b = new A(new byte[10]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f38824c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f38825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private H f38826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f38827f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f38828g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f38829h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f38830i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f38831j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f38832k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f38833l;

    public y(InterfaceC2444m interfaceC2444m) {
        this.f38822a = interfaceC2444m;
    }

    private boolean e(B b10, byte[] bArr, int i10) {
        int iMin = Math.min(b10.a(), i10 - this.f38825d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            b10.V(iMin);
        } else {
            b10.l(bArr, this.f38825d, iMin);
        }
        int i11 = this.f38825d + iMin;
        this.f38825d = i11;
        return i11 == i10;
    }

    private boolean f() {
        this.f38823b.p(0);
        int iH = this.f38823b.h(24);
        if (iH != 1) {
            q.h("PesReader", "Unexpected start code prefix: " + iH);
            this.f38831j = -1;
            return false;
        }
        this.f38823b.r(8);
        int iH2 = this.f38823b.h(16);
        this.f38823b.r(5);
        this.f38832k = this.f38823b.g();
        this.f38823b.r(2);
        this.f38827f = this.f38823b.g();
        this.f38828g = this.f38823b.g();
        this.f38823b.r(6);
        int iH3 = this.f38823b.h(8);
        this.f38830i = iH3;
        if (iH2 == 0) {
            this.f38831j = -1;
        } else {
            int i10 = (iH2 - 3) - iH3;
            this.f38831j = i10;
            if (i10 < 0) {
                q.h("PesReader", "Found negative packet payload size: " + this.f38831j);
                this.f38831j = -1;
            }
        }
        return true;
    }

    private void g() {
        this.f38823b.p(0);
        this.f38833l = -9223372036854775807L;
        if (this.f38827f) {
            this.f38823b.r(4);
            long jH = ((long) this.f38823b.h(3)) << 30;
            this.f38823b.r(1);
            long jH2 = jH | ((long) (this.f38823b.h(15) << 15));
            this.f38823b.r(1);
            long jH3 = jH2 | ((long) this.f38823b.h(15));
            this.f38823b.r(1);
            if (!this.f38829h && this.f38828g) {
                this.f38823b.r(4);
                long jH4 = ((long) this.f38823b.h(3)) << 30;
                this.f38823b.r(1);
                long jH5 = jH4 | ((long) (this.f38823b.h(15) << 15));
                this.f38823b.r(1);
                long jH6 = jH5 | ((long) this.f38823b.h(15));
                this.f38823b.r(1);
                this.f38826e.b(jH6);
                this.f38829h = true;
            }
            this.f38833l = this.f38826e.b(jH3);
        }
    }

    private void h(int i10) {
        this.f38824c = i10;
        this.f38825d = 0;
    }

    @Override // p322y1.K
    public void a(H h10, r rVar, K.d dVar) {
        this.f38826e = h10;
        this.f38822a.e(rVar, dVar);
    }

    @Override // p322y1.K
    public void b(B b10, int i10) {
        AbstractC2240a.i(this.f38826e);
        if ((i10 & 1) != 0) {
            int i11 = this.f38824c;
            if (i11 != 0 && i11 != 1) {
                if (i11 == 2) {
                    q.h("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f38831j != -1) {
                        q.h("PesReader", "Unexpected start indicator: expected " + this.f38831j + " more bytes");
                    }
                    this.f38822a.d(b10.g() == 0);
                }
            }
            h(1);
        }
        while (b10.a() > 0) {
            int i12 = this.f38824c;
            if (i12 == 0) {
                b10.V(b10.a());
            } else if (i12 != 1) {
                if (i12 == 2) {
                    if (e(b10, this.f38823b.f33082a, Math.min(10, this.f38830i)) && e(b10, null, this.f38830i)) {
                        g();
                        i10 |= this.f38832k ? 4 : 0;
                        this.f38822a.f(this.f38833l, i10);
                        h(3);
                    }
                } else {
                    if (i12 != 3) {
                        throw new IllegalStateException();
                    }
                    int iA = b10.a();
                    int i13 = this.f38831j;
                    int i14 = i13 == -1 ? 0 : iA - i13;
                    if (i14 > 0) {
                        iA -= i14;
                        b10.T(b10.f() + iA);
                    }
                    this.f38822a.b(b10);
                    int i15 = this.f38831j;
                    if (i15 != -1) {
                        int i16 = i15 - iA;
                        this.f38831j = i16;
                        if (i16 == 0) {
                            this.f38822a.d(false);
                            h(1);
                        }
                    }
                }
            } else if (e(b10, this.f38823b.f33082a, 9)) {
                h(f() ? 2 : 0);
            }
        }
    }

    @Override // p322y1.K
    public void c() {
        this.f38824c = 0;
        this.f38825d = 0;
        this.f38829h = false;
        this.f38822a.c();
    }

    public boolean d(boolean z10) {
        if (this.f38824c == 3 && this.f38831j == -1) {
            return (z10 && (this.f38822a instanceof n)) ? false : true;
        }
        return false;
    }
}
