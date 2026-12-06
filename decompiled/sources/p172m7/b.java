package p172m7;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p172m7.a f32252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile p172m7.a f32253b;

    /* JADX INFO: renamed from: m7.b$b, reason: collision with other inner class name */
    private static class C0588b implements p172m7.a {
        private C0588b() {
        }

        @Override // p172m7.a
        public ExecutorService a(ThreadFactory threadFactory, c cVar) {
            return b(1, threadFactory, cVar);
        }

        public ExecutorService b(int i10, ThreadFactory threadFactory, c cVar) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i10, i10, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return Executors.unconfigurableExecutorService(threadPoolExecutor);
        }
    }

    static {
        C0588b c0588b = new C0588b();
        f32252a = c0588b;
        f32253b = c0588b;
    }

    public static p172m7.a a() {
        return f32253b;
    }
}
