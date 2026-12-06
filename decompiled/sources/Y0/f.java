package Y0;

import S0.C0872d;
import S0.O;
import p152l0.C;
import p152l0.C2212t;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
final class f extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f9655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B f9656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f9658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f9659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9660g;

    public f(O o10) {
        super(o10);
        this.f9655b = new B(p204p0.d.f33534a);
        this.f9656c = new B(4);
    }

    @Override // Y0.e
    protected boolean b(B b10) throws e.a {
        int iH = b10.H();
        int i10 = (iH >> 4) & 15;
        int i11 = iH & 15;
        if (i11 == 7) {
            this.f9660g = i10;
            return i10 != 5;
        }
        throw new e.a("Video format not supported: " + i11);
    }

    @Override // Y0.e
    protected boolean c(B b10, long j10) throws C {
        int iH = b10.H();
        long jR = j10 + (((long) b10.r()) * 1000);
        if (iH == 0 && !this.f9658e) {
            B b11 = new B(new byte[b10.a()]);
            b10.l(b11.e(), 0, b10.a());
            C0872d c0872dB = C0872d.b(b11);
            this.f9657d = c0872dB.f6675b;
            this.f9654a.d(new C2212t.b().o0("video/avc").O(c0872dB.f6685l).v0(c0872dB.f6676c).Y(c0872dB.f6677d).k0(c0872dB.f6684k).b0(c0872dB.f6674a).K());
            this.f9658e = true;
            return false;
        }
        if (iH != 1 || !this.f9658e) {
            return false;
        }
        int i10 = this.f9660g == 1 ? 1 : 0;
        if (!this.f9659f && i10 == 0) {
            return false;
        }
        byte[] bArrE = this.f9656c.e();
        bArrE[0] = 0;
        bArrE[1] = 0;
        bArrE[2] = 0;
        int i11 = 4 - this.f9657d;
        int i12 = 0;
        while (b10.a() > 0) {
            b10.l(this.f9656c.e(), i11, this.f9657d);
            this.f9656c.U(0);
            int iL = this.f9656c.L();
            this.f9655b.U(0);
            this.f9654a.c(this.f9655b, 4);
            this.f9654a.c(b10, iL);
            i12 = i12 + 4 + iL;
        }
        this.f9654a.a(jR, i10, i12, 0, null);
        this.f9659f = true;
        return true;
    }
}
