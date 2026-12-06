package com.facebook.imagepipeline.producers;

import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import p089g4.InterfaceC1999c;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1413v implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p285v3.n f19962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p061e4.k f19963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f19964c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.v$a */
    class a implements p073f2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g0 f19965a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e0 f19966b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC1406n f19967c;

        a(g0 g0Var, e0 e0Var, InterfaceC1406n interfaceC1406n) {
            this.f19965a = g0Var;
            this.f19966b = e0Var;
            this.f19967c = interfaceC1406n;
        }

        @Override // p073f2.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(p073f2.f fVar) {
            if (C1413v.f(fVar)) {
                this.f19965a.c(this.f19966b, "DiskCacheProducer", null);
                this.f19967c.a();
            } else if (fVar.n()) {
                this.f19965a.k(this.f19966b, "DiskCacheProducer", fVar.i(), null);
                C1413v.this.f19964c.a(this.f19967c, this.f19966b);
            } else {
                com.facebook.imagepipeline.image.h hVar = (com.facebook.imagepipeline.image.h) fVar.j();
                if (hVar != null) {
                    g0 g0Var = this.f19965a;
                    e0 e0Var = this.f19966b;
                    g0Var.j(e0Var, "DiskCacheProducer", C1413v.e(g0Var, e0Var, true, hVar.a0()));
                    this.f19965a.b(this.f19966b, "DiskCacheProducer", true);
                    this.f19966b.o("disk");
                    this.f19967c.c(1.0f);
                    this.f19967c.b(hVar, 1);
                    hVar.close();
                } else {
                    g0 g0Var2 = this.f19965a;
                    e0 e0Var2 = this.f19966b;
                    g0Var2.j(e0Var2, "DiskCacheProducer", C1413v.e(g0Var2, e0Var2, false, 0));
                    C1413v.this.f19964c.a(this.f19967c, this.f19966b);
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.v$b */
    class b extends AbstractC1398f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f19969a;

        b(AtomicBoolean atomicBoolean) {
            this.f19969a = atomicBoolean;
        }

        @Override // com.facebook.imagepipeline.producers.f0
        public void b() {
            this.f19969a.set(true);
        }
    }

    public C1413v(p285v3.n nVar, p061e4.k kVar, d0 d0Var) {
        this.f19962a = nVar;
        this.f19963b = kVar;
        this.f19964c = d0Var;
    }

    static Map e(g0 g0Var, e0 e0Var, boolean z10, int i10) {
        if (g0Var.f(e0Var, "DiskCacheProducer")) {
            return z10 ? p285v3.g.of("cached_value_found", String.valueOf(z10), "encodedImageSize", String.valueOf(i10)) : p285v3.g.of("cached_value_found", String.valueOf(z10));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean f(p073f2.f fVar) {
        if (fVar.l()) {
            return true;
        }
        return fVar.n() && (fVar.i() instanceof CancellationException);
    }

    private void g(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        if (e0Var.Y().b() < com.facebook.imagepipeline.request.b.c.DISK_CACHE.b()) {
            this.f19964c.a(interfaceC1406n, e0Var);
        } else {
            e0Var.j("disk", "nil-result_read");
            interfaceC1406n.b(null, 1);
        }
    }

    private p073f2.d h(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        return new a(e0Var.v(), e0Var, interfaceC1406n);
    }

    private void i(AtomicBoolean atomicBoolean, e0 e0Var) {
        e0Var.d(new b(atomicBoolean));
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        com.facebook.imagepipeline.request.b bVarV = e0Var.V();
        if (!e0Var.V().isCacheEnabled(16)) {
            g(interfaceC1406n, e0Var);
            return;
        }
        e0Var.v().d(e0Var, "DiskCacheProducer");
        p194o3.d dVarD = this.f19963b.d(bVarV, e0Var.b());
        InterfaceC1999c interfaceC1999c = (InterfaceC1999c) this.f19962a.get();
        p061e4.j jVarA = C1412u.a(bVarV, interfaceC1999c.a(), interfaceC1999c.b(), interfaceC1999c.c());
        if (jVarA != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            jVarA.m(dVarD, atomicBoolean).e(h(interfaceC1406n, e0Var));
            i(atomicBoolean, e0Var);
        } else {
            e0Var.v().k(e0Var, "DiskCacheProducer", new C1412u.a("Got no disk cache for CacheChoice: " + Integer.valueOf(bVarV.getCacheChoice().ordinal()).toString()), null);
            g(interfaceC1406n, e0Var);
        }
    }
}
