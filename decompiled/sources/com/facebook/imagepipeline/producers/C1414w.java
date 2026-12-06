package com.facebook.imagepipeline.producers;

import p089g4.InterfaceC1999c;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1414w implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p285v3.n f19972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p061e4.k f19973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f19974c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.w$a */
    private static class a extends AbstractC1411t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e0 f19975c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p285v3.n f19976d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p061e4.k f19977e;

        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.imagepipeline.image.h hVar, int i10) {
            this.f19975c.v().d(this.f19975c, "DiskCacheWriteProducer");
            if (AbstractC1395c.e(i10) || hVar == null || AbstractC1395c.l(i10, 10) || hVar.M() == p019b4.c.f16862d) {
                this.f19975c.v().j(this.f19975c, "DiskCacheWriteProducer", null);
                o().b(hVar, i10);
                return;
            }
            com.facebook.imagepipeline.request.b bVarV = this.f19975c.V();
            p194o3.d dVarD = this.f19977e.d(bVarV, this.f19975c.b());
            InterfaceC1999c interfaceC1999c = (InterfaceC1999c) this.f19976d.get();
            p061e4.j jVarA = C1412u.a(bVarV, interfaceC1999c.a(), interfaceC1999c.b(), interfaceC1999c.c());
            if (jVarA != null) {
                jVarA.p(dVarD, hVar);
                this.f19975c.v().j(this.f19975c, "DiskCacheWriteProducer", null);
                o().b(hVar, i10);
                return;
            }
            this.f19975c.v().k(this.f19975c, "DiskCacheWriteProducer", new C1412u.a("Got no disk cache for CacheChoice: " + Integer.valueOf(bVarV.getCacheChoice().ordinal()).toString()), null);
            o().b(hVar, i10);
        }

        private a(InterfaceC1406n interfaceC1406n, e0 e0Var, p285v3.n nVar, p061e4.k kVar) {
            super(interfaceC1406n);
            this.f19975c = e0Var;
            this.f19976d = nVar;
            this.f19977e = kVar;
        }
    }

    public C1414w(p285v3.n nVar, p061e4.k kVar, d0 d0Var) {
        this.f19972a = nVar;
        this.f19973b = kVar;
        this.f19974c = d0Var;
    }

    private void c(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        e0 e0Var2;
        if (e0Var.Y().b() >= com.facebook.imagepipeline.request.b.c.DISK_CACHE.b()) {
            e0Var.j("disk", "nil-result_write");
            interfaceC1406n.b(null, 1);
            return;
        }
        if (e0Var.V().isCacheEnabled(32)) {
            e0Var2 = e0Var;
            interfaceC1406n = new a(interfaceC1406n, e0Var2, this.f19972a, this.f19973b);
        } else {
            e0Var2 = e0Var;
        }
        this.f19974c.a(interfaceC1406n, e0Var2);
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        c(interfaceC1406n, e0Var);
    }
}
