package p026bb;

/* JADX INFO: loaded from: classes2.dex */
final class b extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f16995c;

    b(int i10, int i11) {
        this.f16994b = i10;
        this.f16995c = i11;
    }

    @Override // p026bb.i
    public int d() {
        return this.f16995c;
    }

    @Override // p026bb.i
    public int e() {
        return this.f16994b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f16994b == iVar.e() && this.f16995c == iVar.d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f16994b ^ 1000003) * 1000003) ^ this.f16995c;
    }

    public String toString() {
        return "LogLimits{maxNumberOfAttributes=" + this.f16994b + ", maxAttributeValueLength=" + this.f16995c + "}";
    }
}
