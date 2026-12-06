package p293vb;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC2187i;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes3.dex */
public final class F implements Collection, Kb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final short[] f36856a;

    private static final class a implements Iterator, Kb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final short[] f36857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f36858b;

        public a(short[] array) {
            q.g(array, "array");
            this.f36857a = array;
        }

        public short b() {
            int i10 = this.f36858b;
            short[] sArr = this.f36857a;
            if (i10 >= sArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f36858b));
            }
            this.f36858b = i10 + 1;
            return E.b(sArr[i10]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f36858b < this.f36857a.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return E.a(b());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private /* synthetic */ F(short[] sArr) {
        this.f36856a = sArr;
    }

    public static final /* synthetic */ F b(short[] sArr) {
        return new F(sArr);
    }

    public static short[] c(int i10) {
        return e(new short[i10]);
    }

    public static short[] e(short[] storage) {
        q.g(storage, "storage");
        return storage;
    }

    public static boolean g(short[] sArr, short s10) {
        return AbstractC2392i.y(sArr, s10);
    }

    public static boolean h(short[] sArr, Collection elements) {
        q.g(elements, "elements");
        if (elements.isEmpty()) {
            return true;
        }
        for (Object obj : elements) {
            if (!(obj instanceof E) || !AbstractC2392i.y(sArr, ((E) obj).g())) {
                return false;
            }
        }
        return true;
    }

    public static boolean i(short[] sArr, Object obj) {
        return (obj instanceof F) && q.b(sArr, ((F) obj).w());
    }

    public static final short l(short[] sArr, int i10) {
        return E.b(sArr[i10]);
    }

    public static int n(short[] sArr) {
        return sArr.length;
    }

    public static int p(short[] sArr) {
        return Arrays.hashCode(sArr);
    }

    public static boolean q(short[] sArr) {
        return sArr.length == 0;
    }

    public static Iterator r(short[] sArr) {
        return new a(sArr);
    }

    public static final void t(short[] sArr, int i10, short s10) {
        sArr[i10] = s10;
    }

    public static String u(short[] sArr) {
        return "UShortArray(storage=" + Arrays.toString(sArr) + ')';
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof E) {
            return f(((E) obj).g());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection elements) {
        q.g(elements, "elements");
        return h(this.f36856a, elements);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return i(this.f36856a, obj);
    }

    public boolean f(short s10) {
        return g(this.f36856a, s10);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return p(this.f36856a);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return q(this.f36856a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return r(this.f36856a);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public int size() {
        return n(this.f36856a);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return AbstractC2187i.a(this);
    }

    public String toString() {
        return u(this.f36856a);
    }

    public final /* synthetic */ short[] w() {
        return this.f36856a;
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] array) {
        q.g(array, "array");
        return AbstractC2187i.b(this, array);
    }
}
