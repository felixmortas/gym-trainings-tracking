package Ya;

/* JADX INFO: loaded from: classes2.dex */
final class a extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f9867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final X9.g f9868e;

    a(String str, String str2, String str3, X9.g gVar) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.f9865b = str;
        this.f9866c = str2;
        this.f9867d = str3;
        if (gVar == null) {
            throw new NullPointerException("Null attributes");
        }
        this.f9868e = gVar;
    }

    @Override // Ya.f
    public X9.g d() {
        return this.f9868e;
    }

    @Override // Ya.f
    public String e() {
        return this.f9865b;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f9865b.equals(fVar.e()) && ((str = this.f9866c) != null ? str.equals(fVar.g()) : fVar.g() == null) && ((str2 = this.f9867d) != null ? str2.equals(fVar.f()) : fVar.f() == null) && this.f9868e.equals(fVar.d())) {
                return true;
            }
        }
        return false;
    }

    @Override // Ya.f
    public String f() {
        return this.f9867d;
    }

    @Override // Ya.f
    public String g() {
        return this.f9866c;
    }

    public int hashCode() {
        int iHashCode = (this.f9865b.hashCode() ^ 1000003) * 1000003;
        String str = this.f9866c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f9867d;
        return ((iHashCode2 ^ (str2 != null ? str2.hashCode() : 0)) * 1000003) ^ this.f9868e.hashCode();
    }

    public String toString() {
        return "InstrumentationScopeInfo{name=" + this.f9865b + ", version=" + this.f9866c + ", schemaUrl=" + this.f9867d + ", attributes=" + this.f9868e + "}";
    }
}
