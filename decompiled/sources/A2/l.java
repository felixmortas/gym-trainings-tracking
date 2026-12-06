package A2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
class l implements h.b, T2.a.f {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final c f368z = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final e f369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T2.c f370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p.a f371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final L.e f372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final m f374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final D2.a f375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final D2.a f376h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final D2.a f377i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final D2.a f378j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f379k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private p323y2.f f380l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f381m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f382n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f383o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f384p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private v f385q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    p323y2.a f386r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f387s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    q f388t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f389u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    p f390v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private h f391w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile boolean f392x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f393y;

    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.request.i f394a;

        a(com.bumptech.glide.request.i iVar) {
            this.f394a = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f394a.f()) {
                synchronized (l.this) {
                    try {
                        if (l.this.f369a.c(this.f394a)) {
                            l.this.f(this.f394a);
                        }
                        l.this.i();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    private class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.request.i f396a;

        b(com.bumptech.glide.request.i iVar) {
            this.f396a = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f396a.f()) {
                synchronized (l.this) {
                    try {
                        if (l.this.f369a.c(this.f396a)) {
                            l.this.f390v.b();
                            l.this.g(this.f396a);
                            l.this.r(this.f396a);
                        }
                        l.this.i();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    static class c {
        c() {
        }

        public p a(v vVar, boolean z10, p323y2.f fVar, p.a aVar) {
            return new p(vVar, z10, true, fVar, aVar);
        }
    }

    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.bumptech.glide.request.i f398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f399b;

        d(com.bumptech.glide.request.i iVar, Executor executor) {
            this.f398a = iVar;
            this.f399b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f398a.equals(((d) obj).f398a);
            }
            return false;
        }

        public int hashCode() {
            return this.f398a.hashCode();
        }
    }

    static final class e implements Iterable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f400a;

        e() {
            this(new ArrayList(2));
        }

        private static d f(com.bumptech.glide.request.i iVar) {
            return new d(iVar, S2.e.a());
        }

        void b(com.bumptech.glide.request.i iVar, Executor executor) {
            this.f400a.add(new d(iVar, executor));
        }

        boolean c(com.bumptech.glide.request.i iVar) {
            return this.f400a.contains(f(iVar));
        }

        void clear() {
            this.f400a.clear();
        }

        e e() {
            return new e(new ArrayList(this.f400a));
        }

        void g(com.bumptech.glide.request.i iVar) {
            this.f400a.remove(f(iVar));
        }

        boolean isEmpty() {
            return this.f400a.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f400a.iterator();
        }

        int size() {
            return this.f400a.size();
        }

        e(List list) {
            this.f400a = list;
        }
    }

    l(D2.a aVar, D2.a aVar2, D2.a aVar3, D2.a aVar4, m mVar, p.a aVar5, L.e eVar) {
        this(aVar, aVar2, aVar3, aVar4, mVar, aVar5, eVar, f368z);
    }

    private D2.a j() {
        if (this.f382n) {
            return this.f377i;
        }
        return this.f383o ? this.f378j : this.f376h;
    }

    private boolean m() {
        return this.f389u || this.f387s || this.f392x;
    }

    private synchronized void q() {
        if (this.f380l == null) {
            throw new IllegalArgumentException();
        }
        this.f369a.clear();
        this.f380l = null;
        this.f390v = null;
        this.f385q = null;
        this.f389u = false;
        this.f392x = false;
        this.f387s = false;
        this.f393y = false;
        this.f391w.A(false);
        this.f391w = null;
        this.f388t = null;
        this.f386r = null;
        this.f372d.release(this);
    }

    @Override // A2.h.b
    public void a(q qVar) {
        synchronized (this) {
            this.f388t = qVar;
        }
        n();
    }

    @Override // T2.a.f
    public T2.c b() {
        return this.f370b;
    }

    @Override // A2.h.b
    public void c(v vVar, p323y2.a aVar, boolean z10) {
        synchronized (this) {
            this.f385q = vVar;
            this.f386r = aVar;
            this.f393y = z10;
        }
        o();
    }

    @Override // A2.h.b
    public void d(h hVar) {
        j().execute(hVar);
    }

    synchronized void e(com.bumptech.glide.request.i iVar, Executor executor) {
        try {
            this.f370b.c();
            this.f369a.b(iVar, executor);
            if (this.f387s) {
                k(1);
                executor.execute(new b(iVar));
            } else if (this.f389u) {
                k(1);
                executor.execute(new a(iVar));
            } else {
                S2.k.a(!this.f392x, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    void f(com.bumptech.glide.request.i iVar) {
        try {
            iVar.a(this.f388t);
        } catch (Throwable th) {
            throw new A2.b(th);
        }
    }

    void g(com.bumptech.glide.request.i iVar) {
        try {
            iVar.c(this.f390v, this.f386r, this.f393y);
        } catch (Throwable th) {
            throw new A2.b(th);
        }
    }

    void h() {
        if (m()) {
            return;
        }
        this.f392x = true;
        this.f391w.f();
        this.f374f.d(this, this.f380l);
    }

    void i() {
        p pVar;
        synchronized (this) {
            try {
                this.f370b.c();
                S2.k.a(m(), "Not yet complete!");
                int iDecrementAndGet = this.f379k.decrementAndGet();
                S2.k.a(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    pVar = this.f390v;
                    q();
                } else {
                    pVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (pVar != null) {
            pVar.f();
        }
    }

    synchronized void k(int i10) {
        p pVar;
        S2.k.a(m(), "Not yet complete!");
        if (this.f379k.getAndAdd(i10) == 0 && (pVar = this.f390v) != null) {
            pVar.b();
        }
    }

    synchronized l l(p323y2.f fVar, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f380l = fVar;
        this.f381m = z10;
        this.f382n = z11;
        this.f383o = z12;
        this.f384p = z13;
        return this;
    }

    void n() {
        synchronized (this) {
            try {
                this.f370b.c();
                if (this.f392x) {
                    q();
                    return;
                }
                if (this.f369a.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.f389u) {
                    throw new IllegalStateException("Already failed once");
                }
                this.f389u = true;
                p323y2.f fVar = this.f380l;
                e<d> eVarE = this.f369a.e();
                k(eVarE.size() + 1);
                this.f374f.c(this, fVar, null);
                for (d dVar : eVarE) {
                    dVar.f399b.execute(new a(dVar.f398a));
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void o() {
        synchronized (this) {
            try {
                this.f370b.c();
                if (this.f392x) {
                    this.f385q.recycle();
                    q();
                    return;
                }
                if (this.f369a.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.f387s) {
                    throw new IllegalStateException("Already have resource");
                }
                this.f390v = this.f373e.a(this.f385q, this.f381m, this.f380l, this.f371c);
                this.f387s = true;
                e<d> eVarE = this.f369a.e();
                k(eVarE.size() + 1);
                this.f374f.c(this, this.f380l, this.f390v);
                for (d dVar : eVarE) {
                    dVar.f399b.execute(new b(dVar.f398a));
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean p() {
        return this.f384p;
    }

    synchronized void r(com.bumptech.glide.request.i iVar) {
        try {
            this.f370b.c();
            this.f369a.g(iVar);
            if (this.f369a.isEmpty()) {
                h();
                if (this.f387s || this.f389u) {
                    if (this.f379k.get() == 0) {
                        q();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void s(h hVar) {
        try {
            this.f391w = hVar;
            (hVar.H() ? this.f375g : j()).execute(hVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    l(D2.a aVar, D2.a aVar2, D2.a aVar3, D2.a aVar4, m mVar, p.a aVar5, L.e eVar, c cVar) {
        this.f369a = new e();
        this.f370b = T2.c.a();
        this.f379k = new AtomicInteger();
        this.f375g = aVar;
        this.f376h = aVar2;
        this.f377i = aVar3;
        this.f378j = aVar4;
        this.f374f = mVar;
        this.f371c = aVar5;
        this.f372d = eVar;
        this.f373e = cVar;
    }
}
