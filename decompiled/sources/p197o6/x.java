package p197o6;

import S5.AbstractC0905q;

/* JADX INFO: loaded from: classes2.dex */
final class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC2263i f33404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ y f33405b;

    x(y yVar, AbstractC2263i abstractC2263i) {
        this.f33405b = yVar;
        this.f33404a = abstractC2263i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f33405b.f33407b) {
            try {
                y yVar = this.f33405b;
                if (yVar.f33408c != null) {
                    yVar.f33408c.onFailure((Exception) AbstractC0905q.l(this.f33404a.j()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
