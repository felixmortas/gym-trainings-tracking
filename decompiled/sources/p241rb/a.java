package p241rb;

/* JADX INFO: loaded from: classes2.dex */
final class a extends n.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f35324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f35325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f35326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f35327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f35328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f35329g;

    a(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f35324b = i10;
        this.f35325c = i11;
        this.f35326d = i12;
        this.f35327e = i13;
        this.f35328f = i14;
        this.f35329g = i15;
    }

    @Override // p241rb.n
    public int c() {
        return this.f35324b;
    }

    @Override // p241rb.n
    public int d() {
        return this.f35327e;
    }

    @Override // p241rb.n
    public int e() {
        return this.f35328f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n.a) {
            n.a aVar = (n.a) obj;
            if (this.f35324b == aVar.c() && this.f35325c == aVar.f() && this.f35326d == aVar.g() && this.f35327e == aVar.d() && this.f35328f == aVar.e() && this.f35329g == aVar.h()) {
                return true;
            }
        }
        return false;
    }

    @Override // p241rb.n
    public int f() {
        return this.f35325c;
    }

    @Override // p241rb.n
    public int g() {
        return this.f35326d;
    }

    @Override // rb.n.a
    public int h() {
        return this.f35329g;
    }

    public int hashCode() {
        return ((((((((((this.f35324b ^ 1000003) * 1000003) ^ this.f35325c) * 1000003) ^ this.f35326d) * 1000003) ^ this.f35327e) * 1000003) ^ this.f35328f) * 1000003) ^ this.f35329g;
    }

    public String toString() {
        return "SpanLimitsValue{maxNumberOfAttributes=" + this.f35324b + ", maxNumberOfEvents=" + this.f35325c + ", maxNumberOfLinks=" + this.f35326d + ", maxNumberOfAttributesPerEvent=" + this.f35327e + ", maxNumberOfAttributesPerLink=" + this.f35328f + ", maxAttributeValueLength=" + this.f35329g + "}";
    }
}
