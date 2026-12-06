package p287v5;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final e f36785c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f36786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f36787b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f36788a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f36789b = 0;

        a() {
        }

        public e a() {
            return new e(this.f36788a, this.f36789b);
        }

        public a b(long j10) {
            this.f36788a = j10;
            return this;
        }

        public a c(long j10) {
            this.f36789b = j10;
            return this;
        }
    }

    e(long j10, long j11) {
        this.f36786a = j10;
        this.f36787b = j11;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f36786a;
    }

    public long b() {
        return this.f36787b;
    }
}
