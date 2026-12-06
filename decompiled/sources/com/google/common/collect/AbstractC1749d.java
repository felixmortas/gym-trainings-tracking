package com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: com.google.common.collect.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1749d extends AbstractC1751f implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient Map f23135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient int f23136f;

    /* JADX INFO: renamed from: com.google.common.collect.d$a */
    class a extends AbstractC0379d {
        a() {
            super();
        }

        @Override // com.google.common.collect.AbstractC1749d.AbstractC0379d
        Object b(Object obj, Object obj2) {
            return obj2;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.d$b */
    class b extends AbstractC0379d {
        b() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractC1749d.AbstractC0379d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry b(Object obj, Object obj2) {
            return H.d(obj, obj2);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.d$c */
    private class c extends H.f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final transient Map f23139c;

        /* JADX INFO: renamed from: com.google.common.collect.d$c$a */
        class a extends H.c {
            a() {
            }

            @Override // com.google.common.collect.H.c
            Map b() {
                return c.this;
            }

            @Override // com.google.common.collect.H.c, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return AbstractC1757l.c(c.this.f23139c.entrySet(), obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return c.this.new b();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                AbstractC1749d.this.y(entry.getKey());
                return true;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.d$c$b */
        class b implements Iterator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Iterator f23142a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Collection f23143b;

            b() {
                this.f23142a = c.this.f23139c.entrySet().iterator();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                Map.Entry entry = (Map.Entry) this.f23142a.next();
                this.f23143b = (Collection) entry.getValue();
                return c.this.e(entry);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f23142a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                K6.m.q(this.f23143b != null, "no calls to next() since the last call to remove()");
                this.f23142a.remove();
                AbstractC1749d.q(AbstractC1749d.this, this.f23143b.size());
                this.f23143b.clear();
                this.f23143b = null;
            }
        }

        c(Map map) {
            this.f23139c = map;
        }

        @Override // com.google.common.collect.H.f
        protected Set a() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Collection get(Object obj) {
            Collection collection = (Collection) H.i(this.f23139c, obj);
            if (collection == null) {
                return null;
            }
            return AbstractC1749d.this.B(obj, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f23139c == AbstractC1749d.this.f23135e) {
                AbstractC1749d.this.clear();
            } else {
                D.c(new b());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return H.h(this.f23139c, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Collection remove(Object obj) {
            Collection collection = (Collection) this.f23139c.remove(obj);
            if (collection == null) {
                return null;
            }
            Collection collectionT = AbstractC1749d.this.t();
            collectionT.addAll(collection);
            AbstractC1749d.q(AbstractC1749d.this, collection.size());
            collection.clear();
            return collectionT;
        }

        Map.Entry e(Map.Entry entry) {
            Object key = entry.getKey();
            return H.d(key, AbstractC1749d.this.B(key, (Collection) entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object obj) {
            return this == obj || this.f23139c.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f23139c.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return AbstractC1749d.this.i();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f23139c.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f23139c.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.d$d, reason: collision with other inner class name */
    private abstract class AbstractC0379d implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator f23145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f23146b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Collection f23147c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Iterator f23148d = D.h();

        AbstractC0379d() {
            this.f23145a = AbstractC1749d.this.f23135e.entrySet().iterator();
        }

        abstract Object b(Object obj, Object obj2);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f23145a.hasNext() || this.f23148d.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f23148d.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f23145a.next();
                this.f23146b = entry.getKey();
                Collection collection = (Collection) entry.getValue();
                this.f23147c = collection;
                this.f23148d = collection.iterator();
            }
            return b(M.a(this.f23146b), this.f23148d.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f23148d.remove();
            Collection collection = this.f23147c;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.f23145a.remove();
            }
            AbstractC1749d.o(AbstractC1749d.this);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.d$e */
    private class e extends H.d {

        /* JADX INFO: renamed from: com.google.common.collect.d$e$a */
        class a implements Iterator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Map.Entry f23151a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Iterator f23152b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ e f23153c;

            a(e eVar, Iterator it) {
                this.f23152b = it;
                this.f23153c = eVar;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f23152b.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                Map.Entry entry = (Map.Entry) this.f23152b.next();
                this.f23151a = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                K6.m.q(this.f23151a != null, "no calls to next() since the last call to remove()");
                Collection collection = (Collection) this.f23151a.getValue();
                this.f23152b.remove();
                AbstractC1749d.q(AbstractC1749d.this, collection.size());
                collection.clear();
                this.f23151a = null;
            }
        }

        e(Map map) {
            super(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            D.c(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return b().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return this == obj || b().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return b().keySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a(this, b().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int size;
            Collection collection = (Collection) b().remove(obj);
            if (collection != null) {
                size = collection.size();
                collection.clear();
                AbstractC1749d.q(AbstractC1749d.this, size);
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.d$f */
    private final class f extends i implements NavigableMap {
        f(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableMap
        public Map.Entry ceilingEntry(Object obj) {
            Map.Entry entryCeilingEntry = h().ceilingEntry(obj);
            if (entryCeilingEntry == null) {
                return null;
            }
            return e(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object obj) {
            return h().ceilingKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap descendingMap() {
            return AbstractC1749d.this.new f(h().descendingMap());
        }

        @Override // java.util.NavigableMap
        public Map.Entry firstEntry() {
            Map.Entry entryFirstEntry = h().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return e(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry floorEntry(Object obj) {
            Map.Entry entryFloorEntry = h().floorEntry(obj);
            if (entryFloorEntry == null) {
                return null;
            }
            return e(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object obj) {
            return h().floorKey(obj);
        }

        @Override // java.util.NavigableMap
        public Map.Entry higherEntry(Object obj) {
            Map.Entry entryHigherEntry = h().higherEntry(obj);
            if (entryHigherEntry == null) {
                return null;
            }
            return e(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object obj) {
            return h().higherKey(obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractC1749d.i
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public NavigableSet f() {
            return AbstractC1749d.this.new g(h());
        }

        @Override // com.google.common.collect.AbstractC1749d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // com.google.common.collect.AbstractC1749d.i, com.google.common.collect.AbstractC1749d.c, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet keySet() {
            return (NavigableSet) super.keySet();
        }

        Map.Entry l(Iterator it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Collection collectionT = AbstractC1749d.this.t();
            collectionT.addAll((Collection) entry.getValue());
            it.remove();
            return H.d(entry.getKey(), AbstractC1749d.this.A(collectionT));
        }

        @Override // java.util.NavigableMap
        public Map.Entry lastEntry() {
            Map.Entry entryLastEntry = h().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return e(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry lowerEntry(Object obj) {
            Map.Entry entryLowerEntry = h().lowerEntry(obj);
            if (entryLowerEntry == null) {
                return null;
            }
            return e(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object obj) {
            return h().lowerKey(obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractC1749d.i
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public NavigableMap h() {
            return (NavigableMap) super.h();
        }

        @Override // com.google.common.collect.AbstractC1749d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public NavigableMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            return g();
        }

        @Override // com.google.common.collect.AbstractC1749d.i, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public NavigableMap tailMap(Object obj) {
            return tailMap(obj, true);
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollFirstEntry() {
            return l(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollLastEntry() {
            return l(descendingMap().entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object obj, boolean z10) {
            return AbstractC1749d.this.new f(h().headMap(obj, z10));
        }

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object obj, boolean z10, Object obj2, boolean z11) {
            return AbstractC1749d.this.new f(h().subMap(obj, z10, obj2, z11));
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object obj, boolean z10) {
            return AbstractC1749d.this.new f(h().tailMap(obj, z10));
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.d$g */
    private final class g extends j implements NavigableSet {
        g(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return c().ceilingKey(obj);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return AbstractC1749d.this.new g(c().descendingMap());
        }

        @Override // com.google.common.collect.AbstractC1749d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public NavigableSet headSet(Object obj) {
            return headSet(obj, false);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractC1749d.j
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public NavigableMap c() {
            return (NavigableMap) super.c();
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return c().floorKey(obj);
        }

        @Override // com.google.common.collect.AbstractC1749d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public NavigableSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // com.google.common.collect.AbstractC1749d.j, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public NavigableSet tailSet(Object obj) {
            return tailSet(obj, true);
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return c().higherKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return c().lowerKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return D.p(iterator());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return D.p(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z10) {
            return AbstractC1749d.this.new g(c().headMap(obj, z10));
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z10, Object obj2, boolean z11) {
            return AbstractC1749d.this.new g(c().subMap(obj, z10, obj2, z11));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z10) {
            return AbstractC1749d.this.new g(c().tailMap(obj, z10));
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.d$h */
    private class h extends l implements RandomAccess {
        h(Object obj, List list, k kVar) {
            super(obj, list, kVar);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.d$i */
    private class i extends c implements SortedMap {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        SortedSet f23157e;

        i(SortedMap sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return h().comparator();
        }

        SortedSet f() {
            return AbstractC1749d.this.new j(h());
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return h().firstKey();
        }

        @Override // com.google.common.collect.AbstractC1749d.c, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: g */
        public SortedSet keySet() {
            SortedSet sortedSet = this.f23157e;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet sortedSetF = f();
            this.f23157e = sortedSetF;
            return sortedSetF;
        }

        SortedMap h() {
            return (SortedMap) this.f23139c;
        }

        public SortedMap headMap(Object obj) {
            return AbstractC1749d.this.new i(h().headMap(obj));
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return h().lastKey();
        }

        public SortedMap subMap(Object obj, Object obj2) {
            return AbstractC1749d.this.new i(h().subMap(obj, obj2));
        }

        public SortedMap tailMap(Object obj) {
            return AbstractC1749d.this.new i(h().tailMap(obj));
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.d$j */
    private class j extends e implements SortedSet {
        j(SortedMap sortedMap) {
            super(sortedMap);
        }

        SortedMap c() {
            return (SortedMap) super.b();
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return c().comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return c().firstKey();
        }

        public SortedSet headSet(Object obj) {
            return AbstractC1749d.this.new j(c().headMap(obj));
        }

        @Override // java.util.SortedSet
        public Object last() {
            return c().lastKey();
        }

        public SortedSet subSet(Object obj, Object obj2) {
            return AbstractC1749d.this.new j(c().subMap(obj, obj2));
        }

        public SortedSet tailSet(Object obj) {
            return AbstractC1749d.this.new j(c().tailMap(obj));
        }
    }

    protected AbstractC1749d(Map map) {
        K6.m.d(map.isEmpty());
        this.f23135e = map;
    }

    static /* synthetic */ int n(AbstractC1749d abstractC1749d) {
        int i10 = abstractC1749d.f23136f;
        abstractC1749d.f23136f = i10 + 1;
        return i10;
    }

    static /* synthetic */ int o(AbstractC1749d abstractC1749d) {
        int i10 = abstractC1749d.f23136f;
        abstractC1749d.f23136f = i10 - 1;
        return i10;
    }

    static /* synthetic */ int p(AbstractC1749d abstractC1749d, int i10) {
        int i11 = abstractC1749d.f23136f + i10;
        abstractC1749d.f23136f = i11;
        return i11;
    }

    static /* synthetic */ int q(AbstractC1749d abstractC1749d, int i10) {
        int i11 = abstractC1749d.f23136f - i10;
        abstractC1749d.f23136f = i11;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Iterator x(Collection collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(Object obj) {
        Collection collection = (Collection) H.j(this.f23135e, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f23136f -= size;
        }
    }

    abstract Collection A(Collection collection);

    abstract Collection B(Object obj, Collection collection);

    final List C(Object obj, List list, k kVar) {
        return list instanceof RandomAccess ? new h(obj, list, kVar) : new l(obj, list, kVar);
    }

    @Override // com.google.common.collect.AbstractC1751f, com.google.common.collect.I
    public Collection a() {
        return super.a();
    }

    @Override // com.google.common.collect.I
    public void clear() {
        Iterator it = this.f23135e.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.f23135e.clear();
        this.f23136f = 0;
    }

    @Override // com.google.common.collect.AbstractC1751f
    Map d() {
        return new c(this.f23135e);
    }

    @Override // com.google.common.collect.AbstractC1751f
    Collection e() {
        return new AbstractC1751f.a();
    }

    @Override // com.google.common.collect.AbstractC1751f
    Set f() {
        return new e(this.f23135e);
    }

    @Override // com.google.common.collect.AbstractC1751f
    Collection g() {
        return new AbstractC1751f.b();
    }

    @Override // com.google.common.collect.I
    public Collection get(Object obj) {
        Collection collectionU = (Collection) this.f23135e.get(obj);
        if (collectionU == null) {
            collectionU = u(obj);
        }
        return B(obj, collectionU);
    }

    @Override // com.google.common.collect.AbstractC1751f
    Iterator h() {
        return new b();
    }

    @Override // com.google.common.collect.AbstractC1751f
    Iterator k() {
        return new a();
    }

    @Override // com.google.common.collect.I
    public boolean put(Object obj, Object obj2) {
        Collection collection = (Collection) this.f23135e.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f23136f++;
            return true;
        }
        Collection collectionU = u(obj);
        if (!collectionU.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f23136f++;
        this.f23135e.put(obj, collectionU);
        return true;
    }

    Map s() {
        return this.f23135e;
    }

    @Override // com.google.common.collect.I
    public int size() {
        return this.f23136f;
    }

    abstract Collection t();

    Collection u(Object obj) {
        return t();
    }

    final Map v() {
        Map map = this.f23135e;
        if (map instanceof NavigableMap) {
            return new f((NavigableMap) this.f23135e);
        }
        return map instanceof SortedMap ? new i((SortedMap) this.f23135e) : new c(this.f23135e);
    }

    @Override // com.google.common.collect.AbstractC1751f, com.google.common.collect.I
    public Collection values() {
        return super.values();
    }

    final Set w() {
        Map map = this.f23135e;
        if (map instanceof NavigableMap) {
            return new g((NavigableMap) this.f23135e);
        }
        return map instanceof SortedMap ? new j((SortedMap) this.f23135e) : new e(this.f23135e);
    }

    final void z(Map map) {
        this.f23135e = map;
        this.f23136f = 0;
        for (Collection collection : map.values()) {
            K6.m.d(!collection.isEmpty());
            this.f23136f += collection.size();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.d$k */
    class k extends AbstractCollection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f23160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Collection f23161b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final k f23162c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Collection f23163d;

        k(Object obj, Collection collection, k kVar) {
            this.f23160a = obj;
            this.f23161b = collection;
            this.f23162c = kVar;
            this.f23163d = kVar == null ? null : kVar.e();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(Object obj) {
            g();
            boolean zIsEmpty = this.f23161b.isEmpty();
            boolean zAdd = this.f23161b.add(obj);
            if (zAdd) {
                AbstractC1749d.n(AbstractC1749d.this);
                if (zIsEmpty) {
                    b();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.f23161b.addAll(collection);
            if (zAddAll) {
                AbstractC1749d.p(AbstractC1749d.this, this.f23161b.size() - size);
                if (size == 0) {
                    b();
                }
            }
            return zAddAll;
        }

        void b() {
            k kVar = this.f23162c;
            if (kVar != null) {
                kVar.b();
            } else {
                AbstractC1749d.this.f23135e.put(this.f23160a, this.f23161b);
            }
        }

        k c() {
            return this.f23162c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f23161b.clear();
            AbstractC1749d.q(AbstractC1749d.this, size);
            h();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            g();
            return this.f23161b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection collection) {
            g();
            return this.f23161b.containsAll(collection);
        }

        Collection e() {
            return this.f23161b;
        }

        @Override // java.util.Collection
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            g();
            return this.f23161b.equals(obj);
        }

        Object f() {
            return this.f23160a;
        }

        void g() {
            Collection collection;
            k kVar = this.f23162c;
            if (kVar != null) {
                kVar.g();
                if (this.f23162c.e() != this.f23163d) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.f23161b.isEmpty() || (collection = (Collection) AbstractC1749d.this.f23135e.get(this.f23160a)) == null) {
                    return;
                }
                this.f23161b = collection;
            }
        }

        void h() {
            k kVar = this.f23162c;
            if (kVar != null) {
                kVar.h();
            } else if (this.f23161b.isEmpty()) {
                AbstractC1749d.this.f23135e.remove(this.f23160a);
            }
        }

        @Override // java.util.Collection
        public int hashCode() {
            g();
            return this.f23161b.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            g();
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            g();
            boolean zRemove = this.f23161b.remove(obj);
            if (zRemove) {
                AbstractC1749d.o(AbstractC1749d.this);
                h();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.f23161b.removeAll(collection);
            if (zRemoveAll) {
                AbstractC1749d.p(AbstractC1749d.this, this.f23161b.size() - size);
                h();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            K6.m.j(collection);
            int size = size();
            boolean zRetainAll = this.f23161b.retainAll(collection);
            if (zRetainAll) {
                AbstractC1749d.p(AbstractC1749d.this, this.f23161b.size() - size);
                h();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            g();
            return this.f23161b.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            g();
            return this.f23161b.toString();
        }

        /* JADX INFO: renamed from: com.google.common.collect.d$k$a */
        class a implements Iterator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Iterator f23165a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final Collection f23166b;

            a() {
                Collection collection = k.this.f23161b;
                this.f23166b = collection;
                this.f23165a = AbstractC1749d.x(collection);
            }

            Iterator b() {
                d();
                return this.f23165a;
            }

            void d() {
                k.this.g();
                if (k.this.f23161b != this.f23166b) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                d();
                return this.f23165a.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                d();
                return this.f23165a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f23165a.remove();
                AbstractC1749d.o(AbstractC1749d.this);
                k.this.h();
            }

            a(Iterator it) {
                this.f23166b = k.this.f23161b;
                this.f23165a = it;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.d$l */
    class l extends k implements List {

        /* JADX INFO: renamed from: com.google.common.collect.d$l$a */
        private class a extends k.a implements ListIterator {
            a() {
                super();
            }

            private ListIterator e() {
                return (ListIterator) b();
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                boolean zIsEmpty = l.this.isEmpty();
                e().add(obj);
                AbstractC1749d.n(AbstractC1749d.this);
                if (zIsEmpty) {
                    l.this.b();
                }
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return e().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return e().nextIndex();
            }

            @Override // java.util.ListIterator
            public Object previous() {
                return e().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return e().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                e().set(obj);
            }

            public a(int i10) {
                super(l.this.i().listIterator(i10));
            }
        }

        l(Object obj, List list, k kVar) {
            super(obj, list, kVar);
        }

        @Override // java.util.List
        public void add(int i10, Object obj) {
            g();
            boolean zIsEmpty = e().isEmpty();
            i().add(i10, obj);
            AbstractC1749d.n(AbstractC1749d.this);
            if (zIsEmpty) {
                b();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i10, Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = i().addAll(i10, collection);
            if (zAddAll) {
                AbstractC1749d.p(AbstractC1749d.this, e().size() - size);
                if (size == 0) {
                    b();
                }
            }
            return zAddAll;
        }

        @Override // java.util.List
        public Object get(int i10) {
            g();
            return i().get(i10);
        }

        List i() {
            return (List) e();
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            g();
            return i().indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            g();
            return i().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            g();
            return new a();
        }

        @Override // java.util.List
        public Object remove(int i10) {
            g();
            Object objRemove = i().remove(i10);
            AbstractC1749d.o(AbstractC1749d.this);
            h();
            return objRemove;
        }

        @Override // java.util.List
        public Object set(int i10, Object obj) {
            g();
            return i().set(i10, obj);
        }

        @Override // java.util.List
        public List subList(int i10, int i11) {
            g();
            return AbstractC1749d.this.C(f(), i().subList(i10, i11), c() == null ? this : c());
        }

        @Override // java.util.List
        public ListIterator listIterator(int i10) {
            g();
            return new a(i10);
        }
    }
}
