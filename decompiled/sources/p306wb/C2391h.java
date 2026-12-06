package p306wb;

import Ob.k;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: renamed from: wb.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2391h extends AbstractC2388e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f37509d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object[] f37510e = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f37511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f37512b = f37510e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f37513c;

    /* JADX INFO: renamed from: wb.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final void e(int i10, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f37512b.length;
        while (i10 < length && it.hasNext()) {
            this.f37512b[i10] = it.next();
            i10++;
        }
        int i11 = this.f37511a;
        for (int i12 = 0; i12 < i11 && it.hasNext(); i12++) {
            this.f37512b[i12] = it.next();
        }
        this.f37513c = size() + collection.size();
    }

    private final void f(int i10) {
        Object[] objArr = new Object[i10];
        Object[] objArr2 = this.f37512b;
        AbstractC2395l.h(objArr2, objArr, 0, this.f37511a, objArr2.length);
        Object[] objArr3 = this.f37512b;
        int length = objArr3.length;
        int i11 = this.f37511a;
        AbstractC2395l.h(objArr3, objArr, length - i11, 0, i11);
        this.f37511a = 0;
        this.f37512b = objArr;
    }

    private final int g(int i10) {
        return i10 == 0 ? AbstractC2396m.H(this.f37512b) : i10 - 1;
    }

    private final void h(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f37512b;
        if (i10 <= objArr.length) {
            return;
        }
        if (objArr == f37510e) {
            this.f37512b = new Object[k.d(i10, 10)];
        } else {
            f(AbstractC2386c.f37500a.e(objArr.length, i10));
        }
    }

    private final int i(int i10) {
        if (i10 == AbstractC2396m.H(this.f37512b)) {
            return 0;
        }
        return i10 + 1;
    }

    private final int l(int i10) {
        return i10 < 0 ? i10 + this.f37512b.length : i10;
    }

    private final void m(int i10, int i11) {
        if (i10 < i11) {
            AbstractC2395l.o(this.f37512b, null, i10, i11);
            return;
        }
        Object[] objArr = this.f37512b;
        AbstractC2395l.o(objArr, null, i10, objArr.length);
        AbstractC2395l.o(this.f37512b, null, 0, i11);
    }

    private final int n(int i10) {
        Object[] objArr = this.f37512b;
        return i10 >= objArr.length ? i10 - objArr.length : i10;
    }

    private final void p() {
        ((AbstractList) this).modCount++;
    }

    private final void t(int i10, int i11) {
        int iN = n(this.f37511a + (i10 - 1));
        int iN2 = n(this.f37511a + (i11 - 1));
        while (i10 > 0) {
            int i12 = iN + 1;
            int iMin = Math.min(i10, Math.min(i12, iN2 + 1));
            Object[] objArr = this.f37512b;
            int i13 = iN2 - iMin;
            int i14 = iN - iMin;
            AbstractC2395l.h(objArr, objArr, i13 + 1, i14 + 1, i12);
            iN = l(i14);
            iN2 = l(i13);
            i10 -= iMin;
        }
    }

    private final void u(int i10, int i11) {
        int iN = n(this.f37511a + i11);
        int iN2 = n(this.f37511a + i10);
        int size = size();
        while (true) {
            size -= i11;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.f37512b;
            i11 = Math.min(size, Math.min(objArr.length - iN, objArr.length - iN2));
            Object[] objArr2 = this.f37512b;
            int i12 = iN + i11;
            AbstractC2395l.h(objArr2, objArr2, iN2, iN, i12);
            iN = n(i12);
            iN2 = n(iN2 + i11);
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection elements) {
        q.g(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        p();
        h(size() + elements.size());
        e(n(this.f37511a + size()), elements);
        return true;
    }

    public final void addFirst(Object obj) {
        p();
        h(size() + 1);
        int iG = g(this.f37511a);
        this.f37511a = iG;
        this.f37512b[iG] = obj;
        this.f37513c = size() + 1;
    }

    public final void addLast(Object obj) {
        p();
        h(size() + 1);
        this.f37512b[n(this.f37511a + size())] = obj;
        this.f37513c = size() + 1;
    }

    @Override // p306wb.AbstractC2388e
    public int b() {
        return this.f37513c;
    }

    @Override // p306wb.AbstractC2388e
    public Object c(int i10) {
        AbstractC2386c.f37500a.b(i10, size());
        if (i10 == r.m(this)) {
            return removeLast();
        }
        if (i10 == 0) {
            return removeFirst();
        }
        p();
        int iN = n(this.f37511a + i10);
        Object obj = this.f37512b[iN];
        if (i10 < (size() >> 1)) {
            int i11 = this.f37511a;
            if (iN >= i11) {
                Object[] objArr = this.f37512b;
                AbstractC2395l.h(objArr, objArr, i11 + 1, i11, iN);
            } else {
                Object[] objArr2 = this.f37512b;
                AbstractC2395l.h(objArr2, objArr2, 1, 0, iN);
                Object[] objArr3 = this.f37512b;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i12 = this.f37511a;
                AbstractC2395l.h(objArr3, objArr3, i12 + 1, i12, objArr3.length - 1);
            }
            Object[] objArr4 = this.f37512b;
            int i13 = this.f37511a;
            objArr4[i13] = null;
            this.f37511a = i(i13);
        } else {
            int iN2 = n(this.f37511a + r.m(this));
            if (iN <= iN2) {
                Object[] objArr5 = this.f37512b;
                AbstractC2395l.h(objArr5, objArr5, iN, iN + 1, iN2 + 1);
            } else {
                Object[] objArr6 = this.f37512b;
                AbstractC2395l.h(objArr6, objArr6, iN, iN + 1, objArr6.length);
                Object[] objArr7 = this.f37512b;
                objArr7[objArr7.length - 1] = objArr7[0];
                AbstractC2395l.h(objArr7, objArr7, 0, 1, iN2 + 1);
            }
            this.f37512b[iN2] = null;
        }
        this.f37513c = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            p();
            m(this.f37511a, n(this.f37511a + size()));
        }
        this.f37511a = 0;
        this.f37513c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        AbstractC2386c.f37500a.b(i10, size());
        return this.f37512b[n(this.f37511a + i10)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i10;
        int iN = n(this.f37511a + size());
        int length = this.f37511a;
        if (length < iN) {
            while (length < iN) {
                if (q.b(obj, this.f37512b[length])) {
                    i10 = this.f37511a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iN) {
            return -1;
        }
        int length2 = this.f37512b.length;
        while (length < length2) {
            if (q.b(obj, this.f37512b[length])) {
                i10 = this.f37511a;
            } else {
                length++;
            }
        }
        for (int i11 = 0; i11 < iN; i11++) {
            if (q.b(obj, this.f37512b[i11])) {
                length = i11 + this.f37512b.length;
                i10 = this.f37511a;
            }
        }
        return -1;
        return length - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int iH;
        int i10;
        int iN = n(this.f37511a + size());
        int i11 = this.f37511a;
        if (i11 < iN) {
            iH = iN - 1;
            if (i11 <= iH) {
                while (!q.b(obj, this.f37512b[iH])) {
                    if (iH != i11) {
                        iH--;
                    }
                }
                i10 = this.f37511a;
                return iH - i10;
            }
            return -1;
        }
        if (i11 > iN) {
            for (int i12 = iN - 1; -1 < i12; i12--) {
                if (q.b(obj, this.f37512b[i12])) {
                    iH = i12 + this.f37512b.length;
                    i10 = this.f37511a;
                    return iH - i10;
                }
            }
            iH = AbstractC2396m.H(this.f37512b);
            int i13 = this.f37511a;
            if (i13 <= iH) {
                while (!q.b(obj, this.f37512b[iH])) {
                    if (iH != i13) {
                        iH--;
                    }
                }
                i10 = this.f37511a;
                return iH - i10;
            }
        }
        return -1;
    }

    public final Object q() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    public final Object r() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection elements) {
        int iN;
        q.g(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f37512b.length != 0) {
            int iN2 = n(this.f37511a + size());
            int i10 = this.f37511a;
            if (i10 < iN2) {
                iN = i10;
                while (i10 < iN2) {
                    Object obj = this.f37512b[i10];
                    if (elements.contains(obj)) {
                        z10 = true;
                    } else {
                        this.f37512b[iN] = obj;
                        iN++;
                    }
                    i10++;
                }
                AbstractC2395l.o(this.f37512b, null, iN, iN2);
            } else {
                int length = this.f37512b.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.f37512b;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        z11 = true;
                    } else {
                        this.f37512b[i11] = obj2;
                        i11++;
                    }
                    i10++;
                }
                iN = n(i11);
                for (int i12 = 0; i12 < iN2; i12++) {
                    Object[] objArr2 = this.f37512b;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        z11 = true;
                    } else {
                        this.f37512b[iN] = obj3;
                        iN = i(iN);
                    }
                }
                z10 = z11;
            }
            if (z10) {
                p();
                this.f37513c = l(iN - this.f37511a);
            }
        }
        return z10;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        p();
        Object[] objArr = this.f37512b;
        int i10 = this.f37511a;
        Object obj = objArr[i10];
        objArr[i10] = null;
        this.f37511a = i(i10);
        this.f37513c = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        p();
        int iN = n(this.f37511a + r.m(this));
        Object[] objArr = this.f37512b;
        Object obj = objArr[iN];
        objArr[iN] = null;
        this.f37513c = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        AbstractC2386c.f37500a.d(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == 0) {
            return;
        }
        if (i12 == size()) {
            clear();
            return;
        }
        if (i12 == 1) {
            remove(i10);
            return;
        }
        p();
        if (i10 < size() - i11) {
            t(i10, i11);
            int iN = n(this.f37511a + i12);
            m(this.f37511a, iN);
            this.f37511a = iN;
        } else {
            u(i10, i11);
            int iN2 = n(this.f37511a + size());
            m(l(iN2 - i12), iN2);
        }
        this.f37513c = size() - i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection elements) {
        int iN;
        q.g(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f37512b.length != 0) {
            int iN2 = n(this.f37511a + size());
            int i10 = this.f37511a;
            if (i10 < iN2) {
                iN = i10;
                while (i10 < iN2) {
                    Object obj = this.f37512b[i10];
                    if (elements.contains(obj)) {
                        this.f37512b[iN] = obj;
                        iN++;
                    } else {
                        z10 = true;
                    }
                    i10++;
                }
                AbstractC2395l.o(this.f37512b, null, iN, iN2);
            } else {
                int length = this.f37512b.length;
                boolean z11 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.f37512b;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        this.f37512b[i11] = obj2;
                        i11++;
                    } else {
                        z11 = true;
                    }
                    i10++;
                }
                iN = n(i11);
                for (int i12 = 0; i12 < iN2; i12++) {
                    Object[] objArr2 = this.f37512b;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        this.f37512b[iN] = obj3;
                        iN = i(iN);
                    } else {
                        z11 = true;
                    }
                }
                z10 = z11;
            }
            if (z10) {
                p();
                this.f37513c = l(iN - this.f37511a);
            }
        }
        return z10;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        AbstractC2386c.f37500a.b(i10, size());
        int iN = n(this.f37511a + i10);
        Object[] objArr = this.f37512b;
        Object obj2 = objArr[iN];
        objArr[iN] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] array) {
        q.g(array, "array");
        if (array.length < size()) {
            array = AbstractC2393j.a(array, size());
        }
        Object[] objArr = array;
        int iN = n(this.f37511a + size());
        int i10 = this.f37511a;
        if (i10 < iN) {
            AbstractC2395l.k(this.f37512b, objArr, 0, i10, iN, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f37512b;
            AbstractC2395l.h(objArr2, objArr, 0, this.f37511a, objArr2.length);
            Object[] objArr3 = this.f37512b;
            AbstractC2395l.h(objArr3, objArr, objArr3.length - this.f37511a, 0, iN);
        }
        return AbstractC2400q.f(size(), objArr);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        AbstractC2386c.f37500a.c(i10, size());
        if (i10 == size()) {
            addLast(obj);
            return;
        }
        if (i10 == 0) {
            addFirst(obj);
            return;
        }
        p();
        h(size() + 1);
        int iN = n(this.f37511a + i10);
        if (i10 < ((size() + 1) >> 1)) {
            int iG = g(iN);
            int iG2 = g(this.f37511a);
            int i11 = this.f37511a;
            if (iG >= i11) {
                Object[] objArr = this.f37512b;
                objArr[iG2] = objArr[i11];
                AbstractC2395l.h(objArr, objArr, i11, i11 + 1, iG + 1);
            } else {
                Object[] objArr2 = this.f37512b;
                AbstractC2395l.h(objArr2, objArr2, i11 - 1, i11, objArr2.length);
                Object[] objArr3 = this.f37512b;
                objArr3[objArr3.length - 1] = objArr3[0];
                AbstractC2395l.h(objArr3, objArr3, 0, 1, iG + 1);
            }
            this.f37512b[iG] = obj;
            this.f37511a = iG2;
        } else {
            int iN2 = n(this.f37511a + size());
            if (iN < iN2) {
                Object[] objArr4 = this.f37512b;
                AbstractC2395l.h(objArr4, objArr4, iN + 1, iN, iN2);
            } else {
                Object[] objArr5 = this.f37512b;
                AbstractC2395l.h(objArr5, objArr5, 1, 0, iN2);
                Object[] objArr6 = this.f37512b;
                objArr6[0] = objArr6[objArr6.length - 1];
                AbstractC2395l.h(objArr6, objArr6, iN + 1, iN, objArr6.length - 1);
            }
            this.f37512b[iN] = obj;
        }
        this.f37513c = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection elements) {
        q.g(elements, "elements");
        AbstractC2386c.f37500a.c(i10, size());
        if (elements.isEmpty()) {
            return false;
        }
        if (i10 == size()) {
            return addAll(elements);
        }
        p();
        h(size() + elements.size());
        int iN = n(this.f37511a + size());
        int iN2 = n(this.f37511a + i10);
        int size = elements.size();
        if (i10 < ((size() + 1) >> 1)) {
            int i11 = this.f37511a;
            int length = i11 - size;
            if (iN2 < i11) {
                Object[] objArr = this.f37512b;
                AbstractC2395l.h(objArr, objArr, length, i11, objArr.length);
                if (size >= iN2) {
                    Object[] objArr2 = this.f37512b;
                    AbstractC2395l.h(objArr2, objArr2, objArr2.length - size, 0, iN2);
                } else {
                    Object[] objArr3 = this.f37512b;
                    AbstractC2395l.h(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f37512b;
                    AbstractC2395l.h(objArr4, objArr4, 0, size, iN2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f37512b;
                AbstractC2395l.h(objArr5, objArr5, length, i11, iN2);
            } else {
                Object[] objArr6 = this.f37512b;
                length += objArr6.length;
                int i12 = iN2 - i11;
                int length2 = objArr6.length - length;
                if (length2 >= i12) {
                    AbstractC2395l.h(objArr6, objArr6, length, i11, iN2);
                } else {
                    AbstractC2395l.h(objArr6, objArr6, length, i11, i11 + length2);
                    Object[] objArr7 = this.f37512b;
                    AbstractC2395l.h(objArr7, objArr7, 0, this.f37511a + length2, iN2);
                }
            }
            this.f37511a = length;
            e(l(iN2 - size), elements);
        } else {
            int i13 = iN2 + size;
            if (iN2 < iN) {
                int i14 = size + iN;
                Object[] objArr8 = this.f37512b;
                if (i14 <= objArr8.length) {
                    AbstractC2395l.h(objArr8, objArr8, i13, iN2, iN);
                } else if (i13 >= objArr8.length) {
                    AbstractC2395l.h(objArr8, objArr8, i13 - objArr8.length, iN2, iN);
                } else {
                    int length3 = iN - (i14 - objArr8.length);
                    AbstractC2395l.h(objArr8, objArr8, 0, length3, iN);
                    Object[] objArr9 = this.f37512b;
                    AbstractC2395l.h(objArr9, objArr9, i13, iN2, length3);
                }
            } else {
                Object[] objArr10 = this.f37512b;
                AbstractC2395l.h(objArr10, objArr10, size, 0, iN);
                Object[] objArr11 = this.f37512b;
                if (i13 >= objArr11.length) {
                    AbstractC2395l.h(objArr11, objArr11, i13 - objArr11.length, iN2, objArr11.length);
                } else {
                    AbstractC2395l.h(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f37512b;
                    AbstractC2395l.h(objArr12, objArr12, i13, iN2, objArr12.length - size);
                }
            }
            e(iN2, elements);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
