package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
public abstract class B extends AbstractC1766v implements Set {
    private static final long serialVersionUID = 912559;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient AbstractC1768x f23061b;

    public static class a extends AbstractC1766v.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object[] f23062d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f23063e;

        public a() {
            super(4);
        }

        private void k(Object obj) {
            Objects.requireNonNull(this.f23062d);
            int length = this.f23062d.length - 1;
            int iHashCode = obj.hashCode();
            int iB = AbstractC1765u.b(iHashCode);
            while (true) {
                int i10 = iB & length;
                Object[] objArr = this.f23062d;
                Object obj2 = objArr[i10];
                if (obj2 == null) {
                    objArr[i10] = obj;
                    this.f23063e += iHashCode;
                    super.d(obj);
                    return;
                } else if (obj2.equals(obj)) {
                    return;
                } else {
                    iB = i10 + 1;
                }
            }
        }

        @Override // com.google.common.collect.AbstractC1766v.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a a(Object obj) {
            K6.m.j(obj);
            if (this.f23062d != null && B.n(this.f23213b) <= this.f23062d.length) {
                k(obj);
                return this;
            }
            this.f23062d = null;
            super.d(obj);
            return this;
        }

        public a i(Object... objArr) {
            if (this.f23062d == null) {
                super.e(objArr);
                return this;
            }
            for (Object obj : objArr) {
                a(obj);
            }
            return this;
        }

        public a j(Iterable iterable) {
            K6.m.j(iterable);
            if (this.f23062d == null) {
                super.b(iterable);
                return this;
            }
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            return this;
        }

        public B l() {
            B bP;
            int i10 = this.f23213b;
            if (i10 == 0) {
                return B.u();
            }
            if (i10 == 1) {
                Object obj = this.f23212a[0];
                Objects.requireNonNull(obj);
                return B.w(obj);
            }
            if (this.f23062d == null || B.n(i10) != this.f23062d.length) {
                bP = B.p(this.f23213b, this.f23212a);
                this.f23213b = bP.size();
            } else {
                Object[] objArrCopyOf = B.A(this.f23213b, this.f23212a.length) ? Arrays.copyOf(this.f23212a, this.f23213b) : this.f23212a;
                int i11 = this.f23063e;
                Object[] objArr = this.f23062d;
                bP = new T(objArrCopyOf, i11, objArr, objArr.length - 1, this.f23213b);
            }
            this.f23214c = true;
            this.f23062d = null;
            return bP;
        }
    }

    private static class b implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object[] f23064a;

        b(Object[] objArr) {
            this.f23064a = objArr;
        }

        Object readResolve() {
            return B.r(this.f23064a);
        }
    }

    B() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean A(int i10, int i11) {
        return i10 < (i11 >> 1) + (i11 >> 2);
    }

    static int n(int i10) {
        int iMax = Math.max(i10, 2);
        if (iMax >= 751619276) {
            K6.m.e(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static B p(int i10, Object... objArr) {
        if (i10 == 0) {
            return u();
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return w(obj);
        }
        int iN = n(i10);
        Object[] objArr2 = new Object[iN];
        int i11 = iN - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object objA = N.a(objArr[i14], i14);
            int iHashCode = objA.hashCode();
            int iB = AbstractC1765u.b(iHashCode);
            while (true) {
                int i15 = iB & i11;
                Object obj2 = objArr2[i15];
                if (obj2 == null) {
                    objArr[i13] = objA;
                    objArr2[i15] = objA;
                    i12 += iHashCode;
                    i13++;
                    break;
                }
                if (obj2.equals(objA)) {
                    break;
                }
                iB++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new Z(obj3);
        }
        if (n(i13) < iN / 2) {
            return p(i13, objArr);
        }
        if (A(i13, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new T(objArr, i12, objArr2, i11, i13);
    }

    public static B q(Collection collection) {
        if ((collection instanceof B) && !(collection instanceof SortedSet)) {
            B b10 = (B) collection;
            if (!b10.h()) {
                return b10;
            }
        }
        Object[] array = collection.toArray();
        return p(array.length, array);
    }

    public static B r(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? p(objArr.length, (Object[]) objArr.clone()) : w(objArr[0]);
        }
        return u();
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static B u() {
        return T.f23111i;
    }

    public static B w(Object obj) {
        return new Z(obj);
    }

    public static B x(Object obj, Object obj2) {
        return p(2, obj, obj2);
    }

    public static B y(Object obj, Object obj2, Object obj3) {
        return p(3, obj, obj2, obj3);
    }

    public static B z(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return p(5, obj, obj2, obj3, obj4, obj5);
    }

    @Override // com.google.common.collect.AbstractC1766v
    public AbstractC1768x b() {
        AbstractC1768x abstractC1768x = this.f23061b;
        if (abstractC1768x != null) {
            return abstractC1768x;
        }
        AbstractC1768x abstractC1768xS = s();
        this.f23061b = abstractC1768xS;
        return abstractC1768xS;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof B) && t() && ((B) obj).t() && hashCode() != obj.hashCode()) {
            return false;
        }
        return Y.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return Y.d(this);
    }

    @Override // com.google.common.collect.AbstractC1766v
    /* JADX INFO: renamed from: i */
    public abstract c0 iterator();

    AbstractC1768x s() {
        return AbstractC1768x.l(toArray());
    }

    boolean t() {
        return false;
    }

    @Override // com.google.common.collect.AbstractC1766v
    Object writeReplace() {
        return new b(toArray());
    }
}
