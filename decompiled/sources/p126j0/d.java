package p126j0;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
abstract class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ThreadFactory f30352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final BlockingQueue f30353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Executor f30354h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static f f30355i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile Executor f30356j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f30357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FutureTask f30358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile g f30359c = g.PENDING;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicBoolean f30360d = new AtomicBoolean();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final AtomicBoolean f30361e = new AtomicBoolean();

    static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f30362a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ModernAsyncTask #" + this.f30362a.getAndIncrement());
        }
    }

    class b extends h {
        b() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            d.this.f30361e.set(true);
            Object objB = null;
            try {
                Process.setThreadPriority(10);
                objB = d.this.b(this.f30372a);
                Binder.flushPendingCommands();
                d.this.k(objB);
                return objB;
            } catch (Throwable th) {
                try {
                    d.this.f30360d.set(true);
                    throw th;
                } catch (Throwable th2) {
                    d.this.k(objB);
                    throw th2;
                }
            }
        }
    }

    class c extends FutureTask {
        c(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                d.this.l(get());
            } catch (InterruptedException e10) {
                Log.w("AsyncTask", e10);
            } catch (CancellationException unused) {
                d.this.l(null);
            } catch (ExecutionException e11) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e11.getCause());
            } catch (Throwable th) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th);
            }
        }
    }

    /* JADX INFO: renamed from: j0.d$d, reason: collision with other inner class name */
    static /* synthetic */ class C0563d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f30365a;

        static {
            int[] iArr = new int[g.values().length];
            f30365a = iArr;
            try {
                iArr[g.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30365a[g.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final d f30366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object[] f30367b;

        e(d dVar, Object... objArr) {
            this.f30366a = dVar;
            this.f30367b = objArr;
        }
    }

    private static class f extends Handler {
        f() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            e eVar = (e) message.obj;
            int i10 = message.what;
            if (i10 == 1) {
                eVar.f30366a.d(eVar.f30367b[0]);
            } else {
                if (i10 != 2) {
                    return;
                }
                eVar.f30366a.j(eVar.f30367b);
            }
        }
    }

    public enum g {
        PENDING,
        RUNNING,
        FINISHED
    }

    private static abstract class h implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object[] f30372a;

        h() {
        }
    }

    static {
        a aVar = new a();
        f30352f = aVar;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(10);
        f30353g = linkedBlockingQueue;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH, 1L, TimeUnit.SECONDS, linkedBlockingQueue, aVar);
        f30354h = threadPoolExecutor;
        f30356j = threadPoolExecutor;
    }

    d() {
        b bVar = new b();
        this.f30357a = bVar;
        this.f30358b = new c(bVar);
    }

    private static Handler e() {
        f fVar;
        synchronized (d.class) {
            try {
                if (f30355i == null) {
                    f30355i = new f();
                }
                fVar = f30355i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    public final boolean a(boolean z10) {
        this.f30360d.set(true);
        return this.f30358b.cancel(z10);
    }

    protected abstract Object b(Object... objArr);

    public final d c(Executor executor, Object... objArr) {
        if (this.f30359c == g.PENDING) {
            this.f30359c = g.RUNNING;
            i();
            this.f30357a.f30372a = objArr;
            executor.execute(this.f30358b);
            return this;
        }
        int i10 = C0563d.f30365a[this.f30359c.ordinal()];
        if (i10 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i10 != 2) {
            throw new IllegalStateException("We should never reach this state");
        }
        throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
    }

    void d(Object obj) {
        if (f()) {
            g(obj);
        } else {
            h(obj);
        }
        this.f30359c = g.FINISHED;
    }

    public final boolean f() {
        return this.f30360d.get();
    }

    protected abstract void g(Object obj);

    protected abstract void h(Object obj);

    Object k(Object obj) {
        e().obtainMessage(1, new e(this, obj)).sendToTarget();
        return obj;
    }

    void l(Object obj) {
        if (this.f30361e.get()) {
            return;
        }
        k(obj);
    }

    protected void i() {
    }

    protected void j(Object... objArr) {
    }
}
