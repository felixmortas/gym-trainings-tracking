package p235r5;

/* JADX INFO: loaded from: classes2.dex */
final class h extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f35223a;

    h(long j10) {
        this.f35223a = j10;
    }

    @Override // p235r5.n
    public long c() {
        return this.f35223a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof n) && this.f35223a == ((n) obj).c();
    }

    public int hashCode() {
        long j10 = this.f35223a;
        return ((int) (j10 ^ (j10 >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f35223a + "}";
    }
}
