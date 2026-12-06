package p319xb;

import Kb.d;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2386c;
import p306wb.AbstractC2388e;
import p306wb.AbstractC2392i;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends AbstractC2388e implements List, RandomAccess, Serializable, d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C0659b f38266d = new C0659b(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b f38267e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f38268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f38269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f38270c;

    public static final class a extends AbstractC2388e implements List, RandomAccess, Serializable, d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object[] f38271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f38272b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f38273c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final a f38274d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final b f38275e;

        /* JADX INFO: renamed from: xb.b$a$a, reason: collision with other inner class name */
        private static final class C0658a implements ListIterator, Kb.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final a f38276a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f38277b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f38278c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f38279d;

            public C0658a(a list, int i10) {
                q.g(list, "list");
                this.f38276a = list;
                this.f38277b = i10;
                this.f38278c = -1;
                this.f38279d = ((AbstractList) list).modCount;
            }

            private final void b() {
                if (((AbstractList) this.f38276a.f38275e).modCount != this.f38279d) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                b();
                a aVar = this.f38276a;
                int i10 = this.f38277b;
                this.f38277b = i10 + 1;
                aVar.add(i10, obj);
                this.f38278c = -1;
                this.f38279d = ((AbstractList) this.f38276a).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.f38277b < this.f38276a.f38273c;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.f38277b > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public Object next() {
                b();
                if (this.f38277b >= this.f38276a.f38273c) {
                    throw new NoSuchElementException();
                }
                int i10 = this.f38277b;
                this.f38277b = i10 + 1;
                this.f38278c = i10;
                return this.f38276a.f38271a[this.f38276a.f38272b + this.f38278c];
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.f38277b;
            }

            @Override // java.util.ListIterator
            public Object previous() {
                b();
                int i10 = this.f38277b;
                if (i10 <= 0) {
                    throw new NoSuchElementException();
                }
                int i11 = i10 - 1;
                this.f38277b = i11;
                this.f38278c = i11;
                return this.f38276a.f38271a[this.f38276a.f38272b + this.f38278c];
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.f38277b - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                b();
                int i10 = this.f38278c;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                this.f38276a.remove(i10);
                this.f38277b = this.f38278c;
                this.f38278c = -1;
                this.f38279d = ((AbstractList) this.f38276a).modCount;
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                b();
                int i10 = this.f38278c;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                this.f38276a.set(i10, obj);
            }
        }

        public a(Object[] backing, int i10, int i11, a aVar, b root) {
            q.g(backing, "backing");
            q.g(root, "root");
            this.f38271a = backing;
            this.f38272b = i10;
            this.f38273c = i11;
            this.f38274d = aVar;
            this.f38275e = root;
            ((AbstractList) this).modCount = ((AbstractList) root).modCount;
        }

        private final void l(int i10, Collection collection, int i11) {
            t();
            a aVar = this.f38274d;
            if (aVar != null) {
                aVar.l(i10, collection, i11);
            } else {
                this.f38275e.q(i10, collection, i11);
            }
            this.f38271a = this.f38275e.f38268a;
            this.f38273c += i11;
        }

        private final void m(int i10, Object obj) {
            t();
            a aVar = this.f38274d;
            if (aVar != null) {
                aVar.m(i10, obj);
            } else {
                this.f38275e.r(i10, obj);
            }
            this.f38271a = this.f38275e.f38268a;
            this.f38273c++;
        }

        private final void n() {
            if (((AbstractList) this.f38275e).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        private final void p() {
            if (r()) {
                throw new UnsupportedOperationException();
            }
        }

        private final boolean q(List list) {
            return p319xb.c.h(this.f38271a, this.f38272b, this.f38273c, list);
        }

        private final boolean r() {
            return this.f38275e.f38270c;
        }

        private final void t() {
            ((AbstractList) this).modCount++;
        }

        private final Object u(int i10) {
            t();
            a aVar = this.f38274d;
            Object objU = aVar != null ? aVar.u(i10) : this.f38275e.B(i10);
            this.f38273c--;
            return objU;
        }

        private final void w(int i10, int i11) {
            if (i11 > 0) {
                t();
            }
            a aVar = this.f38274d;
            if (aVar != null) {
                aVar.w(i10, i11);
            } else {
                this.f38275e.C(i10, i11);
            }
            this.f38273c -= i11;
        }

        private final Object writeReplace() throws NotSerializableException {
            if (r()) {
                return new h(this, 0);
            }
            throw new NotSerializableException("The list cannot be serialized while it is being built.");
        }

        private final int x(int i10, int i11, Collection collection, boolean z10) {
            a aVar = this.f38274d;
            int iX = aVar != null ? aVar.x(i10, i11, collection, z10) : this.f38275e.D(i10, i11, collection, z10);
            if (iX > 0) {
                t();
            }
            this.f38273c -= iX;
            return iX;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(Object obj) {
            p();
            n();
            m(this.f38272b + this.f38273c, obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection elements) {
            q.g(elements, "elements");
            p();
            n();
            int size = elements.size();
            l(this.f38272b + this.f38273c, elements, size);
            return size > 0;
        }

        @Override // p306wb.AbstractC2388e
        public int b() {
            n();
            return this.f38273c;
        }

        @Override // p306wb.AbstractC2388e
        public Object c(int i10) {
            p();
            n();
            AbstractC2386c.f37500a.b(i10, this.f38273c);
            return u(this.f38272b + i10);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            p();
            n();
            w(this.f38272b, this.f38273c);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            n();
            if (obj != this) {
                return (obj instanceof List) && q((List) obj);
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i10) {
            n();
            AbstractC2386c.f37500a.b(i10, this.f38273c);
            return this.f38271a[this.f38272b + i10];
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            n();
            return p319xb.c.i(this.f38271a, this.f38272b, this.f38273c);
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            n();
            for (int i10 = 0; i10 < this.f38273c; i10++) {
                if (q.b(this.f38271a[this.f38272b + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            n();
            return this.f38273c == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            n();
            for (int i10 = this.f38273c - 1; i10 >= 0; i10--) {
                if (q.b(this.f38271a[this.f38272b + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            p();
            n();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                remove(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(Collection elements) {
            q.g(elements, "elements");
            p();
            n();
            return x(this.f38272b, this.f38273c, elements, false) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(Collection elements) {
            q.g(elements, "elements");
            p();
            n();
            return x(this.f38272b, this.f38273c, elements, true) > 0;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object set(int i10, Object obj) {
            p();
            n();
            AbstractC2386c.f37500a.b(i10, this.f38273c);
            Object[] objArr = this.f38271a;
            int i11 = this.f38272b;
            Object obj2 = objArr[i11 + i10];
            objArr[i11 + i10] = obj;
            return obj2;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i10, int i11) {
            AbstractC2386c.f37500a.d(i10, i11, this.f38273c);
            return new a(this.f38271a, this.f38272b + i10, i11 - i10, this, this.f38275e);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray(Object[] array) {
            q.g(array, "array");
            n();
            int length = array.length;
            int i10 = this.f38273c;
            if (length >= i10) {
                Object[] objArr = this.f38271a;
                int i11 = this.f38272b;
                AbstractC2392i.h(objArr, array, 0, i11, i10 + i11);
                return AbstractC2399p.f(this.f38273c, array);
            }
            Object[] objArr2 = this.f38271a;
            int i12 = this.f38272b;
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, i12, i10 + i12, array.getClass());
            q.f(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            n();
            return p319xb.c.j(this.f38271a, this.f38272b, this.f38273c, this);
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i10) {
            n();
            AbstractC2386c.f37500a.c(i10, this.f38273c);
            return new C0658a(this, i10);
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i10, Object obj) {
            p();
            n();
            AbstractC2386c.f37500a.c(i10, this.f38273c);
            m(this.f38272b + i10, obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i10, Collection elements) {
            q.g(elements, "elements");
            p();
            n();
            AbstractC2386c.f37500a.c(i10, this.f38273c);
            int size = elements.size();
            l(this.f38272b + i10, elements, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray() {
            n();
            Object[] objArr = this.f38271a;
            int i10 = this.f38272b;
            return AbstractC2392i.m(objArr, i10, this.f38273c + i10);
        }
    }

    /* JADX INFO: renamed from: xb.b$b, reason: collision with other inner class name */
    private static final class C0659b {
        public /* synthetic */ C0659b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0659b() {
        }
    }

    private static final class c implements ListIterator, Kb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f38280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f38281b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f38282c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f38283d;

        public c(b list, int i10) {
            q.g(list, "list");
            this.f38280a = list;
            this.f38281b = i10;
            this.f38282c = -1;
            this.f38283d = ((AbstractList) list).modCount;
        }

        private final void b() {
            if (((AbstractList) this.f38280a).modCount != this.f38283d) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            b();
            b bVar = this.f38280a;
            int i10 = this.f38281b;
            this.f38281b = i10 + 1;
            bVar.add(i10, obj);
            this.f38282c = -1;
            this.f38283d = ((AbstractList) this.f38280a).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f38281b < this.f38280a.f38269b;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f38281b > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            b();
            if (this.f38281b >= this.f38280a.f38269b) {
                throw new NoSuchElementException();
            }
            int i10 = this.f38281b;
            this.f38281b = i10 + 1;
            this.f38282c = i10;
            return this.f38280a.f38268a[this.f38282c];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f38281b;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            b();
            int i10 = this.f38281b;
            if (i10 <= 0) {
                throw new NoSuchElementException();
            }
            int i11 = i10 - 1;
            this.f38281b = i11;
            this.f38282c = i11;
            return this.f38280a.f38268a[this.f38282c];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f38281b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            b();
            int i10 = this.f38282c;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }
            this.f38280a.remove(i10);
            this.f38281b = this.f38282c;
            this.f38282c = -1;
            this.f38283d = ((AbstractList) this.f38280a).modCount;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            b();
            int i10 = this.f38282c;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
            this.f38280a.set(i10, obj);
        }
    }

    static {
        b bVar = new b(0);
        bVar.f38270c = true;
        f38267e = bVar;
    }

    public b(int i10) {
        this.f38268a = p319xb.c.d(i10);
    }

    private final void A() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object B(int i10) {
        A();
        Object[] objArr = this.f38268a;
        Object obj = objArr[i10];
        AbstractC2392i.h(objArr, objArr, i10, i10 + 1, this.f38269b);
        p319xb.c.f(this.f38268a, this.f38269b - 1);
        this.f38269b--;
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(int i10, int i11) {
        if (i11 > 0) {
            A();
        }
        Object[] objArr = this.f38268a;
        AbstractC2392i.h(objArr, objArr, i10, i10 + i11, this.f38269b);
        Object[] objArr2 = this.f38268a;
        int i12 = this.f38269b;
        p319xb.c.g(objArr2, i12 - i11, i12);
        this.f38269b -= i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int D(int i10, int i11, Collection collection, boolean z10) {
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = i10 + i12;
            if (collection.contains(this.f38268a[i14]) == z10) {
                Object[] objArr = this.f38268a;
                i12++;
                objArr[i13 + i10] = objArr[i14];
                i13++;
            } else {
                i12++;
            }
        }
        int i15 = i11 - i13;
        Object[] objArr2 = this.f38268a;
        AbstractC2392i.h(objArr2, objArr2, i10 + i13, i11 + i10, this.f38269b);
        Object[] objArr3 = this.f38268a;
        int i16 = this.f38269b;
        p319xb.c.g(objArr3, i16 - i15, i16);
        if (i15 > 0) {
            A();
        }
        this.f38269b -= i15;
        return i15;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(int i10, Collection collection, int i11) {
        A();
        z(i10, i11);
        Iterator it = collection.iterator();
        for (int i12 = 0; i12 < i11; i12++) {
            this.f38268a[i10 + i12] = it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(int i10, Object obj) {
        A();
        z(i10, 1);
        this.f38268a[i10] = obj;
    }

    private final void u() {
        if (this.f38270c) {
            throw new UnsupportedOperationException();
        }
    }

    private final boolean w(List list) {
        return p319xb.c.h(this.f38268a, 0, this.f38269b, list);
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.f38270c) {
            return new h(this, 0);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    private final void x(int i10) {
        if (i10 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f38268a;
        if (i10 > objArr.length) {
            this.f38268a = p319xb.c.e(this.f38268a, AbstractC2386c.f37500a.e(objArr.length, i10));
        }
    }

    private final void y(int i10) {
        x(this.f38269b + i10);
    }

    private final void z(int i10, int i11) {
        y(i11);
        Object[] objArr = this.f38268a;
        AbstractC2392i.h(objArr, objArr, i10 + i11, i10, this.f38269b);
        this.f38269b += i11;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        u();
        r(this.f38269b, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection elements) {
        q.g(elements, "elements");
        u();
        int size = elements.size();
        q(this.f38269b, elements, size);
        return size > 0;
    }

    @Override // p306wb.AbstractC2388e
    public int b() {
        return this.f38269b;
    }

    @Override // p306wb.AbstractC2388e
    public Object c(int i10) {
        u();
        AbstractC2386c.f37500a.b(i10, this.f38269b);
        return B(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        u();
        C(0, this.f38269b);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof List) && w((List) obj);
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        AbstractC2386c.f37500a.b(i10, this.f38269b);
        return this.f38268a[i10];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return p319xb.c.i(this.f38268a, 0, this.f38269b);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i10 = 0; i10 < this.f38269b; i10++) {
            if (q.b(this.f38268a[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.f38269b == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i10 = this.f38269b - 1; i10 >= 0; i10--) {
            if (q.b(this.f38268a[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        u();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            remove(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection elements) {
        q.g(elements, "elements");
        u();
        return D(0, this.f38269b, elements, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection elements) {
        q.g(elements, "elements");
        u();
        return D(0, this.f38269b, elements, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        u();
        AbstractC2386c.f37500a.b(i10, this.f38269b);
        Object[] objArr = this.f38268a;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public List subList(int i10, int i11) {
        AbstractC2386c.f37500a.d(i10, i11, this.f38269b);
        return new a(this.f38268a, i10, i11 - i10, null, this);
    }

    public final List t() {
        u();
        this.f38270c = true;
        return this.f38269b > 0 ? this : f38267e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] array) {
        q.g(array, "array");
        int length = array.length;
        int i10 = this.f38269b;
        if (length >= i10) {
            AbstractC2392i.h(this.f38268a, array, 0, 0, i10);
            return AbstractC2399p.f(this.f38269b, array);
        }
        Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f38268a, 0, i10, array.getClass());
        q.f(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return p319xb.c.j(this.f38268a, 0, this.f38269b, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        AbstractC2386c.f37500a.c(i10, this.f38269b);
        return new c(this, i10);
    }

    public /* synthetic */ b(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        u();
        AbstractC2386c.f37500a.c(i10, this.f38269b);
        r(i10, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection elements) {
        q.g(elements, "elements");
        u();
        AbstractC2386c.f37500a.c(i10, this.f38269b);
        int size = elements.size();
        q(i10, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return AbstractC2392i.m(this.f38268a, 0, this.f38269b);
    }
}
