package p322y1;

import S0.AbstractC0883o;
import S0.O;
import S0.r;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.google.common.primitives.f;
import java.util.concurrent.atomic.AtomicInteger;
import p152l0.C;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.N;

/* JADX INFO: renamed from: y1.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2442k implements InterfaceC2444m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f38598a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f38600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f38601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f38602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f38603f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f38605h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f38606i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f38607j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private C2212t f38608k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f38609l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f38610m;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f38604g = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f38613p = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f38599b = new AtomicInteger();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f38611n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f38612o = -1;

    public C2442k(String str, int i10, int i11) {
        this.f38598a = new B(new byte[i11]);
        this.f38600c = str;
        this.f38601d = i10;
    }

    private boolean a(B b10, byte[] bArr, int i10) {
        int iMin = Math.min(b10.a(), i10 - this.f38605h);
        b10.l(bArr, this.f38605h, iMin);
        int i11 = this.f38605h + iMin;
        this.f38605h = i11;
        return i11 == i10;
    }

    private void g() {
        byte[] bArrE = this.f38598a.e();
        if (this.f38608k == null) {
            C2212t c2212tH = AbstractC0883o.h(bArrE, this.f38602e, this.f38600c, this.f38601d, null);
            this.f38608k = c2212tH;
            this.f38603f.d(c2212tH);
        }
        this.f38609l = AbstractC0883o.b(bArrE);
        this.f38607j = f.d(N.g1(AbstractC0883o.g(bArrE), this.f38608k.f31397C));
    }

    private void h() throws C {
        AbstractC0883o.b bVarI = AbstractC0883o.i(this.f38598a.e());
        k(bVarI);
        this.f38609l = bVarI.f6767d;
        long j10 = bVarI.f6768e;
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        this.f38607j = j10;
    }

    private void i() throws C {
        AbstractC0883o.b bVarK = AbstractC0883o.k(this.f38598a.e(), this.f38599b);
        if (this.f38610m == 3) {
            k(bVarK);
        }
        this.f38609l = bVarK.f6767d;
        long j10 = bVarK.f6768e;
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        this.f38607j = j10;
    }

    private boolean j(B b10) {
        while (b10.a() > 0) {
            int i10 = this.f38606i << 8;
            this.f38606i = i10;
            int iH = i10 | b10.H();
            this.f38606i = iH;
            int iC = AbstractC0883o.c(iH);
            this.f38610m = iC;
            if (iC != 0) {
                byte[] bArrE = this.f38598a.e();
                int i11 = this.f38606i;
                bArrE[0] = (byte) ((i11 >> 24) & SetSpanOperation.SPAN_MAX_PRIORITY);
                bArrE[1] = (byte) ((i11 >> 16) & SetSpanOperation.SPAN_MAX_PRIORITY);
                bArrE[2] = (byte) ((i11 >> 8) & SetSpanOperation.SPAN_MAX_PRIORITY);
                bArrE[3] = (byte) (i11 & SetSpanOperation.SPAN_MAX_PRIORITY);
                this.f38605h = 4;
                this.f38606i = 0;
                return true;
            }
        }
        return false;
    }

    private void k(AbstractC0883o.b bVar) {
        int i10;
        int i11 = bVar.f6765b;
        if (i11 == -2147483647 || (i10 = bVar.f6766c) == -1) {
            return;
        }
        C2212t c2212t = this.f38608k;
        if (c2212t != null && i10 == c2212t.f31396B && i11 == c2212t.f31397C && N.c(bVar.f6764a, c2212t.f31420n)) {
            return;
        }
        C2212t c2212t2 = this.f38608k;
        C2212t c2212tK = (c2212t2 == null ? new C2212t.b() : c2212t2.a()).a0(this.f38602e).o0(bVar.f6764a).N(bVar.f6766c).p0(bVar.f6765b).e0(this.f38600c).m0(this.f38601d).K();
        this.f38608k = c2212tK;
        this.f38603f.d(c2212tK);
    }

    @Override // p322y1.InterfaceC2444m
    public void b(B b10) throws C {
        AbstractC2240a.i(this.f38603f);
        while (b10.a() > 0) {
            switch (this.f38604g) {
                case 0:
                    if (j(b10)) {
                        int i10 = this.f38610m;
                        if (i10 == 3 || i10 == 4) {
                            this.f38604g = 4;
                        } else if (i10 != 1) {
                            this.f38604g = 2;
                        } else {
                            this.f38604g = 1;
                        }
                    }
                    break;
                case 1:
                    if (a(b10, this.f38598a.e(), 18)) {
                        g();
                        this.f38598a.U(0);
                        this.f38603f.c(this.f38598a, 18);
                        this.f38604g = 6;
                    }
                    break;
                case 2:
                    if (a(b10, this.f38598a.e(), 7)) {
                        this.f38611n = AbstractC0883o.j(this.f38598a.e());
                        this.f38604g = 3;
                    }
                    break;
                case 3:
                    if (a(b10, this.f38598a.e(), this.f38611n)) {
                        h();
                        this.f38598a.U(0);
                        this.f38603f.c(this.f38598a, this.f38611n);
                        this.f38604g = 6;
                    }
                    break;
                case 4:
                    if (a(b10, this.f38598a.e(), 6)) {
                        int iL = AbstractC0883o.l(this.f38598a.e());
                        this.f38612o = iL;
                        int i11 = this.f38605h;
                        if (i11 > iL) {
                            int i12 = i11 - iL;
                            this.f38605h = i11 - i12;
                            b10.U(b10.f() - i12);
                        }
                        this.f38604g = 5;
                    }
                    break;
                case 5:
                    if (a(b10, this.f38598a.e(), this.f38612o)) {
                        i();
                        this.f38598a.U(0);
                        this.f38603f.c(this.f38598a, this.f38612o);
                        this.f38604g = 6;
                    }
                    break;
                case 6:
                    int iMin = Math.min(b10.a(), this.f38609l - this.f38605h);
                    this.f38603f.c(b10, iMin);
                    int i13 = this.f38605h + iMin;
                    this.f38605h = i13;
                    if (i13 == this.f38609l) {
                        AbstractC2240a.g(this.f38613p != -9223372036854775807L);
                        this.f38603f.a(this.f38613p, this.f38610m == 4 ? 0 : 1, this.f38609l, 0, null);
                        this.f38613p += this.f38607j;
                        this.f38604g = 0;
                    }
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // p322y1.InterfaceC2444m
    public void c() {
        this.f38604g = 0;
        this.f38605h = 0;
        this.f38606i = 0;
        this.f38613p = -9223372036854775807L;
        this.f38599b.set(0);
    }

    @Override // p322y1.InterfaceC2444m
    public void e(r rVar, K.d dVar) {
        dVar.a();
        this.f38602e = dVar.b();
        this.f38603f = rVar.b(dVar.c(), 1);
    }

    @Override // p322y1.InterfaceC2444m
    public void f(long j10, int i10) {
        this.f38613p = j10;
    }

    @Override // p322y1.InterfaceC2444m
    public void d(boolean z10) {
    }
}
