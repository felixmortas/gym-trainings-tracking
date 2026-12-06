package androidx.media3.exoplayer;

import android.os.SystemClock;

/* JADX INFO: renamed from: androidx.media3.exoplayer.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1218e implements p282v0.B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f14654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f14655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f14656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f14657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f14658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f14659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f14660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f14661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f14662i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f14663j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f14664k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f14665l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f14666m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f14667n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f14668o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f14669p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f14670q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f14671r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f14672s;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.e$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f14673a = 0.97f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f14674b = 1.03f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f14675c = 1000;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f14676d = 1.0E-7f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f14677e = p191o0.N.U0(20);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f14678f = p191o0.N.U0(500);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f14679g = 0.999f;

        public C1218e a() {
            return new C1218e(this.f14673a, this.f14674b, this.f14675c, this.f14676d, this.f14677e, this.f14678f, this.f14679g);
        }
    }

    private void f(long j10) {
        long j11 = this.f14671r + (this.f14672s * 3);
        if (this.f14666m > j11) {
            float fU0 = p191o0.N.U0(this.f14656c);
            this.f14666m = com.google.common.primitives.h.b(j11, this.f14663j, this.f14666m - (((long) ((this.f14669p - 1.0f) * fU0)) + ((long) ((this.f14667n - 1.0f) * fU0))));
            return;
        }
        long jQ = p191o0.N.q(j10 - ((long) (Math.max(0.0f, this.f14669p - 1.0f) / this.f14657d)), this.f14666m, j11);
        this.f14666m = jQ;
        long j12 = this.f14665l;
        if (j12 == -9223372036854775807L || jQ <= j12) {
            return;
        }
        this.f14666m = j12;
    }

    private void g() {
        long j10;
        long j11 = this.f14661h;
        if (j11 != -9223372036854775807L) {
            j10 = this.f14662i;
            if (j10 == -9223372036854775807L) {
                long j12 = this.f14664k;
                if (j12 != -9223372036854775807L && j11 < j12) {
                    j11 = j12;
                }
                j10 = this.f14665l;
                if (j10 == -9223372036854775807L || j11 <= j10) {
                    j10 = j11;
                }
            }
        } else {
            j10 = -9223372036854775807L;
        }
        if (this.f14663j == j10) {
            return;
        }
        this.f14663j = j10;
        this.f14666m = j10;
        this.f14671r = -9223372036854775807L;
        this.f14672s = -9223372036854775807L;
        this.f14670q = -9223372036854775807L;
    }

    private static long h(long j10, long j11, float f10) {
        return (long) ((j10 * f10) + ((1.0f - f10) * j11));
    }

    private void i(long j10, long j11) {
        long j12 = j10 - j11;
        long j13 = this.f14671r;
        if (j13 == -9223372036854775807L) {
            this.f14671r = j12;
            this.f14672s = 0L;
        } else {
            long jMax = Math.max(j12, h(j13, j12, this.f14660g));
            this.f14671r = jMax;
            this.f14672s = h(this.f14672s, Math.abs(j12 - jMax), this.f14660g);
        }
    }

    @Override // p282v0.B
    public void a(l0.x.g gVar) {
        this.f14661h = p191o0.N.U0(gVar.f31569a);
        this.f14664k = p191o0.N.U0(gVar.f31570b);
        this.f14665l = p191o0.N.U0(gVar.f31571c);
        float f10 = gVar.f31572d;
        if (f10 == -3.4028235E38f) {
            f10 = this.f14654a;
        }
        this.f14668o = f10;
        float f11 = gVar.f31573e;
        if (f11 == -3.4028235E38f) {
            f11 = this.f14655b;
        }
        this.f14667n = f11;
        if (f10 == 1.0f && f11 == 1.0f) {
            this.f14661h = -9223372036854775807L;
        }
        g();
    }

    @Override // p282v0.B
    public float b(long j10, long j11) {
        if (this.f14661h == -9223372036854775807L) {
            return 1.0f;
        }
        i(j10, j11);
        if (this.f14670q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f14670q < this.f14656c) {
            return this.f14669p;
        }
        this.f14670q = SystemClock.elapsedRealtime();
        f(j10);
        long j12 = j10 - this.f14666m;
        if (Math.abs(j12) < this.f14658e) {
            this.f14669p = 1.0f;
        } else {
            this.f14669p = p191o0.N.o((this.f14657d * j12) + 1.0f, this.f14668o, this.f14667n);
        }
        return this.f14669p;
    }

    @Override // p282v0.B
    public long c() {
        return this.f14666m;
    }

    @Override // p282v0.B
    public void d() {
        long j10 = this.f14666m;
        if (j10 == -9223372036854775807L) {
            return;
        }
        long j11 = j10 + this.f14659f;
        this.f14666m = j11;
        long j12 = this.f14665l;
        if (j12 != -9223372036854775807L && j11 > j12) {
            this.f14666m = j12;
        }
        this.f14670q = -9223372036854775807L;
    }

    @Override // p282v0.B
    public void e(long j10) {
        this.f14662i = j10;
        g();
    }

    private C1218e(float f10, float f11, long j10, float f12, long j11, long j12, float f13) {
        this.f14654a = f10;
        this.f14655b = f11;
        this.f14656c = j10;
        this.f14657d = f12;
        this.f14658e = j11;
        this.f14659f = j12;
        this.f14660g = f13;
        this.f14661h = -9223372036854775807L;
        this.f14662i = -9223372036854775807L;
        this.f14664k = -9223372036854775807L;
        this.f14665l = -9223372036854775807L;
        this.f14668o = f10;
        this.f14667n = f11;
        this.f14669p = 1.0f;
        this.f14670q = -9223372036854775807L;
        this.f14663j = -9223372036854775807L;
        this.f14666m = -9223372036854775807L;
        this.f14671r = -9223372036854775807L;
        this.f14672s = -9223372036854775807L;
    }
}
