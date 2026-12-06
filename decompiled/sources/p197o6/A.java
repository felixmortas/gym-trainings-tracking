package p197o6;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class A implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f33361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f33362b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC2260f f33363c;

    public A(Executor executor, InterfaceC2260f interfaceC2260f) {
        this.f33361a = executor;
        this.f33363c = interfaceC2260f;
    }

    @Override // p197o6.D
    public final void b(AbstractC2263i abstractC2263i) {
        if (abstractC2263i.o()) {
            synchronized (this.f33362b) {
                try {
                    if (this.f33363c == null) {
                        return;
                    }
                    this.f33361a.execute(new z(this, abstractC2263i));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
