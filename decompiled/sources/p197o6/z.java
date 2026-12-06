package p197o6;

/* JADX INFO: loaded from: classes2.dex */
final class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC2263i f33409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ A f33410b;

    z(A a10, AbstractC2263i abstractC2263i) {
        this.f33410b = a10;
        this.f33409a = abstractC2263i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f33410b.f33362b) {
            try {
                A a10 = this.f33410b;
                if (a10.f33363c != null) {
                    a10.f33363c.onSuccess(this.f33409a.k());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
