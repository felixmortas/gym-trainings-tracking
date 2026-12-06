package com.facebook.imagepipeline.producers;

/* JADX INFO: loaded from: classes.dex */
public class a0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p061e4.x f19805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p061e4.k f19806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f19807c;

    public static class a extends AbstractC1411t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p194o3.d f19808c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f19809d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p061e4.x f19810e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f19811f;

        public a(InterfaceC1406n interfaceC1406n, p194o3.d dVar, boolean z10, p061e4.x xVar, boolean z11) {
            super(interfaceC1406n);
            this.f19808c = dVar;
            this.f19809d = z10;
            this.f19810e = xVar;
            this.f19811f = z11;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(p337z3.a aVar, int i10) {
            if (aVar == null) {
                if (AbstractC1395c.d(i10)) {
                    o().b(null, i10);
                }
            } else if (!AbstractC1395c.e(i10) || this.f19809d) {
                p337z3.a aVarD = this.f19811f ? this.f19810e.d(this.f19808c, aVar) : null;
                try {
                    o().c(1.0f);
                    InterfaceC1406n interfaceC1406nO = o();
                    if (aVarD != null) {
                        aVar = aVarD;
                    }
                    interfaceC1406nO.b(aVar, i10);
                } finally {
                    p337z3.a.o(aVarD);
                }
            }
        }
    }

    public a0(p061e4.x xVar, p061e4.k kVar, d0 d0Var) {
        this.f19805a = xVar;
        this.f19806b = kVar;
        this.f19807c = d0Var;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        g0 g0VarV = e0Var.v();
        com.facebook.imagepipeline.request.b bVarV = e0Var.V();
        Object objB = e0Var.b();
        com.facebook.imagepipeline.request.d postprocessor = bVarV.getPostprocessor();
        if (postprocessor == null || postprocessor.getPostprocessorCacheKey() == null) {
            this.f19807c.a(interfaceC1406n, e0Var);
            return;
        }
        g0VarV.d(e0Var, c());
        p194o3.d dVarC = this.f19806b.c(bVarV, objB);
        p337z3.a aVar = e0Var.V().isCacheEnabled(1) ? this.f19805a.get(dVarC) : null;
        if (aVar == null) {
            a aVar2 = new a(interfaceC1406n, dVarC, false, this.f19805a, e0Var.V().isCacheEnabled(2));
            g0VarV.j(e0Var, c(), g0VarV.f(e0Var, c()) ? p285v3.g.of("cached_value_found", "false") : null);
            this.f19807c.a(aVar2, e0Var);
        } else {
            g0VarV.j(e0Var, c(), g0VarV.f(e0Var, c()) ? p285v3.g.of("cached_value_found", com.amazon.a.a.o.b.af) : null);
            g0VarV.b(e0Var, "PostprocessedBitmapMemoryCacheProducer", true);
            e0Var.j("memory_bitmap", "postprocessed");
            interfaceC1406n.c(1.0f);
            interfaceC1406n.b(aVar, 1);
            aVar.close();
        }
    }

    protected String c() {
        return "PostprocessedBitmapMemoryCacheProducer";
    }
}
