package p322y1;

import S0.AbstractC0871c;
import S0.O;
import S0.r;
import p152l0.C2212t;
import p191o0.A;
import p191o0.AbstractC2240a;
import p191o0.B;

/* JADX INFO: renamed from: y1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2437f implements InterfaceC2444m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A f38546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f38547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f38548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f38549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f38550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f38551f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f38552g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f38553h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f38554i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f38555j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f38556k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private C2212t f38557l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f38558m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f38559n;

    public C2437f() {
        this(null, 0);
    }

    private boolean a(B b10, byte[] bArr, int i10) {
        int iMin = Math.min(b10.a(), i10 - this.f38553h);
        b10.l(bArr, this.f38553h, iMin);
        int i11 = this.f38553h + iMin;
        this.f38553h = i11;
        return i11 == i10;
    }

    private void g() {
        this.f38546a.p(0);
        AbstractC0871c.b bVarD = AbstractC0871c.d(this.f38546a);
        C2212t c2212t = this.f38557l;
        if (c2212t == null || bVarD.f6671c != c2212t.f31396B || bVarD.f6670b != c2212t.f31397C || !"audio/ac4".equals(c2212t.f31420n)) {
            C2212t c2212tK = new C2212t.b().a0(this.f38550e).o0("audio/ac4").N(bVarD.f6671c).p0(bVarD.f6670b).e0(this.f38548c).m0(this.f38549d).K();
            this.f38557l = c2212tK;
            this.f38551f.d(c2212tK);
        }
        this.f38558m = bVarD.f6672d;
        this.f38556k = (((long) bVarD.f6673e) * 1000000) / ((long) this.f38557l.f31397C);
    }

    private boolean h(B b10) {
        while (true) {
            if (b10.a() <= 0) {
                return false;
            }
            if (this.f38554i) {
                int iH = b10.H();
                this.f38554i = iH == 172;
                if (iH == 64 || iH == 65) {
                    this.f38555j = iH == 65;
                    return true;
                }
            } else {
                this.f38554i = b10.H() == 172;
            }
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void b(B b10) {
        AbstractC2240a.i(this.f38551f);
        while (b10.a() > 0) {
            int i10 = this.f38552g;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(b10.a(), this.f38558m - this.f38553h);
                        this.f38551f.c(b10, iMin);
                        int i11 = this.f38553h + iMin;
                        this.f38553h = i11;
                        if (i11 == this.f38558m) {
                            AbstractC2240a.g(this.f38559n != -9223372036854775807L);
                            this.f38551f.a(this.f38559n, 1, this.f38558m, 0, null);
                            this.f38559n += this.f38556k;
                            this.f38552g = 0;
                        }
                    }
                } else if (a(b10, this.f38547b.e(), 16)) {
                    g();
                    this.f38547b.U(0);
                    this.f38551f.c(this.f38547b, 16);
                    this.f38552g = 2;
                }
            } else if (h(b10)) {
                this.f38552g = 1;
                this.f38547b.e()[0] = -84;
                this.f38547b.e()[1] = (byte) (this.f38555j ? 65 : 64);
                this.f38553h = 2;
            }
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void c() {
        this.f38552g = 0;
        this.f38553h = 0;
        this.f38554i = false;
        this.f38555j = false;
        this.f38559n = -9223372036854775807L;
    }

    @Override // p322y1.InterfaceC2444m
    public void e(r rVar, K.d dVar) {
        dVar.a();
        this.f38550e = dVar.b();
        this.f38551f = rVar.b(dVar.c(), 1);
    }

    @Override // p322y1.InterfaceC2444m
    public void f(long j10, int i10) {
        this.f38559n = j10;
    }

    public C2437f(String str, int i10) {
        A a10 = new A(new byte[16]);
        this.f38546a = a10;
        this.f38547b = new B(a10.f33082a);
        this.f38552g = 0;
        this.f38553h = 0;
        this.f38554i = false;
        this.f38555j = false;
        this.f38559n = -9223372036854775807L;
        this.f38548c = str;
        this.f38549d = i10;
    }

    @Override // p322y1.InterfaceC2444m
    public void d(boolean z10) {
    }
}
