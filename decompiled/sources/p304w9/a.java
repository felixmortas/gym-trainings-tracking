package p304w9;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f37477b;

    public a(int i10, int i11) {
        this.f37476a = i10;
        this.f37477b = i11;
    }

    public final int a() {
        return c.c(this.f37476a, this.f37477b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f37476a == aVar.f37476a && this.f37477b == aVar.f37477b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f37476a) * 31) + Integer.hashCode(this.f37477b);
    }

    public String toString() {
        return "ColorProperties(color=" + this.f37476a + ", tone=" + this.f37477b + ")";
    }
}
