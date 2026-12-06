package A2;

import android.os.Process;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map f236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReferenceQueue f237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p.a f238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f239f;

    /* JADX INFO: renamed from: A2.a$a, reason: collision with other inner class name */
    class ThreadFactoryC0002a implements ThreadFactory {

        /* JADX INFO: renamed from: A2.a$a$a, reason: collision with other inner class name */
        class RunnableC0003a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f240a;

            RunnableC0003a(Runnable runnable) {
                this.f240a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f240a.run();
            }
        }

        ThreadFactoryC0002a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC0003a(runnable), "glide-active-resources");
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    static final class c extends WeakReference {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final p323y2.f f243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f244b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        v f245c;

        c(p323y2.f fVar, p pVar, ReferenceQueue referenceQueue, boolean z10) {
            super(pVar, referenceQueue);
            this.f243a = (p323y2.f) S2.k.d(fVar);
            this.f245c = (pVar.e() && z10) ? (v) S2.k.d(pVar.d()) : null;
            this.f244b = pVar.e();
        }

        void a() {
            this.f245c = null;
            clear();
        }
    }

    a(boolean z10) {
        this(z10, Executors.newSingleThreadExecutor(new ThreadFactoryC0002a()));
    }

    synchronized void a(p323y2.f fVar, p pVar) {
        c cVar = (c) this.f236c.put(fVar, new c(fVar, pVar, this.f237d, this.f234a));
        if (cVar != null) {
            cVar.a();
        }
    }

    void b() {
        while (!this.f239f) {
            try {
                c((c) this.f237d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    void c(c cVar) {
        v vVar;
        synchronized (this) {
            this.f236c.remove(cVar.f243a);
            if (cVar.f244b && (vVar = cVar.f245c) != null) {
                this.f238e.a(cVar.f243a, new p(vVar, true, false, cVar.f243a, this.f238e));
            }
        }
    }

    synchronized void d(p323y2.f fVar) {
        c cVar = (c) this.f236c.remove(fVar);
        if (cVar != null) {
            cVar.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    synchronized p e(p323y2.f fVar) {
        c cVar = (c) this.f236c.get(fVar);
        if (cVar == null) {
            return null;
        }
        p pVar = (p) cVar.get();
        if (pVar == null) {
            c(cVar);
        }
        return pVar;
    }

    void f(p.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f238e = aVar;
            }
        }
    }

    void g() {
        this.f239f = true;
        Executor executor = this.f235b;
        if (executor instanceof ExecutorService) {
            S2.e.c((ExecutorService) executor);
        }
    }

    a(boolean z10, Executor executor) {
        this.f236c = new HashMap();
        this.f237d = new ReferenceQueue();
        this.f234a = z10;
        this.f235b = executor;
        executor.execute(new b());
    }
}
