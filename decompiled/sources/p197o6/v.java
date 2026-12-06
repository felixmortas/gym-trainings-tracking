package p197o6;

/* JADX INFO: loaded from: classes2.dex */
final class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC2263i f33399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ w f33400b;

    v(w wVar, AbstractC2263i abstractC2263i) {
        this.f33400b = wVar;
        this.f33399a = abstractC2263i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f33400b.f33402b) {
            try {
                w wVar = this.f33400b;
                if (wVar.f33403c != null) {
                    wVar.f33403c.a(this.f33399a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
