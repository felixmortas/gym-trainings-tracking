package p001a0;

/* JADX INFO: loaded from: classes.dex */
public final class f extends b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private g f10183A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private float f10184B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f10185C;

    public f(e eVar) {
        super(eVar);
        this.f10183A = null;
        this.f10184B = Float.MAX_VALUE;
        this.f10185C = false;
    }

    private void w() {
        g gVar = this.f10183A;
        if (gVar == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double dA = gVar.a();
        if (dA > this.f10169g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (dA < this.f10170h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    @Override // p001a0.b
    public void d() {
        super.d();
        float f10 = this.f10184B;
        if (f10 != Float.MAX_VALUE) {
            g gVar = this.f10183A;
            if (gVar == null) {
                this.f10183A = new g(f10);
            } else {
                gVar.e(f10);
            }
            this.f10184B = Float.MAX_VALUE;
        }
    }

    @Override // p001a0.b
    public void q() {
        w();
        this.f10183A.g(g());
        super.q();
    }

    @Override // p001a0.b
    boolean s(long j10) {
        if (this.f10185C) {
            float f10 = this.f10184B;
            if (f10 != Float.MAX_VALUE) {
                this.f10183A.e(f10);
                this.f10184B = Float.MAX_VALUE;
            }
            this.f10164b = this.f10183A.a();
            this.f10163a = 0.0f;
            this.f10185C = false;
            return true;
        }
        if (this.f10184B != Float.MAX_VALUE) {
            long j11 = j10 / 2;
            b.p pVarH = this.f10183A.h(this.f10164b, this.f10163a, j11);
            this.f10183A.e(this.f10184B);
            this.f10184B = Float.MAX_VALUE;
            b.p pVarH2 = this.f10183A.h(pVarH.f10177a, pVarH.f10178b, j11);
            this.f10164b = pVarH2.f10177a;
            this.f10163a = pVarH2.f10178b;
        } else {
            b.p pVarH3 = this.f10183A.h(this.f10164b, this.f10163a, j10);
            this.f10164b = pVarH3.f10177a;
            this.f10163a = pVarH3.f10178b;
        }
        float fMax = Math.max(this.f10164b, this.f10170h);
        this.f10164b = fMax;
        float fMin = Math.min(fMax, this.f10169g);
        this.f10164b = fMin;
        if (!v(fMin, this.f10163a)) {
            return false;
        }
        this.f10164b = this.f10183A.a();
        this.f10163a = 0.0f;
        return true;
    }

    public void t(float f10) {
        if (h()) {
            this.f10184B = f10;
            return;
        }
        if (this.f10183A == null) {
            this.f10183A = new g(f10);
        }
        this.f10183A.e(f10);
        q();
    }

    public g u() {
        return this.f10183A;
    }

    boolean v(float f10, float f11) {
        return this.f10183A.c(f10, f11);
    }

    public f x(g gVar) {
        this.f10183A = gVar;
        return this;
    }

    public f(e eVar, float f10) {
        super(eVar);
        this.f10183A = null;
        this.f10184B = Float.MAX_VALUE;
        this.f10185C = false;
        this.f10183A = new g(f10);
    }

    @Override // p001a0.b
    void p(float f10) {
    }
}
