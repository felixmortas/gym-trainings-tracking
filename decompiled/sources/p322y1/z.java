package p322y1;

import S0.AbstractC0873e;
import S0.InterfaceC0885q;
import p191o0.B;
import p191o0.H;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
final class z extends AbstractC0873e {

    private static final class b implements AbstractC0873e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final H f38834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final B f38835b;

        private AbstractC0873e.C0141e c(B b10, long j10, long j11) {
            int iF = -1;
            int iF2 = -1;
            long j12 = -9223372036854775807L;
            while (b10.a() >= 4) {
                if (z.k(b10.e(), b10.f()) != 442) {
                    b10.V(1);
                } else {
                    b10.V(4);
                    long jL = A.l(b10);
                    if (jL != -9223372036854775807L) {
                        long jB = this.f38834a.b(jL);
                        if (jB > j10) {
                            return j12 == -9223372036854775807L ? AbstractC0873e.C0141e.d(jB, j11) : AbstractC0873e.C0141e.e(j11 + ((long) iF2));
                        }
                        if (100000 + jB > j10) {
                            return AbstractC0873e.C0141e.e(j11 + ((long) b10.f()));
                        }
                        iF2 = b10.f();
                        j12 = jB;
                    }
                    d(b10);
                    iF = b10.f();
                }
            }
            return j12 != -9223372036854775807L ? AbstractC0873e.C0141e.f(j12, j11 + ((long) iF)) : AbstractC0873e.C0141e.f6705d;
        }

        private static void d(B b10) {
            int iK;
            int iG = b10.g();
            if (b10.a() < 10) {
                b10.U(iG);
                return;
            }
            b10.V(9);
            int iH = b10.H() & 7;
            if (b10.a() < iH) {
                b10.U(iG);
                return;
            }
            b10.V(iH);
            if (b10.a() < 4) {
                b10.U(iG);
                return;
            }
            if (z.k(b10.e(), b10.f()) == 443) {
                b10.V(4);
                int iN = b10.N();
                if (b10.a() < iN) {
                    b10.U(iG);
                    return;
                }
                b10.V(iN);
            }
            while (b10.a() >= 4 && (iK = z.k(b10.e(), b10.f())) != 442 && iK != 441 && (iK >>> 8) == 1) {
                b10.V(4);
                if (b10.a() < 2) {
                    b10.U(iG);
                    return;
                }
                b10.U(Math.min(b10.g(), b10.f() + b10.N()));
            }
        }

        @Override // S0.AbstractC0873e.f
        public AbstractC0873e.C0141e a(InterfaceC0885q interfaceC0885q, long j10) {
            long position = interfaceC0885q.getPosition();
            int iMin = (int) Math.min(20000L, interfaceC0885q.getLength() - position);
            this.f38835b.Q(iMin);
            interfaceC0885q.n(this.f38835b.e(), 0, iMin);
            return c(this.f38835b, j10, position);
        }

        @Override // S0.AbstractC0873e.f
        public void b() {
            this.f38835b.R(N.f33114f);
        }

        private b(H h10) {
            this.f38834a = h10;
            this.f38835b = new B();
        }
    }

    public z(H h10, long j10, long j11) {
        super(new AbstractC0873e.b(), new b(h10), j10, 0L, j10 + 1, 0L, j11, 188L, 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }
}
