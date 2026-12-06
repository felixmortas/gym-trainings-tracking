package p001a0;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    double f10186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    double f10187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f10189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f10190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f10191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private double f10192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private double f10193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private double f10194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b.p f10195j;

    public g() {
        this.f10186a = Math.sqrt(1500.0d);
        this.f10187b = 0.5d;
        this.f10188c = false;
        this.f10194i = Double.MAX_VALUE;
        this.f10195j = new b.p();
    }

    private void b() {
        if (this.f10188c) {
            return;
        }
        if (this.f10194i == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d10 = this.f10187b;
        if (d10 > 1.0d) {
            double d11 = this.f10186a;
            this.f10191f = ((-d10) * d11) + (d11 * Math.sqrt((d10 * d10) - 1.0d));
            double d12 = this.f10187b;
            double d13 = this.f10186a;
            this.f10192g = ((-d12) * d13) - (d13 * Math.sqrt((d12 * d12) - 1.0d));
        } else if (d10 >= 0.0d && d10 < 1.0d) {
            this.f10193h = this.f10186a * Math.sqrt(1.0d - (d10 * d10));
        }
        this.f10188c = true;
    }

    public float a() {
        return (float) this.f10194i;
    }

    public boolean c(float f10, float f11) {
        return ((double) Math.abs(f11)) < this.f10190e && ((double) Math.abs(f10 - a())) < this.f10189d;
    }

    public g d(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f10187b = f10;
        this.f10188c = false;
        return this;
    }

    public g e(float f10) {
        this.f10194i = f10;
        return this;
    }

    public g f(float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f10186a = Math.sqrt(f10);
        this.f10188c = false;
        return this;
    }

    void g(double d10) {
        double dAbs = Math.abs(d10);
        this.f10189d = dAbs;
        this.f10190e = dAbs * 62.5d;
    }

    b.p h(double d10, double d11, long j10) {
        double dPow;
        double dCos;
        b();
        double d12 = j10 / 1000.0d;
        double d13 = d10 - this.f10194i;
        double d14 = this.f10187b;
        if (d14 > 1.0d) {
            double d15 = this.f10192g;
            double d16 = this.f10191f;
            double d17 = d13 - (((d15 * d13) - d11) / (d15 - d16));
            double d18 = ((d13 * d15) - d11) / (d15 - d16);
            dPow = (Math.pow(2.718281828459045d, d15 * d12) * d17) + (Math.pow(2.718281828459045d, this.f10191f * d12) * d18);
            double d19 = this.f10192g;
            double dPow2 = d17 * d19 * Math.pow(2.718281828459045d, d19 * d12);
            double d20 = this.f10191f;
            dCos = dPow2 + (d18 * d20 * Math.pow(2.718281828459045d, d20 * d12));
        } else if (d14 == 1.0d) {
            double d21 = this.f10186a;
            double d22 = d11 + (d21 * d13);
            double d23 = d13 + (d22 * d12);
            dPow = Math.pow(2.718281828459045d, (-d21) * d12) * d23;
            double dPow3 = d23 * Math.pow(2.718281828459045d, (-this.f10186a) * d12);
            double d24 = this.f10186a;
            dCos = (d22 * Math.pow(2.718281828459045d, (-d24) * d12)) + (dPow3 * (-d24));
        } else {
            double d25 = 1.0d / this.f10193h;
            double d26 = this.f10186a;
            double d27 = d25 * ((d14 * d26 * d13) + d11);
            dPow = Math.pow(2.718281828459045d, (-d14) * d26 * d12) * ((Math.cos(this.f10193h * d12) * d13) + (Math.sin(this.f10193h * d12) * d27));
            double d28 = this.f10186a;
            double d29 = this.f10187b;
            double dPow4 = Math.pow(2.718281828459045d, (-d29) * d28 * d12);
            double d30 = this.f10193h;
            double dSin = (-d30) * d13 * Math.sin(d30 * d12);
            double d31 = this.f10193h;
            dCos = ((-d28) * dPow * d29) + (dPow4 * (dSin + (d27 * d31 * Math.cos(d31 * d12))));
        }
        b.p pVar = this.f10195j;
        pVar.f10177a = (float) (dPow + this.f10194i);
        pVar.f10178b = (float) dCos;
        return pVar;
    }

    public g(float f10) {
        this.f10186a = Math.sqrt(1500.0d);
        this.f10187b = 0.5d;
        this.f10188c = false;
        this.f10194i = Double.MAX_VALUE;
        this.f10195j = new b.p();
        this.f10194i = f10;
    }
}
