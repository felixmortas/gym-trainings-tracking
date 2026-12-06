package com.facebook.imagepipeline.producers;

/* JADX INFO: loaded from: classes.dex */
public class t0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u0[] f19956a;

    private class a extends AbstractC1411t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e0 f19957c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f19958d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p075f4.g f19959e;

        public a(InterfaceC1406n interfaceC1406n, e0 e0Var, int i10) {
            super(interfaceC1406n);
            this.f19957c = e0Var;
            this.f19958d = i10;
            this.f19959e = e0Var.V().getResizeOptions();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1411t, com.facebook.imagepipeline.producers.AbstractC1395c
        protected void g(Throwable th) {
            if (t0.this.e(this.f19958d + 1, o(), this.f19957c)) {
                return;
            }
            o().onFailure(th);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.imagepipeline.image.h hVar, int i10) {
            if (hVar != null && (AbstractC1395c.e(i10) || v0.c(hVar, this.f19959e))) {
                o().b(hVar, i10);
            } else if (AbstractC1395c.d(i10)) {
                com.facebook.imagepipeline.image.h.d(hVar);
                if (t0.this.e(this.f19958d + 1, o(), this.f19957c)) {
                    return;
                }
                o().b(null, 1);
            }
        }
    }

    public t0(u0... u0VarArr) {
        u0[] u0VarArr2 = (u0[]) p285v3.k.g(u0VarArr);
        this.f19956a = u0VarArr2;
        p285v3.k.e(0, u0VarArr2.length);
    }

    private int d(int i10, p075f4.g gVar) {
        while (true) {
            u0[] u0VarArr = this.f19956a;
            if (i10 >= u0VarArr.length) {
                return -1;
            }
            if (u0VarArr[i10].b(gVar)) {
                return i10;
            }
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(int i10, InterfaceC1406n interfaceC1406n, e0 e0Var) {
        int iD = d(i10, e0Var.V().getResizeOptions());
        if (iD == -1) {
            return false;
        }
        this.f19956a[iD].a(new a(interfaceC1406n, e0Var, iD), e0Var);
        return true;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        if (e0Var.V().getResizeOptions() == null) {
            interfaceC1406n.b(null, 1);
        } else {
            if (e(0, interfaceC1406n, e0Var)) {
                return;
            }
            interfaceC1406n.b(null, 1);
        }
    }
}
