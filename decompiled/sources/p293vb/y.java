package p293vb;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC2187i;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements Collection, Kb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f36900a;

    private static final class a implements Iterator, Kb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f36901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f36902b;

        public a(byte[] array) {
            q.g(array, "array");
            this.f36901a = array;
        }

        public byte b() {
            int i10 = this.f36902b;
            byte[] bArr = this.f36901a;
            if (i10 >= bArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f36902b));
            }
            this.f36902b = i10 + 1;
            return x.b(bArr[i10]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f36902b < this.f36901a.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return x.a(b());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private /* synthetic */ y(byte[] bArr) {
        this.f36900a = bArr;
    }

    public static final /* synthetic */ y b(byte[] bArr) {
        return new y(bArr);
    }

    public static byte[] c(int i10) {
        return e(new byte[i10]);
    }

    public static byte[] e(byte[] storage) {
        q.g(storage, "storage");
        return storage;
    }

    public static boolean g(byte[] bArr, byte b10) {
        return AbstractC2392i.u(bArr, b10);
    }

    public static boolean h(byte[] bArr, Collection elements) {
        q.g(elements, "elements");
        if (elements.isEmpty()) {
            return true;
        }
        for (Object obj : elements) {
            if (!(obj instanceof x) || !AbstractC2392i.u(bArr, ((x) obj).g())) {
                return false;
            }
        }
        return true;
    }

    public static boolean i(byte[] bArr, Object obj) {
        return (obj instanceof y) && q.b(bArr, ((y) obj).w());
    }

    public static final byte l(byte[] bArr, int i10) {
        return x.b(bArr[i10]);
    }

    public static int n(byte[] bArr) {
        return bArr.length;
    }

    public static int p(byte[] bArr) {
        return Arrays.hashCode(bArr);
    }

    public static boolean q(byte[] bArr) {
        return bArr.length == 0;
    }

    public static Iterator r(byte[] bArr) {
        return new a(bArr);
    }

    public static final void t(byte[] bArr, int i10, byte b10) {
        bArr[i10] = b10;
    }

    public static String u(byte[] bArr) {
        return "UByteArray(storage=" + Arrays.toString(bArr) + ')';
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
        if (obj instanceof x) {
            return f(((x) obj).g());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection elements) {
        q.g(elements, "elements");
        return h(this.f36900a, elements);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return i(this.f36900a, obj);
    }

    public boolean f(byte b10) {
        return g(this.f36900a, b10);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return p(this.f36900a);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return q(this.f36900a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return r(this.f36900a);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public int size() {
        return n(this.f36900a);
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
        return u(this.f36900a);
    }

    public final /* synthetic */ byte[] w() {
        return this.f36900a;
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] array) {
        q.g(array, "array");
        return AbstractC2187i.b(this, array);
    }
}
