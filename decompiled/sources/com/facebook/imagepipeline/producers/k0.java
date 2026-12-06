package com.facebook.imagepipeline.producers;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class k0 implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f19874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p324y3.i f19875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f19876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f19877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p234r4.d f19878e;

    private class a extends AbstractC1411t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f19879c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p234r4.d f19880d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final e0 f19881e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f19882f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final G f19883g;

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.k0$a$a, reason: collision with other inner class name */
        class C0356a implements G.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ k0 f19885a;

            C0356a(k0 k0Var) {
                this.f19885a = k0Var;
            }

            @Override // com.facebook.imagepipeline.producers.G.d
            public void a(com.facebook.imagepipeline.image.h hVar, int i10) throws Throwable {
                if (hVar == null) {
                    a.this.o().b(null, i10);
                } else {
                    a aVar = a.this;
                    aVar.v(hVar, i10, (p234r4.c) p285v3.k.g(aVar.f19880d.createImageTranscoder(hVar.M(), a.this.f19879c)));
                }
            }
        }

        class b extends AbstractC1398f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ k0 f19887a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ InterfaceC1406n f19888b;

            b(k0 k0Var, InterfaceC1406n interfaceC1406n) {
                this.f19887a = k0Var;
                this.f19888b = interfaceC1406n;
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC1398f, com.facebook.imagepipeline.producers.f0
            public void a() {
                if (a.this.f19881e.M()) {
                    a.this.f19883g.h();
                }
            }

            @Override // com.facebook.imagepipeline.producers.f0
            public void b() {
                a.this.f19883g.c();
                a.this.f19882f = true;
                this.f19888b.a();
            }
        }

        a(InterfaceC1406n interfaceC1406n, e0 e0Var, boolean z10, p234r4.d dVar) {
            super(interfaceC1406n);
            this.f19882f = false;
            this.f19881e = e0Var;
            Boolean resizingAllowedOverride = e0Var.V().getResizingAllowedOverride();
            this.f19879c = resizingAllowedOverride != null ? resizingAllowedOverride.booleanValue() : z10;
            this.f19880d = dVar;
            this.f19883g = new G(k0.this.f19874a, new C0356a(k0.this), 100);
            e0Var.d(new b(k0.this, interfaceC1406n));
        }

        private com.facebook.imagepipeline.image.h A(com.facebook.imagepipeline.image.h hVar) {
            return (this.f19881e.V().getRotationOptions().d() || hVar.H0() == 0 || hVar.H0() == -1) ? hVar : x(hVar, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void v(com.facebook.imagepipeline.image.h hVar, int i10, p234r4.c cVar) throws Throwable {
            this.f19881e.v().d(this.f19881e, "ResizeAndRotateProducer");
            com.facebook.imagepipeline.request.b bVarV = this.f19881e.V();
            p324y3.k kVarC = k0.this.f19875b.c();
            try {
                try {
                    p234r4.b bVarD = cVar.d(hVar, kVarC, bVarV.getRotationOptions(), bVarV.getResizeOptions(), null, 85, hVar.o());
                    if (bVarD.a() == 2) {
                        throw new RuntimeException("Error while transcoding the image");
                    }
                    Map mapY = y(hVar, bVarV.getResizeOptions(), bVarD, cVar.a());
                    p337z3.a aVarD0 = p337z3.a.d0(kVarC.a());
                    try {
                        com.facebook.imagepipeline.image.h hVar2 = new com.facebook.imagepipeline.image.h(aVarD0);
                        hVar2.p1(p019b4.b.f16848b);
                        try {
                            hVar2.N0();
                            this.f19881e.v().j(this.f19881e, "ResizeAndRotateProducer", mapY);
                            if (bVarD.a() != 1) {
                                i10 |= 16;
                            }
                            o().b(hVar2, i10);
                            com.facebook.imagepipeline.image.h.d(hVar2);
                            p337z3.a.o(aVarD0);
                            kVarC.close();
                        } catch (Throwable th) {
                            com.facebook.imagepipeline.image.h.d(hVar2);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        p337z3.a.o(aVarD0);
                        throw th2;
                    }
                } catch (Exception e10) {
                    this.f19881e.v().k(this.f19881e, "ResizeAndRotateProducer", e10, null);
                    if (AbstractC1395c.d(i10)) {
                        o().onFailure(e10);
                    }
                    kVarC.close();
                }
            } catch (Throwable th3) {
                kVarC.close();
                throw th3;
            }
        }

        private void w(com.facebook.imagepipeline.image.h hVar, int i10, p019b4.c cVar) {
            o().b((cVar == p019b4.b.f16848b || cVar == p019b4.b.f16858l) ? A(hVar) : z(hVar), i10);
        }

        private com.facebook.imagepipeline.image.h x(com.facebook.imagepipeline.image.h hVar, int i10) {
            com.facebook.imagepipeline.image.h hVarB = com.facebook.imagepipeline.image.h.b(hVar);
            if (hVarB != null) {
                hVarB.q1(i10);
            }
            return hVarB;
        }

        private Map y(com.facebook.imagepipeline.image.h hVar, p075f4.g gVar, p234r4.b bVar, String str) {
            String str2;
            if (!this.f19881e.v().f(this.f19881e, "ResizeAndRotateProducer")) {
                return null;
            }
            String str3 = hVar.getWidth() + "x" + hVar.getHeight();
            if (gVar != null) {
                str2 = gVar.f28060a + "x" + gVar.f28061b;
            } else {
                str2 = "Unspecified";
            }
            HashMap map = new HashMap();
            map.put("Image format", String.valueOf(hVar.M()));
            map.put("Original size", str3);
            map.put("Requested size", str2);
            map.put("queueTime", String.valueOf(this.f19883g.f()));
            map.put("Transcoder id", str);
            map.put("Transcoding result", String.valueOf(bVar));
            return p285v3.g.a(map);
        }

        private com.facebook.imagepipeline.image.h z(com.facebook.imagepipeline.image.h hVar) {
            p075f4.h rotationOptions = this.f19881e.V().getRotationOptions();
            return (rotationOptions.h() || !rotationOptions.g()) ? hVar : x(hVar, rotationOptions.f());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.imagepipeline.image.h hVar, int i10) {
            if (this.f19882f) {
                return;
            }
            boolean zD = AbstractC1395c.d(i10);
            if (hVar == null) {
                if (zD) {
                    o().b(null, 1);
                    return;
                }
                return;
            }
            p019b4.c cVarM = hVar.M();
            D3.e eVarH = k0.h(this.f19881e.V(), hVar, (p234r4.c) p285v3.k.g(this.f19880d.createImageTranscoder(cVarM, this.f19879c)));
            if (zD || eVarH != D3.e.UNSET) {
                if (eVarH != D3.e.YES) {
                    w(hVar, i10, cVarM);
                } else if (this.f19883g.k(hVar, i10)) {
                    if (zD || this.f19881e.M()) {
                        this.f19883g.h();
                    }
                }
            }
        }
    }

    public k0(Executor executor, p324y3.i iVar, d0 d0Var, boolean z10, p234r4.d dVar) {
        this.f19874a = (Executor) p285v3.k.g(executor);
        this.f19875b = (p324y3.i) p285v3.k.g(iVar);
        this.f19876c = (d0) p285v3.k.g(d0Var);
        this.f19878e = (p234r4.d) p285v3.k.g(dVar);
        this.f19877d = z10;
    }

    private static boolean f(p075f4.h hVar, com.facebook.imagepipeline.image.h hVar2) {
        if (hVar.d()) {
            return false;
        }
        return p234r4.e.e(hVar, hVar2) != 0 || g(hVar, hVar2);
    }

    private static boolean g(p075f4.h hVar, com.facebook.imagepipeline.image.h hVar2) {
        if (hVar.g() && !hVar.d()) {
            return p234r4.e.f35117b.contains(Integer.valueOf(hVar2.p0()));
        }
        hVar2.i1(0);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static D3.e h(com.facebook.imagepipeline.request.b bVar, com.facebook.imagepipeline.image.h hVar, p234r4.c cVar) {
        if (hVar == null || hVar.M() == p019b4.c.f16862d) {
            return D3.e.UNSET;
        }
        if (cVar.c(hVar.M())) {
            return D3.e.c(f(bVar.getRotationOptions(), hVar) || cVar.b(hVar, bVar.getRotationOptions(), bVar.getResizeOptions()));
        }
        return D3.e.NO;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        this.f19876c.a(new a(interfaceC1406n, e0Var, this.f19877d, this.f19878e), e0Var);
    }
}
