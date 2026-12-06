package p197o6;

/* JADX INFO: loaded from: classes2.dex */
final class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ u f33395a;

    t(u uVar) {
        this.f33395a = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f33395a.f33397b) {
            try {
                u uVar = this.f33395a;
                if (uVar.f33398c != null) {
                    uVar.f33398c.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
