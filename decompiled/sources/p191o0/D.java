package p191o0;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final D f33092c = new D(-1, -1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final D f33093d = new D(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33095b;

    public D(int i10, int i11) {
        AbstractC2240a.a((i10 == -1 || i10 >= 0) && (i11 == -1 || i11 >= 0));
        this.f33094a = i10;
        this.f33095b = i11;
    }

    public int a() {
        return this.f33095b;
    }

    public int b() {
        return this.f33094a;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof D) {
            D d10 = (D) obj;
            if (this.f33094a == d10.f33094a && this.f33095b == d10.f33095b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.f33095b;
        int i11 = this.f33094a;
        return i10 ^ ((i11 >>> 16) | (i11 << 16));
    }

    public String toString() {
        return this.f33094a + "x" + this.f33095b;
    }
}
