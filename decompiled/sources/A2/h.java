package A2;

import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class h implements A2.f.a, Runnable, Comparable, T2.a.f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private p323y2.a f278A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private com.bumptech.glide.load.data.d f279B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private volatile A2.f f280C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private volatile boolean f281D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private volatile boolean f282E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f283F;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final L.e f288e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.bumptech.glide.e f291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p323y2.f f292i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.bumptech.glide.h f293j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private n f294k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f295l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f296m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private j f297n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private p323y2.i f298o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b f299p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f300q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private EnumC0004h f301r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private g f302s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f303t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f304u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Object f305v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Thread f306w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private p323y2.f f307x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private p323y2.f f308y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Object f309z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A2.g f284a = new A2.g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f285b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T2.c f286c = T2.c.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f289f = new d();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f f290g = new f();

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f312c;

        static {
            int[] iArr = new int[p323y2.c.values().length];
            f312c = iArr;
            try {
                iArr[p323y2.c.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f312c[p323y2.c.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC0004h.values().length];
            f311b = iArr2;
            try {
                iArr2[EnumC0004h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f311b[EnumC0004h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f311b[EnumC0004h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f311b[EnumC0004h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f311b[EnumC0004h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[g.values().length];
            f310a = iArr3;
            try {
                iArr3[g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f310a[g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f310a[g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    interface b {
        void a(q qVar);

        void c(v vVar, p323y2.a aVar, boolean z10);

        void d(h hVar);
    }

    private final class c implements i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p323y2.a f313a;

        c(p323y2.a aVar) {
            this.f313a = aVar;
        }

        @Override // A2.i.a
        public v a(v vVar) {
            return h.this.z(this.f313a, vVar);
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p323y2.f f315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p323y2.l f316b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private u f317c;

        d() {
        }

        void a() {
            this.f315a = null;
            this.f316b = null;
            this.f317c = null;
        }

        void b(e eVar, p323y2.i iVar) {
            T2.b.a("DecodeJob.encode");
            try {
                eVar.a().a(this.f315a, new A2.e(this.f316b, this.f317c, iVar));
            } finally {
                this.f317c.g();
                T2.b.e();
            }
        }

        boolean c() {
            return this.f317c != null;
        }

        void d(p323y2.f fVar, p323y2.l lVar, u uVar) {
            this.f315a = fVar;
            this.f316b = lVar;
            this.f317c = uVar;
        }
    }

    interface e {
        C2.a a();
    }

    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f319b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f320c;

        f() {
        }

        private boolean a(boolean z10) {
            return (this.f320c || z10 || this.f319b) && this.f318a;
        }

        synchronized boolean b() {
            this.f319b = true;
            return a(false);
        }

        synchronized boolean c() {
            this.f320c = true;
            return a(false);
        }

        synchronized boolean d(boolean z10) {
            this.f318a = true;
            return a(z10);
        }

        synchronized void e() {
            this.f319b = false;
            this.f318a = false;
            this.f320c = false;
        }
    }

    private enum g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: renamed from: A2.h$h, reason: collision with other inner class name */
    private enum EnumC0004h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    h(e eVar, L.e eVar2) {
        this.f287d = eVar;
        this.f288e = eVar2;
    }

    private void B() {
        this.f290g.e();
        this.f289f.a();
        this.f284a.a();
        this.f281D = false;
        this.f291h = null;
        this.f292i = null;
        this.f298o = null;
        this.f293j = null;
        this.f294k = null;
        this.f299p = null;
        this.f301r = null;
        this.f280C = null;
        this.f306w = null;
        this.f307x = null;
        this.f309z = null;
        this.f278A = null;
        this.f279B = null;
        this.f303t = 0L;
        this.f282E = false;
        this.f305v = null;
        this.f285b.clear();
        this.f288e.release(this);
    }

    private void C(g gVar) {
        this.f302s = gVar;
        this.f299p.d(this);
    }

    private void D() {
        this.f306w = Thread.currentThread();
        this.f303t = S2.g.b();
        boolean zB = false;
        while (!this.f282E && this.f280C != null && !(zB = this.f280C.b())) {
            this.f301r = m(this.f301r);
            this.f280C = l();
            if (this.f301r == EnumC0004h.SOURCE) {
                C(g.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.f301r == EnumC0004h.FINISHED || this.f282E) && !zB) {
            w();
        }
    }

    private v E(Object obj, p323y2.a aVar, t tVar) {
        p323y2.i iVarN = n(aVar);
        com.bumptech.glide.load.data.e eVarL = this.f291h.i().l(obj);
        try {
            return tVar.a(eVarL, iVarN, this.f295l, this.f296m, new c(aVar));
        } finally {
            eVarL.b();
        }
    }

    private void F() {
        int i10 = a.f310a[this.f302s.ordinal()];
        if (i10 == 1) {
            this.f301r = m(EnumC0004h.INITIALIZE);
            this.f280C = l();
            D();
        } else if (i10 == 2) {
            D();
        } else {
            if (i10 == 3) {
                k();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.f302s);
        }
    }

    private void G() {
        Throwable th;
        this.f286c.c();
        if (!this.f281D) {
            this.f281D = true;
            return;
        }
        if (this.f285b.isEmpty()) {
            th = null;
        } else {
            List list = this.f285b;
            th = (Throwable) list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    private v h(com.bumptech.glide.load.data.d dVar, Object obj, p323y2.a aVar) {
        if (obj == null) {
            dVar.b();
            return null;
        }
        try {
            long jB = S2.g.b();
            v vVarI = i(obj, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                r("Decoded result " + vVarI, jB);
            }
            return vVarI;
        } finally {
            dVar.b();
        }
    }

    private v i(Object obj, p323y2.a aVar) {
        return E(obj, aVar, this.f284a.h(obj.getClass()));
    }

    private void k() {
        v vVarH;
        if (Log.isLoggable("DecodeJob", 2)) {
            s("Retrieved data", this.f303t, "data: " + this.f309z + ", cache key: " + this.f307x + ", fetcher: " + this.f279B);
        }
        try {
            vVarH = h(this.f279B, this.f309z, this.f278A);
        } catch (q e10) {
            e10.i(this.f308y, this.f278A);
            this.f285b.add(e10);
            vVarH = null;
        }
        if (vVarH != null) {
            u(vVarH, this.f278A, this.f283F);
        } else {
            D();
        }
    }

    private A2.f l() {
        int i10 = a.f311b[this.f301r.ordinal()];
        if (i10 == 1) {
            return new w(this.f284a, this);
        }
        if (i10 == 2) {
            return new A2.c(this.f284a, this);
        }
        if (i10 == 3) {
            return new z(this.f284a, this);
        }
        if (i10 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f301r);
    }

    private EnumC0004h m(EnumC0004h enumC0004h) {
        int i10 = a.f311b[enumC0004h.ordinal()];
        if (i10 == 1) {
            return this.f297n.a() ? EnumC0004h.DATA_CACHE : m(EnumC0004h.DATA_CACHE);
        }
        if (i10 == 2) {
            return this.f304u ? EnumC0004h.FINISHED : EnumC0004h.SOURCE;
        }
        if (i10 == 3 || i10 == 4) {
            return EnumC0004h.FINISHED;
        }
        if (i10 == 5) {
            return this.f297n.b() ? EnumC0004h.RESOURCE_CACHE : m(EnumC0004h.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + enumC0004h);
    }

    private p323y2.i n(p323y2.a aVar) {
        p323y2.i iVar = this.f298o;
        if (Build.VERSION.SDK_INT < 26) {
            return iVar;
        }
        boolean z10 = aVar == p323y2.a.RESOURCE_DISK_CACHE || this.f284a.x();
        p323y2.h hVar = H2.v.f3436j;
        Boolean bool = (Boolean) iVar.a(hVar);
        if (bool != null && (!bool.booleanValue() || z10)) {
            return iVar;
        }
        p323y2.i iVar2 = new p323y2.i();
        iVar2.b(this.f298o);
        iVar2.d(hVar, Boolean.valueOf(z10));
        return iVar2;
    }

    private int p() {
        return this.f293j.ordinal();
    }

    private void r(String str, long j10) {
        s(str, j10, null);
    }

    private void s(String str, long j10, String str2) {
        String str3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" in ");
        sb2.append(S2.g.a(j10));
        sb2.append(", load key: ");
        sb2.append(this.f294k);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb2.append(str3);
        sb2.append(", thread: ");
        sb2.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb2.toString());
    }

    private void t(v vVar, p323y2.a aVar, boolean z10) {
        G();
        this.f299p.c(vVar, aVar, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void u(v vVar, p323y2.a aVar, boolean z10) {
        u uVar;
        T2.b.a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (vVar instanceof r) {
                ((r) vVar).initialize();
            }
            if (this.f289f.c()) {
                vVar = u.e(vVar);
                uVar = vVar;
            } else {
                uVar = 0;
            }
            t(vVar, aVar, z10);
            this.f301r = EnumC0004h.ENCODE;
            try {
                if (this.f289f.c()) {
                    this.f289f.b(this.f287d, this.f298o);
                }
                if (uVar != 0) {
                    uVar.g();
                }
                x();
                T2.b.e();
            } catch (Throwable th) {
                if (uVar != 0) {
                    uVar.g();
                }
                throw th;
            }
        } catch (Throwable th2) {
            T2.b.e();
            throw th2;
        }
    }

    private void w() {
        G();
        this.f299p.a(new q("Failed to load resource", new ArrayList(this.f285b)));
        y();
    }

    private void x() {
        if (this.f290g.b()) {
            B();
        }
    }

    private void y() {
        if (this.f290g.c()) {
            B();
        }
    }

    void A(boolean z10) {
        if (this.f290g.d(z10)) {
            B();
        }
    }

    boolean H() {
        EnumC0004h enumC0004hM = m(EnumC0004h.INITIALIZE);
        return enumC0004hM == EnumC0004h.RESOURCE_CACHE || enumC0004hM == EnumC0004h.DATA_CACHE;
    }

    @Override // A2.f.a
    public void a(p323y2.f fVar, Exception exc, com.bumptech.glide.load.data.d dVar, p323y2.a aVar) {
        dVar.b();
        q qVar = new q("Fetching data failed", exc);
        qVar.j(fVar, aVar, dVar.a());
        this.f285b.add(qVar);
        if (Thread.currentThread() != this.f306w) {
            C(g.SWITCH_TO_SOURCE_SERVICE);
        } else {
            D();
        }
    }

    @Override // T2.a.f
    public T2.c b() {
        return this.f286c;
    }

    @Override // A2.f.a
    public void c(p323y2.f fVar, Object obj, com.bumptech.glide.load.data.d dVar, p323y2.a aVar, p323y2.f fVar2) {
        this.f307x = fVar;
        this.f309z = obj;
        this.f279B = dVar;
        this.f278A = aVar;
        this.f308y = fVar2;
        this.f283F = fVar != this.f284a.c().get(0);
        if (Thread.currentThread() != this.f306w) {
            C(g.DECODE_DATA);
            return;
        }
        T2.b.a("DecodeJob.decodeFromRetrievedData");
        try {
            k();
        } finally {
            T2.b.e();
        }
    }

    @Override // A2.f.a
    public void e() {
        C(g.SWITCH_TO_SOURCE_SERVICE);
    }

    public void f() {
        this.f282E = true;
        A2.f fVar = this.f280C;
        if (fVar != null) {
            fVar.cancel();
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int compareTo(h hVar) {
        int iP = p() - hVar.p();
        return iP == 0 ? this.f300q - hVar.f300q : iP;
    }

    h q(com.bumptech.glide.e eVar, Object obj, n nVar, p323y2.f fVar, int i10, int i11, Class cls, Class cls2, com.bumptech.glide.h hVar, j jVar, Map map, boolean z10, boolean z11, boolean z12, p323y2.i iVar, b bVar, int i12) {
        this.f284a.v(eVar, obj, fVar, i10, i11, jVar, cls, cls2, hVar, iVar, map, z10, z11, this.f287d);
        this.f291h = eVar;
        this.f292i = fVar;
        this.f293j = hVar;
        this.f294k = nVar;
        this.f295l = i10;
        this.f296m = i11;
        this.f297n = jVar;
        this.f304u = z12;
        this.f298o = iVar;
        this.f299p = bVar;
        this.f300q = i12;
        this.f302s = g.INITIALIZE;
        this.f305v = obj;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        T2.b.c("DecodeJob#run(reason=%s, model=%s)", this.f302s, this.f305v);
        com.bumptech.glide.load.data.d dVar = this.f279B;
        try {
            try {
                try {
                    if (this.f282E) {
                        w();
                        if (dVar != null) {
                            dVar.b();
                        }
                        T2.b.e();
                        return;
                    }
                    F();
                    if (dVar != null) {
                        dVar.b();
                    }
                    T2.b.e();
                } catch (A2.b e10) {
                    throw e10;
                }
            } catch (Throwable th) {
                if (Log.isLoggable("DecodeJob", 3)) {
                    Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.f282E + ", stage: " + this.f301r, th);
                }
                if (this.f301r != EnumC0004h.ENCODE) {
                    this.f285b.add(th);
                    w();
                }
                if (!this.f282E) {
                    throw th;
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (dVar != null) {
                dVar.b();
            }
            T2.b.e();
            throw th2;
        }
    }

    v z(p323y2.a aVar, v vVar) {
        v vVarTransform;
        p323y2.m mVar;
        p323y2.c cVarB;
        p323y2.f dVar;
        Class<?> cls = vVar.get().getClass();
        p323y2.l lVarN = null;
        if (aVar != p323y2.a.RESOURCE_DISK_CACHE) {
            p323y2.m mVarS = this.f284a.s(cls);
            mVar = mVarS;
            vVarTransform = mVarS.transform(this.f291h, vVar, this.f295l, this.f296m);
        } else {
            vVarTransform = vVar;
            mVar = null;
        }
        if (!vVar.equals(vVarTransform)) {
            vVar.recycle();
        }
        if (this.f284a.w(vVarTransform)) {
            lVarN = this.f284a.n(vVarTransform);
            cVarB = lVarN.b(this.f298o);
        } else {
            cVarB = p323y2.c.NONE;
        }
        p323y2.l lVar = lVarN;
        if (!this.f297n.d(!this.f284a.y(this.f307x), aVar, cVarB)) {
            return vVarTransform;
        }
        if (lVar == null) {
            throw new com.bumptech.glide.j.d(vVarTransform.get().getClass());
        }
        int i10 = a.f312c[cVarB.ordinal()];
        if (i10 == 1) {
            dVar = new A2.d(this.f307x, this.f292i);
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + cVarB);
            }
            dVar = new x(this.f284a.b(), this.f307x, this.f292i, this.f295l, this.f296m, mVar, cls, this.f298o);
        }
        u uVarE = u.e(vVarTransform);
        this.f289f.d(dVar, lVar, uVarE);
        return uVarE;
    }
}
