package com.facebook.imagepipeline.producers;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import p089g4.InterfaceC1999c;

/* JADX INFO: loaded from: classes.dex */
public class Y implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p285v3.n f19786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p061e4.k f19787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p324y3.i f19788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p324y3.a f19789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d0 f19790e;

    class a implements p073f2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g0 f19791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e0 f19792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC1406n f19793c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p194o3.d f19794d;

        a(g0 g0Var, e0 e0Var, InterfaceC1406n interfaceC1406n, p194o3.d dVar) {
            this.f19791a = g0Var;
            this.f19792b = e0Var;
            this.f19793c = interfaceC1406n;
            this.f19794d = dVar;
        }

        @Override // p073f2.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(p073f2.f fVar) {
            if (Y.g(fVar)) {
                this.f19791a.c(this.f19792b, "PartialDiskCacheProducer", null);
                this.f19793c.a();
            } else if (fVar.n()) {
                this.f19791a.k(this.f19792b, "PartialDiskCacheProducer", fVar.i(), null);
                Y.this.i(this.f19793c, this.f19792b, this.f19794d, null);
            } else {
                com.facebook.imagepipeline.image.h hVar = (com.facebook.imagepipeline.image.h) fVar.j();
                if (hVar != null) {
                    g0 g0Var = this.f19791a;
                    e0 e0Var = this.f19792b;
                    g0Var.j(e0Var, "PartialDiskCacheProducer", Y.f(g0Var, e0Var, true, hVar.a0()));
                    p075f4.b bVarG = p075f4.b.g(hVar.a0() - 1);
                    hVar.g1(bVarG);
                    int iA0 = hVar.a0();
                    com.facebook.imagepipeline.request.b bVarV = this.f19792b.V();
                    if (bVarG.c(bVarV.getBytesRange())) {
                        this.f19792b.j("disk", "partial");
                        this.f19791a.b(this.f19792b, "PartialDiskCacheProducer", true);
                        this.f19793c.b(hVar, 9);
                    } else {
                        this.f19793c.b(hVar, 8);
                        Y.this.i(this.f19793c, new l0(com.facebook.imagepipeline.request.c.b(bVarV).z(p075f4.b.d(iA0 - 1)).a(), this.f19792b), this.f19794d, hVar);
                    }
                } else {
                    g0 g0Var2 = this.f19791a;
                    e0 e0Var2 = this.f19792b;
                    g0Var2.j(e0Var2, "PartialDiskCacheProducer", Y.f(g0Var2, e0Var2, false, 0));
                    Y.this.i(this.f19793c, this.f19792b, this.f19794d, hVar);
                }
            }
            return null;
        }
    }

    class b extends AbstractC1398f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f19796a;

        b(AtomicBoolean atomicBoolean) {
            this.f19796a = atomicBoolean;
        }

        @Override // com.facebook.imagepipeline.producers.f0
        public void b() {
            this.f19796a.set(true);
        }
    }

    private static class c extends AbstractC1411t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p285v3.n f19798c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p194o3.d f19799d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p324y3.i f19800e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final p324y3.a f19801f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final com.facebook.imagepipeline.image.h f19802g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f19803h;

        private void p(InputStream inputStream, OutputStream outputStream, int i10) throws IOException {
            byte[] bArr = (byte[]) this.f19801f.get(16384);
            int i11 = i10;
            while (i11 > 0) {
                try {
                    int i12 = inputStream.read(bArr, 0, Math.min(16384, i11));
                    if (i12 < 0) {
                        break;
                    } else if (i12 > 0) {
                        outputStream.write(bArr, 0, i12);
                        i11 -= i12;
                    }
                } catch (Throwable th) {
                    this.f19801f.release(bArr);
                    throw th;
                }
            }
            this.f19801f.release(bArr);
            if (i11 > 0) {
                throw new IOException(String.format(null, "Failed to read %d bytes - finished %d short", Integer.valueOf(i10), Integer.valueOf(i11)));
            }
        }

        private p324y3.k q(com.facebook.imagepipeline.image.h hVar, com.facebook.imagepipeline.image.h hVar2) throws IOException {
            int i10 = ((p075f4.b) p285v3.k.g(hVar2.k())).f28026a;
            p324y3.k kVarE = this.f19800e.e(hVar2.a0() + i10);
            p(hVar.X(), kVarE, i10);
            p(hVar2.X(), kVarE, hVar2.a0());
            return kVarE;
        }

        private void s(p324y3.k kVar) throws Throwable {
            com.facebook.imagepipeline.image.h hVar;
            Throwable th;
            p337z3.a aVarD0 = p337z3.a.d0(kVar.a());
            try {
                hVar = new com.facebook.imagepipeline.image.h(aVarD0);
                try {
                    hVar.N0();
                    o().b(hVar, 1);
                    com.facebook.imagepipeline.image.h.d(hVar);
                    p337z3.a.o(aVarD0);
                } catch (Throwable th2) {
                    th = th2;
                    com.facebook.imagepipeline.image.h.d(hVar);
                    p337z3.a.o(aVarD0);
                    throw th;
                }
            } catch (Throwable th3) {
                hVar = null;
                th = th3;
            }
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.imagepipeline.image.h hVar, int i10) {
            if (AbstractC1395c.e(i10)) {
                return;
            }
            if (this.f19802g == null || hVar == null || hVar.k() == null) {
                if (!this.f19803h || !AbstractC1395c.m(i10, 8) || !AbstractC1395c.d(i10) || hVar == null || hVar.M() == p019b4.c.f16862d) {
                    o().b(hVar, i10);
                    return;
                } else {
                    ((InterfaceC1999c) this.f19798c.get()).b().p(this.f19799d, hVar);
                    o().b(hVar, i10);
                    return;
                }
            }
            try {
                try {
                    s(q(this.f19802g, hVar));
                } catch (IOException e10) {
                    p298w3.a.n("PartialDiskCacheProducer", "Error while merging image data", e10);
                    o().onFailure(e10);
                }
                hVar.close();
                this.f19802g.close();
                ((InterfaceC1999c) this.f19798c.get()).b().s(this.f19799d);
            } catch (Throwable th) {
                hVar.close();
                this.f19802g.close();
                throw th;
            }
        }

        private c(InterfaceC1406n interfaceC1406n, p285v3.n nVar, p194o3.d dVar, p324y3.i iVar, p324y3.a aVar, com.facebook.imagepipeline.image.h hVar, boolean z10) {
            super(interfaceC1406n);
            this.f19798c = nVar;
            this.f19799d = dVar;
            this.f19800e = iVar;
            this.f19801f = aVar;
            this.f19802g = hVar;
            this.f19803h = z10;
        }
    }

    public Y(p285v3.n nVar, p061e4.k kVar, p324y3.i iVar, p324y3.a aVar, d0 d0Var) {
        this.f19786a = nVar;
        this.f19787b = kVar;
        this.f19788c = iVar;
        this.f19789d = aVar;
        this.f19790e = d0Var;
    }

    private static Uri e(com.facebook.imagepipeline.request.b bVar) {
        return bVar.getSourceUri().buildUpon().appendQueryParameter("fresco_partial", com.amazon.a.a.o.b.af).build();
    }

    static Map f(g0 g0Var, e0 e0Var, boolean z10, int i10) {
        if (g0Var.f(e0Var, "PartialDiskCacheProducer")) {
            return z10 ? p285v3.g.of("cached_value_found", String.valueOf(z10), "encodedImageSize", String.valueOf(i10)) : p285v3.g.of("cached_value_found", String.valueOf(z10));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean g(p073f2.f fVar) {
        if (fVar.l()) {
            return true;
        }
        return fVar.n() && (fVar.i() instanceof CancellationException);
    }

    private p073f2.d h(InterfaceC1406n interfaceC1406n, e0 e0Var, p194o3.d dVar) {
        return new a(e0Var.v(), e0Var, interfaceC1406n, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(InterfaceC1406n interfaceC1406n, e0 e0Var, p194o3.d dVar, com.facebook.imagepipeline.image.h hVar) {
        this.f19790e.a(new c(interfaceC1406n, this.f19786a, dVar, this.f19788c, this.f19789d, hVar, e0Var.V().isCacheEnabled(32)), e0Var);
    }

    private void j(AtomicBoolean atomicBoolean, e0 e0Var) {
        e0Var.d(new b(atomicBoolean));
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        com.facebook.imagepipeline.request.b bVarV = e0Var.V();
        boolean zIsCacheEnabled = e0Var.V().isCacheEnabled(16);
        boolean zIsCacheEnabled2 = e0Var.V().isCacheEnabled(32);
        if (!zIsCacheEnabled && !zIsCacheEnabled2) {
            this.f19790e.a(interfaceC1406n, e0Var);
            return;
        }
        g0 g0VarV = e0Var.v();
        g0VarV.d(e0Var, "PartialDiskCacheProducer");
        p194o3.d dVarB = this.f19787b.b(bVarV, e(bVarV), e0Var.b());
        if (!zIsCacheEnabled) {
            g0VarV.j(e0Var, "PartialDiskCacheProducer", f(g0VarV, e0Var, false, 0));
            i(interfaceC1406n, e0Var, dVarB, null);
        } else {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            ((InterfaceC1999c) this.f19786a.get()).b().m(dVarB, atomicBoolean).e(h(interfaceC1406n, e0Var, dVarB));
            j(atomicBoolean, e0Var);
        }
    }
}
