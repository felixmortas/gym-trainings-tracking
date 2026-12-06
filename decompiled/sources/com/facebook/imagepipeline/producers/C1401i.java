package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1401i implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p061e4.x f19846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p061e4.k f19847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f19848c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.i$a */
    class a extends AbstractC1411t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p194o3.d f19849c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f19850d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC1406n interfaceC1406n, p194o3.d dVar, boolean z10) {
            super(interfaceC1406n);
            this.f19849c = dVar;
            this.f19850d = z10;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(p337z3.a aVar, int i10) {
            p337z3.a aVar2;
            try {
                if (p221q4.b.d()) {
                    p221q4.b.a("BitmapMemoryCacheProducer#onNewResultImpl");
                }
                boolean zD = AbstractC1395c.d(i10);
                if (aVar == null) {
                    if (zD) {
                        o().b(null, i10);
                    }
                    if (p221q4.b.d()) {
                        p221q4.b.b();
                        return;
                    }
                    return;
                }
                if (!((com.facebook.imagepipeline.image.d) aVar.v()).isStateful() && !AbstractC1395c.m(i10, 8)) {
                    if (!zD && (aVar2 = C1401i.this.f19846a.get(this.f19849c)) != null) {
                        try {
                            com.facebook.imagepipeline.image.m qualityInfo = ((com.facebook.imagepipeline.image.d) aVar.v()).getQualityInfo();
                            com.facebook.imagepipeline.image.m qualityInfo2 = ((com.facebook.imagepipeline.image.d) aVar2.v()).getQualityInfo();
                            if (qualityInfo2.a() || qualityInfo2.c() >= qualityInfo.c()) {
                                o().b(aVar2, i10);
                                p337z3.a.o(aVar2);
                                if (p221q4.b.d()) {
                                    p221q4.b.b();
                                    return;
                                }
                                return;
                            }
                            p337z3.a.o(aVar2);
                        } catch (Throwable th) {
                            p337z3.a.o(aVar2);
                            throw th;
                        }
                    }
                    p337z3.a aVarD = this.f19850d ? C1401i.this.f19846a.d(this.f19849c, aVar) : null;
                    if (zD) {
                        try {
                            o().c(1.0f);
                        } catch (Throwable th2) {
                            p337z3.a.o(aVarD);
                            throw th2;
                        }
                    }
                    InterfaceC1406n interfaceC1406nO = o();
                    if (aVarD != null) {
                        aVar = aVarD;
                    }
                    interfaceC1406nO.b(aVar, i10);
                    p337z3.a.o(aVarD);
                    if (p221q4.b.d()) {
                        p221q4.b.b();
                        return;
                    }
                    return;
                }
                o().b(aVar, i10);
                if (p221q4.b.d()) {
                    p221q4.b.b();
                }
            } catch (Throwable th3) {
                if (p221q4.b.d()) {
                    p221q4.b.b();
                }
                throw th3;
            }
        }
    }

    public C1401i(p061e4.x xVar, p061e4.k kVar, d0 d0Var) {
        this.f19846a = xVar;
        this.f19847b = kVar;
        this.f19848c = d0Var;
    }

    private static void f(com.facebook.imagepipeline.image.i iVar, e0 e0Var) {
        e0Var.putExtras(iVar.getExtras());
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        boolean zD;
        try {
            if (p221q4.b.d()) {
                p221q4.b.a("BitmapMemoryCacheProducer#produceResults");
            }
            g0 g0VarV = e0Var.v();
            g0VarV.d(e0Var, e());
            p194o3.d dVarA = this.f19847b.a(e0Var.V(), e0Var.b());
            p337z3.a aVar = e0Var.V().isCacheEnabled(1) ? this.f19846a.get(dVarA) : null;
            if (aVar != null) {
                f((com.facebook.imagepipeline.image.i) aVar.v(), e0Var);
                boolean zA = ((com.facebook.imagepipeline.image.d) aVar.v()).getQualityInfo().a();
                if (zA) {
                    g0VarV.j(e0Var, e(), g0VarV.f(e0Var, e()) ? p285v3.g.of("cached_value_found", com.amazon.a.a.o.b.af) : null);
                    g0VarV.b(e0Var, e(), true);
                    e0Var.j("memory_bitmap", d());
                    interfaceC1406n.c(1.0f);
                }
                interfaceC1406n.b(aVar, AbstractC1395c.k(zA));
                aVar.close();
                if (zA) {
                    if (zD) {
                        return;
                    } else {
                        return;
                    }
                }
            }
            if (e0Var.Y().b() >= com.facebook.imagepipeline.request.b.c.BITMAP_MEMORY_CACHE.b()) {
                g0VarV.j(e0Var, e(), g0VarV.f(e0Var, e()) ? p285v3.g.of("cached_value_found", "false") : null);
                g0VarV.b(e0Var, e(), false);
                e0Var.j("memory_bitmap", d());
                interfaceC1406n.b(null, 1);
                if (zD) {
                    return;
                } else {
                    return;
                }
            }
            InterfaceC1406n interfaceC1406nG = g(interfaceC1406n, dVarA, e0Var.V().isCacheEnabled(2));
            g0VarV.j(e0Var, e(), g0VarV.f(e0Var, e()) ? p285v3.g.of("cached_value_found", "false") : null);
            if (p221q4.b.d()) {
                p221q4.b.a("mInputProducer.produceResult");
            }
            this.f19848c.a(interfaceC1406nG, e0Var);
            if (p221q4.b.d()) {
                p221q4.b.b();
            }
        } finally {
            if (p221q4.b.d()) {
                p221q4.b.b();
            }
        }
    }

    protected String d() {
        return "pipe_bg";
    }

    protected String e() {
        return "BitmapMemoryCacheProducer";
    }

    protected InterfaceC1406n g(InterfaceC1406n interfaceC1406n, p194o3.d dVar, boolean z10) {
        return new a(interfaceC1406n, dVar, z10);
    }
}
