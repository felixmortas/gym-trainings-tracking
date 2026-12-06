package p197o6;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class n implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CountDownLatch f33384a = new CountDownLatch(1);

    /* synthetic */ n(m mVar) {
    }

    @Override // p197o6.InterfaceC2257c
    public final void a() {
        this.f33384a.countDown();
    }

    public final void b() throws InterruptedException {
        this.f33384a.await();
    }

    public final boolean c(long j10, TimeUnit timeUnit) {
        return this.f33384a.await(j10, timeUnit);
    }

    @Override // p197o6.InterfaceC2259e
    public final void onFailure(Exception exc) {
        this.f33384a.countDown();
    }

    @Override // p197o6.InterfaceC2260f
    public final void onSuccess(Object obj) {
        this.f33384a.countDown();
    }
}
