package rc;

import com.facebook.react.uimanager.ViewDefaults;
import io.sentry.metrics.MetricsBatchProcessor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f35390h = new b(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f35391i = new e(new c(oc.e.N(oc.e.f33510i + " TaskRunner", true)));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Logger f35392j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f35393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f35394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f35395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f35396d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f35397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f35398f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f35399g;

    public interface a {
        void a(e eVar, long j10);

        long b();

        void c(e eVar);

        void execute(Runnable runnable);
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Logger a() {
            return e.f35392j;
        }

        private b() {
        }
    }

    public static final class c implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadPoolExecutor f35400a;

        public c(ThreadFactory threadFactory) {
            q.g(threadFactory, "threadFactory");
            this.f35400a = new ThreadPoolExecutor(0, ViewDefaults.NUMBER_OF_LINES, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // rc.e.a
        public void a(e taskRunner, long j10) throws InterruptedException {
            q.g(taskRunner, "taskRunner");
            long j11 = j10 / 1000000;
            long j12 = j10 - (1000000 * j11);
            if (j11 > 0 || j10 > 0) {
                taskRunner.wait(j11, (int) j12);
            }
        }

        @Override // rc.e.a
        public long b() {
            return System.nanoTime();
        }

        @Override // rc.e.a
        public void c(e taskRunner) {
            q.g(taskRunner, "taskRunner");
            taskRunner.notify();
        }

        @Override // rc.e.a
        public void execute(Runnable runnable) {
            q.g(runnable, "runnable");
            this.f35400a.execute(runnable);
        }
    }

    public static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            rc.a aVarD;
            long jB;
            while (true) {
                e eVar = e.this;
                synchronized (eVar) {
                    aVarD = eVar.d();
                }
                if (aVarD == null) {
                    return;
                }
                rc.d dVarD = aVarD.d();
                q.d(dVarD);
                e eVar2 = e.this;
                boolean zIsLoggable = e.f35390h.a().isLoggable(Level.FINE);
                if (zIsLoggable) {
                    jB = dVarD.h().g().b();
                    rc.b.c(aVarD, dVarD, "starting");
                } else {
                    jB = -1;
                }
                try {
                    eVar2.j(aVarD);
                    try {
                        H h10 = H.f36859a;
                        if (zIsLoggable) {
                            rc.b.c(aVarD, dVarD, "finished run in " + rc.b.b(dVarD.h().g().b() - jB));
                        }
                    } catch (Throwable th) {
                        if (zIsLoggable) {
                            rc.b.c(aVarD, dVarD, "failed a run in " + rc.b.b(dVarD.h().g().b() - jB));
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    eVar2.g().execute(this);
                    throw th2;
                }
            }
        }
    }

    static {
        Logger logger = Logger.getLogger(e.class.getName());
        q.f(logger, "getLogger(TaskRunner::class.java.name)");
        f35392j = logger;
    }

    public e(a backend) {
        q.g(backend, "backend");
        this.f35393a = backend;
        this.f35394b = MetricsBatchProcessor.MAX_QUEUE_SIZE;
        this.f35397e = new ArrayList();
        this.f35398f = new ArrayList();
        this.f35399g = new d();
    }

    private final void c(rc.a aVar, long j10) {
        if (oc.e.f33509h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        rc.d dVarD = aVar.d();
        q.d(dVarD);
        if (dVarD.c() != aVar) {
            throw new IllegalStateException("Check failed.");
        }
        boolean zD = dVarD.d();
        dVarD.m(false);
        dVarD.l(null);
        this.f35397e.remove(dVarD);
        if (j10 != -1 && !zD && !dVarD.g()) {
            dVarD.k(aVar, j10, true);
        }
        if (dVarD.e().isEmpty()) {
            return;
        }
        this.f35398f.add(dVarD);
    }

    private final void e(rc.a aVar) {
        if (oc.e.f33509h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        aVar.g(-1L);
        rc.d dVarD = aVar.d();
        q.d(dVarD);
        dVarD.e().remove(aVar);
        this.f35398f.remove(dVarD);
        dVarD.l(aVar);
        this.f35397e.add(dVarD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(rc.a aVar) {
        if (oc.e.f33509h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(aVar.b());
        try {
            long jF = aVar.f();
            synchronized (this) {
                c(aVar, jF);
                H h10 = H.f36859a;
            }
        } finally {
            synchronized (this) {
                c(aVar, -1L);
                H h11 = H.f36859a;
                threadCurrentThread.setName(name);
            }
        }
    }

    public final rc.a d() {
        boolean z10;
        if (oc.e.f33509h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        while (!this.f35398f.isEmpty()) {
            long jB = this.f35393a.b();
            Iterator it = this.f35398f.iterator();
            long jMin = Long.MAX_VALUE;
            rc.a aVar = null;
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                rc.a aVar2 = (rc.a) ((rc.d) it.next()).e().get(0);
                long jMax = Math.max(0L, aVar2.c() - jB);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (aVar != null) {
                        z10 = true;
                        break;
                    }
                    aVar = aVar2;
                }
            }
            if (aVar != null) {
                e(aVar);
                if (z10 || (!this.f35395c && !this.f35398f.isEmpty())) {
                    this.f35393a.execute(this.f35399g);
                }
                return aVar;
            }
            if (this.f35395c) {
                if (jMin < this.f35396d - jB) {
                    this.f35393a.c(this);
                }
                return null;
            }
            this.f35395c = true;
            this.f35396d = jB + jMin;
            try {
                try {
                    this.f35393a.a(this, jMin);
                } catch (InterruptedException unused) {
                    f();
                }
                this.f35395c = false;
            } catch (Throwable th) {
                this.f35395c = false;
                throw th;
            }
        }
        return null;
    }

    public final void f() {
        int size = this.f35397e.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            } else {
                ((rc.d) this.f35397e.get(size)).b();
            }
        }
        for (int size2 = this.f35398f.size() - 1; -1 < size2; size2--) {
            rc.d dVar = (rc.d) this.f35398f.get(size2);
            dVar.b();
            if (dVar.e().isEmpty()) {
                this.f35398f.remove(size2);
            }
        }
    }

    public final a g() {
        return this.f35393a;
    }

    public final void h(rc.d taskQueue) {
        q.g(taskQueue, "taskQueue");
        if (oc.e.f33509h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (taskQueue.c() == null) {
            if (taskQueue.e().isEmpty()) {
                this.f35398f.remove(taskQueue);
            } else {
                oc.e.c(this.f35398f, taskQueue);
            }
        }
        if (this.f35395c) {
            this.f35393a.c(this);
        } else {
            this.f35393a.execute(this.f35399g);
        }
    }

    public final rc.d i() {
        int i10;
        synchronized (this) {
            i10 = this.f35394b;
            this.f35394b = i10 + 1;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('Q');
        sb2.append(i10);
        return new rc.d(this, sb2.toString());
    }
}
