package p197o6;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class w implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f33401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f33402b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC2258d f33403c;

    public w(Executor executor, InterfaceC2258d interfaceC2258d) {
        this.f33401a = executor;
        this.f33403c = interfaceC2258d;
    }

    @Override // p197o6.D
    public final void b(AbstractC2263i abstractC2263i) {
        synchronized (this.f33402b) {
            try {
                if (this.f33403c == null) {
                    return;
                }
                this.f33401a.execute(new v(this, abstractC2263i));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
