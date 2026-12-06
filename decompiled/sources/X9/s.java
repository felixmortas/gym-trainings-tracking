package X9;

/* JADX INFO: loaded from: classes2.dex */
final class s implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f9523a;

    private s(boolean z10) {
        this.f9523a = z10;
    }

    static p h(boolean z10) {
        return new s(z10);
    }

    @Override // X9.p
    public String asString() {
        return String.valueOf(this.f9523a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && Boolean.valueOf(this.f9523a).equals(((p) obj).getValue());
    }

    @Override // X9.p
    public z getType() {
        return z.BOOLEAN;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f9523a);
    }

    @Override // X9.p
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Boolean getValue() {
        return Boolean.valueOf(this.f9523a);
    }

    public String toString() {
        return "ValueBoolean{" + asString() + "}";
    }
}
