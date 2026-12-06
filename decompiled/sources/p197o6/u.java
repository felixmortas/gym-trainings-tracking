package p197o6;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class u implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f33396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f33397b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC2257c f33398c;

    public u(Executor executor, InterfaceC2257c interfaceC2257c) {
        this.f33396a = executor;
        this.f33398c = interfaceC2257c;
    }

    @Override // p197o6.D
    public final void b(AbstractC2263i abstractC2263i) {
        if (abstractC2263i.m()) {
            synchronized (this.f33397b) {
                try {
                    if (this.f33398c == null) {
                        return;
                    }
                    this.f33396a.execute(new t(this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
