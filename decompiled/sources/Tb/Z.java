package Tb;

import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes3.dex */
final class Z implements InterfaceC0917a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Future f7719a;

    public Z(Future future) {
        this.f7719a = future;
    }

    @Override // Tb.InterfaceC0917a0
    public void dispose() {
        this.f7719a.cancel(false);
    }

    public String toString() {
        return "DisposableFutureHandle[" + this.f7719a + ']';
    }
}
