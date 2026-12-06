package p207p3;

import C3.d;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p194o3.e;
import p194o3.j;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public class g implements k, p246s3.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Class f33811r = g.class;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f33812s = TimeUnit.HOURS.toMillis(2);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f33813t = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f33814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f33815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CountDownLatch f33816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f33817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p194o3.c f33818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Set f33819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f33820g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f33821h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final A3.a f33822i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f f33823j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final j f33824k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p194o3.a f33825l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f33826m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final b f33827n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final C3.a f33828o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Object f33829p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f33830q;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (g.this.f33829p) {
                g.this.p();
            }
            g.this.f33830q = true;
            g.this.f33816c.countDown();
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f33832a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f33833b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f33834c = -1;

        b() {
        }

        public synchronized long a() {
            return this.f33834c;
        }

        public synchronized long b() {
            return this.f33833b;
        }

        public synchronized void c(long j10, long j11) {
            if (this.f33832a) {
                this.f33833b += j10;
                this.f33834c += j11;
            }
        }

        public synchronized boolean d() {
            return this.f33832a;
        }

        public synchronized void e() {
            this.f33832a = false;
            this.f33834c = -1L;
            this.f33833b = -1L;
        }

        public synchronized void f(long j10, long j11) {
            this.f33834c = j11;
            this.f33833b = j10;
            this.f33832a = true;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f33835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f33836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f33837c;

        public c(long j10, long j11, long j12) {
            this.f33835a = j10;
            this.f33836b = j11;
            this.f33837c = j12;
        }
    }

    public g(f fVar, j jVar, c cVar, p194o3.c cVar2, p194o3.a aVar, p246s3.b bVar, Executor executor, boolean z10) {
        this.f33814a = cVar.f33836b;
        long j10 = cVar.f33837c;
        this.f33815b = j10;
        this.f33817d = j10;
        this.f33822i = A3.a.d();
        this.f33823j = fVar;
        this.f33824k = jVar;
        this.f33820g = -1L;
        this.f33818e = cVar2;
        this.f33821h = cVar.f33835a;
        this.f33825l = aVar;
        this.f33827n = new b();
        this.f33828o = d.a();
        this.f33826m = z10;
        this.f33819f = new HashSet();
        if (bVar != null) {
            bVar.a(this);
        }
        if (!z10) {
            this.f33816c = new CountDownLatch(0);
        } else {
            this.f33816c = new CountDownLatch(1);
            executor.execute(new a());
        }
    }

    private p181n3.a l(f.b bVar, p194o3.d dVar, String str) {
        p181n3.a aVarA;
        synchronized (this.f33829p) {
            aVarA = bVar.a(dVar);
            this.f33819f.add(str);
            this.f33827n.c(aVarA.size(), 1L);
        }
        return aVarA;
    }

    private void m(long j10, o3.c.a aVar) throws IOException {
        try {
            Collection<f.a> collectionN = n(this.f33823j.g());
            long jB = this.f33827n.b();
            long j11 = jB - j10;
            int i10 = 0;
            long j12 = 0;
            for (f.a aVar2 : collectionN) {
                if (j12 > j11) {
                    break;
                }
                long jH = this.f33823j.h(aVar2);
                this.f33819f.remove(aVar2.getId());
                if (jH > 0) {
                    i10++;
                    j12 += jH;
                    l lVarE = l.a().j(aVar2.getId()).g(aVar).i(jH).f(jB - j12).e(j10);
                    p194o3.c cVar = this.f33818e;
                    if (cVar != null) {
                        cVar.h(lVarE);
                    }
                    lVarE.b();
                }
            }
            this.f33827n.c(-j12, -i10);
            this.f33823j.b();
        } catch (IOException e10) {
            this.f33825l.a(p194o3.a.EnumC0603a.EVICTION, f33811r, "evictAboveSize: " + e10.getMessage(), e10);
            throw e10;
        }
    }

    private Collection n(Collection collection) {
        long jNow = this.f33828o.now() + f33812s;
        ArrayList arrayList = new ArrayList(collection.size());
        ArrayList arrayList2 = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            f.a aVar = (f.a) it.next();
            if (aVar.getTimestamp() > jNow) {
                arrayList.add(aVar);
            } else {
                arrayList2.add(aVar);
            }
        }
        Collections.sort(arrayList2, this.f33824k.get());
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    private void o() {
        synchronized (this.f33829p) {
            try {
                boolean zP = p();
                s();
                long jB = this.f33827n.b();
                if (jB > this.f33817d && !zP) {
                    this.f33827n.e();
                    p();
                }
                long j10 = this.f33817d;
                if (jB > j10) {
                    m((j10 * 9) / 10, o3.c.a.CACHE_FULL);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean p() {
        long jNow = this.f33828o.now();
        if (this.f33827n.d()) {
            long j10 = this.f33820g;
            if (j10 != -1 && jNow - j10 <= f33813t) {
                return false;
            }
        }
        return q();
    }

    private boolean q() {
        boolean z10;
        long j10;
        long jNow = this.f33828o.now();
        long j11 = f33812s + jNow;
        Set hashSet = (this.f33826m && this.f33819f.isEmpty()) ? this.f33819f : this.f33826m ? new HashSet() : null;
        try {
            long jA = 0;
            long jMax = -1;
            int iA = 0;
            boolean z11 = false;
            int i10 = 0;
            int i11 = 0;
            z10 = false;
            for (f.a aVar : this.f33823j.g()) {
                try {
                    i10++;
                    jA += aVar.a();
                    if (aVar.getTimestamp() > j11) {
                        i11++;
                        iA = (int) (((long) iA) + aVar.a());
                        j10 = j11;
                        jMax = Math.max(aVar.getTimestamp() - jNow, jMax);
                        z11 = true;
                    } else {
                        j10 = j11;
                        if (this.f33826m) {
                            k.g(hashSet);
                            hashSet.add(aVar.getId());
                        }
                    }
                    j11 = j10;
                } catch (IOException e10) {
                    e = e10;
                    this.f33825l.a(p194o3.a.EnumC0603a.GENERIC_IO, f33811r, "calcFileCacheSize: " + e.getMessage(), e);
                    return z10;
                }
            }
            if (z11) {
                this.f33825l.a(p194o3.a.EnumC0603a.READ_INVALID_ENTRY, f33811r, "Future timestamp found in " + i11 + " files , with a total size of " + iA + " bytes, and a maximum time delta of " + jMax + "ms", null);
            }
            long j12 = i10;
            if (this.f33827n.a() != j12 || this.f33827n.b() != jA) {
                if (this.f33826m && this.f33819f != hashSet) {
                    k.g(hashSet);
                    this.f33819f.clear();
                    this.f33819f.addAll(hashSet);
                }
                this.f33827n.f(jA, j12);
            }
            this.f33820g = jNow;
            return true;
        } catch (IOException e11) {
            e = e11;
            z10 = false;
        }
    }

    private f.b r(String str, p194o3.d dVar) {
        o();
        return this.f33823j.d(str, dVar);
    }

    private void s() {
        if (this.f33822i.f(this.f33823j.isExternal() ? A3.a.EnumC0006a.EXTERNAL : A3.a.EnumC0006a.INTERNAL, this.f33815b - this.f33827n.b())) {
            this.f33817d = this.f33814a;
        } else {
            this.f33817d = this.f33815b;
        }
    }

    @Override // p207p3.k
    public void a() {
        synchronized (this.f33829p) {
            try {
                this.f33823j.a();
                this.f33819f.clear();
                p194o3.c cVar = this.f33818e;
                if (cVar != null) {
                    cVar.e();
                }
            } catch (IOException | NullPointerException e10) {
                this.f33825l.a(p194o3.a.EnumC0603a.EVICTION, f33811r, "clearAll: " + e10.getMessage(), e10);
            }
            this.f33827n.e();
        }
    }

    @Override // p207p3.k
    public void b(p194o3.d dVar) {
        synchronized (this.f33829p) {
            try {
                List listB = e.b(dVar);
                for (int i10 = 0; i10 < listB.size(); i10++) {
                    String str = (String) listB.get(i10);
                    this.f33823j.i(str);
                    this.f33819f.remove(str);
                }
            } catch (IOException e10) {
                this.f33825l.a(p194o3.a.EnumC0603a.DELETE_FILE, f33811r, "delete: " + e10.getMessage(), e10);
            }
        }
    }

    @Override // p207p3.k
    public boolean c(p194o3.d dVar) {
        synchronized (this.f33829p) {
            if (d(dVar)) {
                return true;
            }
            try {
                List listB = e.b(dVar);
                for (int i10 = 0; i10 < listB.size(); i10++) {
                    String str = (String) listB.get(i10);
                    if (this.f33823j.e(str, dVar)) {
                        this.f33819f.add(str);
                        return true;
                    }
                }
                return false;
            } catch (IOException unused) {
                return false;
            }
        }
    }

    @Override // p207p3.k
    public boolean d(p194o3.d dVar) {
        synchronized (this.f33829p) {
            try {
                List listB = e.b(dVar);
                for (int i10 = 0; i10 < listB.size(); i10++) {
                    if (this.f33819f.contains((String) listB.get(i10))) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p207p3.k
    public p181n3.a e(p194o3.d dVar) {
        p181n3.a aVarF;
        l lVarD = l.a().d(dVar);
        try {
            try {
                synchronized (this.f33829p) {
                    try {
                        List listB = e.b(dVar);
                        String str = null;
                        aVarF = null;
                        for (int i10 = 0; i10 < listB.size(); i10++) {
                            str = (String) listB.get(i10);
                            lVarD.j(str);
                            aVarF = this.f33823j.f(str, dVar);
                            if (aVarF != null) {
                                break;
                            }
                        }
                        if (aVarF == null) {
                            p194o3.c cVar = this.f33818e;
                            if (cVar != null) {
                                cVar.g(lVarD);
                            }
                            this.f33819f.remove(str);
                        } else {
                            k.g(str);
                            p194o3.c cVar2 = this.f33818e;
                            if (cVar2 != null) {
                                cVar2.a(lVarD);
                            }
                            this.f33819f.add(str);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                lVarD.b();
                return aVarF;
            } catch (IOException e10) {
                this.f33825l.a(p194o3.a.EnumC0603a.GENERIC_IO, f33811r, "getResource", e10);
                lVarD.h(e10);
                p194o3.c cVar3 = this.f33818e;
                if (cVar3 != null) {
                    cVar3.c(lVarD);
                }
                lVarD.b();
                return null;
            }
        } catch (Throwable th2) {
            lVarD.b();
            throw th2;
        }
    }

    @Override // p207p3.k
    public boolean f(p194o3.d dVar) throws Throwable {
        String str;
        IOException e10;
        String str2 = null;
        try {
            try {
                synchronized (this.f33829p) {
                    try {
                        List listB = e.b(dVar);
                        int i10 = 0;
                        while (i10 < listB.size()) {
                            String str3 = (String) listB.get(i10);
                            if (this.f33823j.c(str3, dVar)) {
                                this.f33819f.add(str3);
                                return true;
                            }
                            i10++;
                            str2 = str3;
                        }
                        return false;
                    } catch (Throwable th) {
                        str = str2;
                        th = th;
                        try {
                            throw th;
                        } catch (IOException e11) {
                            e10 = e11;
                            l lVarH = l.a().d(dVar).j(str).h(e10);
                            p194o3.c cVar = this.f33818e;
                            if (cVar != null) {
                                cVar.c(lVarH);
                            }
                            lVarH.b();
                            return false;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e12) {
            str = null;
            e10 = e12;
        }
    }

    @Override // p207p3.k
    public p181n3.a g(p194o3.d dVar, j jVar) {
        String strA;
        l lVarD = l.a().d(dVar);
        p194o3.c cVar = this.f33818e;
        if (cVar != null) {
            cVar.f(lVarD);
        }
        synchronized (this.f33829p) {
            strA = e.a(dVar);
        }
        lVarD.j(strA);
        try {
            try {
                f.b bVarR = r(strA, dVar);
                try {
                    bVarR.b(jVar, dVar);
                    p181n3.a aVarL = l(bVarR, dVar, strA);
                    lVarD.i(aVarL.size()).f(this.f33827n.b());
                    p194o3.c cVar2 = this.f33818e;
                    if (cVar2 != null) {
                        cVar2.b(lVarD);
                    }
                    if (!bVarR.e()) {
                        p298w3.a.i(f33811r, "Failed to delete temp file");
                    }
                    lVarD.b();
                    return aVarL;
                } catch (Throwable th) {
                    if (!bVarR.e()) {
                        p298w3.a.i(f33811r, "Failed to delete temp file");
                    }
                    throw th;
                }
            } catch (IOException e10) {
                lVarD.h(e10);
                p194o3.c cVar3 = this.f33818e;
                if (cVar3 != null) {
                    cVar3.d(lVarD);
                }
                p298w3.a.j(f33811r, "Failed inserting a file into the cache", e10);
                throw e10;
            }
        } catch (Throwable th2) {
            lVarD.b();
            throw th2;
        }
    }
}
