package S0;

import p191o0.AbstractC2240a;

/* JADX INFO: renamed from: S0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0873e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final a f6686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final f f6687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected c f6688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6689d;

    /* JADX INFO: renamed from: S0.e$a */
    public static class a implements J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f6690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f6691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f6692c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f6693d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f6694e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f6695f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f6696g;

        public a(d dVar, long j10, long j11, long j12, long j13, long j14, long j15) {
            this.f6690a = dVar;
            this.f6691b = j10;
            this.f6692c = j11;
            this.f6693d = j12;
            this.f6694e = j13;
            this.f6695f = j14;
            this.f6696g = j15;
        }

        @Override // S0.J
        public J.a e(long j10) {
            return new J.a(new K(j10, c.h(this.f6690a.a(j10), this.f6692c, this.f6693d, this.f6694e, this.f6695f, this.f6696g)));
        }

        @Override // S0.J
        public boolean h() {
            return true;
        }

        public long j(long j10) {
            return this.f6690a.a(j10);
        }

        @Override // S0.J
        public long l() {
            return this.f6691b;
        }
    }

    /* JADX INFO: renamed from: S0.e$c */
    protected static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f6697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f6698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f6699c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f6700d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f6701e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f6702f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f6703g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f6704h;

        protected c(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
            this.f6697a = j10;
            this.f6698b = j11;
            this.f6700d = j12;
            this.f6701e = j13;
            this.f6702f = j14;
            this.f6703g = j15;
            this.f6699c = j16;
            this.f6704h = h(j11, j12, j13, j14, j15, j16);
        }

        protected static long h(long j10, long j11, long j12, long j13, long j14, long j15) {
            if (j13 + 1 >= j14 || j11 + 1 >= j12) {
                return j13;
            }
            long j16 = (long) ((j10 - j11) * ((j14 - j13) / (j12 - j11)));
            return p191o0.N.q(((j16 + j13) - j15) - (j16 / 20), j13, j14 - 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long i() {
            return this.f6703g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long j() {
            return this.f6702f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long k() {
            return this.f6704h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long l() {
            return this.f6697a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long m() {
            return this.f6698b;
        }

        private void n() {
            this.f6704h = h(this.f6698b, this.f6700d, this.f6701e, this.f6702f, this.f6703g, this.f6699c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(long j10, long j11) {
            this.f6701e = j10;
            this.f6703g = j11;
            n();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(long j10, long j11) {
            this.f6700d = j10;
            this.f6702f = j11;
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: S0.e$d */
    public interface d {
        long a(long j10);
    }

    /* JADX INFO: renamed from: S0.e$e, reason: collision with other inner class name */
    public static final class C0141e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final C0141e f6705d = new C0141e(-3, -9223372036854775807L, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f6706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f6707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f6708c;

        private C0141e(int i10, long j10, long j11) {
            this.f6706a = i10;
            this.f6707b = j10;
            this.f6708c = j11;
        }

        public static C0141e d(long j10, long j11) {
            return new C0141e(-1, j10, j11);
        }

        public static C0141e e(long j10) {
            return new C0141e(0, -9223372036854775807L, j10);
        }

        public static C0141e f(long j10, long j11) {
            return new C0141e(-2, j10, j11);
        }
    }

    protected AbstractC0873e(d dVar, f fVar, long j10, long j11, long j12, long j13, long j14, long j15, int i10) {
        this.f6687b = fVar;
        this.f6689d = i10;
        this.f6686a = new a(dVar, j10, j11, j12, j13, j14, j15);
    }

    protected c a(long j10) {
        return new c(j10, this.f6686a.j(j10), this.f6686a.f6692c, this.f6686a.f6693d, this.f6686a.f6694e, this.f6686a.f6695f, this.f6686a.f6696g);
    }

    public final J b() {
        return this.f6686a;
    }

    public int c(InterfaceC0885q interfaceC0885q, I i10) {
        while (true) {
            c cVar = (c) AbstractC2240a.i(this.f6688c);
            long j10 = cVar.j();
            long jI = cVar.i();
            long jK = cVar.k();
            if (jI - j10 <= this.f6689d) {
                e(false, j10);
                return g(interfaceC0885q, j10, i10);
            }
            if (!i(interfaceC0885q, jK)) {
                return g(interfaceC0885q, jK, i10);
            }
            interfaceC0885q.e();
            C0141e c0141eA = this.f6687b.a(interfaceC0885q, cVar.m());
            int i11 = c0141eA.f6706a;
            if (i11 == -3) {
                e(false, jK);
                return g(interfaceC0885q, jK, i10);
            }
            if (i11 == -2) {
                cVar.p(c0141eA.f6707b, c0141eA.f6708c);
            } else {
                if (i11 != -1) {
                    if (i11 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    i(interfaceC0885q, c0141eA.f6708c);
                    e(true, c0141eA.f6708c);
                    return g(interfaceC0885q, c0141eA.f6708c, i10);
                }
                cVar.o(c0141eA.f6707b, c0141eA.f6708c);
            }
        }
    }

    public final boolean d() {
        return this.f6688c != null;
    }

    protected final void e(boolean z10, long j10) {
        this.f6688c = null;
        this.f6687b.b();
        f(z10, j10);
    }

    protected final int g(InterfaceC0885q interfaceC0885q, long j10, I i10) {
        if (j10 == interfaceC0885q.getPosition()) {
            return 0;
        }
        i10.f6601a = j10;
        return 1;
    }

    public final void h(long j10) {
        c cVar = this.f6688c;
        if (cVar == null || cVar.l() != j10) {
            this.f6688c = a(j10);
        }
    }

    protected final boolean i(InterfaceC0885q interfaceC0885q, long j10) {
        long position = j10 - interfaceC0885q.getPosition();
        if (position < 0 || position > 262144) {
            return false;
        }
        interfaceC0885q.j((int) position);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: S0.e$f */
    public interface f {
        C0141e a(InterfaceC0885q interfaceC0885q, long j10);

        default void b() {
        }
    }

    /* JADX INFO: renamed from: S0.e$b */
    public static final class b implements d {
        @Override // S0.AbstractC0873e.d
        public long a(long j10) {
            return j10;
        }
    }

    protected void f(boolean z10, long j10) {
    }
}
