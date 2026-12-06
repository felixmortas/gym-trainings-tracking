package p177n;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c f32308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f32309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakHashMap f32310c = new WeakHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f32311d = 0;

    static class a extends e {
        a(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // n.b.e
        c d(c cVar) {
            return cVar.f32315d;
        }

        @Override // n.b.e
        c e(c cVar) {
            return cVar.f32314c;
        }
    }

    /* JADX INFO: renamed from: n.b$b, reason: collision with other inner class name */
    private static class C0589b extends e {
        C0589b(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // n.b.e
        c d(c cVar) {
            return cVar.f32314c;
        }

        @Override // n.b.e
        c e(c cVar) {
            return cVar.f32315d;
        }
    }

    static class c implements Map.Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f32312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f32313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c f32314c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        c f32315d;

        c(Object obj, Object obj2) {
            this.f32312a = obj;
            this.f32313b = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f32312a.equals(cVar.f32312a) && this.f32313b.equals(cVar.f32313b);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f32312a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f32313b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f32312a.hashCode() ^ this.f32313b.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f32312a + com.amazon.a.a.o.b.f.f17905b + this.f32313b;
        }
    }

    public class d extends f implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c f32316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f32317b = true;

        d() {
        }

        @Override // n.b.f
        void b(c cVar) {
            c cVar2 = this.f32316a;
            if (cVar == cVar2) {
                c cVar3 = cVar2.f32315d;
                this.f32316a = cVar3;
                this.f32317b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (this.f32317b) {
                this.f32317b = false;
                this.f32316a = b.this.f32308a;
            } else {
                c cVar = this.f32316a;
                this.f32316a = cVar != null ? cVar.f32314c : null;
            }
            return this.f32316a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f32317b) {
                return b.this.f32308a != null;
            }
            c cVar = this.f32316a;
            return (cVar == null || cVar.f32314c == null) ? false : true;
        }
    }

    private static abstract class e extends f implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c f32319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c f32320b;

        e(c cVar, c cVar2) {
            this.f32319a = cVar2;
            this.f32320b = cVar;
        }

        private c g() {
            c cVar = this.f32320b;
            c cVar2 = this.f32319a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return e(cVar);
        }

        @Override // n.b.f
        public void b(c cVar) {
            if (this.f32319a == cVar && cVar == this.f32320b) {
                this.f32320b = null;
                this.f32319a = null;
            }
            c cVar2 = this.f32319a;
            if (cVar2 == cVar) {
                this.f32319a = d(cVar2);
            }
            if (this.f32320b == cVar) {
                this.f32320b = g();
            }
        }

        abstract c d(c cVar);

        abstract c e(c cVar);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            c cVar = this.f32320b;
            this.f32320b = g();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f32320b != null;
        }
    }

    public static abstract class f {
        abstract void b(c cVar);
    }

    public Map.Entry b() {
        return this.f32308a;
    }

    protected c c(Object obj) {
        c cVar = this.f32308a;
        while (cVar != null && !cVar.f32312a.equals(obj)) {
            cVar = cVar.f32314c;
        }
        return cVar;
    }

    public Iterator descendingIterator() {
        C0589b c0589b = new C0589b(this.f32309b, this.f32308a);
        this.f32310c.put(c0589b, Boolean.FALSE);
        return c0589b;
    }

    public d e() {
        d dVar = new d();
        this.f32310c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (size() != bVar.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = bVar.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object next = it2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public Map.Entry f() {
        return this.f32309b;
    }

    c g(Object obj, Object obj2) {
        c cVar = new c(obj, obj2);
        this.f32311d++;
        c cVar2 = this.f32309b;
        if (cVar2 == null) {
            this.f32308a = cVar;
            this.f32309b = cVar;
            return cVar;
        }
        cVar2.f32314c = cVar;
        cVar.f32315d = cVar2;
        this.f32309b = cVar;
        return cVar;
    }

    public Object h(Object obj, Object obj2) {
        c cVarC = c(obj);
        if (cVarC != null) {
            return cVarC.f32313b;
        }
        g(obj, obj2);
        return null;
    }

    public int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((Map.Entry) it.next()).hashCode();
        }
        return iHashCode;
    }

    public Object i(Object obj) {
        c cVarC = c(obj);
        if (cVarC == null) {
            return null;
        }
        this.f32311d--;
        if (!this.f32310c.isEmpty()) {
            Iterator it = this.f32310c.keySet().iterator();
            while (it.hasNext()) {
                ((f) it.next()).b(cVarC);
            }
        }
        c cVar = cVarC.f32315d;
        if (cVar != null) {
            cVar.f32314c = cVarC.f32314c;
        } else {
            this.f32308a = cVarC.f32314c;
        }
        c cVar2 = cVarC.f32314c;
        if (cVar2 != null) {
            cVar2.f32315d = cVar;
        } else {
            this.f32309b = cVar;
        }
        cVarC.f32314c = null;
        cVarC.f32315d = null;
        return cVarC.f32313b;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a(this.f32308a, this.f32309b);
        this.f32310c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public int size() {
        return this.f32311d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            sb2.append(((Map.Entry) it.next()).toString());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
