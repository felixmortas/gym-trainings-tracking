package L;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4332b;

    public d(Object obj, Object obj2) {
        this.f4331a = obj;
        this.f4332b = obj2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return c.a(dVar.f4331a, this.f4331a) && c.a(dVar.f4332b, this.f4332b);
    }

    public int hashCode() {
        Object obj = this.f4331a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f4332b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f4331a + " " + this.f4332b + "}";
    }
}
