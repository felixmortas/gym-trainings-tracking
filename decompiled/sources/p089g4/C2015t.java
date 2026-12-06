package p089g4;

import D3.f;
import android.net.Uri;
import android.os.StrictMode;
import com.facebook.imagepipeline.producers.F;
import com.facebook.imagepipeline.producers.d0;
import com.facebook.imagepipeline.producers.l0;
import com.facebook.imagepipeline.producers.p0;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p061e4.j;
import p061e4.k;
import p061e4.x;
import p169m4.c;
import p169m4.d;
import p169m4.e;
import p285v3.l;
import p285v3.n;
import p293vb.o;

/* JADX INFO: renamed from: g4.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2015t {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f28474n = new a(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final CancellationException f28475o = new CancellationException("Prefetching is not enabled");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final CancellationException f28476p = new CancellationException("ImageRequest is null");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final CancellationException f28477q = new CancellationException("Modified URL is null");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V f28478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f28479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f28480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f28481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f28482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x f28483f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final x f28484g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final k f28485h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p0 f28486i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final n f28487j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicLong f28488k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final n f28489l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final InterfaceC2017v f28490m;

    /* JADX INFO: renamed from: g4.t$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: g4.t$b */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28491a;

        static {
            int[] iArr = new int[com.facebook.imagepipeline.request.b.EnumC0358b.values().length];
            try {
                iArr[com.facebook.imagepipeline.request.b.EnumC0358b.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.facebook.imagepipeline.request.b.EnumC0358b.SMALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.facebook.imagepipeline.request.b.EnumC0358b.DYNAMIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f28491a = iArr;
        }
    }

    public C2015t(V producerSequenceFactory, Set requestListeners, Set requestListener2s, n isPrefetchEnabledSupplier, x bitmapMemoryCache, x encodedMemoryCache, n diskCachesStoreSupplier, k cacheKeyFactory, p0 threadHandoffProducerQueue, n suppressBitmapPrefetchingSupplier, n lazyDataSource, p220q3.a aVar, InterfaceC2017v config) {
        q.g(producerSequenceFactory, "producerSequenceFactory");
        q.g(requestListeners, "requestListeners");
        q.g(requestListener2s, "requestListener2s");
        q.g(isPrefetchEnabledSupplier, "isPrefetchEnabledSupplier");
        q.g(bitmapMemoryCache, "bitmapMemoryCache");
        q.g(encodedMemoryCache, "encodedMemoryCache");
        q.g(diskCachesStoreSupplier, "diskCachesStoreSupplier");
        q.g(cacheKeyFactory, "cacheKeyFactory");
        q.g(threadHandoffProducerQueue, "threadHandoffProducerQueue");
        q.g(suppressBitmapPrefetchingSupplier, "suppressBitmapPrefetchingSupplier");
        q.g(lazyDataSource, "lazyDataSource");
        q.g(config, "config");
        this.f28478a = producerSequenceFactory;
        this.f28479b = isPrefetchEnabledSupplier;
        this.f28480c = diskCachesStoreSupplier;
        this.f28481d = new c(requestListeners);
        this.f28482e = new p169m4.b(requestListener2s);
        this.f28488k = new AtomicLong();
        this.f28483f = bitmapMemoryCache;
        this.f28484g = encodedMemoryCache;
        this.f28485h = cacheKeyFactory;
        this.f28486i = threadHandoffProducerQueue;
        this.f28487j = suppressBitmapPrefetchingSupplier;
        this.f28489l = lazyDataSource;
        this.f28490m = config;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A(Uri uri, p194o3.d key) {
        q.g(uri, "$uri");
        q.g(key, "key");
        return key.b(uri);
    }

    private final F3.c D(d0 d0Var, com.facebook.imagepipeline.request.b bVar, com.facebook.imagepipeline.request.b.c cVar, Object obj, e eVar, String str) {
        return E(d0Var, bVar, cVar, obj, eVar, str, null);
    }

    private final F3.c E(d0 d0Var, com.facebook.imagepipeline.request.b bVar, com.facebook.imagepipeline.request.b.c cVar, Object obj, e eVar, String str, Map map) {
        F3.c cVarB;
        if (!p221q4.b.d()) {
            F f10 = new F(s(bVar, eVar), this.f28482e);
            try {
                com.facebook.imagepipeline.request.b.c cVarA = com.facebook.imagepipeline.request.b.c.a(bVar.getLowestPermittedRequestLevel(), cVar);
                q.f(cVarA, "getMax(...)");
                l0 l0Var = new l0(bVar, p(), str, f10, obj, cVarA, false, bVar.getProgressiveRenderingEnabled() || !f.o(bVar.getSourceUri()), bVar.getPriority(), this.f28490m);
                l0Var.putExtras(map);
                return p103h4.c.F(d0Var, l0Var, f10);
            } catch (Exception e10) {
                return F3.d.b(e10);
            }
        }
        p221q4.b.a("ImagePipeline#submitFetchRequest");
        try {
            F f11 = new F(s(bVar, eVar), this.f28482e);
            try {
                com.facebook.imagepipeline.request.b.c cVarA2 = com.facebook.imagepipeline.request.b.c.a(bVar.getLowestPermittedRequestLevel(), cVar);
                q.f(cVarA2, "getMax(...)");
                l0 l0Var2 = new l0(bVar, p(), str, f11, obj, cVarA2, false, bVar.getProgressiveRenderingEnabled() || !f.o(bVar.getSourceUri()), bVar.getPriority(), this.f28490m);
                l0Var2.putExtras(map);
                cVarB = p103h4.c.F(d0Var, l0Var2, f11);
            } catch (Exception e11) {
                cVarB = F3.d.b(e11);
            }
            p221q4.b.b();
            return cVarB;
        } catch (Throwable th) {
            p221q4.b.b();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    private final F3.c F(d0 d0Var, com.facebook.imagepipeline.request.b bVar, com.facebook.imagepipeline.request.b.c cVar, Object obj, p075f4.f fVar, e eVar) {
        boolean z10;
        F f10 = new F(s(bVar, eVar), this.f28482e);
        Uri sourceUri = bVar.getSourceUri();
        q.f(sourceUri, "getSourceUri(...)");
        Uri uriA = X3.b.f9485b.a(sourceUri, obj);
        if (uriA == null) {
            F3.c cVarB = F3.d.b(f28477q);
            q.f(cVarB, "immediateFailedDataSource(...)");
            return cVarB;
        }
        if (!q.b(sourceUri, uriA)) {
            bVar = com.facebook.imagepipeline.request.c.b(bVar).R(uriA).a();
        }
        com.facebook.imagepipeline.request.b bVar2 = bVar;
        try {
            com.facebook.imagepipeline.request.b.c cVarA = com.facebook.imagepipeline.request.b.c.a(bVar2.getLowestPermittedRequestLevel(), cVar);
            q.f(cVarA, "getMax(...)");
            String strP = p();
            w wVarG = this.f28490m.G();
            if (wVarG != null) {
                z10 = wVarG.b() && bVar2.getProgressiveRenderingEnabled();
            }
            return p103h4.d.f29368j.a(d0Var, new l0(bVar2, strP, f10, obj, cVarA, true, z10, fVar, this.f28490m), f10);
        } catch (Exception e10) {
            return F3.d.b(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(p194o3.d it) {
        q.g(it, "it");
        return true;
    }

    public static /* synthetic */ F3.c n(C2015t c2015t, com.facebook.imagepipeline.request.b bVar, Object obj, com.facebook.imagepipeline.request.b.c cVar, e eVar, String str, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            cVar = null;
        }
        if ((i10 & 8) != 0) {
            eVar = null;
        }
        if ((i10 & 16) != 0) {
            str = null;
        }
        return c2015t.m(bVar, obj, cVar, eVar, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean y(com.facebook.imagepipeline.request.b bVar) {
        Object obj = this.f28480c.get();
        q.f(obj, "get(...)");
        InterfaceC1999c interfaceC1999c = (InterfaceC1999c) obj;
        p194o3.d dVarD = this.f28485h.d(bVar, null);
        String diskCacheId = bVar.getDiskCacheId();
        if (diskCacheId != null) {
            j jVar = (j) interfaceC1999c.c().get(diskCacheId);
            if (jVar == null) {
                return false;
            }
            q.d(dVarD);
            return jVar.k(dVarD);
        }
        Iterator it = interfaceC1999c.c().entrySet().iterator();
        while (it.hasNext()) {
            j jVar2 = (j) ((Map.Entry) it.next()).getValue();
            q.d(dVarD);
            if (jVar2.k(dVarD)) {
                return true;
            }
        }
        return false;
    }

    private final l z(final Uri uri) {
        return new l() { // from class: g4.r
            @Override // p285v3.l
            public final boolean apply(Object obj) {
                return C2015t.A(uri, (p194o3.d) obj);
            }
        };
    }

    public final F3.c B(com.facebook.imagepipeline.request.b bVar, Object obj) {
        return C(bVar, obj, p075f4.f.MEDIUM, null);
    }

    public final F3.c C(com.facebook.imagepipeline.request.b bVar, Object obj, p075f4.f priority, e eVar) {
        q.g(priority, "priority");
        if (!((Boolean) this.f28479b.get()).booleanValue()) {
            F3.c cVarB = F3.d.b(f28475o);
            q.f(cVarB, "immediateFailedDataSource(...)");
            return cVarB;
        }
        if (bVar == null) {
            F3.c cVarB2 = F3.d.b(new NullPointerException("imageRequest is null"));
            q.d(cVarB2);
            return cVarB2;
        }
        try {
            return F(this.f28478a.G(bVar), bVar, com.facebook.imagepipeline.request.b.c.FULL_FETCH, obj, priority, eVar);
        } catch (Exception e10) {
            return F3.d.b(e10);
        }
    }

    public final void c() {
        e();
        d();
    }

    public final void d() {
        Object obj = this.f28480c.get();
        q.f(obj, "get(...)");
        InterfaceC1999c interfaceC1999c = (InterfaceC1999c) obj;
        interfaceC1999c.b().h();
        interfaceC1999c.a().h();
        Iterator it = interfaceC1999c.c().entrySet().iterator();
        while (it.hasNext()) {
            ((j) ((Map.Entry) it.next()).getValue()).h();
        }
    }

    public final void e() {
        l lVar = new l() { // from class: g4.s
            @Override // p285v3.l
            public final boolean apply(Object obj) {
                return C2015t.f((p194o3.d) obj);
            }
        };
        this.f28483f.b(lVar);
        this.f28484g.b(lVar);
    }

    public final void g(Uri uri) {
        q.g(uri, "uri");
        j(uri);
        h(uri);
    }

    public final void h(Uri uri) {
        com.facebook.imagepipeline.request.b bVarFromUri = com.facebook.imagepipeline.request.b.fromUri(uri);
        if (bVarFromUri == null) {
            throw new IllegalStateException("Required value was null.");
        }
        i(bVarFromUri);
    }

    public final void i(com.facebook.imagepipeline.request.b bVar) {
        if (bVar == null) {
            return;
        }
        p194o3.d dVarD = this.f28485h.d(bVar, null);
        Object obj = this.f28480c.get();
        q.f(obj, "get(...)");
        InterfaceC1999c interfaceC1999c = (InterfaceC1999c) obj;
        j jVarB = interfaceC1999c.b();
        q.d(dVarD);
        jVarB.s(dVarD);
        interfaceC1999c.a().s(dVarD);
        Iterator it = interfaceC1999c.c().entrySet().iterator();
        while (it.hasNext()) {
            ((j) ((Map.Entry) it.next()).getValue()).s(dVarD);
        }
    }

    public final void j(Uri uri) {
        q.g(uri, "uri");
        l lVarZ = z(uri);
        this.f28483f.b(lVarZ);
        this.f28484g.b(lVarZ);
    }

    public final F3.c k(com.facebook.imagepipeline.request.b bVar, Object obj) {
        return n(this, bVar, obj, null, null, null, 24, null);
    }

    public final F3.c l(com.facebook.imagepipeline.request.b bVar, Object obj, com.facebook.imagepipeline.request.b.c lowestPermittedRequestLevelOnSubmit) {
        q.g(lowestPermittedRequestLevelOnSubmit, "lowestPermittedRequestLevelOnSubmit");
        return n(this, bVar, obj, lowestPermittedRequestLevelOnSubmit, null, null, 16, null);
    }

    public final F3.c m(com.facebook.imagepipeline.request.b bVar, Object obj, com.facebook.imagepipeline.request.b.c cVar, e eVar, String str) {
        if (bVar == null) {
            F3.c cVarB = F3.d.b(new NullPointerException());
            q.f(cVarB, "immediateFailedDataSource(...)");
            return cVarB;
        }
        try {
            d0 d0VarE = this.f28478a.E(bVar);
            if (cVar == null) {
                cVar = com.facebook.imagepipeline.request.b.c.FULL_FETCH;
            }
            return D(d0VarE, bVar, cVar, obj, eVar, str);
        } catch (Exception e10) {
            return F3.d.b(e10);
        }
    }

    public final F3.c o(com.facebook.imagepipeline.request.b imageRequest, Object obj) {
        q.g(imageRequest, "imageRequest");
        return l(imageRequest, obj, com.facebook.imagepipeline.request.b.c.BITMAP_MEMORY_CACHE);
    }

    public final String p() {
        return String.valueOf(this.f28488k.getAndIncrement());
    }

    public final x q() {
        return this.f28483f;
    }

    public final k r() {
        return this.f28485h;
    }

    public final e s(com.facebook.imagepipeline.request.b bVar, e eVar) {
        if (bVar == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (eVar == null) {
            return bVar.getRequestListener() == null ? this.f28481d : new c(this.f28481d, bVar.getRequestListener());
        }
        return bVar.getRequestListener() == null ? new c(this.f28481d, eVar) : new c(this.f28481d, eVar, bVar.getRequestListener());
    }

    public final boolean t(Uri uri) {
        if (uri == null) {
            return false;
        }
        return this.f28483f.c(z(uri));
    }

    public final boolean u(com.facebook.imagepipeline.request.b bVar) {
        if (bVar == null) {
            return false;
        }
        p194o3.d dVarA = this.f28485h.a(bVar, null);
        x xVar = this.f28483f;
        q.d(dVarA);
        p337z3.a aVar = xVar.get(dVarA);
        try {
            return p337z3.a.b0(aVar);
        } finally {
            p337z3.a.o(aVar);
        }
    }

    public final boolean v(Uri uri) {
        return w(uri, com.facebook.imagepipeline.request.b.EnumC0358b.SMALL) || w(uri, com.facebook.imagepipeline.request.b.EnumC0358b.DEFAULT) || w(uri, com.facebook.imagepipeline.request.b.EnumC0358b.DYNAMIC);
    }

    public final boolean w(Uri uri, com.facebook.imagepipeline.request.b.EnumC0358b enumC0358b) {
        com.facebook.imagepipeline.request.b bVarA = com.facebook.imagepipeline.request.c.x(uri).A(enumC0358b).a();
        q.d(bVarA);
        return x(bVarA);
    }

    public final boolean x(com.facebook.imagepipeline.request.b imageRequest) {
        boolean zK;
        q.g(imageRequest, "imageRequest");
        Object obj = this.f28480c.get();
        q.f(obj, "get(...)");
        InterfaceC1999c interfaceC1999c = (InterfaceC1999c) obj;
        p194o3.d dVarD = this.f28485h.d(imageRequest, null);
        com.facebook.imagepipeline.request.b.EnumC0358b cacheChoice = imageRequest.getCacheChoice();
        q.f(cacheChoice, "getCacheChoice(...)");
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            int i10 = b.f28491a[cacheChoice.ordinal()];
            if (i10 == 1) {
                j jVarB = interfaceC1999c.b();
                q.d(dVarD);
                zK = jVarB.k(dVarD);
            } else if (i10 == 2) {
                j jVarA = interfaceC1999c.a();
                q.d(dVarD);
                zK = jVarA.k(dVarD);
            } else {
                if (i10 != 3) {
                    throw new o();
                }
                zK = y(imageRequest);
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return zK;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }
}
