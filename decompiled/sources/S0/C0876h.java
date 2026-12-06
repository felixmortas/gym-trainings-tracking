package S0;

/* JADX INFO: renamed from: S0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0876h implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f6715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f6716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f6718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f6719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f6720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f6721g;

    public C0876h(long j10, long j11, int i10, int i11, boolean z10) {
        this.f6715a = j10;
        this.f6716b = j11;
        this.f6717c = i11 == -1 ? 1 : i11;
        this.f6719e = i10;
        this.f6721g = z10;
        if (j10 == -1) {
            this.f6718d = -1L;
            this.f6720f = -9223372036854775807L;
        } else {
            this.f6718d = j10 - j11;
            this.f6720f = d(j10, j11, i10);
        }
    }

    private long a(long j10) {
        long j11 = (j10 * ((long) this.f6719e)) / 8000000;
        int i10 = this.f6717c;
        long jMin = (j11 / ((long) i10)) * ((long) i10);
        long j12 = this.f6718d;
        if (j12 != -1) {
            jMin = Math.min(jMin, j12 - ((long) i10));
        }
        return this.f6716b + Math.max(jMin, 0L);
    }

    private static long d(long j10, long j11, int i10) {
        return (Math.max(0L, j10 - j11) * 8000000) / ((long) i10);
    }

    public long b(long j10) {
        return d(j10, this.f6716b, this.f6719e);
    }

    @Override // S0.J
    public J.a e(long j10) {
        if (this.f6718d == -1 && !this.f6721g) {
            return new J.a(new K(0L, this.f6716b));
        }
        long jA = a(j10);
        long jB = b(jA);
        K k10 = new K(jB, jA);
        if (this.f6718d != -1 && jB < j10) {
            int i10 = this.f6717c;
            if (((long) i10) + jA < this.f6715a) {
                long j11 = jA + ((long) i10);
                return new J.a(k10, new K(b(j11), j11));
            }
        }
        return new J.a(k10);
    }

    @Override // S0.J
    public boolean h() {
        return this.f6718d != -1 || this.f6721g;
    }

    @Override // S0.J
    public long l() {
        return this.f6720f;
    }
}
