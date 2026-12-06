package p200o9;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f33419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f33420b;

    public a(double d10, double d11) {
        this.f33419a = d10;
        this.f33420b = d11;
    }

    public final double a() {
        return this.f33420b;
    }

    public final double b() {
        return this.f33419a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Double.compare(this.f33419a, aVar.f33419a) == 0 && Double.compare(this.f33420b, aVar.f33420b) == 0;
    }

    public int hashCode() {
        return (Double.hashCode(this.f33419a) * 31) + Double.hashCode(this.f33420b);
    }

    public String toString() {
        return "Dimensions(width=" + this.f33419a + ", height=" + this.f33420b + ")";
    }
}
