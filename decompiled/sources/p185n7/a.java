package p185n7;

/* JADX INFO: loaded from: classes2.dex */
final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32614b;

    a(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.f32613a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f32614b = str2;
    }

    @Override // p185n7.f
    public String b() {
        return this.f32613a;
    }

    @Override // p185n7.f
    public String c() {
        return this.f32614b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f32613a.equals(fVar.b()) && this.f32614b.equals(fVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f32613a.hashCode() ^ 1000003) * 1000003) ^ this.f32614b.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f32613a + ", version=" + this.f32614b + "}";
    }
}
