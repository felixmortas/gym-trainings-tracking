package F3;

import android.util.Pair;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements F3.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map f2267a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f2270d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Throwable f2271e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f2272f = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2269c = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f2268b = d.IN_PROGRESS;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ConcurrentLinkedQueue f2273g = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: F3.a$a, reason: collision with other inner class name */
    class RunnableC0055a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f2274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f2275b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f2276c;

        RunnableC0055a(boolean z10, e eVar, boolean z11) {
            this.f2274a = z10;
            this.f2275b = eVar;
            this.f2276c = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f2274a) {
                this.f2275b.onFailure(a.this);
            } else if (this.f2276c) {
                this.f2275b.onCancellation(a.this);
            } else {
                this.f2275b.onNewResult(a.this);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f2278a;

        b(e eVar) {
            this.f2278a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2278a.onProgressUpdate(a.this);
        }
    }

    public interface c {
    }

    private enum d {
        IN_PROGRESS,
        SUCCESS,
        FAILURE
    }

    protected a() {
    }

    public static c g() {
        return null;
    }

    private void k() {
        boolean zH = h();
        boolean zU = u();
        for (Pair pair : this.f2273g) {
            j((e) pair.first, (Executor) pair.second, zH, zU);
        }
    }

    private synchronized boolean p(Throwable th, Map map) {
        if (!this.f2269c && this.f2268b == d.IN_PROGRESS) {
            this.f2268b = d.FAILURE;
            this.f2271e = th;
            this.f2267a = map;
            return true;
        }
        return false;
    }

    private synchronized boolean r(float f10) {
        if (!this.f2269c && this.f2268b == d.IN_PROGRESS) {
            if (f10 < this.f2272f) {
                return false;
            }
            this.f2272f = f10;
            return true;
        }
        return false;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0019 -> B:32:0x003a). Please report as a decompilation issue!!! */
    private boolean t(Object obj, boolean z10) {
        Object obj2;
        Object obj3 = null;
        try {
            synchronized (this) {
                try {
                    try {
                        if (!this.f2269c && this.f2268b == d.IN_PROGRESS) {
                            if (z10) {
                                this.f2268b = d.SUCCESS;
                                this.f2272f = 1.0f;
                            }
                            Object obj4 = this.f2270d;
                            if (obj4 != obj) {
                                try {
                                    this.f2270d = obj;
                                    obj2 = obj4;
                                } catch (Throwable th) {
                                    th = th;
                                    obj3 = obj4;
                                    throw th;
                                }
                            } else {
                                obj2 = null;
                            }
                            if (obj2 != null) {
                                f(obj2);
                            }
                            return true;
                        }
                        if (obj != null) {
                            f(obj);
                        }
                        return false;
                    } catch (Throwable th2) {
                        obj3 = obj;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (obj3 != null) {
                f(obj3);
            }
            throw th4;
        }
    }

    private synchronized boolean u() {
        return i() && !isFinished();
    }

    @Override // F3.c
    public synchronized boolean a() {
        return this.f2270d != null;
    }

    @Override // F3.c
    public synchronized Throwable b() {
        return this.f2271e;
    }

    @Override // F3.c
    public void c(e eVar, Executor executor) {
        k.g(eVar);
        k.g(executor);
        synchronized (this) {
            try {
                if (this.f2269c) {
                    return;
                }
                if (this.f2268b == d.IN_PROGRESS) {
                    this.f2273g.add(Pair.create(eVar, executor));
                }
                boolean z10 = a() || isFinished() || u();
                if (z10) {
                    j(eVar, executor, h(), u());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // F3.c
    public boolean close() {
        synchronized (this) {
            try {
                if (this.f2269c) {
                    return false;
                }
                this.f2269c = true;
                Object obj = this.f2270d;
                this.f2270d = null;
                if (obj != null) {
                    f(obj);
                }
                if (!isFinished()) {
                    k();
                }
                synchronized (this) {
                    this.f2273g.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // F3.c
    public synchronized float d() {
        return this.f2272f;
    }

    @Override // F3.c
    public boolean e() {
        return false;
    }

    @Override // F3.c
    public Map getExtras() {
        return this.f2267a;
    }

    @Override // F3.c
    public synchronized Object getResult() {
        return this.f2270d;
    }

    public synchronized boolean h() {
        return this.f2268b == d.FAILURE;
    }

    public synchronized boolean i() {
        return this.f2269c;
    }

    @Override // F3.c
    public synchronized boolean isFinished() {
        return this.f2268b != d.IN_PROGRESS;
    }

    protected void j(e eVar, Executor executor, boolean z10, boolean z11) {
        RunnableC0055a runnableC0055a = new RunnableC0055a(z10, eVar, z11);
        g();
        executor.execute(runnableC0055a);
    }

    protected void l() {
        for (Pair pair : this.f2273g) {
            ((Executor) pair.second).execute(new b((e) pair.first));
        }
    }

    protected void m(Map map) {
        this.f2267a = map;
    }

    protected boolean n(Throwable th) {
        return o(th, null);
    }

    protected boolean o(Throwable th, Map map) {
        boolean zP = p(th, map);
        if (zP) {
            k();
        }
        return zP;
    }

    protected boolean q(float f10) {
        boolean zR = r(f10);
        if (zR) {
            l();
        }
        return zR;
    }

    protected boolean s(Object obj, boolean z10, Map map) {
        m(map);
        boolean zT = t(obj, z10);
        if (zT) {
            k();
        }
        return zT;
    }

    protected void f(Object obj) {
    }
}
