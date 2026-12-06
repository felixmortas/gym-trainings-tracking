package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class J0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    M0 f21454a;

    J0(M0 m10) {
        this.f21454a = m10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G0 g10;
        M0 m10 = this.f21454a;
        if (m10 == null || (g10 = m10.f21468h) == null) {
            return;
        }
        this.f21454a = null;
        if (g10.isDone()) {
            m10.s(g10);
            return;
        }
        try {
            ScheduledFuture scheduledFuture = m10.f21469i;
            m10.f21469i = null;
            String str = "Timed out";
            if (scheduledFuture != null) {
                try {
                    long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                    }
                } catch (Throwable th) {
                    m10.r(new K0(str, null));
                    throw th;
                }
            }
            m10.r(new K0(str + ": " + g10.toString(), null));
            g10.cancel(true);
        } catch (Throwable th2) {
            g10.cancel(true);
            throw th2;
        }
    }
}
