package Q0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5968d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5970f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f5965a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f5966b = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f5969e = -9223372036854775807L;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f5971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f5972b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f5973c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f5974d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f5975e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f5976f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean[] f5977g = new boolean[15];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f5978h;

        private static int c(long j10) {
            return (int) (j10 % 15);
        }

        public long a() {
            long j10 = this.f5975e;
            if (j10 == 0) {
                return 0L;
            }
            return this.f5976f / j10;
        }

        public long b() {
            return this.f5976f;
        }

        public boolean d() {
            long j10 = this.f5974d;
            if (j10 == 0) {
                return false;
            }
            return this.f5977g[c(j10 - 1)];
        }

        public boolean e() {
            return this.f5974d > 15 && this.f5978h == 0;
        }

        public void f(long j10) {
            long j11 = this.f5974d;
            if (j11 == 0) {
                this.f5971a = j10;
            } else if (j11 == 1) {
                long j12 = j10 - this.f5971a;
                this.f5972b = j12;
                this.f5976f = j12;
                this.f5975e = 1L;
            } else {
                long j13 = j10 - this.f5973c;
                int iC = c(j11);
                if (Math.abs(j13 - this.f5972b) <= 1000000) {
                    this.f5975e++;
                    this.f5976f += j13;
                    boolean[] zArr = this.f5977g;
                    if (zArr[iC]) {
                        zArr[iC] = false;
                        this.f5978h--;
                    }
                } else {
                    boolean[] zArr2 = this.f5977g;
                    if (!zArr2[iC]) {
                        zArr2[iC] = true;
                        this.f5978h++;
                    }
                }
            }
            this.f5974d++;
            this.f5973c = j10;
        }

        public void g() {
            this.f5974d = 0L;
            this.f5975e = 0L;
            this.f5976f = 0L;
            this.f5978h = 0;
            Arrays.fill(this.f5977g, false);
        }
    }

    public long a() {
        if (e()) {
            return this.f5965a.a();
        }
        return -9223372036854775807L;
    }

    public float b() {
        if (e()) {
            return (float) (1.0E9d / this.f5965a.a());
        }
        return -1.0f;
    }

    public int c() {
        return this.f5970f;
    }

    public long d() {
        if (e()) {
            return this.f5965a.b();
        }
        return -9223372036854775807L;
    }

    public boolean e() {
        return this.f5965a.e();
    }

    public void f(long j10) {
        this.f5965a.f(j10);
        if (this.f5965a.e() && !this.f5968d) {
            this.f5967c = false;
        } else if (this.f5969e != -9223372036854775807L) {
            if (!this.f5967c || this.f5966b.d()) {
                this.f5966b.g();
                this.f5966b.f(this.f5969e);
            }
            this.f5967c = true;
            this.f5966b.f(j10);
        }
        if (this.f5967c && this.f5966b.e()) {
            a aVar = this.f5965a;
            this.f5965a = this.f5966b;
            this.f5966b = aVar;
            this.f5967c = false;
            this.f5968d = false;
        }
        this.f5969e = j10;
        this.f5970f = this.f5965a.e() ? 0 : this.f5970f + 1;
    }

    public void g() {
        this.f5965a.g();
        this.f5966b.g();
        this.f5967c = false;
        this.f5969e = -9223372036854775807L;
        this.f5970f = 0;
    }
}
