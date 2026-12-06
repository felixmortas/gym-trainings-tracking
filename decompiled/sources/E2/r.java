package E2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f1945e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final n f1946f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f1947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f1948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f1949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final L.e f1950d;

    private static class a implements n {
        a() {
        }

        @Override // E2.n
        public boolean a(Object obj) {
            return false;
        }

        @Override // E2.n
        public n.a b(Object obj, int i10, int i11, p323y2.i iVar) {
            return null;
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f1951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class f1952b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final o f1953c;

        public b(Class cls, Class cls2, o oVar) {
            this.f1951a = cls;
            this.f1952b = cls2;
            this.f1953c = oVar;
        }

        public boolean a(Class cls) {
            return this.f1951a.isAssignableFrom(cls);
        }

        public boolean b(Class cls, Class cls2) {
            return a(cls) && this.f1952b.isAssignableFrom(cls2);
        }
    }

    static class c {
        c() {
        }

        public q a(List list, L.e eVar) {
            return new q(list, eVar);
        }
    }

    public r(L.e eVar) {
        this(eVar, f1945e);
    }

    private void a(Class cls, Class cls2, o oVar, boolean z10) {
        b bVar = new b(cls, cls2, oVar);
        List list = this.f1947a;
        list.add(z10 ? list.size() : 0, bVar);
    }

    private n c(b bVar) {
        return (n) S2.k.d(bVar.f1953c.e(this));
    }

    private static n f() {
        return f1946f;
    }

    private o h(b bVar) {
        return bVar.f1953c;
    }

    synchronized void b(Class cls, Class cls2, o oVar) {
        a(cls, cls2, oVar, true);
    }

    public synchronized n d(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z10 = false;
            for (b bVar : this.f1947a) {
                if (this.f1949c.contains(bVar)) {
                    z10 = true;
                } else if (bVar.b(cls, cls2)) {
                    this.f1949c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f1949c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f1948b.a(arrayList, this.f1950d);
            }
            if (arrayList.size() == 1) {
                return (n) arrayList.get(0);
            }
            if (!z10) {
                throw new com.bumptech.glide.j.c(cls, cls2);
            }
            return f();
        } catch (Throwable th) {
            this.f1949c.clear();
            throw th;
        }
    }

    synchronized List e(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b bVar : this.f1947a) {
                if (!this.f1949c.contains(bVar) && bVar.a(cls)) {
                    this.f1949c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f1949c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.f1949c.clear();
            throw th;
        }
        return arrayList;
    }

    synchronized List g(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b bVar : this.f1947a) {
            if (!arrayList.contains(bVar.f1952b) && bVar.a(cls)) {
                arrayList.add(bVar.f1952b);
            }
        }
        return arrayList;
    }

    synchronized List i(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f1947a.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.b(cls, cls2)) {
                it.remove();
                arrayList.add(h(bVar));
            }
        }
        return arrayList;
    }

    synchronized List j(Class cls, Class cls2, o oVar) {
        List listI;
        listI = i(cls, cls2);
        b(cls, cls2, oVar);
        return listI;
    }

    r(L.e eVar, c cVar) {
        this.f1947a = new ArrayList();
        this.f1949c = new HashSet();
        this.f1950d = eVar;
        this.f1948b = cVar;
    }
}
