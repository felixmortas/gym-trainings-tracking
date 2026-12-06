package androidx.datastore.preferences.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
abstract class b0 extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f13240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f13241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f13242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f13243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile g f13244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f13245f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile c f13246g;

    class a extends b0 {
        a(int i10) {
            super(i10, null);
        }

        @Override // androidx.datastore.preferences.protobuf.b0
        public void p() {
            if (!o()) {
                if (k() > 0) {
                    android.support.v4.media.session.b.a(j(0).getKey());
                    throw null;
                }
                Iterator it = m().iterator();
                if (it.hasNext()) {
                    android.support.v4.media.session.b.a(((Map.Entry) it.next()).getKey());
                    throw null;
                }
            }
            super.p();
        }
    }

    private class c extends g {
        private c() {
            super(b0.this, null);
        }

        @Override // androidx.datastore.preferences.protobuf.b0.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new b(b0.this, null);
        }

        /* synthetic */ c(b0 b0Var, a aVar) {
            this();
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Iterator f13251a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable f13252b = new b();

        class a implements Iterator {
            a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        class b implements Iterable {
            b() {
            }

            @Override // java.lang.Iterable
            public Iterator iterator() {
                return d.f13251a;
            }
        }

        static Iterable b() {
            return f13252b;
        }
    }

    private class e implements Map.Entry, Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Comparable f13253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f13254b;

        e(b0 b0Var, Map.Entry entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        private boolean b(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(e eVar) {
            return getKey().compareTo(eVar.getKey());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Comparable getKey() {
            return this.f13253a;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return b(this.f13253a, entry.getKey()) && b(this.f13254b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f13254b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.f13253a;
            int iHashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.f13254b;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            b0.this.g();
            Object obj2 = this.f13254b;
            this.f13254b = obj;
            return obj2;
        }

        public String toString() {
            return this.f13253a + com.amazon.a.a.o.b.f.f17905b + this.f13254b;
        }

        e(Comparable comparable, Object obj) {
            this.f13253a = comparable;
            this.f13254b = obj;
        }
    }

    private class g extends AbstractSet {
        private g() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry entry) {
            if (contains(entry)) {
                return false;
            }
            b0.this.put((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            b0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = b0.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new f(b0.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            b0.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return b0.this.size();
        }

        /* synthetic */ g(b0 b0Var, a aVar) {
            this();
        }
    }

    /* synthetic */ b0(int i10, a aVar) {
        this(i10);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    private int f(Comparable comparable) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int size = this.f13241b.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = comparable.compareTo(((e) this.f13241b.get(i12)).getKey());
                if (iCompareTo < 0) {
                    i13 = i12 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i12;
                    }
                    i10 = i12 + 1;
                }
            }
            i11 = i10 + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((e) this.f13241b.get(i13)).getKey());
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = comparable.compareTo(((e) this.f13241b.get(i12)).getKey());
                    if (iCompareTo < 0) {
                        i13 = i12 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i12;
                        }
                        i10 = i12 + 1;
                    }
                }
                i11 = i10 + 1;
            }
        }
        return -i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f13243d) {
            throw new UnsupportedOperationException();
        }
    }

    private void i() {
        g();
        if (!this.f13241b.isEmpty() || (this.f13241b instanceof ArrayList)) {
            return;
        }
        this.f13241b = new ArrayList(this.f13240a);
    }

    private SortedMap n() {
        g();
        if (this.f13242c.isEmpty() && !(this.f13242c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f13242c = treeMap;
            this.f13245f = treeMap.descendingMap();
        }
        return (SortedMap) this.f13242c;
    }

    static b0 q(int i10) {
        return new a(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object t(int i10) {
        g();
        Object value = ((e) this.f13241b.remove(i10)).getValue();
        if (!this.f13242c.isEmpty()) {
            Iterator it = n().entrySet().iterator();
            this.f13241b.add(new e(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        g();
        if (!this.f13241b.isEmpty()) {
            this.f13241b.clear();
        }
        if (this.f13242c.isEmpty()) {
            return;
        }
        this.f13242c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return f(comparable) >= 0 || this.f13242c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f13244e == null) {
            this.f13244e = new g(this, null);
        }
        return this.f13244e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return super.equals(obj);
        }
        b0 b0Var = (b0) obj;
        int size = size();
        if (size != b0Var.size()) {
            return false;
        }
        int iK = k();
        if (iK != b0Var.k()) {
            return entrySet().equals(b0Var.entrySet());
        }
        for (int i10 = 0; i10 < iK; i10++) {
            if (!j(i10).equals(b0Var.j(i10))) {
                return false;
            }
        }
        if (iK != size) {
            return this.f13242c.equals(b0Var.f13242c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        return iF >= 0 ? ((e) this.f13241b.get(iF)).getValue() : this.f13242c.get(comparable);
    }

    Set h() {
        if (this.f13246g == null) {
            this.f13246g = new c(this, null);
        }
        return this.f13246g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iK = k();
        int iHashCode = 0;
        for (int i10 = 0; i10 < iK; i10++) {
            iHashCode += ((e) this.f13241b.get(i10)).hashCode();
        }
        return l() > 0 ? iHashCode + this.f13242c.hashCode() : iHashCode;
    }

    public Map.Entry j(int i10) {
        return (Map.Entry) this.f13241b.get(i10);
    }

    public int k() {
        return this.f13241b.size();
    }

    public int l() {
        return this.f13242c.size();
    }

    public Iterable m() {
        return this.f13242c.isEmpty() ? d.b() : this.f13242c.entrySet();
    }

    public boolean o() {
        return this.f13243d;
    }

    public void p() {
        if (this.f13243d) {
            return;
        }
        this.f13242c = this.f13242c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f13242c);
        this.f13245f = this.f13245f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f13245f);
        this.f13243d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Object put(Comparable comparable, Object obj) {
        g();
        int iF = f(comparable);
        if (iF >= 0) {
            return ((e) this.f13241b.get(iF)).setValue(obj);
        }
        i();
        int i10 = -(iF + 1);
        if (i10 >= this.f13240a) {
            return n().put(comparable, obj);
        }
        int size = this.f13241b.size();
        int i11 = this.f13240a;
        if (size == i11) {
            e eVar = (e) this.f13241b.remove(i11 - 1);
            n().put(eVar.getKey(), eVar.getValue());
        }
        this.f13241b.add(i10, new e(comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        if (iF >= 0) {
            return t(iF);
        }
        if (this.f13242c.isEmpty()) {
            return null;
        }
        return this.f13242c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f13241b.size() + this.f13242c.size();
    }

    private class b implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f13247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator f13248b;

        private b() {
            this.f13247a = b0.this.f13241b.size();
        }

        private Iterator b() {
            if (this.f13248b == null) {
                this.f13248b = b0.this.f13245f.entrySet().iterator();
            }
            return this.f13248b;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (b().hasNext()) {
                return (Map.Entry) b().next();
            }
            List list = b0.this.f13241b;
            int i10 = this.f13247a - 1;
            this.f13247a = i10;
            return (Map.Entry) list.get(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.f13247a;
            return (i10 > 0 && i10 <= b0.this.f13241b.size()) || b().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* synthetic */ b(b0 b0Var, a aVar) {
            this();
        }
    }

    private class f implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f13256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f13257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator f13258c;

        private f() {
            this.f13256a = -1;
        }

        private Iterator b() {
            if (this.f13258c == null) {
                this.f13258c = b0.this.f13242c.entrySet().iterator();
            }
            return this.f13258c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            this.f13257b = true;
            int i10 = this.f13256a + 1;
            this.f13256a = i10;
            return i10 < b0.this.f13241b.size() ? (Map.Entry) b0.this.f13241b.get(this.f13256a) : (Map.Entry) b().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f13256a + 1 < b0.this.f13241b.size() || (!b0.this.f13242c.isEmpty() && b().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f13257b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f13257b = false;
            b0.this.g();
            if (this.f13256a >= b0.this.f13241b.size()) {
                b().remove();
                return;
            }
            b0 b0Var = b0.this;
            int i10 = this.f13256a;
            this.f13256a = i10 - 1;
            b0Var.t(i10);
        }

        /* synthetic */ f(b0 b0Var, a aVar) {
            this();
        }
    }

    private b0(int i10) {
        this.f13240a = i10;
        this.f13241b = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        this.f13242c = map;
        this.f13245f = map;
    }
}
