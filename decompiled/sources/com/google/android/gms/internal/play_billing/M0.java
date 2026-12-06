package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class M0 extends AbstractC1722x0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private G0 f21468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ScheduledFuture f21469i;

    private M0(G0 g10) {
        this.f21468h = g10;
    }

    static G0 z(G0 g10, long j10, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        M0 m10 = new M0(g10);
        J0 j11 = new J0(m10);
        m10.f21469i = scheduledExecutorService.schedule(j11, 28500L, timeUnit);
        g10.i(j11, EnumC1718w0.INSTANCE);
        return m10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1660k0
    protected final String n() {
        G0 g10 = this.f21468h;
        ScheduledFuture scheduledFuture = this.f21469i;
        if (g10 == null) {
            return null;
        }
        String str = "inputFuture=[" + g10.toString() + "]";
        if (scheduledFuture == null) {
            return str;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return str;
        }
        return str + ", remaining delay=[" + delay + " ms]";
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1660k0
    protected final void p() {
        G0 g10 = this.f21468h;
        if ((this.f21779a instanceof C1635f0) & (g10 != null)) {
            Object obj = this.f21779a;
            g10.cancel((obj instanceof C1635f0) && ((C1635f0) obj).f21697a);
        }
        ScheduledFuture scheduledFuture = this.f21469i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f21468h = null;
        this.f21469i = null;
    }
}
