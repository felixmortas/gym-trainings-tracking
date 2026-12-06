package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.common.collect.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1768x extends AbstractC1766v implements List, RandomAccess {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d0 f23217b = new b(Q.f23093e, 0);
    private static final long serialVersionUID = -889275714;

    /* JADX INFO: renamed from: com.google.common.collect.x$a */
    public static final class a extends AbstractC1766v.a {
        public a() {
            this(4);
        }

        @Override // com.google.common.collect.AbstractC1766v.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a a(Object obj) {
            super.d(obj);
            return this;
        }

        public a i(Object... objArr) {
            super.e(objArr);
            return this;
        }

        public a j(Iterable iterable) {
            super.b(iterable);
            return this;
        }

        public AbstractC1768x k() {
            this.f23214c = true;
            return AbstractC1768x.m(this.f23212a, this.f23213b);
        }

        AbstractC1768x l(Comparator comparator) {
            this.f23214c = true;
            Arrays.sort(this.f23212a, 0, this.f23213b, comparator);
            return AbstractC1768x.m(this.f23212a, this.f23213b);
        }

        a(int i10) {
            super(i10);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.x$b */
    static class b extends AbstractC1746a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AbstractC1768x f23218c;

        b(AbstractC1768x abstractC1768x, int i10) {
            super(abstractC1768x.size(), i10);
            this.f23218c = abstractC1768x;
        }

        @Override // com.google.common.collect.AbstractC1746a
        protected Object b(int i10) {
            return this.f23218c.get(i10);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.x$c */
    static class c implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object[] f23219a;

        c(Object[] objArr) {
            this.f23219a = objArr;
        }

        Object readResolve() {
            return AbstractC1768x.s(this.f23219a);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.x$d */
    class d extends AbstractC1768x {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final transient int f23220c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final transient int f23221d;

        d(int i10, int i11) {
            this.f23220c = i10;
            this.f23221d = i11;
        }

        @Override // com.google.common.collect.AbstractC1768x, java.util.List
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public AbstractC1768x subList(int i10, int i11) {
            K6.m.o(i10, i11, this.f23221d);
            AbstractC1768x abstractC1768x = AbstractC1768x.this;
            int i12 = this.f23220c;
            return abstractC1768x.subList(i10 + i12, i11 + i12);
        }

        @Override // com.google.common.collect.AbstractC1766v
        Object[] e() {
            return AbstractC1768x.this.e();
        }

        @Override // com.google.common.collect.AbstractC1766v
        int f() {
            return AbstractC1768x.this.g() + this.f23220c + this.f23221d;
        }

        @Override // com.google.common.collect.AbstractC1766v
        int g() {
            return AbstractC1768x.this.g() + this.f23220c;
        }

        @Override // java.util.List
        public Object get(int i10) {
            K6.m.h(i10, this.f23221d);
            return AbstractC1768x.this.get(i10 + this.f23220c);
        }

        @Override // com.google.common.collect.AbstractC1766v
        boolean h() {
            return true;
        }

        @Override // com.google.common.collect.AbstractC1768x, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.AbstractC1768x, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f23221d;
        }

        @Override // com.google.common.collect.AbstractC1768x, com.google.common.collect.AbstractC1766v
        Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.AbstractC1768x, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
            return super.listIterator(i10);
        }
    }

    AbstractC1768x() {
    }

    public static AbstractC1768x A(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return q(obj, obj2, obj3, obj4, obj5);
    }

    public static AbstractC1768x B(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        K6.m.e(objArr.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr2 = new Object[objArr.length + 12];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, objArr.length);
        return q(objArr2);
    }

    public static AbstractC1768x C(Comparator comparator, Iterable iterable) {
        K6.m.j(comparator);
        Object[] objArrK = C.k(iterable);
        N.b(objArrK);
        Arrays.sort(objArrK, comparator);
        return l(objArrK);
    }

    static AbstractC1768x l(Object[] objArr) {
        return m(objArr, objArr.length);
    }

    static AbstractC1768x m(Object[] objArr, int i10) {
        return i10 == 0 ? w() : new Q(objArr, i10);
    }

    public static a n() {
        return new a();
    }

    public static a p(int i10) {
        AbstractC1756k.b(i10, "expectedSize");
        return new a(i10);
    }

    private static AbstractC1768x q(Object... objArr) {
        return l(N.b(objArr));
    }

    public static AbstractC1768x r(Collection collection) {
        if (!(collection instanceof AbstractC1766v)) {
            return q(collection.toArray());
        }
        AbstractC1768x abstractC1768xB = ((AbstractC1766v) collection).b();
        return abstractC1768xB.h() ? l(abstractC1768xB.toArray()) : abstractC1768xB;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static AbstractC1768x s(Object[] objArr) {
        return objArr.length == 0 ? w() : q((Object[]) objArr.clone());
    }

    public static AbstractC1768x w() {
        return Q.f23093e;
    }

    public static AbstractC1768x x(Object obj) {
        return q(obj);
    }

    public static AbstractC1768x y(Object obj, Object obj2) {
        return q(obj, obj2);
    }

    public static AbstractC1768x z(Object obj, Object obj2, Object obj3) {
        return q(obj, obj2, obj3);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: D */
    public AbstractC1768x subList(int i10, int i11) {
        K6.m.o(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == size()) {
            return this;
        }
        return i12 == 0 ? w() : E(i10, i11);
    }

    AbstractC1768x E(int i10, int i11) {
        return new d(i10, i11 - i10);
    }

    @Override // java.util.List
    public final void add(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractC1766v
    public final AbstractC1768x b() {
        return this;
    }

    @Override // com.google.common.collect.AbstractC1766v
    int c(Object[] objArr, int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i10 + i11] = get(i11);
        }
        return i10 + size;
    }

    @Override // com.google.common.collect.AbstractC1766v, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return F.c(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i10 = 1;
        for (int i11 = 0; i11 < size; i11++) {
            i10 = ~(~((i10 * 31) + get(i11).hashCode()));
        }
        return i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public c0 iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return F.d(this, obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return F.f(this, obj);
    }

    @Override // java.util.List
    public final Object remove(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public d0 listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public d0 listIterator(int i10) {
        K6.m.m(i10, size());
        return isEmpty() ? f23217b : new b(this, i10);
    }

    @Override // com.google.common.collect.AbstractC1766v
    Object writeReplace() {
        return new c(toArray());
    }
}
