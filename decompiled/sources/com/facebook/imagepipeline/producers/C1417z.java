package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1417z implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p061e4.x f19979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p061e4.k f19980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f19981c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.z$a */
    private static class a extends AbstractC1411t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p061e4.x f19982c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p194o3.d f19983d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f19984e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f19985f;

        public a(InterfaceC1406n interfaceC1406n, p061e4.x xVar, p194o3.d dVar, boolean z10, boolean z11) {
            super(interfaceC1406n);
            this.f19982c = xVar;
            this.f19983d = dVar;
            this.f19984e = z10;
            this.f19985f = z11;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.imagepipeline.image.h hVar, int i10) {
            try {
                if (p221q4.b.d()) {
                    p221q4.b.a("EncodedMemoryCacheProducer#onNewResultImpl");
                }
                if (!AbstractC1395c.e(i10) && hVar != null && !AbstractC1395c.l(i10, 10) && hVar.M() != p019b4.c.f16862d) {
                    p337z3.a aVarJ = hVar.j();
                    if (aVarJ != null) {
                        try {
                            p337z3.a aVarD = (this.f19985f && this.f19984e) ? this.f19982c.d(this.f19983d, aVarJ) : null;
                            p337z3.a.o(aVarJ);
                            if (aVarD != null) {
                                try {
                                    com.facebook.imagepipeline.image.h hVar2 = new com.facebook.imagepipeline.image.h(aVarD);
                                    hVar2.i(hVar);
                                    p337z3.a.o(aVarD);
                                    try {
                                        o().c(1.0f);
                                        o().b(hVar2, i10);
                                        com.facebook.imagepipeline.image.h.d(hVar2);
                                        if (p221q4.b.d()) {
                                            p221q4.b.b();
                                            return;
                                        }
                                        return;
                                    } catch (Throwable th) {
                                        com.facebook.imagepipeline.image.h.d(hVar2);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    p337z3.a.o(aVarD);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            p337z3.a.o(aVarJ);
                            throw th3;
                        }
                    }
                    o().b(hVar, i10);
                    if (p221q4.b.d()) {
                        p221q4.b.b();
                        return;
                    }
                    return;
                }
                o().b(hVar, i10);
                if (p221q4.b.d()) {
                    p221q4.b.b();
                }
            } catch (Throwable th4) {
                if (p221q4.b.d()) {
                    p221q4.b.b();
                }
                throw th4;
            }
        }
    }

    public C1417z(p061e4.x xVar, p061e4.k kVar, d0 d0Var) {
        this.f19979a = xVar;
        this.f19980b = kVar;
        this.f19981c = d0Var;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        try {
            if (p221q4.b.d()) {
                p221q4.b.a("EncodedMemoryCacheProducer#produceResults");
            }
            g0 g0VarV = e0Var.v();
            g0VarV.d(e0Var, "EncodedMemoryCacheProducer");
            p194o3.d dVarD = this.f19980b.d(e0Var.V(), e0Var.b());
            p337z3.a aVar = e0Var.V().isCacheEnabled(4) ? this.f19979a.get(dVarD) : null;
            try {
                if (aVar != null) {
                    com.facebook.imagepipeline.image.h hVar = new com.facebook.imagepipeline.image.h(aVar);
                    try {
                        g0VarV.j(e0Var, "EncodedMemoryCacheProducer", g0VarV.f(e0Var, "EncodedMemoryCacheProducer") ? p285v3.g.of("cached_value_found", com.amazon.a.a.o.b.af) : null);
                        g0VarV.b(e0Var, "EncodedMemoryCacheProducer", true);
                        e0Var.o("memory_encoded");
                        interfaceC1406n.c(1.0f);
                        interfaceC1406n.b(hVar, 1);
                        com.facebook.imagepipeline.image.h.d(hVar);
                        p337z3.a.o(aVar);
                        if (p221q4.b.d()) {
                            p221q4.b.b();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        com.facebook.imagepipeline.image.h.d(hVar);
                        throw th;
                    }
                }
                if (e0Var.Y().b() < com.facebook.imagepipeline.request.b.c.ENCODED_MEMORY_CACHE.b()) {
                    a aVar2 = new a(interfaceC1406n, this.f19979a, dVarD, e0Var.V().isCacheEnabled(8), e0Var.i().G().B());
                    g0VarV.j(e0Var, "EncodedMemoryCacheProducer", g0VarV.f(e0Var, "EncodedMemoryCacheProducer") ? p285v3.g.of("cached_value_found", "false") : null);
                    this.f19981c.a(aVar2, e0Var);
                    p337z3.a.o(aVar);
                    if (p221q4.b.d()) {
                        p221q4.b.b();
                        return;
                    }
                    return;
                }
                g0VarV.j(e0Var, "EncodedMemoryCacheProducer", g0VarV.f(e0Var, "EncodedMemoryCacheProducer") ? p285v3.g.of("cached_value_found", "false") : null);
                g0VarV.b(e0Var, "EncodedMemoryCacheProducer", false);
                e0Var.j("memory_encoded", "nil-result");
                interfaceC1406n.b(null, 1);
                p337z3.a.o(aVar);
                if (p221q4.b.d()) {
                    p221q4.b.b();
                }
            } catch (Throwable th2) {
                p337z3.a.o(aVar);
                throw th2;
            }
        } catch (Throwable th3) {
            if (!p221q4.b.d()) {
                throw th3;
            }
            p221q4.b.b();
            throw th3;
        }
    }
}
