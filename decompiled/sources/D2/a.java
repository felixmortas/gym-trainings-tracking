package D2;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.react.uimanager.ViewDefaults;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ExecutorService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f1536b = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile int f1537c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f1538a;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f1539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f1541c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ThreadFactory f1542d = new c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private e f1543e = e.f1557d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f1544f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f1545g;

        b(boolean z10) {
            this.f1539a = z10;
        }

        public a a() {
            if (TextUtils.isEmpty(this.f1544f)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f1544f);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f1540b, this.f1541c, this.f1545g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new d(this.f1542d, this.f1544f, this.f1543e, this.f1539a));
            if (this.f1545g != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new a(threadPoolExecutor);
        }

        public b b(String str) {
            this.f1544f = str;
            return this;
        }

        public b c(int i10) {
            this.f1540b = i10;
            this.f1541c = i10;
            return this;
        }
    }

    private static final class c implements ThreadFactory {

        /* JADX INFO: renamed from: D2.a$c$a, reason: collision with other inner class name */
        class C0028a extends Thread {
            C0028a(Runnable runnable) {
                super(runnable);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        private c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0028a(runnable);
        }
    }

    private static final class d implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadFactory f1547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f1548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final e f1549c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f1550d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final AtomicInteger f1551e = new AtomicInteger();

        /* JADX INFO: renamed from: D2.a$d$a, reason: collision with other inner class name */
        class RunnableC0029a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f1552a;

            RunnableC0029a(Runnable runnable) {
                this.f1552a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f1550d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.f1552a.run();
                } catch (Throwable th) {
                    d.this.f1549c.a(th);
                }
            }
        }

        d(ThreadFactory threadFactory, String str, e eVar, boolean z10) {
            this.f1547a = threadFactory;
            this.f1548b = str;
            this.f1549c = eVar;
            this.f1550d = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.f1547a.newThread(new RunnableC0029a(runnable));
            threadNewThread.setName("glide-" + this.f1548b + "-thread-" + this.f1551e.getAndIncrement());
            return threadNewThread;
        }
    }

    a(ExecutorService executorService) {
        this.f1538a = executorService;
    }

    public static a M() {
        return v().a();
    }

    public static a V() {
        return new a(new ThreadPoolExecutor(0, ViewDefaults.NUMBER_OF_LINES, f1536b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new d(new c(), "source-unlimited", e.f1557d, false)));
    }

    static int a() {
        return b() >= 4 ? 2 : 1;
    }

    public static int b() {
        if (f1537c == 0) {
            f1537c = Math.min(4, D2.b.a());
        }
        return f1537c;
    }

    public static b d() {
        return new b(true).c(a()).b("animation");
    }

    public static a j() {
        return d().a();
    }

    public static b k() {
        return new b(true).c(1).b("disk-cache");
    }

    public static a o() {
        return k().a();
    }

    public static b v() {
        return new b(false).c(b()).b("source");
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        return this.f1538a.awaitTermination(j10, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f1538a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        return this.f1538a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        return this.f1538a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f1538a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f1538a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f1538a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        return this.f1538a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        return this.f1538a.submit(runnable);
    }

    public String toString() {
        return this.f1538a.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j10, TimeUnit timeUnit) {
        return this.f1538a.invokeAll(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j10, TimeUnit timeUnit) {
        return this.f1538a.invokeAny(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable, Object obj) {
        return this.f1538a.submit(runnable, obj);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable callable) {
        return this.f1538a.submit(callable);
    }

    public interface e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f1554a = new C0030a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f1555b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f1556c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final e f1557d;

        class b implements e {
            b() {
            }

            @Override // D2.a.e
            public void a(Throwable th) {
                if (th == null || !Log.isLoggable("GlideExecutor", 6)) {
                    return;
                }
                Log.e("GlideExecutor", "Request threw uncaught throwable", th);
            }
        }

        class c implements e {
            c() {
            }

            @Override // D2.a.e
            public void a(Throwable th) {
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        }

        static {
            b bVar = new b();
            f1555b = bVar;
            f1556c = new c();
            f1557d = bVar;
        }

        void a(Throwable th);

        /* JADX INFO: renamed from: D2.a$e$a, reason: collision with other inner class name */
        class C0030a implements e {
            C0030a() {
            }

            @Override // D2.a.e
            public void a(Throwable th) {
            }
        }
    }
}
