package p106h7;

/* JADX INFO: loaded from: classes2.dex */
final class a extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c.a f29409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f29410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f29411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f29412f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f29413g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f29414h;

    static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f29415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c.a f29416b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f29417c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f29418d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f29419e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f29420f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f29421g;

        @Override // h7.d.a
        public d a() {
            String str = "";
            if (this.f29416b == null) {
                str = " registrationStatus";
            }
            if (this.f29419e == null) {
                str = str + " expiresInSecs";
            }
            if (this.f29420f == null) {
                str = str + " tokenCreationEpochInSecs";
            }
            if (str.isEmpty()) {
                return new a(this.f29415a, this.f29416b, this.f29417c, this.f29418d, this.f29419e.longValue(), this.f29420f.longValue(), this.f29421g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // h7.d.a
        public d.a b(String str) {
            this.f29417c = str;
            return this;
        }

        @Override // h7.d.a
        public d.a c(long j10) {
            this.f29419e = Long.valueOf(j10);
            return this;
        }

        @Override // h7.d.a
        public d.a d(String str) {
            this.f29415a = str;
            return this;
        }

        @Override // h7.d.a
        public d.a e(String str) {
            this.f29421g = str;
            return this;
        }

        @Override // h7.d.a
        public d.a f(String str) {
            this.f29418d = str;
            return this;
        }

        @Override // h7.d.a
        public d.a g(c.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f29416b = aVar;
            return this;
        }

        @Override // h7.d.a
        public d.a h(long j10) {
            this.f29420f = Long.valueOf(j10);
            return this;
        }

        b() {
        }

        private b(d dVar) {
            this.f29415a = dVar.d();
            this.f29416b = dVar.g();
            this.f29417c = dVar.b();
            this.f29418d = dVar.f();
            this.f29419e = Long.valueOf(dVar.c());
            this.f29420f = Long.valueOf(dVar.h());
            this.f29421g = dVar.e();
        }
    }

    @Override // p106h7.d
    public String b() {
        return this.f29410d;
    }

    @Override // p106h7.d
    public long c() {
        return this.f29412f;
    }

    @Override // p106h7.d
    public String d() {
        return this.f29408b;
    }

    @Override // p106h7.d
    public String e() {
        return this.f29414h;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            String str4 = this.f29408b;
            if (str4 != null ? str4.equals(dVar.d()) : dVar.d() == null) {
                if (this.f29409c.equals(dVar.g()) && ((str = this.f29410d) != null ? str.equals(dVar.b()) : dVar.b() == null) && ((str2 = this.f29411e) != null ? str2.equals(dVar.f()) : dVar.f() == null) && this.f29412f == dVar.c() && this.f29413g == dVar.h() && ((str3 = this.f29414h) != null ? str3.equals(dVar.e()) : dVar.e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p106h7.d
    public String f() {
        return this.f29411e;
    }

    @Override // p106h7.d
    public c.a g() {
        return this.f29409c;
    }

    @Override // p106h7.d
    public long h() {
        return this.f29413g;
    }

    public int hashCode() {
        String str = this.f29408b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f29409c.hashCode()) * 1000003;
        String str2 = this.f29410d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f29411e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j10 = this.f29412f;
        int i10 = (iHashCode3 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f29413g;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        String str4 = this.f29414h;
        return i11 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // p106h7.d
    public d.a n() {
        return new b(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f29408b + ", registrationStatus=" + this.f29409c + ", authToken=" + this.f29410d + ", refreshToken=" + this.f29411e + ", expiresInSecs=" + this.f29412f + ", tokenCreationEpochInSecs=" + this.f29413g + ", fisError=" + this.f29414h + "}";
    }

    private a(String str, c.a aVar, String str2, String str3, long j10, long j11, String str4) {
        this.f29408b = str;
        this.f29409c = aVar;
        this.f29410d = str2;
        this.f29411e = str3;
        this.f29412f = j10;
        this.f29413g = j11;
        this.f29414h = str4;
    }
}
