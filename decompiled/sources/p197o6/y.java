package p197o6;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class y implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f33406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f33407b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC2259e f33408c;

    public y(Executor executor, InterfaceC2259e interfaceC2259e) {
        this.f33406a = executor;
        this.f33408c = interfaceC2259e;
    }

    @Override // p197o6.D
    public final void b(AbstractC2263i abstractC2263i) {
        if (abstractC2263i.o() || abstractC2263i.m()) {
            return;
        }
        synchronized (this.f33407b) {
            try {
                if (this.f33408c == null) {
                    return;
                }
                this.f33406a.execute(new x(this, abstractC2263i));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
