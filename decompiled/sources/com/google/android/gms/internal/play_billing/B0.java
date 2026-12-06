package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class B0 extends D0 {
    public static G0 a(Object obj) {
        return new E0(obj);
    }

    public static G0 b(G0 g10, long j10, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return g10.isDone() ? g10 : M0.z(g10, 28500L, timeUnit, scheduledExecutorService);
    }

    public static void c(G0 g10, InterfaceC1730z0 interfaceC1730z0, Executor executor) {
        g10.i(new A0(g10, interfaceC1730z0), executor);
    }
}
