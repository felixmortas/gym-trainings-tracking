package com.facebook.imagepipeline.producers;

import android.os.SystemClock;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class W implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final p324y3.i f19781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p324y3.a f19782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final X f19783c;

    class a implements X.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C f19784a;

        a(C c10) {
            this.f19784a = c10;
        }

        @Override // com.facebook.imagepipeline.producers.X.a
        public void a() {
            W.this.k(this.f19784a);
        }

        @Override // com.facebook.imagepipeline.producers.X.a
        public void b(InputStream inputStream, int i10) throws Throwable {
            if (p221q4.b.d()) {
                p221q4.b.a("NetworkFetcher->onResponse");
            }
            W.this.m(this.f19784a, inputStream, i10);
            if (p221q4.b.d()) {
                p221q4.b.b();
            }
        }

        @Override // com.facebook.imagepipeline.producers.X.a
        public void onFailure(Throwable th) {
            W.this.l(this.f19784a, th);
        }
    }

    public W(p324y3.i iVar, p324y3.a aVar, X x10) {
        this.f19781a = iVar;
        this.f19782b = aVar;
        this.f19783c = x10;
    }

    protected static float e(int i10, int i11) {
        return i11 > 0 ? i10 / i11 : 1.0f - ((float) Math.exp(((double) (-i10)) / 50000.0d));
    }

    private Map f(C c10, int i10) {
        if (c10.d().f(c10.b(), "NetworkFetchProducer")) {
            return this.f19783c.getExtraMap(c10, i10);
        }
        return null;
    }

    protected static void j(p324y3.k kVar, int i10, p075f4.b bVar, InterfaceC1406n interfaceC1406n, e0 e0Var) throws Throwable {
        p337z3.a aVarD0 = p337z3.a.d0(kVar.a());
        com.facebook.imagepipeline.image.h hVar = null;
        try {
            com.facebook.imagepipeline.image.h hVar2 = new com.facebook.imagepipeline.image.h(aVarD0);
            try {
                hVar2.g1(bVar);
                hVar2.N0();
                interfaceC1406n.b(hVar2, i10);
                com.facebook.imagepipeline.image.h.d(hVar2);
                p337z3.a.o(aVarD0);
            } catch (Throwable th) {
                th = th;
                hVar = hVar2;
                com.facebook.imagepipeline.image.h.d(hVar);
                p337z3.a.o(aVarD0);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(C c10) {
        c10.d().c(c10.b(), "NetworkFetchProducer", null);
        c10.a().a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(C c10, Throwable th) {
        c10.d().k(c10.b(), "NetworkFetchProducer", th, null);
        c10.d().b(c10.b(), "NetworkFetchProducer", false);
        c10.b().o("network");
        c10.a().onFailure(th);
    }

    private boolean n(C c10, e0 e0Var) {
        p130j4.f fVarH = e0Var.i().h();
        if (fVarH != null && fVarH.c() && c10.b().M()) {
            return this.f19783c.shouldPropagate(c10);
        }
        return false;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        e0Var.v().d(e0Var, "NetworkFetchProducer");
        C cCreateFetchState = this.f19783c.createFetchState(interfaceC1406n, e0Var);
        this.f19783c.fetch(cCreateFetchState, new a(cCreateFetchState));
    }

    protected long g() {
        return SystemClock.uptimeMillis();
    }

    protected void h(p324y3.k kVar, C c10) throws Throwable {
        Map mapF = f(c10, kVar.size());
        g0 g0VarD = c10.d();
        g0VarD.j(c10.b(), "NetworkFetchProducer", mapF);
        g0VarD.b(c10.b(), "NetworkFetchProducer", true);
        c10.b().o("network");
        j(kVar, c10.e() | 1, c10.f(), c10.a(), c10.b());
    }

    protected void i(p324y3.k kVar, C c10) throws Throwable {
        if (n(c10, c10.b())) {
            long jG = g();
            if (jG - c10.c() >= 100) {
                c10.h(jG);
                c10.d().h(c10.b(), "NetworkFetchProducer", "intermediate_result");
                j(kVar, c10.e(), c10.f(), c10.a(), c10.b());
            }
        }
    }

    protected void m(C c10, InputStream inputStream, int i10) throws Throwable {
        p324y3.k kVarE = i10 > 0 ? this.f19781a.e(i10) : this.f19781a.c();
        byte[] bArr = (byte[]) this.f19782b.get(16384);
        while (true) {
            try {
                int i11 = inputStream.read(bArr);
                if (i11 < 0) {
                    this.f19783c.onFetchCompletion(c10, kVarE.size());
                    h(kVarE, c10);
                    this.f19782b.release(bArr);
                    kVarE.close();
                    return;
                }
                if (i11 > 0) {
                    kVarE.write(bArr, 0, i11);
                    i(kVarE, c10);
                    c10.a().c(e(kVarE.size(), i10));
                }
            } catch (Throwable th) {
                this.f19782b.release(bArr);
                kVarE.close();
                throw th;
            }
        }
    }
}
