package p322y1;

import S0.I;
import S0.InterfaceC0885q;
import p191o0.B;
import p191o0.H;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
final class A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f38434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f38435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f38436e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f38432a = new H(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f38437f = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f38438g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f38439h = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f38433b = new B();

    A() {
    }

    private static boolean a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    private int b(InterfaceC0885q interfaceC0885q) {
        this.f38433b.R(N.f33114f);
        this.f38434c = true;
        interfaceC0885q.e();
        return 0;
    }

    private int f(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    private int h(InterfaceC0885q interfaceC0885q, I i10) {
        int iMin = (int) Math.min(20000L, interfaceC0885q.getLength());
        long j10 = 0;
        if (interfaceC0885q.getPosition() != j10) {
            i10.f6601a = j10;
            return 1;
        }
        this.f38433b.Q(iMin);
        interfaceC0885q.e();
        interfaceC0885q.n(this.f38433b.e(), 0, iMin);
        this.f38437f = i(this.f38433b);
        this.f38435d = true;
        return 0;
    }

    private long i(B b10) {
        int iG = b10.g();
        for (int iF = b10.f(); iF < iG - 3; iF++) {
            if (f(b10.e(), iF) == 442) {
                b10.U(iF + 4);
                long jL = l(b10);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int j(InterfaceC0885q interfaceC0885q, I i10) {
        long length = interfaceC0885q.getLength();
        int iMin = (int) Math.min(20000L, length);
        long j10 = length - ((long) iMin);
        if (interfaceC0885q.getPosition() != j10) {
            i10.f6601a = j10;
            return 1;
        }
        this.f38433b.Q(iMin);
        interfaceC0885q.e();
        interfaceC0885q.n(this.f38433b.e(), 0, iMin);
        this.f38438g = k(this.f38433b);
        this.f38436e = true;
        return 0;
    }

    private long k(B b10) {
        int iF = b10.f();
        for (int iG = b10.g() - 4; iG >= iF; iG--) {
            if (f(b10.e(), iG) == 442) {
                b10.U(iG + 4);
                long jL = l(b10);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    public static long l(B b10) {
        int iF = b10.f();
        if (b10.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        b10.l(bArr, 0, 9);
        b10.U(iF);
        if (a(bArr)) {
            return m(bArr);
        }
        return -9223372036854775807L;
    }

    private static long m(byte[] bArr) {
        byte b10 = bArr[0];
        long j10 = (((((long) b10) & 56) >> 3) << 30) | ((((long) b10) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b11 = bArr[2];
        return j10 | (((((long) b11) & 248) >> 3) << 15) | ((((long) b11) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    public long c() {
        return this.f38439h;
    }

    public H d() {
        return this.f38432a;
    }

    public boolean e() {
        return this.f38434c;
    }

    public int g(InterfaceC0885q interfaceC0885q, I i10) {
        if (!this.f38436e) {
            return j(interfaceC0885q, i10);
        }
        if (this.f38438g == -9223372036854775807L) {
            return b(interfaceC0885q);
        }
        if (!this.f38435d) {
            return h(interfaceC0885q, i10);
        }
        long j10 = this.f38437f;
        if (j10 == -9223372036854775807L) {
            return b(interfaceC0885q);
        }
        this.f38439h = this.f38432a.c(this.f38438g) - this.f38432a.b(j10);
        return b(interfaceC0885q);
    }
}
