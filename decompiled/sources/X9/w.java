package X9;

/* JADX INFO: loaded from: classes2.dex */
final class w implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f9525a;

    private w(double d10) {
        this.f9525a = d10;
    }

    static p h(double d10) {
        return new w(d10);
    }

    @Override // X9.p
    public String asString() {
        return String.valueOf(this.f9525a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && Double.valueOf(this.f9525a).equals(((p) obj).getValue());
    }

    @Override // X9.p
    public z getType() {
        return z.DOUBLE;
    }

    public int hashCode() {
        return Double.hashCode(this.f9525a);
    }

    @Override // X9.p
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Double getValue() {
        return Double.valueOf(this.f9525a);
    }

    public String toString() {
        return "ValueDouble{" + asString() + "}";
    }
}
