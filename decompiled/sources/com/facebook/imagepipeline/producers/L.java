package com.facebook.imagepipeline.producers;

import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class L implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f19729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p324y3.i f19730b;

    class a extends m0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ com.facebook.imagepipeline.request.b f19731f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ g0 f19732g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ e0 f19733h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC1406n interfaceC1406n, g0 g0Var, e0 e0Var, String str, com.facebook.imagepipeline.request.b bVar, g0 g0Var2, e0 e0Var2) {
            super(interfaceC1406n, g0Var, e0Var, str);
            this.f19731f = bVar;
            this.f19732g = g0Var2;
            this.f19733h = e0Var2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p259t3.e
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void b(com.facebook.imagepipeline.image.h hVar) {
            com.facebook.imagepipeline.image.h.d(hVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p259t3.e
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public com.facebook.imagepipeline.image.h c() {
            com.facebook.imagepipeline.image.h hVarD = L.this.d(this.f19731f);
            if (hVarD == null) {
                this.f19732g.b(this.f19733h, L.this.f(), false);
                this.f19733h.j("local", "fetch");
                return null;
            }
            hVarD.N0();
            this.f19732g.b(this.f19733h, L.this.f(), true);
            this.f19733h.j("local", "fetch");
            this.f19733h.putExtra("image_color_space", hVarD.o());
            return hVarD;
        }
    }

    class b extends AbstractC1398f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m0 f19735a;

        b(m0 m0Var) {
            this.f19735a = m0Var;
        }

        @Override // com.facebook.imagepipeline.producers.f0
        public void b() {
            this.f19735a.a();
        }
    }

    protected L(Executor executor, p324y3.i iVar) {
        this.f19729a = executor;
        this.f19730b = iVar;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        g0 g0VarV = e0Var.v();
        com.facebook.imagepipeline.request.b bVarV = e0Var.V();
        e0Var.j("local", "fetch");
        a aVar = new a(interfaceC1406n, g0VarV, e0Var, f(), bVarV, g0VarV, e0Var);
        e0Var.d(new b(aVar));
        this.f19729a.execute(aVar);
    }

    protected com.facebook.imagepipeline.image.h c(InputStream inputStream, int i10) {
        p337z3.a aVarD0 = null;
        try {
            aVarD0 = i10 <= 0 ? p337z3.a.d0(this.f19730b.a(inputStream)) : p337z3.a.d0(this.f19730b.b(inputStream, i10));
            com.facebook.imagepipeline.image.h hVar = new com.facebook.imagepipeline.image.h(aVarD0);
            p285v3.b.b(inputStream);
            p337z3.a.o(aVarD0);
            return hVar;
        } catch (Throwable th) {
            p285v3.b.b(inputStream);
            p337z3.a.o(aVarD0);
            throw th;
        }
    }

    protected abstract com.facebook.imagepipeline.image.h d(com.facebook.imagepipeline.request.b bVar);

    protected com.facebook.imagepipeline.image.h e(InputStream inputStream, int i10) {
        return c(inputStream, i10);
    }

    protected abstract String f();
}
