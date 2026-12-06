package com.facebook.imagepipeline.producers;

import p061e4.C1985d;
import p089g4.InterfaceC1999c;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1403k implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p061e4.x f19862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p285v3.n f19863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p061e4.k f19864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d0 f19865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C1985d f19866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C1985d f19867f;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.k$a */
    private static class a extends AbstractC1411t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e0 f19868c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p061e4.x f19869d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p285v3.n f19870e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final p061e4.k f19871f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final C1985d f19872g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final C1985d f19873h;

        public a(InterfaceC1406n interfaceC1406n, e0 e0Var, p061e4.x xVar, p285v3.n nVar, p061e4.k kVar, C1985d c1985d, C1985d c1985d2) {
            super(interfaceC1406n);
            this.f19868c = e0Var;
            this.f19869d = xVar;
            this.f19870e = nVar;
            this.f19871f = kVar;
            this.f19872g = c1985d;
            this.f19873h = c1985d2;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(p337z3.a aVar, int i10) {
            boolean zD;
            try {
                if (p221q4.b.d()) {
                    p221q4.b.a("BitmapProbeProducer#onNewResultImpl");
                }
                if (!AbstractC1395c.e(i10) && aVar != null && !AbstractC1395c.l(i10, 8)) {
                    com.facebook.imagepipeline.request.b bVarV = this.f19868c.V();
                    p194o3.d dVarD = this.f19871f.d(bVarV, this.f19868c.b());
                    String str = (String) this.f19868c.getExtra("origin");
                    if (str != null && str.equals("memory_bitmap")) {
                        if (this.f19868c.i().G().C() && !this.f19872g.b(dVarD)) {
                            this.f19869d.a(dVarD);
                            this.f19872g.a(dVarD);
                        }
                        if (this.f19868c.i().G().A() && !this.f19873h.b(dVarD)) {
                            boolean z10 = bVarV.getCacheChoice() == com.facebook.imagepipeline.request.b.EnumC0358b.SMALL;
                            InterfaceC1999c interfaceC1999c = (InterfaceC1999c) this.f19870e.get();
                            (z10 ? interfaceC1999c.a() : interfaceC1999c.b()).f(dVarD);
                            this.f19873h.a(dVarD);
                        }
                    }
                    o().b(aVar, i10);
                    if (zD) {
                        return;
                    } else {
                        return;
                    }
                }
                o().b(aVar, i10);
            } finally {
                if (p221q4.b.d()) {
                    p221q4.b.b();
                }
            }
        }
    }

    public C1403k(p061e4.x xVar, p285v3.n nVar, p061e4.k kVar, C1985d c1985d, C1985d c1985d2, d0 d0Var) {
        this.f19862a = xVar;
        this.f19863b = nVar;
        this.f19864c = kVar;
        this.f19866e = c1985d;
        this.f19867f = c1985d2;
        this.f19865d = d0Var;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        try {
            if (p221q4.b.d()) {
                p221q4.b.a("BitmapProbeProducer#produceResults");
            }
            g0 g0VarV = e0Var.v();
            g0VarV.d(e0Var, c());
            a aVar = new a(interfaceC1406n, e0Var, this.f19862a, this.f19863b, this.f19864c, this.f19866e, this.f19867f);
            g0VarV.j(e0Var, "BitmapProbeProducer", null);
            if (p221q4.b.d()) {
                p221q4.b.a("mInputProducer.produceResult");
            }
            this.f19865d.a(aVar, e0Var);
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
        return "BitmapProbeProducer";
    }
}
