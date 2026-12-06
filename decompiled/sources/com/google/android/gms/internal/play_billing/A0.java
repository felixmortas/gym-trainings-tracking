package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes2.dex */
final class A0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Future f21370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final InterfaceC1730z0 f21371b;

    A0(Future future, InterfaceC1730z0 interfaceC1730z0) {
        this.f21370a = future;
        this.f21371b = interfaceC1730z0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Throwable thA;
        Future future = this.f21370a;
        if ((future instanceof N0) && (thA = O0.a((N0) future)) != null) {
            this.f21371b.b(thA);
            return;
        }
        try {
            if (!future.isDone()) {
                throw new IllegalStateException(D.a("Future was expected to be done: %s", future));
            }
            boolean z10 = false;
            Future future2 = future;
            while (true) {
                try {
                    obj = future2.get();
                    break;
                } catch (InterruptedException unused) {
                    z10 = true;
                    future2 = future2;
                } catch (Throwable th) {
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
            this.f21371b.a(obj);
        } catch (ExecutionException e10) {
            this.f21371b.b(e10.getCause());
        } catch (Throwable th2) {
            this.f21371b.b(th2);
        }
    }

    public final String toString() {
        C1717w c1717wA = AbstractC1725y.a(this);
        c1717wA.a(this.f21371b);
        return c1717wA.toString();
    }
}
