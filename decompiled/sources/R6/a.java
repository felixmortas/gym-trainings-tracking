package R6;

/* JADX INFO: loaded from: classes2.dex */
final class a extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f6461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f6462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f6463c;

    a(long j10, long j11, long j12) {
        this.f6461a = j10;
        this.f6462b = j11;
        this.f6463c = j12;
    }

    @Override // R6.l
    public long b() {
        return this.f6462b;
    }

    @Override // R6.l
    public long c() {
        return this.f6461a;
    }

    @Override // R6.l
    public long d() {
        return this.f6463c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f6461a == lVar.c() && this.f6462b == lVar.b() && this.f6463c == lVar.d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f6461a;
        long j11 = this.f6462b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f6463c;
        return i10 ^ ((int) ((j12 >>> 32) ^ j12));
    }

    public String toString() {
        return "StartupTime{epochMillis=" + this.f6461a + ", elapsedRealtime=" + this.f6462b + ", uptimeMillis=" + this.f6463c + "}";
    }
}
