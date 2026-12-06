package p293vb;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC2187i;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes3.dex */
public final class C implements Collection, Kb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f36850a;

    private static final class a implements Iterator, Kb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long[] f36851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f36852b;

        public a(long[] array) {
            q.g(array, "array");
            this.f36851a = array;
        }

        public long b() {
            int i10 = this.f36852b;
            long[] jArr = this.f36851a;
            if (i10 >= jArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f36852b));
            }
            this.f36852b = i10 + 1;
            return B.b(jArr[i10]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f36852b < this.f36851a.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return B.a(b());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private /* synthetic */ C(long[] jArr) {
        this.f36850a = jArr;
    }

    public static final /* synthetic */ C b(long[] jArr) {
        return new C(jArr);
    }

    public static long[] c(int i10) {
        return e(new long[i10]);
    }

    public static long[] e(long[] storage) {
        q.g(storage, "storage");
        return storage;
    }

    public static boolean g(long[] jArr, long j10) {
        return AbstractC2392i.w(jArr, j10);
    }

    public static boolean h(long[] jArr, Collection elements) {
        q.g(elements, "elements");
        if (elements.isEmpty()) {
            return true;
        }
        for (Object obj : elements) {
            if (!(obj instanceof B) || !AbstractC2392i.w(jArr, ((B) obj).g())) {
                return false;
            }
        }
        return true;
    }

    public static boolean i(long[] jArr, Object obj) {
        return (obj instanceof C) && q.b(jArr, ((C) obj).w());
    }

    public static final long l(long[] jArr, int i10) {
        return B.b(jArr[i10]);
    }

    public static int n(long[] jArr) {
        return jArr.length;
    }

    public static int p(long[] jArr) {
        return Arrays.hashCode(jArr);
    }

    public static boolean q(long[] jArr) {
        return jArr.length == 0;
    }

    public static Iterator r(long[] jArr) {
        return new a(jArr);
    }

    public static final void t(long[] jArr, int i10, long j10) {
        jArr[i10] = j10;
    }

    public static String u(long[] jArr) {
        return "ULongArray(storage=" + Arrays.toString(jArr) + ')';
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
        if (obj instanceof B) {
            return f(((B) obj).g());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection elements) {
        q.g(elements, "elements");
        return h(this.f36850a, elements);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return i(this.f36850a, obj);
    }

    public boolean f(long j10) {
        return g(this.f36850a, j10);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return p(this.f36850a);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return q(this.f36850a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return r(this.f36850a);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public int size() {
        return n(this.f36850a);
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
        return u(this.f36850a);
    }

    public final /* synthetic */ long[] w() {
        return this.f36850a;
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] array) {
        q.g(array, "array");
        return AbstractC2187i.b(this, array);
    }
}
