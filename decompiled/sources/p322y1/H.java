package p322y1;

import S0.I;
import S0.InterfaceC0885q;
import p191o0.B;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f38472a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f38475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f38476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f38477f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p191o0.H f38473b = new p191o0.H(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f38478g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f38479h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f38480i = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B f38474c = new B();

    H(int i10) {
        this.f38472a = i10;
    }

    private int a(InterfaceC0885q interfaceC0885q) {
        this.f38474c.R(N.f33114f);
        this.f38475d = true;
        interfaceC0885q.e();
        return 0;
    }

    private int f(InterfaceC0885q interfaceC0885q, I i10, int i11) {
        int iMin = (int) Math.min(this.f38472a, interfaceC0885q.getLength());
        long j10 = 0;
        if (interfaceC0885q.getPosition() != j10) {
            i10.f6601a = j10;
            return 1;
        }
        this.f38474c.Q(iMin);
        interfaceC0885q.e();
        interfaceC0885q.n(this.f38474c.e(), 0, iMin);
        this.f38478g = g(this.f38474c, i11);
        this.f38476e = true;
        return 0;
    }

    private long g(B b10, int i10) {
        int iG = b10.g();
        for (int iF = b10.f(); iF < iG; iF++) {
            if (b10.e()[iF] == 71) {
                long jC = L.c(b10, iF, i10);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int h(InterfaceC0885q interfaceC0885q, I i10, int i11) {
        long length = interfaceC0885q.getLength();
        int iMin = (int) Math.min(this.f38472a, length);
        long j10 = length - ((long) iMin);
        if (interfaceC0885q.getPosition() != j10) {
            i10.f6601a = j10;
            return 1;
        }
        this.f38474c.Q(iMin);
        interfaceC0885q.e();
        interfaceC0885q.n(this.f38474c.e(), 0, iMin);
        this.f38479h = i(this.f38474c, i11);
        this.f38477f = true;
        return 0;
    }

    private long i(B b10, int i10) {
        int iF = b10.f();
        int iG = b10.g();
        for (int i11 = iG - 188; i11 >= iF; i11--) {
            if (L.b(b10.e(), iF, iG, i11)) {
                long jC = L.c(b10, i11, i10);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    public long b() {
        return this.f38480i;
    }

    public p191o0.H c() {
        return this.f38473b;
    }

    public boolean d() {
        return this.f38475d;
    }

    public int e(InterfaceC0885q interfaceC0885q, I i10, int i11) {
        if (i11 <= 0) {
            return a(interfaceC0885q);
        }
        if (!this.f38477f) {
            return h(interfaceC0885q, i10, i11);
        }
        if (this.f38479h == -9223372036854775807L) {
            return a(interfaceC0885q);
        }
        if (!this.f38476e) {
            return f(interfaceC0885q, i10, i11);
        }
        long j10 = this.f38478g;
        if (j10 == -9223372036854775807L) {
            return a(interfaceC0885q);
        }
        this.f38480i = this.f38473b.c(this.f38479h) - this.f38473b.b(j10);
        return a(interfaceC0885q);
    }
}
