package S0;

/* JADX INFO: loaded from: classes.dex */
public final class M implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f6616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f6617b;

    public M(long j10) {
        this(j10, 0L);
    }

    @Override // S0.J
    public J.a e(long j10) {
        return new J.a(new K(j10, this.f6617b));
    }

    @Override // S0.J
    public boolean h() {
        return true;
    }

    @Override // S0.J
    public long l() {
        return this.f6616a;
    }

    public M(long j10, long j11) {
        this.f6616a = j10;
        this.f6617b = j11;
    }
}
