package com.facebook.imagepipeline.producers;

import android.util.Pair;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public abstract class U implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f19765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d0 f19766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f19767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f19768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f19769e;

    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f19770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CopyOnWriteArraySet f19771b = p285v3.m.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Closeable f19772c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f19773d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f19774e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private C1397e f19775f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private b f19776g;

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.U$a$a, reason: collision with other inner class name */
        class C0353a extends AbstractC1398f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Pair f19778a;

            C0353a(Pair pair) {
                this.f19778a = pair;
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC1398f, com.facebook.imagepipeline.producers.f0
            public void a() {
                C1397e.e(a.this.r());
            }

            @Override // com.facebook.imagepipeline.producers.f0
            public void b() {
                boolean zRemove;
                List list;
                C1397e c1397e;
                List listT;
                List listR;
                synchronized (a.this) {
                    try {
                        zRemove = a.this.f19771b.remove(this.f19778a);
                        list = null;
                        if (!zRemove) {
                            c1397e = null;
                            listT = null;
                        } else if (a.this.f19771b.isEmpty()) {
                            c1397e = a.this.f19775f;
                            listT = null;
                        } else {
                            List listS = a.this.s();
                            listT = a.this.t();
                            listR = a.this.r();
                            c1397e = null;
                            list = listS;
                        }
                        listR = listT;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                C1397e.f(list);
                C1397e.g(listT);
                C1397e.e(listR);
                if (c1397e != null) {
                    if (!U.this.f19767c || c1397e.X()) {
                        c1397e.h();
                    } else {
                        C1397e.g(c1397e.p(p075f4.f.LOW));
                    }
                }
                if (zRemove) {
                    ((InterfaceC1406n) this.f19778a.first).a();
                }
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC1398f, com.facebook.imagepipeline.producers.f0
            public void c() {
                C1397e.g(a.this.t());
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC1398f, com.facebook.imagepipeline.producers.f0
            public void d() {
                C1397e.f(a.this.s());
            }
        }

        private class b extends AbstractC1395c {
            @Override // com.facebook.imagepipeline.producers.AbstractC1395c
            protected void f() {
                try {
                    if (p221q4.b.d()) {
                        p221q4.b.a("MultiplexProducer#onCancellation");
                    }
                    a.this.m(this);
                } finally {
                    if (p221q4.b.d()) {
                        p221q4.b.b();
                    }
                }
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC1395c
            protected void g(Throwable th) {
                try {
                    if (p221q4.b.d()) {
                        p221q4.b.a("MultiplexProducer#onFailure");
                    }
                    a.this.n(this, th);
                } finally {
                    if (p221q4.b.d()) {
                        p221q4.b.b();
                    }
                }
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC1395c
            protected void i(float f10) {
                try {
                    if (p221q4.b.d()) {
                        p221q4.b.a("MultiplexProducer#onProgressUpdate");
                    }
                    a.this.p(this, f10);
                } finally {
                    if (p221q4.b.d()) {
                        p221q4.b.b();
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.facebook.imagepipeline.producers.AbstractC1395c
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public void h(Closeable closeable, int i10) {
                try {
                    if (p221q4.b.d()) {
                        p221q4.b.a("MultiplexProducer#onNewResult");
                    }
                    a.this.o(this, closeable, i10);
                } finally {
                    if (p221q4.b.d()) {
                        p221q4.b.b();
                    }
                }
            }

            private b() {
            }
        }

        public a(Object obj) {
            this.f19770a = obj;
        }

        private void g(Pair pair, e0 e0Var) {
            e0Var.d(new C0353a(pair));
        }

        private void i(Closeable closeable) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }

        private synchronized boolean j() {
            Iterator it = this.f19771b.iterator();
            while (it.hasNext()) {
                if (((e0) ((Pair) it.next()).second).M()) {
                    return true;
                }
            }
            return false;
        }

        private synchronized boolean k() {
            Iterator it = this.f19771b.iterator();
            while (it.hasNext()) {
                if (!((e0) ((Pair) it.next()).second).X()) {
                    return false;
                }
            }
            return true;
        }

        private synchronized p075f4.f l() {
            p075f4.f fVarB;
            fVarB = p075f4.f.LOW;
            Iterator it = this.f19771b.iterator();
            while (it.hasNext()) {
                fVarB = p075f4.f.b(fVarB, ((e0) ((Pair) it.next()).second).a());
            }
            return fVarB;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q(D3.e eVar) {
            synchronized (this) {
                try {
                    p285v3.k.b(Boolean.valueOf(this.f19775f == null));
                    p285v3.k.b(Boolean.valueOf(this.f19776g == null));
                    if (this.f19771b.isEmpty()) {
                        U.this.k(this.f19770a, this);
                        return;
                    }
                    e0 e0Var = (e0) ((Pair) this.f19771b.iterator().next()).second;
                    C1397e c1397e = new C1397e(e0Var.V(), e0Var.getId(), e0Var.v(), e0Var.b(), e0Var.Y(), k(), j(), l(), e0Var.i());
                    this.f19775f = c1397e;
                    c1397e.putExtras(e0Var.getExtras());
                    if (eVar.b()) {
                        this.f19775f.putExtra("started_as_prefetch", Boolean.valueOf(eVar.a()));
                    }
                    b bVar = new b();
                    this.f19776g = bVar;
                    U.this.f19766b.a(bVar, this.f19775f);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized List r() {
            C1397e c1397e = this.f19775f;
            if (c1397e == null) {
                return null;
            }
            return c1397e.m(j());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized List s() {
            C1397e c1397e = this.f19775f;
            if (c1397e == null) {
                return null;
            }
            return c1397e.n(k());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized List t() {
            C1397e c1397e = this.f19775f;
            if (c1397e == null) {
                return null;
            }
            return c1397e.p(l());
        }

        public boolean h(InterfaceC1406n interfaceC1406n, e0 e0Var) {
            Pair pairCreate = Pair.create(interfaceC1406n, e0Var);
            synchronized (this) {
                try {
                    if (U.this.i(this.f19770a) != this) {
                        return false;
                    }
                    this.f19771b.add(pairCreate);
                    List listS = s();
                    List listT = t();
                    List listR = r();
                    Closeable closeableG = this.f19772c;
                    float f10 = this.f19773d;
                    int i10 = this.f19774e;
                    C1397e.f(listS);
                    C1397e.g(listT);
                    C1397e.e(listR);
                    synchronized (pairCreate) {
                        try {
                            synchronized (this) {
                                try {
                                    if (closeableG != this.f19772c) {
                                        closeableG = null;
                                    } else if (closeableG != null) {
                                        closeableG = U.this.g(closeableG);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (closeableG != null) {
                                if (f10 > 0.0f) {
                                    interfaceC1406n.c(f10);
                                }
                                interfaceC1406n.b(closeableG, i10);
                                i(closeableG);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    g(pairCreate, e0Var);
                    return true;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        public void m(b bVar) {
            synchronized (this) {
                try {
                    if (this.f19776g != bVar) {
                        return;
                    }
                    this.f19776g = null;
                    this.f19775f = null;
                    i(this.f19772c);
                    this.f19772c = null;
                    q(D3.e.UNSET);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void n(b bVar, Throwable th) {
            synchronized (this) {
                try {
                    if (this.f19776g != bVar) {
                        return;
                    }
                    this.f19771b.clear();
                    U.this.k(this.f19770a, this);
                    i(this.f19772c);
                    this.f19772c = null;
                    for (Pair pair : this.f19771b) {
                        synchronized (pair) {
                            try {
                                ((e0) pair.second).v().k((e0) pair.second, U.this.f19768d, th, null);
                                C1397e c1397e = this.f19775f;
                                if (c1397e != null) {
                                    ((e0) pair.second).putExtras(c1397e.getExtras());
                                }
                                ((InterfaceC1406n) pair.first).onFailure(th);
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        public void o(b bVar, Closeable closeable, int i10) {
            synchronized (this) {
                try {
                    if (this.f19776g != bVar) {
                        return;
                    }
                    i(this.f19772c);
                    this.f19772c = null;
                    int size = this.f19771b.size();
                    if (AbstractC1395c.e(i10)) {
                        this.f19772c = U.this.g(closeable);
                        this.f19774e = i10;
                    } else {
                        this.f19771b.clear();
                        U.this.k(this.f19770a, this);
                    }
                    for (Pair pair : this.f19771b) {
                        synchronized (pair) {
                            try {
                                if (AbstractC1395c.d(i10)) {
                                    ((e0) pair.second).v().j((e0) pair.second, U.this.f19768d, null);
                                    C1397e c1397e = this.f19775f;
                                    if (c1397e != null) {
                                        ((e0) pair.second).putExtras(c1397e.getExtras());
                                    }
                                    ((e0) pair.second).putExtra(U.this.f19769e, Integer.valueOf(size));
                                }
                                ((InterfaceC1406n) pair.first).b(closeable, i10);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void p(b bVar, float f10) {
            synchronized (this) {
                try {
                    if (this.f19776g != bVar) {
                        return;
                    }
                    this.f19773d = f10;
                    for (Pair pair : this.f19771b) {
                        synchronized (pair) {
                            ((InterfaceC1406n) pair.first).c(f10);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    protected U(d0 d0Var, String str, String str2) {
        this(d0Var, str, str2, false);
    }

    private synchronized a h(Object obj) {
        a aVar;
        aVar = new a(obj);
        this.f19765a.put(obj, aVar);
        return aVar;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        a aVarI;
        boolean z10;
        try {
            if (p221q4.b.d()) {
                p221q4.b.a("MultiplexProducer#produceResults");
            }
            e0Var.v().d(e0Var, this.f19768d);
            Object objJ = j(e0Var);
            do {
                synchronized (this) {
                    try {
                        aVarI = i(objJ);
                        if (aVarI == null) {
                            aVarI = h(objJ);
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } while (!aVarI.h(interfaceC1406n, e0Var));
            if (z10) {
                aVarI.q(D3.e.c(e0Var.X()));
            }
            if (p221q4.b.d()) {
                p221q4.b.b();
            }
        } catch (Throwable th2) {
            if (p221q4.b.d()) {
                p221q4.b.b();
            }
            throw th2;
        }
    }

    protected abstract Closeable g(Closeable closeable);

    protected synchronized a i(Object obj) {
        return (a) this.f19765a.get(obj);
    }

    protected abstract Object j(e0 e0Var);

    protected synchronized void k(Object obj, a aVar) {
        if (this.f19765a.get(obj) == aVar) {
            this.f19765a.remove(obj);
        }
    }

    protected U(d0 d0Var, String str, String str2, boolean z10) {
        this.f19766b = d0Var;
        this.f19765a = new HashMap();
        this.f19767c = z10;
        this.f19768d = str;
        this.f19769e = str2;
    }
}
