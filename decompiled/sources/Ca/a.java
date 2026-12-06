package Ca;

/* JADX INFO: loaded from: classes2.dex */
final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f1359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f1360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f1361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1363e;

    static final class b extends c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f1364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f1365b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f1366c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f1367d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f1368e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte f1369f;

        b() {
        }

        @Override // Ca.c.a
        c a() {
            if (this.f1369f == 31) {
                return new a(this.f1364a, this.f1365b, this.f1366c, this.f1367d, this.f1368e);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f1369f & 1) == 0) {
                sb2.append(" maxFileAgeForWriteMillis");
            }
            if ((this.f1369f & 2) == 0) {
                sb2.append(" minFileAgeForReadMillis");
            }
            if ((this.f1369f & 4) == 0) {
                sb2.append(" maxFileAgeForReadMillis");
            }
            if ((this.f1369f & 8) == 0) {
                sb2.append(" maxFileSize");
            }
            if ((this.f1369f & 16) == 0) {
                sb2.append(" maxFolderSize");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // Ca.c.a
        public c.a c(long j10) {
            this.f1366c = j10;
            this.f1369f = (byte) (this.f1369f | 4);
            return this;
        }

        @Override // Ca.c.a
        public c.a d(long j10) {
            this.f1364a = j10;
            this.f1369f = (byte) (this.f1369f | 1);
            return this;
        }

        @Override // Ca.c.a
        public c.a e(int i10) {
            this.f1368e = i10;
            this.f1369f = (byte) (this.f1369f | 16);
            return this;
        }

        @Override // Ca.c.a
        public c.a f(long j10) {
            this.f1365b = j10;
            this.f1369f = (byte) (this.f1369f | 2);
            return this;
        }

        public c.a g(int i10) {
            this.f1367d = i10;
            this.f1369f = (byte) (this.f1369f | 8);
            return this;
        }
    }

    @Override // Ca.c
    public long b() {
        return this.f1361c;
    }

    @Override // Ca.c
    public long c() {
        return this.f1359a;
    }

    @Override // Ca.c
    public int d() {
        return this.f1362d;
    }

    @Override // Ca.c
    public int e() {
        return this.f1363e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f1359a == cVar.c() && this.f1360b == cVar.f() && this.f1361c == cVar.b() && this.f1362d == cVar.d() && this.f1363e == cVar.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // Ca.c
    public long f() {
        return this.f1360b;
    }

    public int hashCode() {
        long j10 = this.f1359a;
        long j11 = this.f1360b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f1361c;
        return ((((i10 ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003) ^ this.f1362d) * 1000003) ^ this.f1363e;
    }

    public String toString() {
        return "FileStorageConfiguration{maxFileAgeForWriteMillis=" + this.f1359a + ", minFileAgeForReadMillis=" + this.f1360b + ", maxFileAgeForReadMillis=" + this.f1361c + ", maxFileSize=" + this.f1362d + ", maxFolderSize=" + this.f1363e + "}";
    }

    private a(long j10, long j11, long j12, int i10, int i11) {
        this.f1359a = j10;
        this.f1360b = j11;
        this.f1361c = j12;
        this.f1362d = i10;
        this.f1363e = i11;
    }
}
