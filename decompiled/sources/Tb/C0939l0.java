package Tb;

import Yb.AbstractC1036c;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Tb.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0939l0 extends AbstractC0937k0 implements T {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f7756d;

    public C0939l0(Executor executor) {
        this.f7756d = executor;
        AbstractC1036c.a(t1());
    }

    private final void s1(Ab.g gVar, RejectedExecutionException rejectedExecutionException) {
        AbstractC0964y0.c(gVar, AbstractC0935j0.a("The task was rejected", rejectedExecutionException));
    }

    private final ScheduledFuture u1(ScheduledExecutorService scheduledExecutorService, Runnable runnable, Ab.g gVar, long j10) {
        try {
            return scheduledExecutorService.schedule(runnable, j10, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e10) {
            s1(gVar, e10);
            return null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor executorT1 = t1();
        ExecutorService executorService = executorT1 instanceof ExecutorService ? (ExecutorService) executorT1 : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof C0939l0) && ((C0939l0) obj).t1() == t1();
    }

    public int hashCode() {
        return System.identityHashCode(t1());
    }

    @Override // Tb.T
    public InterfaceC0917a0 j(long j10, Runnable runnable, Ab.g gVar) {
        long j11;
        Runnable runnable2;
        Ab.g gVar2;
        Executor executorT1 = t1();
        ScheduledFuture scheduledFutureU1 = null;
        ScheduledExecutorService scheduledExecutorService = executorT1 instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorT1 : null;
        if (scheduledExecutorService != null) {
            j11 = j10;
            runnable2 = runnable;
            gVar2 = gVar;
            scheduledFutureU1 = u1(scheduledExecutorService, runnable2, gVar2, j11);
        } else {
            j11 = j10;
            runnable2 = runnable;
            gVar2 = gVar;
        }
        return scheduledFutureU1 != null ? new Z(scheduledFutureU1) : O.f7701i.j(j11, runnable2, gVar2);
    }

    @Override // Tb.G
    public void o1(Ab.g gVar, Runnable runnable) {
        try {
            Executor executorT1 = t1();
            AbstractC0920c.a();
            executorT1.execute(runnable);
        } catch (RejectedExecutionException e10) {
            AbstractC0920c.a();
            s1(gVar, e10);
            Y.b().o1(gVar, runnable);
        }
    }

    @Override // Tb.T
    public void q0(long j10, InterfaceC0940m interfaceC0940m) {
        long j11;
        Executor executorT1 = t1();
        ScheduledFuture scheduledFutureU1 = null;
        ScheduledExecutorService scheduledExecutorService = executorT1 instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorT1 : null;
        if (scheduledExecutorService != null) {
            j11 = j10;
            scheduledFutureU1 = u1(scheduledExecutorService, new O0(this, interfaceC0940m), interfaceC0940m.getContext(), j11);
        } else {
            j11 = j10;
        }
        if (scheduledFutureU1 != null) {
            AbstractC0964y0.e(interfaceC0940m, scheduledFutureU1);
        } else {
            O.f7701i.q0(j11, interfaceC0940m);
        }
    }

    public Executor t1() {
        return this.f7756d;
    }

    @Override // Tb.G
    public String toString() {
        return t1().toString();
    }
}
