package S0;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final K f6606c = new K(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6608b;

    public K(long j10, long j11) {
        this.f6607a = j10;
        this.f6608b = j11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && K.class == obj.getClass()) {
            K k10 = (K) obj;
            if (this.f6607a == k10.f6607a && this.f6608b == k10.f6608b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f6607a) * 31) + ((int) this.f6608b);
    }

    public String toString() {
        return "[timeUs=" + this.f6607a + ", position=" + this.f6608b + "]";
    }
}
