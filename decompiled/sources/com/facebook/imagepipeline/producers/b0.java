package com.facebook.imagepipeline.producers;

import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class b0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f19812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p047d4.b f19813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f19814c;

    private class a extends AbstractC1411t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final g0 f19815c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final e0 f19816d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final com.facebook.imagepipeline.request.d f19817e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f19818f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private p337z3.a f19819g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f19820h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f19821i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f19822j;

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.b0$a$a, reason: collision with other inner class name */
        class C0355a extends AbstractC1398f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b0 f19824a;

            C0355a(b0 b0Var) {
                this.f19824a = b0Var;
            }

            @Override // com.facebook.imagepipeline.producers.f0
            public void b() {
                a.this.B();
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                p337z3.a aVar;
                int i10;
                synchronized (a.this) {
                    aVar = a.this.f19819g;
                    i10 = a.this.f19820h;
                    a.this.f19819g = null;
                    a.this.f19821i = false;
                }
                if (p337z3.a.b0(aVar)) {
                    try {
                        a.this.y(aVar, i10);
                        p337z3.a.o(aVar);
                    } catch (Throwable th) {
                        p337z3.a.o(aVar);
                        throw th;
                    }
                }
                a.this.w();
            }
        }

        public a(InterfaceC1406n interfaceC1406n, g0 g0Var, com.facebook.imagepipeline.request.d dVar, e0 e0Var) {
            super(interfaceC1406n);
            this.f19819g = null;
            this.f19820h = 0;
            this.f19821i = false;
            this.f19822j = false;
            this.f19815c = g0Var;
            this.f19817e = dVar;
            this.f19816d = e0Var;
            e0Var.d(new C0355a(b0.this));
        }

        private synchronized boolean A() {
            return this.f19818f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void B() {
            if (x()) {
                o().a();
            }
        }

        private void C(Throwable th) {
            if (x()) {
                o().onFailure(th);
            }
        }

        private void D(p337z3.a aVar, int i10) {
            boolean zD = AbstractC1395c.d(i10);
            if ((zD || A()) && !(zD && x())) {
                return;
            }
            o().b(aVar, i10);
        }

        private p337z3.a F(com.facebook.imagepipeline.image.d dVar) {
            com.facebook.imagepipeline.image.e eVar = (com.facebook.imagepipeline.image.e) dVar;
            p337z3.a aVarProcess = this.f19817e.process(eVar.Y0(), b0.this.f19813b);
            try {
                com.facebook.imagepipeline.image.e eVarN1 = com.facebook.imagepipeline.image.e.n1(aVarProcess, dVar.getQualityInfo(), eVar.H0(), eVar.p0());
                eVarN1.putExtras(eVar.getExtras());
                return p337z3.a.d0(eVarN1);
            } finally {
                p337z3.a.o(aVarProcess);
            }
        }

        private synchronized boolean G() {
            if (this.f19818f || !this.f19821i || this.f19822j || !p337z3.a.b0(this.f19819g)) {
                return false;
            }
            this.f19822j = true;
            return true;
        }

        private boolean H(com.facebook.imagepipeline.image.d dVar) {
            return dVar instanceof com.facebook.imagepipeline.image.e;
        }

        private void I() {
            b0.this.f19814c.execute(new b());
        }

        private void J(p337z3.a aVar, int i10) {
            synchronized (this) {
                try {
                    if (this.f19818f) {
                        return;
                    }
                    p337z3.a aVar2 = this.f19819g;
                    this.f19819g = p337z3.a.k(aVar);
                    this.f19820h = i10;
                    this.f19821i = true;
                    boolean zG = G();
                    p337z3.a.o(aVar2);
                    if (zG) {
                        I();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w() {
            boolean zG;
            synchronized (this) {
                this.f19822j = false;
                zG = G();
            }
            if (zG) {
                I();
            }
        }

        private boolean x() {
            synchronized (this) {
                try {
                    if (this.f19818f) {
                        return false;
                    }
                    p337z3.a aVar = this.f19819g;
                    this.f19819g = null;
                    this.f19818f = true;
                    p337z3.a.o(aVar);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void y(p337z3.a aVar, int i10) {
            p285v3.k.b(Boolean.valueOf(p337z3.a.b0(aVar)));
            if (!H((com.facebook.imagepipeline.image.d) aVar.v())) {
                D(aVar, i10);
                return;
            }
            this.f19815c.d(this.f19816d, "PostprocessorProducer");
            try {
                try {
                    p337z3.a aVarF = F((com.facebook.imagepipeline.image.d) aVar.v());
                    g0 g0Var = this.f19815c;
                    e0 e0Var = this.f19816d;
                    g0Var.j(e0Var, "PostprocessorProducer", z(g0Var, e0Var, this.f19817e));
                    D(aVarF, i10);
                    p337z3.a.o(aVarF);
                } catch (Exception e10) {
                    g0 g0Var2 = this.f19815c;
                    e0 e0Var2 = this.f19816d;
                    g0Var2.k(e0Var2, "PostprocessorProducer", e10, z(g0Var2, e0Var2, this.f19817e));
                    C(e10);
                    p337z3.a.o(null);
                }
            } catch (Throwable th) {
                p337z3.a.o(null);
                throw th;
            }
        }

        private Map z(g0 g0Var, e0 e0Var, com.facebook.imagepipeline.request.d dVar) {
            if (g0Var.f(e0Var, "PostprocessorProducer")) {
                return p285v3.g.of("Postprocessor", dVar.getName());
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public void h(p337z3.a aVar, int i10) {
            if (p337z3.a.b0(aVar)) {
                J(aVar, i10);
            } else if (AbstractC1395c.d(i10)) {
                D(null, i10);
            }
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1411t, com.facebook.imagepipeline.producers.AbstractC1395c
        protected void f() {
            B();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1411t, com.facebook.imagepipeline.producers.AbstractC1395c
        protected void g(Throwable th) {
            C(th);
        }
    }

    class b extends AbstractC1411t {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(p337z3.a aVar, int i10) {
            if (AbstractC1395c.e(i10)) {
                return;
            }
            o().b(aVar, i10);
        }

        private b(a aVar) {
            super(aVar);
        }
    }

    public b0(d0 d0Var, p047d4.b bVar, Executor executor) {
        this.f19812a = (d0) p285v3.k.g(d0Var);
        this.f19813b = bVar;
        this.f19814c = (Executor) p285v3.k.g(executor);
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        g0 g0VarV = e0Var.v();
        com.facebook.imagepipeline.request.d postprocessor = e0Var.V().getPostprocessor();
        p285v3.k.g(postprocessor);
        this.f19812a.a(new b(new a(interfaceC1406n, g0VarV, postprocessor, e0Var)), e0Var);
    }
}
