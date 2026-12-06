package com.google.common.util.concurrent;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s {

    class a implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Executor f23294a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.a f23295b;

        a(Executor executor, com.google.common.util.concurrent.a aVar) {
            this.f23294a = executor;
            this.f23295b = aVar;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                this.f23294a.execute(runnable);
            } catch (RejectedExecutionException e10) {
                this.f23295b.E(e10);
            }
        }
    }

    private static class b extends com.google.common.util.concurrent.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ExecutorService f23296a;

        b(ExecutorService executorService) {
            this.f23296a = (ExecutorService) K6.m.j(executorService);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long j10, TimeUnit timeUnit) {
            return this.f23296a.awaitTermination(j10, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f23296a.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            return this.f23296a.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            return this.f23296a.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            this.f23296a.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final List shutdownNow() {
            return this.f23296a.shutdownNow();
        }

        public final String toString() {
            return super.toString() + "[" + this.f23296a + "]";
        }
    }

    private static final class c extends b implements ScheduledExecutorService, r {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ScheduledExecutorService f23297b;

        private static final class a extends h.a implements q {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final ScheduledFuture f23298b;

            public a(p pVar, ScheduledFuture scheduledFuture) {
                super(pVar);
                this.f23298b = scheduledFuture;
            }

            @Override // com.google.common.util.concurrent.g, java.util.concurrent.Future
            public boolean cancel(boolean z10) {
                boolean zCancel = super.cancel(z10);
                if (zCancel) {
                    this.f23298b.cancel(z10);
                }
                return zCancel;
            }

            @Override // java.lang.Comparable
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public int compareTo(Delayed delayed) {
                return this.f23298b.compareTo(delayed);
            }

            @Override // java.util.concurrent.Delayed
            public long getDelay(TimeUnit timeUnit) {
                return this.f23298b.getDelay(timeUnit);
            }
        }

        private static final class b extends com.google.common.util.concurrent.a.j implements Runnable {

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private final Runnable f23299h;

            public b(Runnable runnable) {
                this.f23299h = (Runnable) K6.m.j(runnable);
            }

            @Override // com.google.common.util.concurrent.a
            protected String A() {
                return "task=[" + this.f23299h + "]";
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f23299h.run();
                } catch (Throwable th) {
                    E(th);
                    throw th;
                }
            }
        }

        c(ScheduledExecutorService scheduledExecutorService) {
            super(scheduledExecutorService);
            this.f23297b = (ScheduledExecutorService) K6.m.j(scheduledExecutorService);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public q schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
            x xVarH = x.H(runnable, null);
            return new a(xVarH, this.f23297b.schedule(xVarH, j10, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public q schedule(Callable callable, long j10, TimeUnit timeUnit) {
            x xVarI = x.I(callable);
            return new a(xVarI, this.f23297b.schedule(xVarI, j10, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public q scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            b bVar = new b(runnable);
            return new a(bVar, this.f23297b.scheduleAtFixedRate(bVar, j10, j11, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public q scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            b bVar = new b(runnable);
            return new a(bVar, this.f23297b.scheduleWithFixedDelay(bVar, j10, j11, timeUnit));
        }
    }

    public static Executor a() {
        return e.INSTANCE;
    }

    public static r b(ExecutorService executorService) {
        if (executorService instanceof r) {
            return (r) executorService;
        }
        return executorService instanceof ScheduledExecutorService ? new c((ScheduledExecutorService) executorService) : new b(executorService);
    }

    static Executor c(Executor executor, com.google.common.util.concurrent.a aVar) {
        K6.m.j(executor);
        K6.m.j(aVar);
        return executor == a() ? executor : new a(executor, aVar);
    }
}
