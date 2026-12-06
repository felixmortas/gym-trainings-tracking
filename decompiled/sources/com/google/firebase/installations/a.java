package com.google.firebase.installations;

/* JADX INFO: loaded from: classes2.dex */
final class a extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f23361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f23362c;

    static final class b extends g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f23363a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f23364b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f23365c;

        b() {
        }

        @Override // com.google.firebase.installations.g.a
        public g a() {
            String str = "";
            if (this.f23363a == null) {
                str = " token";
            }
            if (this.f23364b == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.f23365c == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new a(this.f23363a, this.f23364b.longValue(), this.f23365c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.g.a
        public g.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.f23363a = str;
            return this;
        }

        @Override // com.google.firebase.installations.g.a
        public g.a c(long j10) {
            this.f23365c = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.firebase.installations.g.a
        public g.a d(long j10) {
            this.f23364b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // com.google.firebase.installations.g
    public String b() {
        return this.f23360a;
    }

    @Override // com.google.firebase.installations.g
    public long c() {
        return this.f23362c;
    }

    @Override // com.google.firebase.installations.g
    public long d() {
        return this.f23361b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f23360a.equals(gVar.b()) && this.f23361b == gVar.d() && this.f23362c == gVar.c()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f23360a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f23361b;
        long j11 = this.f23362c;
        return ((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.f23360a + ", tokenExpirationTimestamp=" + this.f23361b + ", tokenCreationTimestamp=" + this.f23362c + "}";
    }

    private a(String str, long j10, long j11) {
        this.f23360a = str;
        this.f23361b = j10;
        this.f23362c = j11;
    }
}
