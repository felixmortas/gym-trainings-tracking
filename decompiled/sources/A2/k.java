package A2;

import android.util.Log;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class k implements m, C2.h.a, p.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final boolean f342i = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2.h f345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y f347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final A2.a f350h;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h.e f351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final L.e f352b = T2.a.d(150, new C0005a());

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f353c;

        /* JADX INFO: renamed from: A2.k$a$a, reason: collision with other inner class name */
        class C0005a implements T2.a.d {
            C0005a() {
            }

            @Override // T2.a.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h create() {
                a aVar = a.this;
                return new h(aVar.f351a, aVar.f352b);
            }
        }

        a(h.e eVar) {
            this.f351a = eVar;
        }

        h a(com.bumptech.glide.e eVar, Object obj, n nVar, p323y2.f fVar, int i10, int i11, Class cls, Class cls2, com.bumptech.glide.h hVar, j jVar, Map map, boolean z10, boolean z11, boolean z12, p323y2.i iVar, h.b bVar) {
            h hVar2 = (h) S2.k.d((h) this.f352b.acquire());
            int i12 = this.f353c;
            this.f353c = i12 + 1;
            return hVar2.q(eVar, obj, nVar, fVar, i10, i11, cls, cls2, hVar, jVar, map, z10, z11, z12, iVar, bVar, i12);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final D2.a f355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final D2.a f356b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final D2.a f357c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final D2.a f358d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final m f359e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final p.a f360f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final L.e f361g = T2.a.d(150, new a());

        class a implements T2.a.d {
            a() {
            }

            @Override // T2.a.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public l create() {
                b bVar = b.this;
                return new l(bVar.f355a, bVar.f356b, bVar.f357c, bVar.f358d, bVar.f359e, bVar.f360f, bVar.f361g);
            }
        }

        b(D2.a aVar, D2.a aVar2, D2.a aVar3, D2.a aVar4, m mVar, p.a aVar5) {
            this.f355a = aVar;
            this.f356b = aVar2;
            this.f357c = aVar3;
            this.f358d = aVar4;
            this.f359e = mVar;
            this.f360f = aVar5;
        }

        l a(p323y2.f fVar, boolean z10, boolean z11, boolean z12, boolean z13) {
            return ((l) S2.k.d((l) this.f361g.acquire())).l(fVar, z10, z11, z12, z13);
        }

        void b() {
            S2.e.c(this.f355a);
            S2.e.c(this.f356b);
            S2.e.c(this.f357c);
            S2.e.c(this.f358d);
        }
    }

    private static class c implements h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C2.a.InterfaceC0022a f363a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile C2.a f364b;

        c(C2.a.InterfaceC0022a interfaceC0022a) {
            this.f363a = interfaceC0022a;
        }

        @Override // A2.h.e
        public C2.a a() {
            if (this.f364b == null) {
                synchronized (this) {
                    try {
                        if (this.f364b == null) {
                            this.f364b = this.f363a.a();
                        }
                        if (this.f364b == null) {
                            this.f364b = new C2.b();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f364b;
        }

        synchronized void b() {
            if (this.f364b == null) {
                return;
            }
            this.f364b.clear();
        }
    }

    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l f365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.bumptech.glide.request.i f366b;

        d(com.bumptech.glide.request.i iVar, l lVar) {
            this.f366b = iVar;
            this.f365a = lVar;
        }

        public void a() {
            synchronized (k.this) {
                this.f365a.r(this.f366b);
            }
        }
    }

    public k(C2.h hVar, C2.a.InterfaceC0022a interfaceC0022a, D2.a aVar, D2.a aVar2, D2.a aVar3, D2.a aVar4, boolean z10) {
        this(hVar, interfaceC0022a, aVar, aVar2, aVar3, aVar4, null, null, null, null, null, null, z10);
    }

    private p f(p323y2.f fVar) {
        v vVarE = this.f345c.e(fVar);
        if (vVarE == null) {
            return null;
        }
        return vVarE instanceof p ? (p) vVarE : new p(vVarE, true, true, fVar, this);
    }

    private p h(p323y2.f fVar) {
        p pVarE = this.f350h.e(fVar);
        if (pVarE != null) {
            pVarE.b();
        }
        return pVarE;
    }

    private p i(p323y2.f fVar) {
        p pVarF = f(fVar);
        if (pVarF != null) {
            pVarF.b();
            this.f350h.a(fVar, pVarF);
        }
        return pVarF;
    }

    private p j(n nVar, boolean z10, long j10) {
        if (!z10) {
            return null;
        }
        p pVarH = h(nVar);
        if (pVarH != null) {
            if (f342i) {
                k("Loaded resource from active resources", j10, nVar);
            }
            return pVarH;
        }
        p pVarI = i(nVar);
        if (pVarI == null) {
            return null;
        }
        if (f342i) {
            k("Loaded resource from cache", j10, nVar);
        }
        return pVarI;
    }

    private static void k(String str, long j10, p323y2.f fVar) {
        Log.v("Engine", str + " in " + S2.g.a(j10) + "ms, key: " + fVar);
    }

    private d n(com.bumptech.glide.e eVar, Object obj, p323y2.f fVar, int i10, int i11, Class cls, Class cls2, com.bumptech.glide.h hVar, j jVar, Map map, boolean z10, boolean z11, p323y2.i iVar, boolean z12, boolean z13, boolean z14, boolean z15, com.bumptech.glide.request.i iVar2, Executor executor, n nVar, long j10) {
        l lVarA = this.f343a.a(nVar, z15);
        if (lVarA != null) {
            lVarA.e(iVar2, executor);
            if (f342i) {
                k("Added to existing load", j10, nVar);
            }
            return new d(iVar2, lVarA);
        }
        l lVarA2 = this.f346d.a(nVar, z12, z13, z14, z15);
        h hVarA = this.f349g.a(eVar, obj, nVar, fVar, i10, i11, cls, cls2, hVar, jVar, map, z10, z11, z15, iVar, lVarA2);
        this.f343a.c(nVar, lVarA2);
        lVarA2.e(iVar2, executor);
        lVarA2.s(hVarA);
        if (f342i) {
            k("Started new load", j10, nVar);
        }
        return new d(iVar2, lVarA2);
    }

    @Override // A2.p.a
    public void a(p323y2.f fVar, p pVar) {
        this.f350h.d(fVar);
        if (pVar.e()) {
            this.f345c.c(fVar, pVar);
        } else {
            this.f347e.a(pVar, false);
        }
    }

    @Override // C2.h.a
    public void b(v vVar) {
        this.f347e.a(vVar, true);
    }

    @Override // A2.m
    public synchronized void c(l lVar, p323y2.f fVar, p pVar) {
        if (pVar != null) {
            try {
                if (pVar.e()) {
                    this.f350h.a(fVar, pVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f343a.d(fVar, lVar);
    }

    @Override // A2.m
    public synchronized void d(l lVar, p323y2.f fVar) {
        this.f343a.d(fVar, lVar);
    }

    public void e() {
        this.f348f.a().clear();
    }

    public d g(com.bumptech.glide.e eVar, Object obj, p323y2.f fVar, int i10, int i11, Class cls, Class cls2, com.bumptech.glide.h hVar, j jVar, Map map, boolean z10, boolean z11, p323y2.i iVar, boolean z12, boolean z13, boolean z14, boolean z15, com.bumptech.glide.request.i iVar2, Executor executor) {
        long jB = f342i ? S2.g.b() : 0L;
        n nVarA = this.f344b.a(obj, fVar, i10, i11, map, cls, cls2, iVar);
        synchronized (this) {
            try {
                p pVarJ = j(nVarA, z12, jB);
                if (pVarJ == null) {
                    return n(eVar, obj, fVar, i10, i11, cls, cls2, hVar, jVar, map, z10, z11, iVar, z12, z13, z14, z15, iVar2, executor, nVarA, jB);
                }
                iVar2.c(pVarJ, p323y2.a.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void l(v vVar) {
        if (!(vVar instanceof p)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((p) vVar).f();
    }

    public void m() {
        this.f346d.b();
        this.f348f.b();
        this.f350h.g();
    }

    k(C2.h hVar, C2.a.InterfaceC0022a interfaceC0022a, D2.a aVar, D2.a aVar2, D2.a aVar3, D2.a aVar4, s sVar, o oVar, A2.a aVar5, b bVar, a aVar6, y yVar, boolean z10) {
        this.f345c = hVar;
        c cVar = new c(interfaceC0022a);
        this.f348f = cVar;
        A2.a aVar7 = aVar5 == null ? new A2.a(z10) : aVar5;
        this.f350h = aVar7;
        aVar7.f(this);
        this.f344b = oVar == null ? new o() : oVar;
        this.f343a = sVar == null ? new s() : sVar;
        this.f346d = bVar == null ? new b(aVar, aVar2, aVar3, aVar4, this, this) : bVar;
        this.f349g = aVar6 == null ? new a(cVar) : aVar6;
        this.f347e = yVar == null ? new y() : yVar;
        hVar.d(this);
    }
}
