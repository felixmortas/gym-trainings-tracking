package Ma;

/* JADX INFO: renamed from: Ma.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0813a extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4887b;

    C0813a(int i10, String str) {
        this.f4886a = i10;
        if (str == null) {
            throw new NullPointerException("Null jsonName");
        }
        this.f4887b = str;
    }

    @Override // Ma.p
    public int b() {
        return this.f4886a;
    }

    @Override // Ma.p
    public String c() {
        return this.f4887b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f4886a == pVar.b() && this.f4887b.equals(pVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f4886a ^ 1000003) * 1000003) ^ this.f4887b.hashCode();
    }

    public String toString() {
        return "ProtoEnumInfo{enumNumber=" + this.f4886a + ", jsonName=" + this.f4887b + "}";
    }
}
