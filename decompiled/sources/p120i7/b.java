package p120i7;

/* JADX INFO: loaded from: classes2.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f29576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f.b f29577c;

    /* JADX INFO: renamed from: i7.b$b, reason: collision with other inner class name */
    static final class C0559b extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f29578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f29579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f.b f29580c;

        C0559b() {
        }

        @Override // i7.f.a
        public f a() {
            String str = "";
            if (this.f29579b == null) {
                str = " tokenExpirationTimestamp";
            }
            if (str.isEmpty()) {
                return new b(this.f29578a, this.f29579b.longValue(), this.f29580c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // i7.f.a
        public f.a b(f.b bVar) {
            this.f29580c = bVar;
            return this;
        }

        @Override // i7.f.a
        public f.a c(String str) {
            this.f29578a = str;
            return this;
        }

        @Override // i7.f.a
        public f.a d(long j10) {
            this.f29579b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p120i7.f
    public f.b b() {
        return this.f29577c;
    }

    @Override // p120i7.f
    public String c() {
        return this.f29575a;
    }

    @Override // p120i7.f
    public long d() {
        return this.f29576b;
    }

    public boolean equals(Object obj) {
        f.b bVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            String str = this.f29575a;
            if (str != null ? str.equals(fVar.c()) : fVar.c() == null) {
                if (this.f29576b == fVar.d() && ((bVar = this.f29577c) != null ? bVar.equals(fVar.b()) : fVar.b() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f29575a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j10 = this.f29576b;
        int i10 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        f.b bVar = this.f29577c;
        return i10 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "TokenResult{token=" + this.f29575a + ", tokenExpirationTimestamp=" + this.f29576b + ", responseCode=" + this.f29577c + "}";
    }

    private b(String str, long j10, f.b bVar) {
        this.f29575a = str;
        this.f29576b = j10;
        this.f29577c = bVar;
    }
}
