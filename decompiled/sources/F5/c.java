package F5;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class c extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f2622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f2623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final CountDownLatch f2624c = new CountDownLatch(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f2625d = false;

    public c(a aVar, long j10) {
        this.f2622a = new WeakReference(aVar);
        this.f2623b = j10;
        start();
    }

    private final void a() {
        a aVar = (a) this.f2622a.get();
        if (aVar != null) {
            aVar.c();
            this.f2625d = true;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (this.f2624c.await(this.f2623b, TimeUnit.MILLISECONDS)) {
                return;
            }
            a();
        } catch (InterruptedException unused) {
            a();
        }
    }
}
