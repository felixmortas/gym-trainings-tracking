package J;

import android.os.Handler;
import android.os.Process;
import io.sentry.ProfilingTraceData;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
abstract class l {

    private static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3700b;

        /* JADX INFO: renamed from: J.l$a$a, reason: collision with other inner class name */
        private static class C0083a extends Thread {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f3701a;

            C0083a(Runnable runnable, String str, int i10) {
                super(runnable, str);
                this.f3701a = i10;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f3701a);
                super.run();
            }
        }

        a(String str, int i10) {
            this.f3699a = str;
            this.f3700b = i10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0083a(runnable, this.f3699a, this.f3700b);
        }
    }

    private static class b implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f3702a;

        b(Handler handler) {
            this.f3702a = (Handler) L.g.g(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f3702a.post((Runnable) L.g.g(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f3702a + " is shutting down");
        }
    }

    private static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Callable f3703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private L.a f3704b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Handler f3705c;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ L.a f3706a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f3707b;

            a(L.a aVar, Object obj) {
                this.f3706a = aVar;
                this.f3707b = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f3706a.accept(this.f3707b);
            }
        }

        c(Handler handler, Callable callable, L.a aVar) {
            this.f3703a = callable;
            this.f3704b = aVar;
            this.f3705c = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object objCall;
            try {
                objCall = this.f3703a.call();
            } catch (Exception unused) {
                objCall = null;
            }
            this.f3705c.post(new a(this.f3704b, objCall));
        }
    }

    static ThreadPoolExecutor a(String str, int i10, int i11) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i11, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static Executor b(Handler handler) {
        return new b(handler);
    }

    static void c(Executor executor, Callable callable, L.a aVar) {
        executor.execute(new c(J.b.a(), callable, aVar));
    }

    static Object d(ExecutorService executorService, Callable callable, int i10) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i10, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw e10;
        } catch (ExecutionException e11) {
            throw new RuntimeException(e11);
        } catch (TimeoutException unused) {
            throw new InterruptedException(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
        }
    }
}
