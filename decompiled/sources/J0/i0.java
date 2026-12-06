package J0;

import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
final class i0 implements C, C.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f4036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C.a f4038c;

    private static final class a implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b0 f4039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f4040b;

        public a(b0 b0Var, long j10) {
            this.f4039a = b0Var;
            this.f4040b = j10;
        }

        public b0 a() {
            return this.f4039a;
        }

        @Override // J0.b0
        public boolean b() {
            return this.f4039a.b();
        }

        @Override // J0.b0
        public void c() {
            this.f4039a.c();
        }

        @Override // J0.b0
        public int j(p282v0.A a10, p269u0.f fVar, int i10) {
            int iJ = this.f4039a.j(a10, fVar, i10);
            if (iJ == -4) {
                fVar.f36091f += this.f4040b;
            }
            return iJ;
        }

        @Override // J0.b0
        public int r(long j10) {
            return this.f4039a.r(j10 - this.f4040b);
        }
    }

    public i0(C c10, long j10) {
        this.f4036a = c10;
        this.f4037b = j10;
    }

    @Override // J0.C, J0.c0
    public boolean a(androidx.media3.exoplayer.W w10) {
        return this.f4036a.a(w10.a().f(w10.f14416a - this.f4037b).d());
    }

    public C c() {
        return this.f4036a;
    }

    @Override // J0.C, J0.c0
    public long d() {
        long jD = this.f4036a.d();
        if (jD == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jD + this.f4037b;
    }

    @Override // J0.C, J0.c0
    public boolean e() {
        return this.f4036a.e();
    }

    @Override // J0.C, J0.c0
    public long f() {
        long jF = this.f4036a.f();
        if (jF == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jF + this.f4037b;
    }

    @Override // J0.C
    public long g(long j10, p282v0.F f10) {
        return this.f4036a.g(j10 - this.f4037b, f10) + this.f4037b;
    }

    @Override // J0.C, J0.c0
    public void h(long j10) {
        this.f4036a.h(j10 - this.f4037b);
    }

    @Override // J0.c0.a
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void b(C c10) {
        ((C.a) AbstractC2240a.e(this.f4038c)).b(this);
    }

    @Override // J0.C
    public long k(long j10) {
        return this.f4036a.k(j10 - this.f4037b) + this.f4037b;
    }

    @Override // J0.C
    public long l() {
        long jL = this.f4036a.l();
        if (jL == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jL + this.f4037b;
    }

    @Override // J0.C.a
    public void m(C c10) {
        ((C.a) AbstractC2240a.e(this.f4038c)).m(this);
    }

    @Override // J0.C
    public long n(N0.x[] xVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10) {
        b0[] b0VarArr2 = new b0[b0VarArr.length];
        int i10 = 0;
        while (true) {
            b0 b0VarA = null;
            if (i10 >= b0VarArr.length) {
                break;
            }
            a aVar = (a) b0VarArr[i10];
            if (aVar != null) {
                b0VarA = aVar.a();
            }
            b0VarArr2[i10] = b0VarA;
            i10++;
        }
        long jN = this.f4036a.n(xVarArr, zArr, b0VarArr2, zArr2, j10 - this.f4037b);
        for (int i11 = 0; i11 < b0VarArr.length; i11++) {
            b0 b0Var = b0VarArr2[i11];
            if (b0Var == null) {
                b0VarArr[i11] = null;
            } else {
                b0 b0Var2 = b0VarArr[i11];
                if (b0Var2 == null || ((a) b0Var2).a() != b0Var) {
                    b0VarArr[i11] = new a(b0Var, this.f4037b);
                }
            }
        }
        return jN + this.f4037b;
    }

    @Override // J0.C
    public void q() {
        this.f4036a.q();
    }

    @Override // J0.C
    public void s(C.a aVar, long j10) {
        this.f4038c = aVar;
        this.f4036a.s(this, j10 - this.f4037b);
    }

    @Override // J0.C
    public l0 t() {
        return this.f4036a.t();
    }

    @Override // J0.C
    public void u(long j10, boolean z10) {
        this.f4036a.u(j10 - this.f4037b, z10);
    }
}
