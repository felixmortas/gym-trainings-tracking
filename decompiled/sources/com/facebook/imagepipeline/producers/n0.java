package com.facebook.imagepipeline.producers;

/* JADX INFO: loaded from: classes.dex */
public class n0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f19898a;

    class a extends AbstractC1411t {
        a(InterfaceC1406n interfaceC1406n) {
            super(interfaceC1406n);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        protected void h(Object obj, int i10) {
            if (AbstractC1395c.d(i10)) {
                o().b(null, i10);
            }
        }
    }

    public n0(d0 d0Var) {
        this.f19898a = d0Var;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        this.f19898a.a(new a(interfaceC1406n), e0Var);
    }
}
