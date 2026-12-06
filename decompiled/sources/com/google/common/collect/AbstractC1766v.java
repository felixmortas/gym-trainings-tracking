package com.google.common.collect;

import com.facebook.react.uimanager.ViewDefaults;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.Spliterators;

/* JADX INFO: renamed from: com.google.common.collect.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1766v extends AbstractCollection implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object[] f23211a = new Object[0];
    private static final long serialVersionUID = 912559;

    /* JADX INFO: renamed from: com.google.common.collect.v$a */
    static abstract class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object[] f23212a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f23213b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f23214c;

        a(int i10) {
            AbstractC1756k.b(i10, "initialCapacity");
            this.f23212a = new Object[i10];
            this.f23213b = 0;
        }

        private void g(int i10) {
            Object[] objArr = this.f23212a;
            int iC = b.c(objArr.length, this.f23213b + i10);
            if (iC > objArr.length || this.f23214c) {
                this.f23212a = Arrays.copyOf(this.f23212a, iC);
                this.f23214c = false;
            }
        }

        @Override // com.google.common.collect.AbstractC1766v.b
        public b b(Iterable iterable) {
            if (iterable instanceof Collection) {
                Collection collection = (Collection) iterable;
                g(collection.size());
                if (collection instanceof AbstractC1766v) {
                    this.f23213b = ((AbstractC1766v) collection).c(this.f23212a, this.f23213b);
                    return this;
                }
            }
            super.b(iterable);
            return this;
        }

        public a d(Object obj) {
            K6.m.j(obj);
            g(1);
            Object[] objArr = this.f23212a;
            int i10 = this.f23213b;
            this.f23213b = i10 + 1;
            objArr[i10] = obj;
            return this;
        }

        public b e(Object... objArr) {
            f(objArr, objArr.length);
            return this;
        }

        final void f(Object[] objArr, int i10) {
            N.c(objArr, i10);
            g(i10);
            System.arraycopy(objArr, 0, this.f23212a, this.f23213b, i10);
            this.f23213b += i10;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.v$b */
    public static abstract class b {
        b() {
        }

        static int c(int i10, int i11) {
            if (i11 < 0) {
                throw new IllegalArgumentException("cannot store more than MAX_VALUE elements");
            }
            if (i11 <= i10) {
                return i10;
            }
            int iHighestOneBit = i10 + (i10 >> 1) + 1;
            if (iHighestOneBit < i11) {
                iHighestOneBit = Integer.highestOneBit(i11 - 1) << 1;
            }
            return iHighestOneBit < 0 ? ViewDefaults.NUMBER_OF_LINES : iHighestOneBit;
        }

        public abstract b a(Object obj);

        public b b(Iterable iterable) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            return this;
        }
    }

    AbstractC1766v() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    public AbstractC1768x b() {
        return isEmpty() ? AbstractC1768x.w() : AbstractC1768x.l(toArray());
    }

    int c(Object[] objArr, int i10) {
        c0 it = iterator();
        while (it.hasNext()) {
            objArr[i10] = it.next();
            i10++;
        }
        return i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract boolean contains(Object obj);

    Object[] e() {
        return null;
    }

    int f() {
        throw new UnsupportedOperationException();
    }

    int g() {
        throw new UnsupportedOperationException();
    }

    abstract boolean h();

    /* JADX INFO: renamed from: i */
    public abstract c0 iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator spliterator() {
        return Spliterators.spliterator(this, 1296);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f23211a);
    }

    Object writeReplace() {
        return new AbstractC1768x.c(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        K6.m.j(objArr);
        int size = size();
        if (objArr.length < size) {
            Object[] objArrE = e();
            if (objArrE != null) {
                return P.a(objArrE, g(), f(), objArr);
            }
            objArr = N.d(objArr, size);
        } else if (objArr.length > size) {
            objArr[size] = null;
        }
        c(objArr, 0);
        return objArr;
    }
}
