package com.google.common.collect;

import io.sentry.rrweb.RRWebVideoEvent;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class A extends AbstractC1754i implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final transient AbstractC1770z f23044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final transient int f23045f;

    class a extends c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator f23046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f23047b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Iterator f23048c = D.f();

        a() {
            this.f23046a = A.this.f23044e.entrySet().iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (!this.f23048c.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f23046a.next();
                this.f23047b = entry.getKey();
                this.f23048c = ((AbstractC1766v) entry.getValue()).iterator();
            }
            Object obj = this.f23047b;
            Objects.requireNonNull(obj);
            return H.d(obj, this.f23048c.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f23048c.hasNext() || this.f23046a.hasNext();
        }
    }

    class b extends c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Iterator f23050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Iterator f23051b = D.f();

        b() {
            this.f23050a = A.this.f23044e.values().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f23051b.hasNext() || this.f23050a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f23051b.hasNext()) {
                this.f23051b = ((AbstractC1766v) this.f23050a.next()).iterator();
            }
            return this.f23051b.next();
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Map f23053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Comparator f23054b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Comparator f23055c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f23056d = 4;

        public A a() {
            Map map = this.f23053a;
            if (map == null) {
                return C1769y.x();
            }
            Collection collectionEntrySet = map.entrySet();
            Comparator comparator = this.f23054b;
            if (comparator != null) {
                collectionEntrySet = O.b(comparator).e().c(collectionEntrySet);
            }
            return C1769y.v(collectionEntrySet, this.f23055c);
        }

        Map b() {
            Map map = this.f23053a;
            if (map != null) {
                return map;
            }
            Map mapD = P.d();
            this.f23053a = mapD;
            return mapD;
        }

        AbstractC1766v.b c(int i10) {
            return AbstractC1768x.p(i10);
        }

        public c d(Object obj, Object obj2) {
            AbstractC1756k.a(obj, obj2);
            AbstractC1766v.b bVarC = (AbstractC1766v.b) b().get(obj);
            if (bVarC == null) {
                bVarC = c(this.f23056d);
                b().put(obj, bVarC);
            }
            bVarC.a(obj2);
            return this;
        }
    }

    private static class d extends AbstractC1766v {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final A f23057b;

        d(A a10) {
            this.f23057b = a10;
        }

        @Override // com.google.common.collect.AbstractC1766v, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f23057b.b(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: i */
        public c0 iterator() {
            return this.f23057b.h();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f23057b.size();
        }

        @Override // com.google.common.collect.AbstractC1766v
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final W.b f23058a = W.a(A.class, "map");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final W.b f23059b = W.a(A.class, RRWebVideoEvent.JsonKeys.SIZE);
    }

    private static final class f extends AbstractC1766v {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final transient A f23060b;

        f(A a10) {
            this.f23060b = a10;
        }

        @Override // com.google.common.collect.AbstractC1766v
        int c(Object[] objArr, int i10) {
            c0 it = this.f23060b.f23044e.values().iterator();
            while (it.hasNext()) {
                i10 = ((AbstractC1766v) it.next()).c(objArr, i10);
            }
            return i10;
        }

        @Override // com.google.common.collect.AbstractC1766v, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.f23060b.c(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: i */
        public c0 iterator() {
            return this.f23060b.k();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f23060b.size();
        }

        @Override // com.google.common.collect.AbstractC1766v
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    A(AbstractC1770z abstractC1770z, int i10) {
        this.f23044e = abstractC1770z;
        this.f23045f = i10;
    }

    @Override // com.google.common.collect.AbstractC1751f, com.google.common.collect.I
    public /* bridge */ /* synthetic */ boolean b(Object obj, Object obj2) {
        return super.b(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractC1751f
    public boolean c(Object obj) {
        return obj != null && super.c(obj);
    }

    @Override // com.google.common.collect.I
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractC1751f
    Map d() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.AbstractC1751f
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.AbstractC1751f
    Set f() {
        throw new AssertionError("unreachable");
    }

    @Override // com.google.common.collect.AbstractC1751f
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.AbstractC1751f, com.google.common.collect.I
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public AbstractC1770z asMap() {
        return this.f23044e;
    }

    public boolean m(Object obj) {
        return this.f23044e.containsKey(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractC1751f
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public AbstractC1766v e() {
        return new d(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractC1751f
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AbstractC1766v g() {
        return new f(this);
    }

    @Override // com.google.common.collect.AbstractC1751f, com.google.common.collect.I
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public AbstractC1766v a() {
        return (AbstractC1766v) super.a();
    }

    @Override // com.google.common.collect.I
    public final boolean put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractC1751f
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public c0 h() {
        return new a();
    }

    public B r() {
        return this.f23044e.keySet();
    }

    @Override // com.google.common.collect.AbstractC1751f, com.google.common.collect.I
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractC1751f
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public c0 k() {
        return new b();
    }

    @Override // com.google.common.collect.I
    public int size() {
        return this.f23045f;
    }

    @Override // com.google.common.collect.AbstractC1751f, com.google.common.collect.I
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public AbstractC1766v values() {
        return (AbstractC1766v) super.values();
    }

    @Override // com.google.common.collect.AbstractC1751f
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
