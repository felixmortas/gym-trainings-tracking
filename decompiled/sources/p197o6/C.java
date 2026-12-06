package p197o6;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class C implements InterfaceC2260f, InterfaceC2259e, InterfaceC2257c, D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f33366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2262h f33367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H f33368c;

    public C(Executor executor, InterfaceC2262h interfaceC2262h, H h10) {
        this.f33366a = executor;
        this.f33367b = interfaceC2262h;
        this.f33368c = h10;
    }

    @Override // p197o6.InterfaceC2257c
    public final void a() {
        this.f33368c.s();
    }

    @Override // p197o6.D
    public final void b(AbstractC2263i abstractC2263i) {
        this.f33366a.execute(new B(this, abstractC2263i));
    }

    @Override // p197o6.InterfaceC2259e
    public final void onFailure(Exception exc) {
        this.f33368c.q(exc);
    }

    @Override // p197o6.InterfaceC2260f
    public final void onSuccess(Object obj) {
        this.f33368c.r(obj);
    }
}
