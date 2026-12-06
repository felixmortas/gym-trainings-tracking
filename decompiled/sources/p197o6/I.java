package p197o6;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
final class I implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ H f33379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Callable f33380b;

    I(H h10, Callable callable) {
        this.f33379a = h10;
        this.f33380b = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f33379a.r(this.f33380b.call());
        } catch (Exception e10) {
            this.f33379a.q(e10);
        } catch (Throwable th) {
            this.f33379a.q(new RuntimeException(th));
        }
    }
}
