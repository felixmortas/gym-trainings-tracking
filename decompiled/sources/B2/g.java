package B2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f681a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f682b = new HashMap();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f684b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a f685c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a f686d;

        a() {
            this(null);
        }

        public void a(Object obj) {
            if (this.f684b == null) {
                this.f684b = new ArrayList();
            }
            this.f684b.add(obj);
        }

        public Object b() {
            int iC = c();
            if (iC > 0) {
                return this.f684b.remove(iC - 1);
            }
            return null;
        }

        public int c() {
            List list = this.f684b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        a(Object obj) {
            this.f686d = this;
            this.f685c = this;
            this.f683a = obj;
        }
    }

    g() {
    }

    private void b(a aVar) {
        e(aVar);
        a aVar2 = this.f681a;
        aVar.f686d = aVar2;
        aVar.f685c = aVar2.f685c;
        g(aVar);
    }

    private void c(a aVar) {
        e(aVar);
        a aVar2 = this.f681a;
        aVar.f686d = aVar2.f686d;
        aVar.f685c = aVar2;
        g(aVar);
    }

    private static void e(a aVar) {
        a aVar2 = aVar.f686d;
        aVar2.f685c = aVar.f685c;
        aVar.f685c.f686d = aVar2;
    }

    private static void g(a aVar) {
        aVar.f685c.f686d = aVar;
        aVar.f686d.f685c = aVar;
    }

    public Object a(l lVar) {
        a aVar = (a) this.f682b.get(lVar);
        if (aVar == null) {
            aVar = new a(lVar);
            this.f682b.put(lVar, aVar);
        } else {
            lVar.a();
        }
        b(aVar);
        return aVar.b();
    }

    public void d(l lVar, Object obj) {
        a aVar = (a) this.f682b.get(lVar);
        if (aVar == null) {
            aVar = new a(lVar);
            c(aVar);
            this.f682b.put(lVar, aVar);
        } else {
            lVar.a();
        }
        aVar.a(obj);
    }

    public Object f() {
        for (a aVar = this.f681a.f686d; !aVar.equals(this.f681a); aVar = aVar.f686d) {
            Object objB = aVar.b();
            if (objB != null) {
                return objB;
            }
            e(aVar);
            this.f682b.remove(aVar.f683a);
            ((l) aVar.f683a).a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f681a.f685c;
        boolean z10 = false;
        while (!aVar.equals(this.f681a)) {
            sb2.append('{');
            sb2.append(aVar.f683a);
            sb2.append(':');
            sb2.append(aVar.c());
            sb2.append("}, ");
            aVar = aVar.f685c;
            z10 = true;
        }
        if (z10) {
            sb2.delete(sb2.length() - 2, sb2.length());
        }
        sb2.append(" )");
        return sb2.toString();
    }
}
