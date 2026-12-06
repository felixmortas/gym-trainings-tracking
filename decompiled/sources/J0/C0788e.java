package J0;

import p152l0.C2212t;
import p191o0.AbstractC2240a;

/* JADX INFO: renamed from: J0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0788e implements C, C.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f3941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C.a f3942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a[] f3943c = new a[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f3944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f3945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f3946f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C0789f.b f3947g;

    /* JADX INFO: renamed from: J0.e$a */
    private final class a implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b0 f3948a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3949b;

        public a(b0 b0Var) {
            this.f3948a = b0Var;
        }

        public void a() {
            this.f3949b = false;
        }

        @Override // J0.b0
        public boolean b() {
            return !C0788e.this.j() && this.f3948a.b();
        }

        @Override // J0.b0
        public void c() {
            this.f3948a.c();
        }

        @Override // J0.b0
        public int j(p282v0.A a10, p269u0.f fVar, int i10) {
            if (C0788e.this.j()) {
                return -3;
            }
            if (this.f3949b) {
                fVar.p(4);
                return -4;
            }
            long jF = C0788e.this.f();
            int iJ = this.f3948a.j(a10, fVar, i10);
            if (iJ == -5) {
                C2212t c2212t = (C2212t) AbstractC2240a.e(a10.f36293b);
                int i11 = c2212t.f31399E;
                if (i11 != 0 || c2212t.f31400F != 0) {
                    C0788e c0788e = C0788e.this;
                    if (c0788e.f3945e != 0) {
                        i11 = 0;
                    }
                    a10.f36293b = c2212t.a().V(i11).W(c0788e.f3946f == Long.MIN_VALUE ? c2212t.f31400F : 0).K();
                }
                return -5;
            }
            long j10 = C0788e.this.f3946f;
            if (j10 == Long.MIN_VALUE || ((iJ != -4 || fVar.f36091f < j10) && !(iJ == -3 && jF == Long.MIN_VALUE && !fVar.f36090e))) {
                return iJ;
            }
            fVar.g();
            fVar.p(4);
            this.f3949b = true;
            return -4;
        }

        @Override // J0.b0
        public int r(long j10) {
            if (C0788e.this.j()) {
                return -3;
            }
            return this.f3948a.r(j10);
        }
    }

    public C0788e(C c10, boolean z10, long j10, long j11) {
        this.f3941a = c10;
        this.f3944d = z10 ? j10 : -9223372036854775807L;
        this.f3945e = j10;
        this.f3946f = j11;
    }

    private p282v0.F c(long j10, p282v0.F f10) {
        long jQ = p191o0.N.q(f10.f36302a, 0L, j10 - this.f3945e);
        long j11 = f10.f36303b;
        long j12 = this.f3946f;
        long jQ2 = p191o0.N.q(j11, 0L, j12 == Long.MIN_VALUE ? Long.MAX_VALUE : j12 - j10);
        return (jQ == f10.f36302a && jQ2 == f10.f36303b) ? f10 : new p282v0.F(jQ, jQ2);
    }

    private static boolean v(long j10, N0.x[] xVarArr) {
        if (j10 != 0) {
            for (N0.x xVar : xVarArr) {
                if (xVar != null) {
                    C2212t c2212tQ = xVar.q();
                    if (!p152l0.B.a(c2212tQ.f31420n, c2212tQ.f31416j)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // J0.C, J0.c0
    public boolean a(androidx.media3.exoplayer.W w10) {
        return this.f3941a.a(w10);
    }

    @Override // J0.C, J0.c0
    public long d() {
        long jD = this.f3941a.d();
        if (jD != Long.MIN_VALUE) {
            long j10 = this.f3946f;
            if (j10 == Long.MIN_VALUE || jD < j10) {
                return jD;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // J0.C, J0.c0
    public boolean e() {
        return this.f3941a.e();
    }

    @Override // J0.C, J0.c0
    public long f() {
        long jF = this.f3941a.f();
        if (jF != Long.MIN_VALUE) {
            long j10 = this.f3946f;
            if (j10 == Long.MIN_VALUE || jF < j10) {
                return jF;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // J0.C
    public long g(long j10, p282v0.F f10) {
        long j11 = this.f3945e;
        if (j10 == j11) {
            return j11;
        }
        return this.f3941a.g(j10, c(j10, f10));
    }

    @Override // J0.C, J0.c0
    public void h(long j10) {
        this.f3941a.h(j10);
    }

    boolean j() {
        return this.f3944d != -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    @Override // J0.C
    public long k(long j10) {
        this.f3944d = -9223372036854775807L;
        boolean z10 = false;
        for (a aVar : this.f3943c) {
            if (aVar != null) {
                aVar.a();
            }
        }
        long jK = this.f3941a.k(j10);
        if (jK == j10) {
            z10 = true;
        } else if (jK >= this.f3945e) {
            long j11 = this.f3946f;
            if (j11 == Long.MIN_VALUE || jK <= j11) {
                z10 = true;
            }
        }
        AbstractC2240a.g(z10);
        return jK;
    }

    @Override // J0.C
    public long l() {
        if (j()) {
            long j10 = this.f3944d;
            this.f3944d = -9223372036854775807L;
            long jL = l();
            return jL != -9223372036854775807L ? jL : j10;
        }
        long jL2 = this.f3941a.l();
        if (jL2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        AbstractC2240a.g(jL2 >= this.f3945e);
        long j11 = this.f3946f;
        AbstractC2240a.g(j11 == Long.MIN_VALUE || jL2 <= j11);
        return jL2;
    }

    @Override // J0.C.a
    public void m(C c10) {
        if (this.f3947g != null) {
            return;
        }
        ((C.a) AbstractC2240a.e(this.f3942b)).m(this);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    @Override // J0.C
    public long n(N0.x[] xVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10) {
        long j11;
        boolean z10;
        this.f3943c = new a[b0VarArr.length];
        b0[] b0VarArr2 = new b0[b0VarArr.length];
        int i10 = 0;
        while (true) {
            b0 b0Var = null;
            if (i10 >= b0VarArr.length) {
                break;
            }
            a[] aVarArr = this.f3943c;
            a aVar = (a) b0VarArr[i10];
            aVarArr[i10] = aVar;
            if (aVar != null) {
                b0Var = aVar.f3948a;
            }
            b0VarArr2[i10] = b0Var;
            i10++;
        }
        long jN = this.f3941a.n(xVarArr, zArr, b0VarArr2, zArr2, j10);
        if (j()) {
            long j12 = this.f3945e;
            if (j10 == j12 && v(j12, xVarArr)) {
                j11 = jN;
            } else {
                j11 = -9223372036854775807L;
            }
        } else {
            j11 = -9223372036854775807L;
        }
        this.f3944d = j11;
        if (jN != j10) {
            if (jN >= this.f3945e) {
                long j13 = this.f3946f;
                z10 = j13 == Long.MIN_VALUE || jN <= j13;
            }
        }
        AbstractC2240a.g(z10);
        for (int i11 = 0; i11 < b0VarArr.length; i11++) {
            b0 b0Var2 = b0VarArr2[i11];
            if (b0Var2 == null) {
                this.f3943c[i11] = null;
            } else {
                a[] aVarArr2 = this.f3943c;
                a aVar2 = aVarArr2[i11];
                if (aVar2 == null || aVar2.f3948a != b0Var2) {
                    aVarArr2[i11] = new a(b0Var2);
                }
            }
            b0VarArr[i11] = this.f3943c[i11];
        }
        return jN;
    }

    @Override // J0.c0.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void b(C c10) {
        ((C.a) AbstractC2240a.e(this.f3942b)).b(this);
    }

    @Override // J0.C
    public void q() throws C0789f.b {
        C0789f.b bVar = this.f3947g;
        if (bVar != null) {
            throw bVar;
        }
        this.f3941a.q();
    }

    public void r(C0789f.b bVar) {
        this.f3947g = bVar;
    }

    @Override // J0.C
    public void s(C.a aVar, long j10) {
        this.f3942b = aVar;
        this.f3941a.s(this, j10);
    }

    @Override // J0.C
    public l0 t() {
        return this.f3941a.t();
    }

    @Override // J0.C
    public void u(long j10, boolean z10) {
        this.f3941a.u(j10, z10);
    }

    public void w(long j10, long j11) {
        this.f3945e = j10;
        this.f3946f = j11;
    }
}
