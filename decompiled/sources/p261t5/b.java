package p261t5;

/* JADX INFO: loaded from: classes2.dex */
final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f35942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f35943b;

    b(g.a aVar, long j10) {
        if (aVar == null) {
            throw new NullPointerException("Null status");
        }
        this.f35942a = aVar;
        this.f35943b = j10;
    }

    @Override // p261t5.g
    public long b() {
        return this.f35943b;
    }

    @Override // p261t5.g
    public g.a c() {
        return this.f35942a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f35942a.equals(gVar.c()) && this.f35943b == gVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f35942a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f35943b;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f35942a + ", nextRequestWaitMillis=" + this.f35943b + "}";
    }
}
