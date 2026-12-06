package p222q5;

/* JADX INFO: loaded from: classes2.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f34708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f34709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f34710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f34711d;

    a(Integer num, Object obj, e eVar, f fVar) {
        this.f34708a = num;
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.f34709b = obj;
        if (eVar == null) {
            throw new NullPointerException("Null priority");
        }
        this.f34710c = eVar;
        this.f34711d = fVar;
    }

    @Override // p222q5.d
    public Integer a() {
        return this.f34708a;
    }

    @Override // p222q5.d
    public Object b() {
        return this.f34709b;
    }

    @Override // p222q5.d
    public e c() {
        return this.f34710c;
    }

    @Override // p222q5.d
    public f d() {
        return this.f34711d;
    }

    public boolean equals(Object obj) {
        f fVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            Integer num = this.f34708a;
            if (num != null ? num.equals(dVar.a()) : dVar.a() == null) {
                if (this.f34709b.equals(dVar.b()) && this.f34710c.equals(dVar.c()) && ((fVar = this.f34711d) != null ? fVar.equals(dVar.d()) : dVar.d() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f34708a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f34709b.hashCode()) * 1000003) ^ this.f34710c.hashCode()) * 1000003;
        f fVar = this.f34711d;
        return iHashCode ^ (fVar != null ? fVar.hashCode() : 0);
    }

    public String toString() {
        return "Event{code=" + this.f34708a + ", payload=" + this.f34709b + ", priority=" + this.f34710c + ", productData=" + this.f34711d + "}";
    }
}
