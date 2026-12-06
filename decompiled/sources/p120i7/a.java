package p120i7;

/* JADX INFO: loaded from: classes2.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f29567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f29568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d.b f29569e;

    static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f29570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f29571b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f29572c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f f29573d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d.b f29574e;

        b() {
        }

        @Override // i7.d.a
        public d a() {
            return new a(this.f29570a, this.f29571b, this.f29572c, this.f29573d, this.f29574e);
        }

        @Override // i7.d.a
        public d.a b(f fVar) {
            this.f29573d = fVar;
            return this;
        }

        @Override // i7.d.a
        public d.a c(String str) {
            this.f29571b = str;
            return this;
        }

        @Override // i7.d.a
        public d.a d(String str) {
            this.f29572c = str;
            return this;
        }

        @Override // i7.d.a
        public d.a e(d.b bVar) {
            this.f29574e = bVar;
            return this;
        }

        @Override // i7.d.a
        public d.a f(String str) {
            this.f29570a = str;
            return this;
        }
    }

    @Override // p120i7.d
    public f b() {
        return this.f29568d;
    }

    @Override // p120i7.d
    public String c() {
        return this.f29566b;
    }

    @Override // p120i7.d
    public String d() {
        return this.f29567c;
    }

    @Override // p120i7.d
    public d.b e() {
        return this.f29569e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            String str = this.f29565a;
            if (str != null ? str.equals(dVar.f()) : dVar.f() == null) {
                String str2 = this.f29566b;
                if (str2 != null ? str2.equals(dVar.c()) : dVar.c() == null) {
                    String str3 = this.f29567c;
                    if (str3 != null ? str3.equals(dVar.d()) : dVar.d() == null) {
                        f fVar = this.f29568d;
                        if (fVar != null ? fVar.equals(dVar.b()) : dVar.b() == null) {
                            d.b bVar = this.f29569e;
                            if (bVar != null ? bVar.equals(dVar.e()) : dVar.e() == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p120i7.d
    public String f() {
        return this.f29565a;
    }

    public int hashCode() {
        String str = this.f29565a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f29566b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f29567c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        f fVar = this.f29568d;
        int iHashCode4 = (iHashCode3 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        d.b bVar = this.f29569e;
        return iHashCode4 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.f29565a + ", fid=" + this.f29566b + ", refreshToken=" + this.f29567c + ", authToken=" + this.f29568d + ", responseCode=" + this.f29569e + "}";
    }

    private a(String str, String str2, String str3, f fVar, d.b bVar) {
        this.f29565a = str;
        this.f29566b = str2;
        this.f29567c = str3;
        this.f29568d = fVar;
        this.f29569e = bVar;
    }
}
