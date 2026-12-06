package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C1758m extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Object f23181j = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Object f23182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient int[] f23183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient Object[] f23184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    transient Object[] f23185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient int f23186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient int f23187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient Set f23188g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient Set f23189h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private transient Collection f23190i;

    /* JADX INFO: renamed from: com.google.common.collect.m$a */
    class a extends e {
        a() {
            super(C1758m.this, null);
        }

        @Override // com.google.common.collect.C1758m.e
        Object d(int i10) {
            return C1758m.this.I(i10);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.m$b */
    class b extends e {
        b() {
            super(C1758m.this, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.C1758m.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map.Entry d(int i10) {
            return C1758m.this.new g(i10);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.m$c */
    class c extends e {
        c() {
            super(C1758m.this, null);
        }

        @Override // com.google.common.collect.C1758m.e
        Object d(int i10) {
            return C1758m.this.Y(i10);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.m$d */
    class d extends AbstractSet {
        d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C1758m.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map mapY = C1758m.this.y();
            if (mapY != null) {
                return mapY.entrySet().contains(obj);
            }
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                int iF = C1758m.this.F(entry.getKey());
                if (iF != -1 && K6.j.a(C1758m.this.Y(iF), entry.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return C1758m.this.A();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iD;
            int iF;
            Map mapY = C1758m.this.y();
            if (mapY != null) {
                return mapY.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (C1758m.this.L() || (iF = AbstractC1759n.f(entry.getKey(), entry.getValue(), (iD = C1758m.this.D()), C1758m.this.P(), C1758m.this.N(), C1758m.this.O(), C1758m.this.Q())) == -1) {
                return false;
            }
            C1758m.this.K(iF, iD);
            C1758m.e(C1758m.this);
            C1758m.this.E();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1758m.this.size();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.m$f */
    class f extends AbstractSet {
        f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C1758m.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return C1758m.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return C1758m.this.J();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map mapY = C1758m.this.y();
            if (mapY != null) {
                return mapY.keySet().remove(obj);
            }
            return C1758m.this.M(obj) != C1758m.f23181j;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return C1758m.this.size();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.m$g */
    final class g extends AbstractC1750e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f23200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f23201b;

        g(int i10) {
            this.f23200a = C1758m.this.I(i10);
            this.f23201b = i10;
        }

        private void a() {
            int i10 = this.f23201b;
            if (i10 == -1 || i10 >= C1758m.this.size() || !K6.j.a(this.f23200a, C1758m.this.I(this.f23201b))) {
                this.f23201b = C1758m.this.F(this.f23200a);
            }
        }

        @Override // com.google.common.collect.AbstractC1750e, java.util.Map.Entry
        public Object getKey() {
            return this.f23200a;
        }

        @Override // com.google.common.collect.AbstractC1750e, java.util.Map.Entry
        public Object getValue() {
            Map mapY = C1758m.this.y();
            if (mapY != null) {
                return M.a(mapY.get(this.f23200a));
            }
            a();
            int i10 = this.f23201b;
            return i10 == -1 ? M.b() : C1758m.this.Y(i10);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Map mapY = C1758m.this.y();
            if (mapY != null) {
                return M.a(mapY.put(this.f23200a, obj));
            }
            a();
            int i10 = this.f23201b;
            if (i10 == -1) {
                C1758m.this.put(this.f23200a, obj);
                return M.b();
            }
            Object objY = C1758m.this.Y(i10);
            C1758m.this.X(this.f23201b, obj);
            return objY;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.m$h */
    class h extends AbstractCollection {
        h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            C1758m.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return C1758m.this.Z();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return C1758m.this.size();
        }
    }

    C1758m() {
        G(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int D() {
        return (1 << (this.f23186e & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int F(Object obj) {
        if (L()) {
            return -1;
        }
        int iC = AbstractC1765u.c(obj);
        int iD = D();
        int iH = AbstractC1759n.h(P(), iC & iD);
        if (iH == 0) {
            return -1;
        }
        int iB = AbstractC1759n.b(iC, iD);
        do {
            int i10 = iH - 1;
            int iZ = z(i10);
            if (AbstractC1759n.b(iZ, iD) == iB && K6.j.a(obj, I(i10))) {
                return i10;
            }
            iH = AbstractC1759n.c(iZ, iD);
        } while (iH != 0);
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object I(int i10) {
        return O()[i10];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object M(Object obj) {
        if (L()) {
            return f23181j;
        }
        int iD = D();
        int iF = AbstractC1759n.f(obj, null, iD, P(), N(), O(), null);
        if (iF == -1) {
            return f23181j;
        }
        Object objY = Y(iF);
        K(iF, iD);
        this.f23187f--;
        E();
        return objY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] N() {
        int[] iArr = this.f23183b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] O() {
        Object[] objArr = this.f23184c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object P() {
        Object obj = this.f23182a;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] Q() {
        Object[] objArr = this.f23185d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private void S(int i10) {
        int iMin;
        int length = N().length;
        if (i10 <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        R(iMin);
    }

    private int T(int i10, int i11, int i12, int i13) {
        Object objA = AbstractC1759n.a(i11);
        int i14 = i11 - 1;
        if (i13 != 0) {
            AbstractC1759n.i(objA, i12 & i14, i13 + 1);
        }
        Object objP = P();
        int[] iArrN = N();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iH = AbstractC1759n.h(objP, i15);
            while (iH != 0) {
                int i16 = iH - 1;
                int i17 = iArrN[i16];
                int iB = AbstractC1759n.b(i17, i10) | i15;
                int i18 = iB & i14;
                int iH2 = AbstractC1759n.h(objA, i18);
                AbstractC1759n.i(objA, i18, iH);
                iArrN[i16] = AbstractC1759n.d(iB, iH2, i14);
                iH = AbstractC1759n.c(i17, i10);
            }
        }
        this.f23182a = objA;
        V(i14);
        return i14;
    }

    private void U(int i10, int i11) {
        N()[i10] = i11;
    }

    private void V(int i10) {
        this.f23186e = AbstractC1759n.d(this.f23186e, 32 - Integer.numberOfLeadingZeros(i10), 31);
    }

    private void W(int i10, Object obj) {
        O()[i10] = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(int i10, Object obj) {
        Q()[i10] = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object Y(int i10) {
        return Q()[i10];
    }

    static /* synthetic */ int e(C1758m c1758m) {
        int i10 = c1758m.f23187f;
        c1758m.f23187f = i10 - 1;
        return i10;
    }

    public static C1758m r() {
        return new C1758m();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i10 = objectInputStream.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException("Invalid size: " + i10);
        }
        G(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator itA = A();
        while (itA.hasNext()) {
            Map.Entry entry = (Map.Entry) itA.next();
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    public static C1758m x(int i10) {
        return new C1758m(i10);
    }

    private int z(int i10) {
        return N()[i10];
    }

    Iterator A() {
        Map mapY = y();
        return mapY != null ? mapY.entrySet().iterator() : new b();
    }

    int B() {
        return isEmpty() ? -1 : 0;
    }

    int C(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.f23187f) {
            return i11;
        }
        return -1;
    }

    void E() {
        this.f23186e += 32;
    }

    void G(int i10) {
        K6.m.e(i10 >= 0, "Expected size must be >= 0");
        this.f23186e = com.google.common.primitives.f.e(i10, 1, 1073741823);
    }

    void H(int i10, Object obj, Object obj2, int i11, int i12) {
        U(i10, AbstractC1759n.d(i11, 0, i12));
        W(i10, obj);
        X(i10, obj2);
    }

    Iterator J() {
        Map mapY = y();
        return mapY != null ? mapY.keySet().iterator() : new a();
    }

    void K(int i10, int i11) {
        Object objP = P();
        int[] iArrN = N();
        Object[] objArrO = O();
        Object[] objArrQ = Q();
        int size = size();
        int i12 = size - 1;
        if (i10 >= i12) {
            objArrO[i10] = null;
            objArrQ[i10] = null;
            iArrN[i10] = 0;
            return;
        }
        Object obj = objArrO[i12];
        objArrO[i10] = obj;
        objArrQ[i10] = objArrQ[i12];
        objArrO[i12] = null;
        objArrQ[i12] = null;
        iArrN[i10] = iArrN[i12];
        iArrN[i12] = 0;
        int iC = AbstractC1765u.c(obj) & i11;
        int iH = AbstractC1759n.h(objP, iC);
        if (iH == size) {
            AbstractC1759n.i(objP, iC, i10 + 1);
            return;
        }
        while (true) {
            int i13 = iH - 1;
            int i14 = iArrN[i13];
            int iC2 = AbstractC1759n.c(i14, i11);
            if (iC2 == size) {
                iArrN[i13] = AbstractC1759n.d(i14, i10 + 1, i11);
                return;
            }
            iH = iC2;
        }
    }

    boolean L() {
        return this.f23182a == null;
    }

    void R(int i10) {
        this.f23183b = Arrays.copyOf(N(), i10);
        this.f23184c = Arrays.copyOf(O(), i10);
        this.f23185d = Arrays.copyOf(Q(), i10);
    }

    Iterator Z() {
        Map mapY = y();
        return mapY != null ? mapY.values().iterator() : new c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (L()) {
            return;
        }
        E();
        Map mapY = y();
        if (mapY != null) {
            this.f23186e = com.google.common.primitives.f.e(size(), 3, 1073741823);
            mapY.clear();
            this.f23182a = null;
            this.f23187f = 0;
            return;
        }
        Arrays.fill(O(), 0, this.f23187f, (Object) null);
        Arrays.fill(Q(), 0, this.f23187f, (Object) null);
        AbstractC1759n.g(P());
        Arrays.fill(N(), 0, this.f23187f, 0);
        this.f23187f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map mapY = y();
        if (mapY != null) {
            return mapY.containsKey(obj);
        }
        return F(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        Map mapY = y();
        if (mapY != null) {
            return mapY.containsValue(obj);
        }
        for (int i10 = 0; i10 < this.f23187f; i10++) {
            if (K6.j.a(obj, Y(i10))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.f23189h;
        if (set != null) {
            return set;
        }
        Set setT = t();
        this.f23189h = setT;
        return setT;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Map mapY = y();
        if (mapY != null) {
            return mapY.get(obj);
        }
        int iF = F(obj);
        if (iF == -1) {
            return null;
        }
        n(iF);
        return Y(iF);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.f23188g;
        if (set != null) {
            return set;
        }
        Set setV = v();
        this.f23188g = setV;
        return setV;
    }

    void n(int i10) {
    }

    int o(int i10, int i11) {
        return i10 - 1;
    }

    int p() {
        K6.m.q(L(), "Arrays already allocated");
        int i10 = this.f23186e;
        int iJ = AbstractC1759n.j(i10);
        this.f23182a = AbstractC1759n.a(iJ);
        V(iJ - 1);
        this.f23183b = new int[i10];
        this.f23184c = new Object[i10];
        this.f23185d = new Object[i10];
        return i10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        if (L()) {
            p();
        }
        Map mapY = y();
        if (mapY != null) {
            return mapY.put(obj, obj2);
        }
        int[] iArrN = N();
        Object[] objArrO = O();
        Object[] objArrQ = Q();
        int i10 = this.f23187f;
        int i11 = i10 + 1;
        int iC = AbstractC1765u.c(obj);
        int iD = D();
        int i12 = iC & iD;
        int iH = AbstractC1759n.h(P(), i12);
        if (iH != 0) {
            int iB = AbstractC1759n.b(iC, iD);
            int i13 = 0;
            while (true) {
                int i14 = iH - 1;
                int i15 = iArrN[i14];
                if (AbstractC1759n.b(i15, iD) == iB && K6.j.a(obj, objArrO[i14])) {
                    Object obj3 = objArrQ[i14];
                    objArrQ[i14] = obj2;
                    n(i14);
                    return obj3;
                }
                int iC2 = AbstractC1759n.c(i15, iD);
                i13++;
                if (iC2 == 0) {
                    if (i13 < 9) {
                        if (i11 <= iD) {
                            iArrN[i14] = AbstractC1759n.d(i15, i11, iD);
                            break;
                        }
                        iD = T(iD, AbstractC1759n.e(iD), iC, i10);
                        break;
                    }
                    return q().put(obj, obj2);
                }
                obj = obj;
                obj2 = obj2;
                iH = iC2;
            }
        } else if (i11 > iD) {
            iD = T(iD, AbstractC1759n.e(iD), iC, i10);
        } else {
            AbstractC1759n.i(P(), i12, i11);
        }
        int i16 = iD;
        S(i11);
        H(i10, obj, obj2, iC, i16);
        this.f23187f = i11;
        E();
        return null;
    }

    Map q() {
        Map mapU = u(D() + 1);
        int iB = B();
        while (iB >= 0) {
            mapU.put(I(iB), Y(iB));
            iB = C(iB);
        }
        this.f23182a = mapU;
        this.f23183b = null;
        this.f23184c = null;
        this.f23185d = null;
        E();
        return mapU;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        Map mapY = y();
        if (mapY != null) {
            return mapY.remove(obj);
        }
        Object objM = M(obj);
        if (objM == f23181j) {
            return null;
        }
        return objM;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map mapY = y();
        return mapY != null ? mapY.size() : this.f23187f;
    }

    Set t() {
        return new d();
    }

    Map u(int i10) {
        return new LinkedHashMap(i10, 1.0f);
    }

    Set v() {
        return new f();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection collection = this.f23190i;
        if (collection != null) {
            return collection;
        }
        Collection collectionW = w();
        this.f23190i = collectionW;
        return collectionW;
    }

    Collection w() {
        return new h();
    }

    Map y() {
        Object obj = this.f23182a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    C1758m(int i10) {
        G(i10);
    }

    /* JADX INFO: renamed from: com.google.common.collect.m$e */
    private abstract class e implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f23196b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f23197c;

        private e() {
            this.f23195a = C1758m.this.f23186e;
            this.f23196b = C1758m.this.B();
            this.f23197c = -1;
        }

        private void b() {
            if (C1758m.this.f23186e != this.f23195a) {
                throw new ConcurrentModificationException();
            }
        }

        abstract Object d(int i10);

        void e() {
            this.f23195a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f23196b >= 0;
        }

        @Override // java.util.Iterator
        public Object next() {
            b();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f23196b;
            this.f23197c = i10;
            Object objD = d(i10);
            this.f23196b = C1758m.this.C(this.f23196b);
            return objD;
        }

        @Override // java.util.Iterator
        public void remove() {
            b();
            AbstractC1756k.c(this.f23197c >= 0);
            e();
            C1758m c1758m = C1758m.this;
            c1758m.remove(c1758m.I(this.f23197c));
            this.f23196b = C1758m.this.o(this.f23196b, this.f23197c);
            this.f23197c = -1;
        }

        /* synthetic */ e(C1758m c1758m, a aVar) {
            this();
        }
    }
}
