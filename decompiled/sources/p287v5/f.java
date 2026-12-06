package p287v5;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f36790c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f36791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f36792b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f36793a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f36794b = 0;

        a() {
        }

        public f a() {
            return new f(this.f36793a, this.f36794b);
        }

        public a b(long j10) {
            this.f36794b = j10;
            return this;
        }

        public a c(long j10) {
            this.f36793a = j10;
            return this;
        }
    }

    f(long j10, long j11) {
        this.f36791a = j10;
        this.f36792b = j11;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f36792b;
    }

    public long b() {
        return this.f36791a;
    }
}
