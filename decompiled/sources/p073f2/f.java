package p073f2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ExecutorService f27849i = p073f2.b.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Executor f27850j = p073f2.b.b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Executor f27851k = p073f2.a.c();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static f f27852l = new f((Object) null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static f f27853m = new f(Boolean.TRUE);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static f f27854n = new f(Boolean.FALSE);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static f f27855o = new f(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f27857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f27858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f27859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Exception f27860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f27861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h f27862g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f27856a = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List f27863h = new ArrayList();

    class a implements p073f2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f27864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p073f2.d f27865b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Executor f27866c;

        a(g gVar, p073f2.d dVar, Executor executor, p073f2.c cVar) {
            this.f27864a = gVar;
            this.f27865b = dVar;
            this.f27866c = executor;
        }

        @Override // p073f2.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(f fVar) {
            f.d(this.f27864a, this.f27865b, fVar, this.f27866c, null);
            return null;
        }
    }

    static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f27868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p073f2.d f27869b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f27870c;

        b(p073f2.c cVar, g gVar, p073f2.d dVar, f fVar) {
            this.f27868a = gVar;
            this.f27869b = dVar;
            this.f27870c = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f27868a.d(this.f27869b.a(this.f27870c));
            } catch (CancellationException unused) {
                this.f27868a.b();
            } catch (Exception e10) {
                this.f27868a.c(e10);
            }
        }
    }

    static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f27871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Callable f27872b;

        c(p073f2.c cVar, g gVar, Callable callable) {
            this.f27871a = gVar;
            this.f27872b = callable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f27871a.d(this.f27872b.call());
            } catch (CancellationException unused) {
                this.f27871a.b();
            } catch (Exception e10) {
                this.f27871a.c(e10);
            }
        }
    }

    public interface d {
    }

    f() {
    }

    public static f b(Callable callable, Executor executor) {
        return c(callable, executor, null);
    }

    public static f c(Callable callable, Executor executor, p073f2.c cVar) {
        g gVar = new g();
        try {
            executor.execute(new c(cVar, gVar, callable));
        } catch (Exception e10) {
            gVar.c(new e(e10));
        }
        return gVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(g gVar, p073f2.d dVar, f fVar, Executor executor, p073f2.c cVar) {
        try {
            executor.execute(new b(cVar, gVar, dVar, fVar));
        } catch (Exception e10) {
            gVar.c(new e(e10));
        }
    }

    public static f g(Exception exc) {
        g gVar = new g();
        gVar.c(exc);
        return gVar.a();
    }

    public static f h(Object obj) {
        if (obj == null) {
            return f27852l;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? f27853m : f27854n;
        }
        g gVar = new g();
        gVar.d(obj);
        return gVar.a();
    }

    public static d k() {
        return null;
    }

    private void o() {
        synchronized (this.f27856a) {
            Iterator it = this.f27863h.iterator();
            while (it.hasNext()) {
                try {
                    ((p073f2.d) it.next()).a(this);
                } catch (RuntimeException e10) {
                    throw e10;
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            }
            this.f27863h = null;
        }
    }

    public f e(p073f2.d dVar) {
        return f(dVar, f27850j, null);
    }

    public f f(p073f2.d dVar, Executor executor, p073f2.c cVar) throws Throwable {
        p073f2.d dVar2;
        Executor executor2;
        p073f2.c cVar2;
        g gVar = new g();
        synchronized (this.f27856a) {
            try {
                try {
                    boolean zM = m();
                    if (zM) {
                        dVar2 = dVar;
                        executor2 = executor;
                        cVar2 = cVar;
                    } else {
                        dVar2 = dVar;
                        executor2 = executor;
                        cVar2 = cVar;
                        this.f27863h.add(new a(gVar, dVar2, executor2, cVar2));
                    }
                    if (zM) {
                        d(gVar, dVar2, this, executor2, cVar2);
                    }
                    return gVar.a();
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public Exception i() {
        Exception exc;
        synchronized (this.f27856a) {
            try {
                if (this.f27860e != null) {
                    this.f27861f = true;
                }
                exc = this.f27860e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return exc;
    }

    public Object j() {
        Object obj;
        synchronized (this.f27856a) {
            obj = this.f27859d;
        }
        return obj;
    }

    public boolean l() {
        boolean z10;
        synchronized (this.f27856a) {
            z10 = this.f27858c;
        }
        return z10;
    }

    public boolean m() {
        boolean z10;
        synchronized (this.f27856a) {
            z10 = this.f27857b;
        }
        return z10;
    }

    public boolean n() {
        boolean z10;
        synchronized (this.f27856a) {
            z10 = i() != null;
        }
        return z10;
    }

    boolean p() {
        synchronized (this.f27856a) {
            try {
                if (this.f27857b) {
                    return false;
                }
                this.f27857b = true;
                this.f27858c = true;
                this.f27856a.notifyAll();
                o();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean q(Exception exc) {
        synchronized (this.f27856a) {
            try {
                if (this.f27857b) {
                    return false;
                }
                this.f27857b = true;
                this.f27860e = exc;
                this.f27861f = false;
                this.f27856a.notifyAll();
                o();
                if (!this.f27861f) {
                    k();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean r(Object obj) {
        synchronized (this.f27856a) {
            try {
                if (this.f27857b) {
                    return false;
                }
                this.f27857b = true;
                this.f27859d = obj;
                this.f27856a.notifyAll();
                o();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private f(Object obj) {
        r(obj);
    }

    private f(boolean z10) {
        if (z10) {
            p();
        } else {
            r(null);
        }
    }
}
