package p148k9;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f30827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f30828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f30829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f30830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f30831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final double f30832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f30833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f30834h;

    public b(double d10, double d11, double d12, double d13, double d14, double d15, int i10, int i11) {
        this.f30827a = d10;
        this.f30828b = d11;
        this.f30829c = d12;
        this.f30830d = d13;
        this.f30831e = d14;
        this.f30832f = d15;
        this.f30833g = i10;
        this.f30834h = i11;
    }

    public final double a() {
        return this.f30831e;
    }

    public final double b() {
        return this.f30832f;
    }

    public final double c() {
        return this.f30830d;
    }

    public final int d() {
        return this.f30834h;
    }

    public final int e() {
        return this.f30833g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Double.compare(this.f30827a, bVar.f30827a) == 0 && Double.compare(this.f30828b, bVar.f30828b) == 0 && Double.compare(this.f30829c, bVar.f30829c) == 0 && Double.compare(this.f30830d, bVar.f30830d) == 0 && Double.compare(this.f30831e, bVar.f30831e) == 0 && Double.compare(this.f30832f, bVar.f30832f) == 0 && this.f30833g == bVar.f30833g && this.f30834h == bVar.f30834h;
    }

    public final double f() {
        return this.f30829c;
    }

    public final double g() {
        return this.f30827a;
    }

    public final double h() {
        return this.f30828b;
    }

    public int hashCode() {
        return (((((((((((((Double.hashCode(this.f30827a) * 31) + Double.hashCode(this.f30828b)) * 31) + Double.hashCode(this.f30829c)) * 31) + Double.hashCode(this.f30830d)) * 31) + Double.hashCode(this.f30831e)) * 31) + Double.hashCode(this.f30832f)) * 31) + Integer.hashCode(this.f30833g)) * 31) + Integer.hashCode(this.f30834h);
    }

    public String toString() {
        return "FocusedInputLayoutChangedEventData(x=" + this.f30827a + ", y=" + this.f30828b + ", width=" + this.f30829c + ", height=" + this.f30830d + ", absoluteX=" + this.f30831e + ", absoluteY=" + this.f30832f + ", target=" + this.f30833g + ", parentScrollViewTarget=" + this.f30834h + ")";
    }
}
