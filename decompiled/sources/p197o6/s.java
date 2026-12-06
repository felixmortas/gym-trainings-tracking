package p197o6;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class s implements InterfaceC2260f, InterfaceC2259e, InterfaceC2257c, D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f33392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2255a f33393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H f33394c;

    public s(Executor executor, InterfaceC2255a interfaceC2255a, H h10) {
        this.f33392a = executor;
        this.f33393b = interfaceC2255a;
        this.f33394c = h10;
    }

    @Override // p197o6.InterfaceC2257c
    public final void a() {
        this.f33394c.s();
    }

    @Override // p197o6.D
    public final void b(AbstractC2263i abstractC2263i) {
        this.f33392a.execute(new r(this, abstractC2263i));
    }

    @Override // p197o6.InterfaceC2259e
    public final void onFailure(Exception exc) {
        this.f33394c.q(exc);
    }

    @Override // p197o6.InterfaceC2260f
    public final void onSuccess(Object obj) {
        this.f33394c.r(obj);
    }
}
