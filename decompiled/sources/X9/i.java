package X9;

/* JADX INFO: loaded from: classes2.dex */
final class i extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f9520b;

    i(String str, p pVar) {
        if (str == null) {
            throw new NullPointerException("Null key");
        }
        this.f9519a = str;
        if (pVar == null) {
            throw new NullPointerException("Null value");
        }
        this.f9520b = pVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f9519a.equals(kVar.getKey()) && this.f9520b.equals(kVar.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // X9.j
    public String getKey() {
        return this.f9519a;
    }

    @Override // X9.j
    public p getValue() {
        return this.f9520b;
    }

    public int hashCode() {
        return ((this.f9519a.hashCode() ^ 1000003) * 1000003) ^ this.f9520b.hashCode();
    }

    public String toString() {
        return "KeyValueImpl{key=" + this.f9519a + ", value=" + this.f9520b + "}";
    }
}
