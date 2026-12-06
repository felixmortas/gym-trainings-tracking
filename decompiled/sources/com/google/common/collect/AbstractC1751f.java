package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1751f implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Collection f23170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient Set f23171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient Collection f23172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient Map f23173d;

    /* JADX INFO: renamed from: com.google.common.collect.f$a */
    class a extends K.b {
        a() {
        }

        @Override // com.google.common.collect.K.b
        I b() {
            return AbstractC1751f.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractC1751f.this.h();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.f$b */
    class b extends AbstractCollection {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractC1751f.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC1751f.this.c(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractC1751f.this.k();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractC1751f.this.size();
        }
    }

    AbstractC1751f() {
    }

    @Override // com.google.common.collect.I
    public Collection a() {
        Collection collection = this.f23170a;
        if (collection != null) {
            return collection;
        }
        Collection collectionE = e();
        this.f23170a = collectionE;
        return collectionE;
    }

    @Override // com.google.common.collect.I
    public Map asMap() {
        Map map = this.f23173d;
        if (map != null) {
            return map;
        }
        Map mapD = d();
        this.f23173d = mapD;
        return mapD;
    }

    @Override // com.google.common.collect.I
    public boolean b(Object obj, Object obj2) {
        Collection collection = (Collection) asMap().get(obj);
        return collection != null && collection.contains(obj2);
    }

    public boolean c(Object obj) {
        Iterator it = asMap().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    abstract Map d();

    abstract Collection e();

    public boolean equals(Object obj) {
        return K.a(this, obj);
    }

    abstract Set f();

    abstract Collection g();

    abstract Iterator h();

    public int hashCode() {
        return asMap().hashCode();
    }

    public Set i() {
        Set set = this.f23171b;
        if (set != null) {
            return set;
        }
        Set setF = f();
        this.f23171b = setF;
        return setF;
    }

    public boolean j(Object obj, Iterable iterable) {
        K6.m.j(iterable);
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            return !collection.isEmpty() && get(obj).addAll(collection);
        }
        Iterator it = iterable.iterator();
        return it.hasNext() && D.a(get(obj), it);
    }

    abstract Iterator k();

    @Override // com.google.common.collect.I
    public boolean remove(Object obj, Object obj2) {
        Collection collection = (Collection) asMap().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return asMap().toString();
    }

    @Override // com.google.common.collect.I
    public Collection values() {
        Collection collection = this.f23172c;
        if (collection != null) {
            return collection;
        }
        Collection collectionG = g();
        this.f23172c = collectionG;
        return collectionG;
    }
}
