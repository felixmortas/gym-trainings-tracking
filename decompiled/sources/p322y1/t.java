package p322y1;

import S0.F;
import S0.O;
import S0.r;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
public final class t implements InterfaceC2444m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f38773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final F.a f38774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f38775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f38776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private O f38777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f38778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f38779g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f38780h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f38781i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f38782j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f38783k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f38784l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f38785m;

    public t() {
        this(null, 0);
    }

    private void a(B b10) {
        byte[] bArrE = b10.e();
        int iG = b10.g();
        for (int iF = b10.f(); iF < iG; iF++) {
            byte b11 = bArrE[iF];
            boolean z10 = (b11 & 255) == 255;
            boolean z11 = this.f38782j && (b11 & 224) == 224;
            this.f38782j = z10;
            if (z11) {
                b10.U(iF + 1);
                this.f38782j = false;
                this.f38773a.e()[1] = bArrE[iF];
                this.f38780h = 2;
                this.f38779g = 1;
                return;
            }
        }
        b10.U(iG);
    }

    private void g(B b10) {
        int iMin = Math.min(b10.a(), this.f38784l - this.f38780h);
        this.f38777e.c(b10, iMin);
        int i10 = this.f38780h + iMin;
        this.f38780h = i10;
        if (i10 < this.f38784l) {
            return;
        }
        AbstractC2240a.g(this.f38785m != -9223372036854775807L);
        this.f38777e.a(this.f38785m, 1, this.f38784l, 0, null);
        this.f38785m += this.f38783k;
        this.f38780h = 0;
        this.f38779g = 0;
    }

    private void h(B b10) {
        int iMin = Math.min(b10.a(), 4 - this.f38780h);
        b10.l(this.f38773a.e(), this.f38780h, iMin);
        int i10 = this.f38780h + iMin;
        this.f38780h = i10;
        if (i10 < 4) {
            return;
        }
        this.f38773a.U(0);
        if (!this.f38774b.a(this.f38773a.q())) {
            this.f38780h = 0;
            this.f38779g = 1;
            return;
        }
        F.a aVar = this.f38774b;
        this.f38784l = aVar.f6596c;
        if (!this.f38781i) {
            this.f38783k = (((long) aVar.f6600g) * 1000000) / ((long) aVar.f6597d);
            this.f38777e.d(new C2212t.b().a0(this.f38778f).o0(this.f38774b.f6595b).f0(4096).N(this.f38774b.f6598e).p0(this.f38774b.f6597d).e0(this.f38775c).m0(this.f38776d).K());
            this.f38781i = true;
        }
        this.f38773a.U(0);
        this.f38777e.c(this.f38773a, 4);
        this.f38779g = 2;
    }

    @Override // p322y1.InterfaceC2444m
    public void b(B b10) {
        AbstractC2240a.i(this.f38777e);
        while (b10.a() > 0) {
            int i10 = this.f38779g;
            if (i10 == 0) {
                a(b10);
            } else if (i10 == 1) {
                h(b10);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException();
                }
                g(b10);
            }
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void c() {
        this.f38779g = 0;
        this.f38780h = 0;
        this.f38782j = false;
        this.f38785m = -9223372036854775807L;
    }

    @Override // p322y1.InterfaceC2444m
    public void e(r rVar, K.d dVar) {
        dVar.a();
        this.f38778f = dVar.b();
        this.f38777e = rVar.b(dVar.c(), 1);
    }

    @Override // p322y1.InterfaceC2444m
    public void f(long j10, int i10) {
        this.f38785m = j10;
    }

    public t(String str, int i10) {
        this.f38779g = 0;
        B b10 = new B(4);
        this.f38773a = b10;
        b10.e()[0] = -1;
        this.f38774b = new F.a();
        this.f38785m = -9223372036854775807L;
        this.f38775c = str;
        this.f38776d = i10;
    }

    @Override // p322y1.InterfaceC2444m
    public void d(boolean z10) {
    }
}
