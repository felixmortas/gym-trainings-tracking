package E2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f1932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f1933b;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f1934a = new HashMap();

        /* JADX INFO: renamed from: E2.p$a$a, reason: collision with other inner class name */
        private static class C0039a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final List f1935a;

            public C0039a(List list) {
                this.f1935a = list;
            }
        }

        a() {
        }

        public void a() {
            this.f1934a.clear();
        }

        public List b(Class cls) {
            C0039a c0039a = (C0039a) this.f1934a.get(cls);
            if (c0039a == null) {
                return null;
            }
            return c0039a.f1935a;
        }

        public void c(Class cls, List list) {
            if (((C0039a) this.f1934a.put(cls, new C0039a(list))) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public p(L.e eVar) {
        this(new r(eVar));
    }

    private static Class b(Object obj) {
        return obj.getClass();
    }

    private synchronized List e(Class cls) {
        List listB;
        listB = this.f1933b.b(cls);
        if (listB == null) {
            listB = Collections.unmodifiableList(this.f1932a.e(cls));
            this.f1933b.c(cls, listB);
        }
        return listB;
    }

    private void g(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((o) it.next()).d();
        }
    }

    public synchronized void a(Class cls, Class cls2, o oVar) {
        this.f1932a.b(cls, cls2, oVar);
        this.f1933b.a();
    }

    public synchronized List c(Class cls) {
        return this.f1932a.g(cls);
    }

    public List d(Object obj) {
        List listE = e(b(obj));
        if (listE.isEmpty()) {
            throw new com.bumptech.glide.j.c(obj);
        }
        int size = listE.size();
        List arrayList = Collections.EMPTY_LIST;
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            n nVar = (n) listE.get(i10);
            if (nVar.a(obj)) {
                if (z10) {
                    arrayList = new ArrayList(size - i10);
                    z10 = false;
                }
                arrayList.add(nVar);
            }
        }
        if (arrayList.isEmpty()) {
            throw new com.bumptech.glide.j.c(obj, listE);
        }
        return arrayList;
    }

    public synchronized void f(Class cls, Class cls2, o oVar) {
        g(this.f1932a.j(cls, cls2, oVar));
        this.f1933b.a();
    }

    private p(r rVar) {
        this.f1933b = new a();
        this.f1932a = rVar;
    }
}
