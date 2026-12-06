package androidx.lifecycle;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class LiveData {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final Object f14071k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f14072a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p177n.b f14073b = new p177n.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f14074c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f14075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f14076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile Object f14077f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f14078g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f14079h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f14080i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Runnable f14081j;

    class LifecycleBoundObserver extends androidx.lifecycle.LiveData.c implements InterfaceC1207k {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final InterfaceC1211o f14082e;

        LifecycleBoundObserver(InterfaceC1211o interfaceC1211o, v vVar) {
            super(vVar);
            this.f14082e = interfaceC1211o;
        }

        @Override // androidx.lifecycle.InterfaceC1207k
        public void a(InterfaceC1211o interfaceC1211o, AbstractC1203g.a aVar) {
            AbstractC1203g.b bVarB = this.f14082e.getLifecycle().b();
            if (bVarB == AbstractC1203g.b.DESTROYED) {
                LiveData.this.m(this.f14086a);
                return;
            }
            AbstractC1203g.b bVar = null;
            while (bVar != bVarB) {
                b(e());
                bVar = bVarB;
                bVarB = this.f14082e.getLifecycle().b();
            }
        }

        void c() {
            this.f14082e.getLifecycle().d(this);
        }

        boolean d(InterfaceC1211o interfaceC1211o) {
            return this.f14082e == interfaceC1211o;
        }

        boolean e() {
            return this.f14082e.getLifecycle().b().b(AbstractC1203g.b.STARTED);
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f14072a) {
                obj = LiveData.this.f14077f;
                LiveData.this.f14077f = LiveData.f14071k;
            }
            LiveData.this.n(obj);
        }
    }

    private class b extends c {
        b(v vVar) {
            super(vVar);
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean e() {
            return true;
        }
    }

    private abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v f14086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f14087b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f14088c = -1;

        c(v vVar) {
            this.f14086a = vVar;
        }

        void b(boolean z10) {
            if (z10 == this.f14087b) {
                return;
            }
            this.f14087b = z10;
            LiveData.this.c(z10 ? 1 : -1);
            if (this.f14087b) {
                LiveData.this.e(this);
            }
        }

        void c() {
        }

        boolean d(InterfaceC1211o interfaceC1211o) {
            return false;
        }

        abstract boolean e();
    }

    public LiveData() {
        Object obj = f14071k;
        this.f14077f = obj;
        this.f14081j = new a();
        this.f14076e = obj;
        this.f14078g = -1;
    }

    static void b(String str) {
        if (p164m.c.g().b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void d(c cVar) {
        if (cVar.f14087b) {
            if (!cVar.e()) {
                cVar.b(false);
                return;
            }
            int i10 = cVar.f14088c;
            int i11 = this.f14078g;
            if (i10 >= i11) {
                return;
            }
            cVar.f14088c = i11;
            cVar.f14086a.a(this.f14076e);
        }
    }

    void c(int i10) {
        int i11 = this.f14074c;
        this.f14074c = i10 + i11;
        if (this.f14075d) {
            return;
        }
        this.f14075d = true;
        while (true) {
            try {
                int i12 = this.f14074c;
                if (i11 == i12) {
                    this.f14075d = false;
                    return;
                }
                boolean z10 = i11 == 0 && i12 > 0;
                boolean z11 = i11 > 0 && i12 == 0;
                if (z10) {
                    j();
                } else if (z11) {
                    k();
                }
                i11 = i12;
            } catch (Throwable th) {
                this.f14075d = false;
                throw th;
            }
        }
    }

    void e(c cVar) {
        if (this.f14079h) {
            this.f14080i = true;
            return;
        }
        this.f14079h = true;
        do {
            this.f14080i = false;
            if (cVar != null) {
                d(cVar);
                cVar = null;
            } else {
                n.b.d dVarE = this.f14073b.e();
                while (dVarE.hasNext()) {
                    d((c) ((Map.Entry) dVarE.next()).getValue());
                    if (this.f14080i) {
                        break;
                    }
                }
            }
        } while (this.f14080i);
        this.f14079h = false;
    }

    public Object f() {
        Object obj = this.f14076e;
        if (obj != f14071k) {
            return obj;
        }
        return null;
    }

    public boolean g() {
        return this.f14074c > 0;
    }

    public void h(InterfaceC1211o interfaceC1211o, v vVar) {
        b("observe");
        if (interfaceC1211o.getLifecycle().b() == AbstractC1203g.b.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(interfaceC1211o, vVar);
        c cVar = (c) this.f14073b.h(vVar, lifecycleBoundObserver);
        if (cVar != null && !cVar.d(interfaceC1211o)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (cVar != null) {
            return;
        }
        interfaceC1211o.getLifecycle().a(lifecycleBoundObserver);
    }

    public void i(v vVar) {
        b("observeForever");
        b bVar = new b(vVar);
        c cVar = (c) this.f14073b.h(vVar, bVar);
        if (cVar instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (cVar != null) {
            return;
        }
        bVar.b(true);
    }

    protected void j() {
    }

    protected void k() {
    }

    protected void l(Object obj) {
        boolean z10;
        synchronized (this.f14072a) {
            z10 = this.f14077f == f14071k;
            this.f14077f = obj;
        }
        if (z10) {
            p164m.c.g().c(this.f14081j);
        }
    }

    public void m(v vVar) {
        b("removeObserver");
        c cVar = (c) this.f14073b.i(vVar);
        if (cVar == null) {
            return;
        }
        cVar.c();
        cVar.b(false);
    }

    protected void n(Object obj) {
        b("setValue");
        this.f14078g++;
        this.f14076e = obj;
        e(null);
    }
}
