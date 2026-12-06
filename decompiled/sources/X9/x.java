package X9;

/* JADX INFO: loaded from: classes2.dex */
final class x implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9526a;

    private x(long j10) {
        this.f9526a = j10;
    }

    static p h(long j10) {
        return new x(j10);
    }

    @Override // X9.p
    public String asString() {
        return String.valueOf(this.f9526a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && Long.valueOf(this.f9526a).equals(((p) obj).getValue());
    }

    @Override // X9.p
    public z getType() {
        return z.LONG;
    }

    public int hashCode() {
        return Long.hashCode(this.f9526a);
    }

    @Override // X9.p
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Long getValue() {
        return Long.valueOf(this.f9526a);
    }

    public String toString() {
        return "ValueLong{" + asString() + "}";
    }
}
