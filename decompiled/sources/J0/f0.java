package J0;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import p152l0.C2212t;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
final class f0 implements C, O0.l.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p230r0.k f3982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r0.g.a f3983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p230r0.C f3984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final O0.k f3985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final K.a f3986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l0 f3987f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f3989h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final C2212t f3991j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f3992k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f3993l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    byte[] f3994m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f3995n;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayList f3988g = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final O0.l f3990i = new O0.l("SingleSampleMediaPeriod");

    private final class b implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3997b;

        private b() {
        }

        private void a() {
            if (this.f3997b) {
                return;
            }
            f0.this.f3986e.h(p152l0.B.k(f0.this.f3991j.f31420n), f0.this.f3991j, 0, null, 0L);
            this.f3997b = true;
        }

        @Override // J0.b0
        public boolean b() {
            return f0.this.f3993l;
        }

        @Override // J0.b0
        public void c() throws IOException {
            f0 f0Var = f0.this;
            if (f0Var.f3992k) {
                return;
            }
            f0Var.f3990i.c();
        }

        public void d() {
            if (this.f3996a == 2) {
                this.f3996a = 1;
            }
        }

        @Override // J0.b0
        public int j(p282v0.A a10, p269u0.f fVar, int i10) {
            a();
            f0 f0Var = f0.this;
            boolean z10 = f0Var.f3993l;
            if (z10 && f0Var.f3994m == null) {
                this.f3996a = 2;
            }
            int i11 = this.f3996a;
            if (i11 == 2) {
                fVar.f(4);
                return -4;
            }
            if ((i10 & 2) != 0 || i11 == 0) {
                a10.f36293b = f0Var.f3991j;
                this.f3996a = 1;
                return -5;
            }
            if (!z10) {
                return -3;
            }
            AbstractC2240a.e(f0Var.f3994m);
            fVar.f(1);
            fVar.f36091f = 0L;
            if ((i10 & 4) == 0) {
                fVar.r(f0.this.f3995n);
                ByteBuffer byteBuffer = fVar.f36089d;
                f0 f0Var2 = f0.this;
                byteBuffer.put(f0Var2.f3994m, 0, f0Var2.f3995n);
            }
            if ((i10 & 1) == 0) {
                this.f3996a = 2;
            }
            return -4;
        }

        @Override // J0.b0
        public int r(long j10) {
            a();
            if (j10 <= 0 || this.f3996a == 2) {
                return 0;
            }
            this.f3996a = 2;
            return 1;
        }
    }

    public f0(p230r0.k kVar, r0.g.a aVar, p230r0.C c10, C2212t c2212t, long j10, O0.k kVar2, K.a aVar2, boolean z10) {
        this.f3982a = kVar;
        this.f3983b = aVar;
        this.f3984c = c10;
        this.f3991j = c2212t;
        this.f3989h = j10;
        this.f3985d = kVar2;
        this.f3986e = aVar2;
        this.f3992k = z10;
        this.f3987f = new l0(new p152l0.L(c2212t));
    }

    @Override // J0.C, J0.c0
    public boolean a(androidx.media3.exoplayer.W w10) {
        if (this.f3993l || this.f3990i.j() || this.f3990i.i()) {
            return false;
        }
        p230r0.g gVarA = this.f3983b.a();
        p230r0.C c10 = this.f3984c;
        if (c10 != null) {
            gVarA.m(c10);
        }
        c cVar = new c(this.f3982a, gVarA);
        this.f3986e.t(new C0807y(cVar.f3999a, this.f3982a, this.f3990i.n(cVar, this, this.f3985d.b(1))), 1, -1, this.f3991j, 0, null, 0L, this.f3989h);
        return true;
    }

    @Override // O0.l.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void i(c cVar, long j10, long j11, boolean z10) {
        p230r0.A a10 = cVar.f4001c;
        C0807y c0807y = new C0807y(cVar.f3999a, cVar.f4000b, a10.p(), a10.q(), j10, j11, a10.o());
        this.f3985d.c(cVar.f3999a);
        this.f3986e.k(c0807y, 1, -1, null, 0, null, 0L, this.f3989h);
    }

    @Override // J0.C, J0.c0
    public long d() {
        return (this.f3993l || this.f3990i.j()) ? Long.MIN_VALUE : 0L;
    }

    @Override // J0.C, J0.c0
    public boolean e() {
        return this.f3990i.j();
    }

    @Override // J0.C, J0.c0
    public long f() {
        return this.f3993l ? Long.MIN_VALUE : 0L;
    }

    @Override // O0.l.b
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void m(c cVar, long j10, long j11) {
        this.f3995n = (int) cVar.f4001c.o();
        this.f3994m = (byte[]) AbstractC2240a.e(cVar.f4002d);
        this.f3993l = true;
        p230r0.A a10 = cVar.f4001c;
        C0807y c0807y = new C0807y(cVar.f3999a, cVar.f4000b, a10.p(), a10.q(), j10, j11, this.f3995n);
        this.f3985d.c(cVar.f3999a);
        this.f3986e.n(c0807y, 1, -1, this.f3991j, 0, null, 0L, this.f3989h);
    }

    @Override // J0.C
    public long k(long j10) {
        for (int i10 = 0; i10 < this.f3988g.size(); i10++) {
            ((b) this.f3988g.get(i10)).d();
        }
        return j10;
    }

    @Override // J0.C
    public long l() {
        return -9223372036854775807L;
    }

    @Override // J0.C
    public long n(N0.x[] xVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10) {
        for (int i10 = 0; i10 < xVarArr.length; i10++) {
            b0 b0Var = b0VarArr[i10];
            if (b0Var != null && (xVarArr[i10] == null || !zArr[i10])) {
                this.f3988g.remove(b0Var);
                b0VarArr[i10] = null;
            }
            if (b0VarArr[i10] == null && xVarArr[i10] != null) {
                b bVar = new b();
                this.f3988g.add(bVar);
                b0VarArr[i10] = bVar;
                zArr2[i10] = true;
            }
        }
        return j10;
    }

    @Override // O0.l.b
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public O0.l.c o(c cVar, long j10, long j11, IOException iOException, int i10) {
        O0.l.c cVarH;
        p230r0.A a10 = cVar.f4001c;
        C0807y c0807y = new C0807y(cVar.f3999a, cVar.f4000b, a10.p(), a10.q(), j10, j11, a10.o());
        long jD = this.f3985d.d(new O0.k.c(c0807y, new B(1, -1, this.f3991j, 0, null, 0L, p191o0.N.A1(this.f3989h)), iOException, i10));
        boolean z10 = jD == -9223372036854775807L || i10 >= this.f3985d.b(1);
        if (this.f3992k && z10) {
            p191o0.q.i("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.f3993l = true;
            cVarH = O0.l.f5339f;
        } else {
            cVarH = jD != -9223372036854775807L ? O0.l.h(false, jD) : O0.l.f5340g;
        }
        O0.l.c cVar2 = cVarH;
        boolean zC = cVar2.c();
        this.f3986e.p(c0807y, 1, -1, this.f3991j, 0, null, 0L, this.f3989h, iOException, !zC);
        if (!zC) {
            this.f3985d.c(cVar.f3999a);
        }
        return cVar2;
    }

    public void r() {
        this.f3990i.l();
    }

    @Override // J0.C
    public void s(C.a aVar, long j10) {
        aVar.m(this);
    }

    @Override // J0.C
    public l0 t() {
        return this.f3987f;
    }

    static final class c implements O0.l.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f3999a = C0807y.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p230r0.k f4000b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p230r0.A f4001c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f4002d;

        public c(p230r0.k kVar, p230r0.g gVar) {
            this.f4000b = kVar;
            this.f4001c = new p230r0.A(gVar);
        }

        @Override // O0.l.e
        public void load() {
            this.f4001c.r();
            try {
                this.f4001c.a(this.f4000b);
                int i10 = 0;
                while (i10 != -1) {
                    int iO = (int) this.f4001c.o();
                    byte[] bArr = this.f4002d;
                    if (bArr == null) {
                        this.f4002d = new byte[1024];
                    } else if (iO == bArr.length) {
                        this.f4002d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    p230r0.A a10 = this.f4001c;
                    byte[] bArr2 = this.f4002d;
                    i10 = a10.read(bArr2, iO, bArr2.length - iO);
                }
            } finally {
                p230r0.j.a(this.f4001c);
            }
        }

        @Override // O0.l.e
        public void b() {
        }
    }

    @Override // J0.C
    public void q() {
    }

    @Override // J0.C, J0.c0
    public void h(long j10) {
    }

    @Override // J0.C
    public long g(long j10, p282v0.F f10) {
        return j10;
    }

    @Override // J0.C
    public void u(long j10, boolean z10) {
    }
}
