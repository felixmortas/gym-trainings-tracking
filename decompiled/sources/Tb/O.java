package Tb;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes3.dex */
public final class O extends AbstractC0927f0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final O f7701i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f7702j;

    static {
        Long l10;
        O o10 = new O();
        f7701i = o10;
        AbstractC0925e0.y1(o10, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l10 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l10 = 1000L;
        }
        f7702j = timeUnit.toNanos(l10.longValue());
    }

    private O() {
    }

    private final synchronized void U1() {
        if (X1()) {
            debugStatus = 3;
            O1();
            kotlin.jvm.internal.q.e(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    private final synchronized Thread V1() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean W1() {
        return debugStatus == 4;
    }

    private final boolean X1() {
        int i10 = debugStatus;
        return i10 == 2 || i10 == 3;
    }

    private final synchronized boolean Y1() {
        if (X1()) {
            return false;
        }
        debugStatus = 1;
        kotlin.jvm.internal.q.e(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    private final void Z1() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // Tb.AbstractC0929g0
    protected Thread E1() {
        Thread thread = _thread;
        return thread == null ? V1() : thread;
    }

    @Override // Tb.AbstractC0929g0
    protected void F1(long j10, AbstractC0927f0.c cVar) {
        Z1();
    }

    @Override // Tb.AbstractC0927f0
    public void K1(Runnable runnable) {
        if (W1()) {
            Z1();
        }
        super.K1(runnable);
    }

    @Override // Tb.AbstractC0927f0, Tb.T
    public InterfaceC0917a0 j(long j10, Runnable runnable, Ab.g gVar) {
        return R1(j10, runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM1;
        T0.f7707a.d(this);
        AbstractC0920c.a();
        try {
            if (!Y1()) {
                if (zM1) {
                    return;
                } else {
                    return;
                }
            }
            long j10 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jB1 = B1();
                if (jB1 == Long.MAX_VALUE) {
                    AbstractC0920c.a();
                    long jNanoTime = System.nanoTime();
                    if (j10 == Long.MAX_VALUE) {
                        j10 = f7702j + jNanoTime;
                    }
                    long j11 = j10 - jNanoTime;
                    if (j11 <= 0) {
                        if (zM1) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jB1 = Ob.k.h(jB1, j11);
                } else {
                    j10 = Long.MAX_VALUE;
                }
                if (jB1 > 0) {
                    if (X1()) {
                        if (zM1) {
                            return;
                        } else {
                            return;
                        }
                    } else {
                        AbstractC0920c.a();
                        LockSupport.parkNanos(this, jB1);
                    }
                }
            }
        } finally {
            _thread = null;
            U1();
            AbstractC0920c.a();
            if (!M1()) {
                E1();
            }
        }
    }

    @Override // Tb.AbstractC0927f0, Tb.AbstractC0925e0
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
