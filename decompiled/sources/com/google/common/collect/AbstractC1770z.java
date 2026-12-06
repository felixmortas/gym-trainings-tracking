package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.SortedMap;

/* JADX INFO: renamed from: com.google.common.collect.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1770z implements Map, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Map.Entry[] f23223d = new Map.Entry[0];
    private static final long serialVersionUID = 912559;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient B f23224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient B f23225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient AbstractC1766v f23226c;

    /* JADX INFO: renamed from: com.google.common.collect.z$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Comparator f23227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object[] f23228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f23229c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f23230d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        C0380a f23231e;

        /* JADX INFO: renamed from: com.google.common.collect.z$a$a, reason: collision with other inner class name */
        static final class C0380a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Object f23232a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Object f23233b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final Object f23234c;

            C0380a(Object obj, Object obj2, Object obj3) {
                this.f23232a = obj;
                this.f23233b = obj2;
                this.f23234c = obj3;
            }

            IllegalArgumentException a() {
                return new IllegalArgumentException("Multiple entries with same key: " + this.f23232a + com.amazon.a.a.o.b.f.f17905b + this.f23233b + " and " + this.f23232a + com.amazon.a.a.o.b.f.f17905b + this.f23234c);
            }
        }

        public a() {
            this(4);
        }

        private AbstractC1770z b(boolean z10) {
            Object[] objArrE;
            C0380a c0380a;
            C0380a c0380a2;
            if (z10 && (c0380a2 = this.f23231e) != null) {
                throw c0380a2.a();
            }
            int length = this.f23229c;
            if (this.f23227a == null) {
                objArrE = this.f23228b;
            } else {
                if (this.f23230d) {
                    this.f23228b = Arrays.copyOf(this.f23228b, length * 2);
                }
                objArrE = this.f23228b;
                if (!z10) {
                    objArrE = e(objArrE, this.f23229c);
                    if (objArrE.length < this.f23228b.length) {
                        length = objArrE.length >>> 1;
                    }
                }
                i(objArrE, length, this.f23227a);
            }
            this.f23230d = true;
            S sL = S.l(length, objArrE, this);
            if (!z10 || (c0380a = this.f23231e) == null) {
                return sL;
            }
            throw c0380a.a();
        }

        private void d(int i10) {
            int i11 = i10 * 2;
            Object[] objArr = this.f23228b;
            if (i11 > objArr.length) {
                this.f23228b = Arrays.copyOf(objArr, AbstractC1766v.b.c(objArr.length, i11));
                this.f23230d = false;
            }
        }

        private Object[] e(Object[] objArr, int i10) {
            HashSet hashSet = new HashSet();
            BitSet bitSet = new BitSet();
            for (int i11 = i10 - 1; i11 >= 0; i11--) {
                Object obj = objArr[i11 * 2];
                Objects.requireNonNull(obj);
                if (!hashSet.add(obj)) {
                    bitSet.set(i11);
                }
            }
            if (bitSet.isEmpty()) {
                return objArr;
            }
            Object[] objArr2 = new Object[(i10 - bitSet.cardinality()) * 2];
            int i12 = 0;
            int i13 = 0;
            while (i12 < i10 * 2) {
                if (bitSet.get(i12 >>> 1)) {
                    i12 += 2;
                } else {
                    int i14 = i13 + 1;
                    int i15 = i12 + 1;
                    Object obj2 = objArr[i12];
                    Objects.requireNonNull(obj2);
                    objArr2[i13] = obj2;
                    i13 += 2;
                    i12 += 2;
                    Object obj3 = objArr[i15];
                    Objects.requireNonNull(obj3);
                    objArr2[i14] = obj3;
                }
            }
            return objArr2;
        }

        static void i(Object[] objArr, int i10, Comparator comparator) {
            Map.Entry[] entryArr = new Map.Entry[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = i11 * 2;
                Object obj = objArr[i12];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i12 + 1];
                Objects.requireNonNull(obj2);
                entryArr[i11] = new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
            Arrays.sort(entryArr, 0, i10, O.b(comparator).f(H.l()));
            for (int i13 = 0; i13 < i10; i13++) {
                int i14 = i13 * 2;
                objArr[i14] = entryArr[i13].getKey();
                objArr[i14 + 1] = entryArr[i13].getValue();
            }
        }

        public AbstractC1770z a() {
            return c();
        }

        public AbstractC1770z c() {
            return b(true);
        }

        public a f(Object obj, Object obj2) {
            d(this.f23229c + 1);
            AbstractC1756k.a(obj, obj2);
            Object[] objArr = this.f23228b;
            int i10 = this.f23229c;
            objArr[i10 * 2] = obj;
            objArr[(i10 * 2) + 1] = obj2;
            this.f23229c = i10 + 1;
            return this;
        }

        public a g(Map.Entry entry) {
            return f(entry.getKey(), entry.getValue());
        }

        public a h(Iterable iterable) {
            if (iterable instanceof Collection) {
                d(this.f23229c + ((Collection) iterable).size());
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                g((Map.Entry) it.next());
            }
            return this;
        }

        a(int i10) {
            this.f23228b = new Object[i10 * 2];
            this.f23229c = 0;
            this.f23230d = false;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.z$b */
    static class b implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f23235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f23236b;

        b(AbstractC1770z abstractC1770z) {
            Object[] objArr = new Object[abstractC1770z.size()];
            Object[] objArr2 = new Object[abstractC1770z.size()];
            c0 it = abstractC1770z.entrySet().iterator();
            int i10 = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                objArr[i10] = entry.getKey();
                objArr2[i10] = entry.getValue();
                i10++;
            }
            this.f23235a = objArr;
            this.f23236b = objArr2;
        }

        final Object a() {
            Object[] objArr = (Object[]) this.f23235a;
            Object[] objArr2 = (Object[]) this.f23236b;
            a aVarB = b(objArr.length);
            for (int i10 = 0; i10 < objArr.length; i10++) {
                aVarB.f(objArr[i10], objArr2[i10]);
            }
            return aVarB.c();
        }

        a b(int i10) {
            return new a(i10);
        }

        final Object readResolve() {
            Object obj = this.f23235a;
            if (!(obj instanceof B)) {
                return a();
            }
            B b10 = (B) obj;
            AbstractC1766v abstractC1766v = (AbstractC1766v) this.f23236b;
            a aVarB = b(b10.size());
            c0 it = b10.iterator();
            c0 it2 = abstractC1766v.iterator();
            while (it.hasNext()) {
                aVarB.f(it.next(), it2.next());
            }
            return aVarB.c();
        }
    }

    AbstractC1770z() {
    }

    public static a a() {
        return new a();
    }

    public static AbstractC1770z b(Iterable iterable) {
        a aVar = new a(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        aVar.h(iterable);
        return aVar.a();
    }

    public static AbstractC1770z c(Map map) {
        if ((map instanceof AbstractC1770z) && !(map instanceof SortedMap)) {
            AbstractC1770z abstractC1770z = (AbstractC1770z) map;
            if (!abstractC1770z.h()) {
                return abstractC1770z;
            }
        }
        return b(map.entrySet());
    }

    public static AbstractC1770z j() {
        return S.f23096h;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    abstract B d();

    abstract B e();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return H.c(this, obj);
    }

    abstract AbstractC1766v f();

    @Override // java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public B entrySet() {
        B b10 = this.f23224a;
        if (b10 != null) {
            return b10;
        }
        B bD = d();
        this.f23224a = bD;
        return bD;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    abstract boolean h();

    @Override // java.util.Map
    public int hashCode() {
        return Y.d(entrySet());
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public B keySet() {
        B b10 = this.f23225b;
        if (b10 != null) {
            return b10;
        }
        B bE = e();
        this.f23225b = bE;
        return bE;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public AbstractC1766v values() {
        AbstractC1766v abstractC1766v = this.f23226c;
        if (abstractC1766v != null) {
            return abstractC1766v;
        }
        AbstractC1766v abstractC1766vF = f();
        this.f23226c = abstractC1766vF;
        return abstractC1766vF;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return H.k(this);
    }

    Object writeReplace() {
        return new b(this);
    }
}
