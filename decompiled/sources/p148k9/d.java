package p148k9;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f30837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f30838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f30839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f30840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f30841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f30842f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f30843g;

    public d(int i10, double d10, double d11, double d12, double d13, int i11, int i12) {
        this.f30837a = i10;
        this.f30838b = d10;
        this.f30839c = d11;
        this.f30840d = d12;
        this.f30841e = d13;
        this.f30842f = i11;
        this.f30843g = i12;
    }

    public final int a() {
        return this.f30843g;
    }

    public final double b() {
        return this.f30840d;
    }

    public final double c() {
        return this.f30841e;
    }

    public final int d() {
        return this.f30842f;
    }

    public final double e() {
        return this.f30838b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f30837a == dVar.f30837a && Double.compare(this.f30838b, dVar.f30838b) == 0 && Double.compare(this.f30839c, dVar.f30839c) == 0 && Double.compare(this.f30840d, dVar.f30840d) == 0 && Double.compare(this.f30841e, dVar.f30841e) == 0 && this.f30842f == dVar.f30842f && this.f30843g == dVar.f30843g;
    }

    public final double f() {
        return this.f30839c;
    }

    public final int g() {
        return this.f30837a;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.f30837a) * 31) + Double.hashCode(this.f30838b)) * 31) + Double.hashCode(this.f30839c)) * 31) + Double.hashCode(this.f30840d)) * 31) + Double.hashCode(this.f30841e)) * 31) + Integer.hashCode(this.f30842f)) * 31) + Integer.hashCode(this.f30843g);
    }

    public String toString() {
        return "FocusedInputSelectionChangedEventData(target=" + this.f30837a + ", startX=" + this.f30838b + ", startY=" + this.f30839c + ", endX=" + this.f30840d + ", endY=" + this.f30841e + ", start=" + this.f30842f + ", end=" + this.f30843g + ")";
    }
}
