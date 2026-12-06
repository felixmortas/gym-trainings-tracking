package p197o6;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class q implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f33387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2255a f33388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H f33389c;

    public q(Executor executor, InterfaceC2255a interfaceC2255a, H h10) {
        this.f33387a = executor;
        this.f33388b = interfaceC2255a;
        this.f33389c = h10;
    }

    @Override // p197o6.D
    public final void b(AbstractC2263i abstractC2263i) {
        this.f33387a.execute(new p(this, abstractC2263i));
    }
}
