package p200o9;

/* JADX INFO: loaded from: classes2.dex */
final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f33465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f33466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f33467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f33468d;

    public n(double d10, double d11, int i10, int i11) {
        this.f33465a = d10;
        this.f33466b = d11;
        this.f33467c = i10;
        this.f33468d = i11;
    }

    public final int a() {
        return this.f33467c;
    }

    public final double b() {
        return this.f33465a;
    }

    public final double c() {
        return this.f33466b;
    }

    public final int d() {
        return this.f33468d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Double.compare(this.f33465a, nVar.f33465a) == 0 && Double.compare(this.f33466b, nVar.f33466b) == 0 && this.f33467c == nVar.f33467c && this.f33468d == nVar.f33468d;
    }

    public int hashCode() {
        return (((((Double.hashCode(this.f33465a) * 31) + Double.hashCode(this.f33466b)) * 31) + Integer.hashCode(this.f33467c)) * 31) + Integer.hashCode(this.f33468d);
    }

    public String toString() {
        return "PendingKeyboardStartEvent(keyboardHeight=" + this.f33465a + ", progress=" + this.f33466b + ", duration=" + this.f33467c + ", target=" + this.f33468d + ")";
    }
}
