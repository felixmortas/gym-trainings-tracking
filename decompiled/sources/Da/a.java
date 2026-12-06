package Da;

/* JADX INFO: loaded from: classes2.dex */
final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f1620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f1621b;

    a(boolean z10, Throwable th) {
        this.f1620a = z10;
        this.f1621b = th;
    }

    @Override // Da.b
    public Throwable getError() {
        return this.f1621b;
    }

    @Override // Da.b
    public boolean isSuccessful() {
        return this.f1620a;
    }
}
