package Ma;

/* JADX INFO: renamed from: Ma.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0814b extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f4891d;

    C0814b(int i10, int i11, int i12, String str) {
        this.f4888a = i10;
        this.f4889b = i11;
        this.f4890c = i12;
        if (str == null) {
            throw new NullPointerException("Null jsonName");
        }
        this.f4891d = str;
    }

    @Override // Ma.q
    public int b() {
        return this.f4888a;
    }

    @Override // Ma.q
    public String c() {
        return this.f4891d;
    }

    @Override // Ma.q
    public int d() {
        return this.f4889b;
    }

    @Override // Ma.q
    public int e() {
        return this.f4890c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f4888a == qVar.b() && this.f4889b == qVar.d() && this.f4890c == qVar.e() && this.f4891d.equals(qVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f4888a ^ 1000003) * 1000003) ^ this.f4889b) * 1000003) ^ this.f4890c) * 1000003) ^ this.f4891d.hashCode();
    }

    public String toString() {
        return "ProtoFieldInfo{fieldNumber=" + this.f4888a + ", tag=" + this.f4889b + ", tagSize=" + this.f4890c + ", jsonName=" + this.f4891d + "}";
    }
}
