package p073f2;

import io.sentry.ProfileChunk;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final b f27844d = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f27845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f27846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f27847c;

    /* JADX INFO: renamed from: f2.b$b, reason: collision with other inner class name */
    private static class ExecutorC0535b implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ThreadLocal f27848a;

        private ExecutorC0535b() {
            this.f27848a = new ThreadLocal();
        }

        private int a() {
            Integer num = (Integer) this.f27848a.get();
            if (num == null) {
                num = 0;
            }
            int iIntValue = num.intValue() - 1;
            if (iIntValue == 0) {
                this.f27848a.remove();
                return iIntValue;
            }
            this.f27848a.set(Integer.valueOf(iIntValue));
            return iIntValue;
        }

        private int b() {
            Integer num = (Integer) this.f27848a.get();
            if (num == null) {
                num = 0;
            }
            int iIntValue = num.intValue() + 1;
            this.f27848a.set(Integer.valueOf(iIntValue));
            return iIntValue;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                if (b() <= 15) {
                    runnable.run();
                } else {
                    b.a().execute(runnable);
                }
                a();
            } catch (Throwable th) {
                a();
                throw th;
            }
        }
    }

    private b() {
        this.f27845a = !c() ? Executors.newCachedThreadPool() : p073f2.a.b();
        this.f27846b = Executors.newSingleThreadScheduledExecutor();
        this.f27847c = new ExecutorC0535b();
    }

    public static ExecutorService a() {
        return f27844d.f27845a;
    }

    static Executor b() {
        return f27844d.f27847c;
    }

    private static boolean c() {
        String property = System.getProperty("java.runtime.name");
        if (property == null) {
            return false;
        }
        return property.toLowerCase(Locale.US).contains(ProfileChunk.PLATFORM_ANDROID);
    }
}
