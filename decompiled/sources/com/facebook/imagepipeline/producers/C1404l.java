package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1404l implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f19890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d0 f19891b;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.l$a */
    private class a extends AbstractC1411t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private e0 f19892c;

        @Override // com.facebook.imagepipeline.producers.AbstractC1411t, com.facebook.imagepipeline.producers.AbstractC1395c
        protected void g(Throwable th) {
            C1404l.this.f19891b.a(o(), this.f19892c);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.imagepipeline.image.h hVar, int i10) {
            com.facebook.imagepipeline.request.b bVarV = this.f19892c.V();
            boolean zD = AbstractC1395c.d(i10);
            boolean zC = v0.c(hVar, bVarV.getResizeOptions());
            if (hVar != null && (zC || bVarV.getLocalThumbnailPreviewsEnabled())) {
                if (zD && zC) {
                    o().b(hVar, i10);
                } else {
                    o().b(hVar, AbstractC1395c.n(i10, 1));
                }
            }
            if (!zD || zC || bVarV.getLoadThumbnailOnlyForAndroidSdkAboveQ()) {
                return;
            }
            com.facebook.imagepipeline.image.h.d(hVar);
            C1404l.this.f19891b.a(o(), this.f19892c);
        }

        private a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
            super(interfaceC1406n);
            this.f19892c = e0Var;
        }
    }

    public C1404l(d0 d0Var, d0 d0Var2) {
        this.f19890a = d0Var;
        this.f19891b = d0Var2;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        this.f19890a.a(new a(interfaceC1406n, e0Var), e0Var);
    }
}
