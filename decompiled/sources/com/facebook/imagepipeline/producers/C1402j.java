package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1402j implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f19854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f19856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f19857d;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.j$a */
    private static class a extends AbstractC1411t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f19858c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f19859d;

        a(InterfaceC1406n interfaceC1406n, int i10, int i11) {
            super(interfaceC1406n);
            this.f19858c = i10;
            this.f19859d = i11;
        }

        private void p(p337z3.a aVar) {
            com.facebook.imagepipeline.image.d dVar;
            Bitmap bitmapY0;
            int rowBytes;
            if (aVar == null || !aVar.X() || (dVar = (com.facebook.imagepipeline.image.d) aVar.v()) == null || dVar.isClosed() || !(dVar instanceof com.facebook.imagepipeline.image.e) || (bitmapY0 = ((com.facebook.imagepipeline.image.e) dVar).Y0()) == null || (rowBytes = bitmapY0.getRowBytes() * bitmapY0.getHeight()) < this.f19858c || rowBytes > this.f19859d) {
                return;
            }
            bitmapY0.prepareToDraw();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void h(p337z3.a aVar, int i10) {
            p(aVar);
            o().b(aVar, i10);
        }
    }

    public C1402j(d0 d0Var, int i10, int i11, boolean z10) {
        p285v3.k.b(Boolean.valueOf(i10 <= i11));
        this.f19854a = (d0) p285v3.k.g(d0Var);
        this.f19855b = i10;
        this.f19856c = i11;
        this.f19857d = z10;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        if (!e0Var.X() || this.f19857d) {
            this.f19854a.a(new a(interfaceC1406n, this.f19855b, this.f19856c), e0Var);
        } else {
            this.f19854a.a(interfaceC1406n, e0Var);
        }
    }
}
