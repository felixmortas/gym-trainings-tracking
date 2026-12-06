package A5;

/* JADX INFO: renamed from: A5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0684a extends AbstractC0688e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f529f;

    /* JADX INFO: renamed from: A5.a$b */
    static final class b extends AbstractC0688e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f531b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f532c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f533d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f534e;

        b() {
        }

        @Override // A5.AbstractC0688e.a
        AbstractC0688e a() {
            String str = "";
            if (this.f530a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f531b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f532c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f533d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f534e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new C0684a(this.f530a.longValue(), this.f531b.intValue(), this.f532c.intValue(), this.f533d.longValue(), this.f534e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // A5.AbstractC0688e.a
        AbstractC0688e.a b(int i10) {
            this.f532c = Integer.valueOf(i10);
            return this;
        }

        @Override // A5.AbstractC0688e.a
        AbstractC0688e.a c(long j10) {
            this.f533d = Long.valueOf(j10);
            return this;
        }

        @Override // A5.AbstractC0688e.a
        AbstractC0688e.a d(int i10) {
            this.f531b = Integer.valueOf(i10);
            return this;
        }

        @Override // A5.AbstractC0688e.a
        AbstractC0688e.a e(int i10) {
            this.f534e = Integer.valueOf(i10);
            return this;
        }

        @Override // A5.AbstractC0688e.a
        AbstractC0688e.a f(long j10) {
            this.f530a = Long.valueOf(j10);
            return this;
        }
    }

    @Override // A5.AbstractC0688e
    int b() {
        return this.f527d;
    }

    @Override // A5.AbstractC0688e
    long c() {
        return this.f528e;
    }

    @Override // A5.AbstractC0688e
    int d() {
        return this.f526c;
    }

    @Override // A5.AbstractC0688e
    int e() {
        return this.f529f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0688e) {
            AbstractC0688e abstractC0688e = (AbstractC0688e) obj;
            if (this.f525b == abstractC0688e.f() && this.f526c == abstractC0688e.d() && this.f527d == abstractC0688e.b() && this.f528e == abstractC0688e.c() && this.f529f == abstractC0688e.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // A5.AbstractC0688e
    long f() {
        return this.f525b;
    }

    public int hashCode() {
        long j10 = this.f525b;
        int i10 = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f526c) * 1000003) ^ this.f527d) * 1000003;
        long j11 = this.f528e;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f529f;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f525b + ", loadBatchSize=" + this.f526c + ", criticalSectionEnterTimeoutMs=" + this.f527d + ", eventCleanUpAge=" + this.f528e + ", maxBlobByteSizePerRow=" + this.f529f + "}";
    }

    private C0684a(long j10, int i10, int i11, long j11, int i12) {
        this.f525b = j10;
        this.f526c = i10;
        this.f527d = i11;
        this.f528e = j11;
        this.f529f = i12;
    }
}
