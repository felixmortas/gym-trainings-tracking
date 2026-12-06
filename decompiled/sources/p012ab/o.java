package p012ab;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f10386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ThreadFactory f10387c;

    static class b implements Thread.UncaughtExceptionHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Thread.UncaughtExceptionHandler f10388a;

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            if (th instanceof InterruptedException) {
                thread.interrupt();
                return;
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f10388a;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        }

        private b(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f10388a = uncaughtExceptionHandler;
        }
    }

    public o(String str) {
        this(str, Executors.defaultThreadFactory());
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f10387c.newThread(runnable);
        threadNewThread.setUncaughtExceptionHandler(new b(threadNewThread.getUncaughtExceptionHandler()));
        try {
            threadNewThread.setDaemon(true);
            threadNewThread.setName(this.f10385a + "-" + this.f10386b.incrementAndGet());
            threadNewThread.setContextClassLoader(null);
        } catch (SecurityException unused) {
        }
        return threadNewThread;
    }

    public o(String str, ThreadFactory threadFactory) {
        this.f10386b = new AtomicInteger();
        this.f10385a = str;
        this.f10387c = threadFactory;
    }
}
