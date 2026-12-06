package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1393a implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f19804a;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.a$a, reason: collision with other inner class name */
    private static class C0354a extends AbstractC1411t {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.imagepipeline.image.h hVar, int i10) {
            if (hVar == null) {
                o().b(null, i10);
                return;
            }
            if (!com.facebook.imagepipeline.image.h.j0(hVar)) {
                hVar.N0();
            }
            o().b(hVar, i10);
        }

        private C0354a(InterfaceC1406n interfaceC1406n) {
            super(interfaceC1406n);
        }
    }

    public C1393a(d0 d0Var) {
        this.f19804a = d0Var;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        this.f19804a.a(new C0354a(interfaceC1406n), e0Var);
    }
}
