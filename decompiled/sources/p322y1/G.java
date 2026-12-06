package p322y1;

import S0.AbstractC0873e;
import S0.InterfaceC0885q;
import p191o0.B;
import p191o0.H;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
final class G extends AbstractC0873e {

    private static final class a implements AbstractC0873e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final H f38468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final B f38469b = new B();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f38470c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f38471d;

        public a(int i10, H h10, int i11) {
            this.f38470c = i10;
            this.f38468a = h10;
            this.f38471d = i11;
        }

        private AbstractC0873e.C0141e c(B b10, long j10, long j11) {
            int iA;
            int iA2;
            int iG = b10.g();
            long j12 = -1;
            long j13 = -1;
            long j14 = -9223372036854775807L;
            while (b10.a() >= 188 && (iA2 = (iA = L.a(b10.e(), b10.f(), iG)) + 188) <= iG) {
                long jC = L.c(b10, iA, this.f38470c);
                if (jC != -9223372036854775807L) {
                    long jB = this.f38468a.b(jC);
                    if (jB > j10) {
                        return j14 == -9223372036854775807L ? AbstractC0873e.C0141e.d(jB, j11) : AbstractC0873e.C0141e.e(j11 + j13);
                    }
                    if (100000 + jB > j10) {
                        return AbstractC0873e.C0141e.e(j11 + ((long) iA));
                    }
                    j13 = iA;
                    j14 = jB;
                }
                b10.U(iA2);
                j12 = iA2;
            }
            return j14 != -9223372036854775807L ? AbstractC0873e.C0141e.f(j14, j11 + j12) : AbstractC0873e.C0141e.f6705d;
        }

        @Override // S0.AbstractC0873e.f
        public AbstractC0873e.C0141e a(InterfaceC0885q interfaceC0885q, long j10) {
            long position = interfaceC0885q.getPosition();
            int iMin = (int) Math.min(this.f38471d, interfaceC0885q.getLength() - position);
            this.f38469b.Q(iMin);
            interfaceC0885q.n(this.f38469b.e(), 0, iMin);
            return c(this.f38469b, j10, position);
        }

        @Override // S0.AbstractC0873e.f
        public void b() {
            this.f38469b.R(N.f33114f);
        }
    }

    public G(H h10, long j10, long j11, int i10, int i11) {
        super(new AbstractC0873e.b(), new a(i10, h10, i11), j10, 0L, j10 + 1, 0L, j11, 188L, 940);
    }
}
