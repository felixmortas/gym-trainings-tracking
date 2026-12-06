package p282v0;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final D f36294c = new D(0, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f36296b;

    public D(int i10, boolean z10) {
        this.f36295a = i10;
        this.f36296b = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && D.class == obj.getClass()) {
            D d10 = (D) obj;
            if (this.f36295a == d10.f36295a && this.f36296b == d10.f36296b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f36295a << 1) + (this.f36296b ? 1 : 0);
    }
}
