package com.facebook.imagepipeline.producers;

import p061e4.C1985d;
import p089g4.InterfaceC1999c;

/* JADX INFO: loaded from: classes.dex */
public class A implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p285v3.n f19665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p061e4.k f19666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f19667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C1985d f19668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C1985d f19669e;

    private static class a extends AbstractC1411t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e0 f19670c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p285v3.n f19671d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p061e4.k f19672e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final C1985d f19673f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final C1985d f19674g;

        public a(InterfaceC1406n interfaceC1406n, e0 e0Var, p285v3.n nVar, p061e4.k kVar, C1985d c1985d, C1985d c1985d2) {
            super(interfaceC1406n);
            this.f19670c = e0Var;
            this.f19671d = nVar;
            this.f19672e = kVar;
            this.f19673f = c1985d;
            this.f19674g = c1985d2;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.imagepipeline.image.h hVar, int i10) {
            boolean zD;
            try {
                if (p221q4.b.d()) {
                    p221q4.b.a("EncodedProbeProducer#onNewResultImpl");
                }
                if (!AbstractC1395c.e(i10) && hVar != null && !AbstractC1395c.l(i10, 10) && hVar.M() != p019b4.c.f16862d) {
                    com.facebook.imagepipeline.request.b bVarV = this.f19670c.V();
                    p194o3.d dVarD = this.f19672e.d(bVarV, this.f19670c.b());
                    this.f19673f.a(dVarD);
                    if ("memory_encoded".equals(this.f19670c.getExtra("origin"))) {
                        if (!this.f19674g.b(dVarD)) {
                            boolean z10 = bVarV.getCacheChoice() == com.facebook.imagepipeline.request.b.EnumC0358b.SMALL;
                            InterfaceC1999c interfaceC1999c = (InterfaceC1999c) this.f19671d.get();
                            (z10 ? interfaceC1999c.a() : interfaceC1999c.b()).f(dVarD);
                            this.f19674g.a(dVarD);
                        }
                    } else if ("disk".equals(this.f19670c.getExtra("origin"))) {
                        this.f19674g.a(dVarD);
                    }
                    o().b(hVar, i10);
                    if (zD) {
                        return;
                    } else {
                        return;
                    }
                }
                o().b(hVar, i10);
            } finally {
                if (p221q4.b.d()) {
                    p221q4.b.b();
                }
            }
        }
    }

    public A(p285v3.n nVar, p061e4.k kVar, C1985d c1985d, C1985d c1985d2, d0 d0Var) {
        this.f19665a = nVar;
        this.f19666b = kVar;
        this.f19668d = c1985d;
        this.f19669e = c1985d2;
        this.f19667c = d0Var;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        try {
            if (p221q4.b.d()) {
                p221q4.b.a("EncodedProbeProducer#produceResults");
            }
            g0 g0VarV = e0Var.v();
            g0VarV.d(e0Var, c());
            a aVar = new a(interfaceC1406n, e0Var, this.f19665a, this.f19666b, this.f19668d, this.f19669e);
            g0VarV.j(e0Var, "EncodedProbeProducer", null);
            if (p221q4.b.d()) {
                p221q4.b.a("mInputProducer.produceResult");
            }
            this.f19667c.a(aVar, e0Var);
            if (p221q4.b.d()) {
                p221q4.b.b();
            }
        } finally {
            if (p221q4.b.d()) {
                p221q4.b.b();
            }
        }
    }

    protected String c() {
        return "EncodedProbeProducer";
    }
}
