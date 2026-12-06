package p322y1;

import S0.AbstractC0870b;
import S0.O;
import S0.r;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import p152l0.C2212t;
import p191o0.A;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.N;

/* JADX INFO: renamed from: y1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2434c implements InterfaceC2444m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A f38529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f38530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f38531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f38532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f38533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f38534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f38535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f38536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f38537i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f38538j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private C2212t f38539k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f38540l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f38541m;

    public C2434c() {
        this(null, 0);
    }

    private boolean a(B b10, byte[] bArr, int i10) {
        int iMin = Math.min(b10.a(), i10 - this.f38536h);
        b10.l(bArr, this.f38536h, iMin);
        int i11 = this.f38536h + iMin;
        this.f38536h = i11;
        return i11 == i10;
    }

    private void g() {
        this.f38529a.p(0);
        AbstractC0870b.C0140b c0140bF = AbstractC0870b.f(this.f38529a);
        C2212t c2212t = this.f38539k;
        if (c2212t == null || c0140bF.f6664d != c2212t.f31396B || c0140bF.f6663c != c2212t.f31397C || !N.c(c0140bF.f6661a, c2212t.f31420n)) {
            C2212t.b bVarJ0 = new C2212t.b().a0(this.f38533e).o0(c0140bF.f6661a).N(c0140bF.f6664d).p0(c0140bF.f6663c).e0(this.f38531c).m0(this.f38532d).j0(c0140bF.f6667g);
            if ("audio/ac3".equals(c0140bF.f6661a)) {
                bVarJ0.M(c0140bF.f6667g);
            }
            C2212t c2212tK = bVarJ0.K();
            this.f38539k = c2212tK;
            this.f38534f.d(c2212tK);
        }
        this.f38540l = c0140bF.f6665e;
        this.f38538j = (((long) c0140bF.f6666f) * 1000000) / ((long) this.f38539k.f31397C);
    }

    private boolean h(B b10) {
        while (true) {
            if (b10.a() <= 0) {
                return false;
            }
            if (this.f38537i) {
                int iH = b10.H();
                if (iH == 119) {
                    this.f38537i = false;
                    return true;
                }
                this.f38537i = iH == 11;
            } else {
                this.f38537i = b10.H() == 11;
            }
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void b(B b10) {
        AbstractC2240a.i(this.f38534f);
        while (b10.a() > 0) {
            int i10 = this.f38535g;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(b10.a(), this.f38540l - this.f38536h);
                        this.f38534f.c(b10, iMin);
                        int i11 = this.f38536h + iMin;
                        this.f38536h = i11;
                        if (i11 == this.f38540l) {
                            AbstractC2240a.g(this.f38541m != -9223372036854775807L);
                            this.f38534f.a(this.f38541m, 1, this.f38540l, 0, null);
                            this.f38541m += this.f38538j;
                            this.f38535g = 0;
                        }
                    }
                } else if (a(b10, this.f38530b.e(), CipherStorageKeystoreAesGcm.IV.TAG_LENGTH)) {
                    g();
                    this.f38530b.U(0);
                    this.f38534f.c(this.f38530b, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                    this.f38535g = 2;
                }
            } else if (h(b10)) {
                this.f38535g = 1;
                this.f38530b.e()[0] = 11;
                this.f38530b.e()[1] = 119;
                this.f38536h = 2;
            }
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void c() {
        this.f38535g = 0;
        this.f38536h = 0;
        this.f38537i = false;
        this.f38541m = -9223372036854775807L;
    }

    @Override // p322y1.InterfaceC2444m
    public void e(r rVar, K.d dVar) {
        dVar.a();
        this.f38533e = dVar.b();
        this.f38534f = rVar.b(dVar.c(), 1);
    }

    @Override // p322y1.InterfaceC2444m
    public void f(long j10, int i10) {
        this.f38541m = j10;
    }

    public C2434c(String str, int i10) {
        A a10 = new A(new byte[CipherStorageKeystoreAesGcm.IV.TAG_LENGTH]);
        this.f38529a = a10;
        this.f38530b = new B(a10.f33082a);
        this.f38535g = 0;
        this.f38541m = -9223372036854775807L;
        this.f38531c = str;
        this.f38532d = i10;
    }

    @Override // p322y1.InterfaceC2444m
    public void d(boolean z10) {
    }
}
