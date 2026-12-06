package p319xb;

import Ob.k;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2386c;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements Map, Serializable, Kb.e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f38284n = new a(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final d f38285o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f38286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f38287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f38288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f38289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f38290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f38291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f38292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f38293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f38294i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p319xb.f f38295j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private g f38296k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private p319xb.e f38297l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f38298m;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int c(int i10) {
            return Integer.highestOneBit(k.d(i10, 1) * 3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int d(int i10) {
            return Integer.numberOfLeadingZeros(i10) + 1;
        }

        public final d e() {
            return d.f38285o;
        }

        private a() {
        }
    }

    public static final class b extends C0660d implements Iterator, Kb.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(d map) {
            super(map);
            q.g(map, "map");
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public c next() {
            b();
            if (d() >= f().f38291f) {
                throw new NoSuchElementException();
            }
            int iD = d();
            h(iD + 1);
            i(iD);
            c cVar = new c(f(), e());
            g();
            return cVar;
        }

        public final void k(StringBuilder sb2) {
            q.g(sb2, "sb");
            if (d() >= f().f38291f) {
                throw new NoSuchElementException();
            }
            int iD = d();
            h(iD + 1);
            i(iD);
            Object obj = f().f38286a[e()];
            if (obj == f()) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj);
            }
            sb2.append('=');
            Object[] objArr = f().f38287b;
            q.d(objArr);
            Object obj2 = objArr[e()];
            if (obj2 == f()) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj2);
            }
            g();
        }

        public final int l() {
            if (d() >= f().f38291f) {
                throw new NoSuchElementException();
            }
            int iD = d();
            h(iD + 1);
            i(iD);
            Object obj = f().f38286a[e()];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = f().f38287b;
            q.d(objArr);
            Object obj2 = objArr[e()];
            int iHashCode2 = iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
            g();
            return iHashCode2;
        }
    }

    public static final class c implements Map.Entry, Kb.e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f38299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f38300b;

        public c(d map, int i10) {
            q.g(map, "map");
            this.f38299a = map;
            this.f38300b = i10;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return q.b(entry.getKey(), getKey()) && q.b(entry.getValue(), getValue());
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f38299a.f38286a[this.f38300b];
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            Object[] objArr = this.f38299a.f38287b;
            q.d(objArr);
            return objArr[this.f38300b];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            Object value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            this.f38299a.l();
            Object[] objArrJ = this.f38299a.j();
            int i10 = this.f38300b;
            Object obj2 = objArrJ[i10];
            objArrJ[i10] = obj;
            return obj2;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getKey());
            sb2.append('=');
            sb2.append(getValue());
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: xb.d$d, reason: collision with other inner class name */
    public static class C0660d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f38301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f38302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f38303c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f38304d;

        public C0660d(d map) {
            q.g(map, "map");
            this.f38301a = map;
            this.f38303c = -1;
            this.f38304d = map.f38293h;
            g();
        }

        public final void b() {
            if (this.f38301a.f38293h != this.f38304d) {
                throw new ConcurrentModificationException();
            }
        }

        public final int d() {
            return this.f38302b;
        }

        public final int e() {
            return this.f38303c;
        }

        public final d f() {
            return this.f38301a;
        }

        public final void g() {
            while (this.f38302b < this.f38301a.f38291f) {
                int[] iArr = this.f38301a.f38288c;
                int i10 = this.f38302b;
                if (iArr[i10] >= 0) {
                    return;
                } else {
                    this.f38302b = i10 + 1;
                }
            }
        }

        public final void h(int i10) {
            this.f38302b = i10;
        }

        public final boolean hasNext() {
            return this.f38302b < this.f38301a.f38291f;
        }

        public final void i(int i10) {
            this.f38303c = i10;
        }

        public final void remove() {
            b();
            if (this.f38303c == -1) {
                throw new IllegalStateException("Call next() before removing element from the iterator.");
            }
            this.f38301a.l();
            this.f38301a.L(this.f38303c);
            this.f38303c = -1;
            this.f38304d = this.f38301a.f38293h;
        }
    }

    public static final class e extends C0660d implements Iterator, Kb.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d map) {
            super(map);
            q.g(map, "map");
        }

        @Override // java.util.Iterator
        public Object next() {
            b();
            if (d() >= f().f38291f) {
                throw new NoSuchElementException();
            }
            int iD = d();
            h(iD + 1);
            i(iD);
            Object obj = f().f38286a[e()];
            g();
            return obj;
        }
    }

    public static final class f extends C0660d implements Iterator, Kb.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(d map) {
            super(map);
            q.g(map, "map");
        }

        @Override // java.util.Iterator
        public Object next() {
            b();
            if (d() >= f().f38291f) {
                throw new NoSuchElementException();
            }
            int iD = d();
            h(iD + 1);
            i(iD);
            Object[] objArr = f().f38287b;
            q.d(objArr);
            Object obj = objArr[e()];
            g();
            return obj;
        }
    }

    static {
        d dVar = new d(0);
        dVar.f38298m = true;
        f38285o = dVar;
    }

    private d(Object[] objArr, Object[] objArr2, int[] iArr, int[] iArr2, int i10, int i11) {
        this.f38286a = objArr;
        this.f38287b = objArr2;
        this.f38288c = iArr;
        this.f38289d = iArr2;
        this.f38290e = i10;
        this.f38291f = i11;
        this.f38292g = f38284n.d(y());
    }

    private final int C(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f38292g;
    }

    private final boolean F(Collection collection) {
        boolean z10 = false;
        if (collection.isEmpty()) {
            return false;
        }
        r(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (G((Map.Entry) it.next())) {
                z10 = true;
            }
        }
        return z10;
    }

    private final boolean G(Map.Entry entry) {
        int i10 = i(entry.getKey());
        Object[] objArrJ = j();
        if (i10 >= 0) {
            objArrJ[i10] = entry.getValue();
            return true;
        }
        int i11 = (-i10) - 1;
        if (q.b(entry.getValue(), objArrJ[i11])) {
            return false;
        }
        objArrJ[i11] = entry.getValue();
        return true;
    }

    private final boolean H(int i10) {
        int iC = C(this.f38286a[i10]);
        int i11 = this.f38290e;
        while (true) {
            int[] iArr = this.f38289d;
            if (iArr[iC] == 0) {
                iArr[iC] = i10 + 1;
                this.f38288c[i10] = iC;
                return true;
            }
            i11--;
            if (i11 < 0) {
                return false;
            }
            iC = iC == 0 ? y() - 1 : iC - 1;
        }
    }

    private final void I() {
        this.f38293h++;
    }

    private final void J(int i10) {
        I();
        int i11 = 0;
        if (this.f38291f > size()) {
            m(false);
        }
        this.f38289d = new int[i10];
        this.f38292g = f38284n.d(i10);
        while (i11 < this.f38291f) {
            int i12 = i11 + 1;
            if (!H(i11)) {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
            i11 = i12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L(int i10) {
        p319xb.c.f(this.f38286a, i10);
        Object[] objArr = this.f38287b;
        if (objArr != null) {
            p319xb.c.f(objArr, i10);
        }
        M(this.f38288c[i10]);
        this.f38288c[i10] = -1;
        this.f38294i = size() - 1;
        I();
    }

    private final void M(int i10) {
        int iG = k.g(this.f38290e * 2, y() / 2);
        int i11 = 0;
        int i12 = i10;
        do {
            i10 = i10 == 0 ? y() - 1 : i10 - 1;
            i11++;
            if (i11 > this.f38290e) {
                this.f38289d[i12] = 0;
                return;
            }
            int[] iArr = this.f38289d;
            int i13 = iArr[i10];
            if (i13 == 0) {
                iArr[i12] = 0;
                return;
            }
            if (i13 < 0) {
                iArr[i12] = -1;
            } else {
                int i14 = i13 - 1;
                if (((C(this.f38286a[i14]) - i10) & (y() - 1)) >= i11) {
                    this.f38289d[i12] = i13;
                    this.f38288c[i14] = i12;
                }
                iG--;
            }
            i12 = i10;
            i11 = 0;
            iG--;
        } while (iG >= 0);
        this.f38289d[i12] = -1;
    }

    private final boolean P(int i10) {
        int iW = w();
        int i11 = this.f38291f;
        int i12 = iW - i11;
        int size = i11 - size();
        return i12 < i10 && i12 + size >= i10 && size >= w() / 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] j() {
        Object[] objArr = this.f38287b;
        if (objArr != null) {
            return objArr;
        }
        Object[] objArrD = p319xb.c.d(w());
        this.f38287b = objArrD;
        return objArrD;
    }

    private final void m(boolean z10) {
        int i10;
        Object[] objArr = this.f38287b;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i10 = this.f38291f;
            if (i11 >= i10) {
                break;
            }
            int[] iArr = this.f38288c;
            int i13 = iArr[i11];
            if (i13 >= 0) {
                Object[] objArr2 = this.f38286a;
                objArr2[i12] = objArr2[i11];
                if (objArr != null) {
                    objArr[i12] = objArr[i11];
                }
                if (z10) {
                    iArr[i12] = i13;
                    this.f38289d[i13] = i12 + 1;
                }
                i12++;
            }
            i11++;
        }
        p319xb.c.g(this.f38286a, i12, i10);
        if (objArr != null) {
            p319xb.c.g(objArr, i12, this.f38291f);
        }
        this.f38291f = i12;
    }

    private final boolean p(Map map) {
        return size() == map.size() && n(map.entrySet());
    }

    private final void q(int i10) {
        if (i10 < 0) {
            throw new OutOfMemoryError();
        }
        if (i10 > w()) {
            int iE = AbstractC2386c.f37500a.e(w(), i10);
            this.f38286a = p319xb.c.e(this.f38286a, iE);
            Object[] objArr = this.f38287b;
            this.f38287b = objArr != null ? p319xb.c.e(objArr, iE) : null;
            int[] iArrCopyOf = Arrays.copyOf(this.f38288c, iE);
            q.f(iArrCopyOf, "copyOf(...)");
            this.f38288c = iArrCopyOf;
            int iC = f38284n.c(iE);
            if (iC > y()) {
                J(iC);
            }
        }
    }

    private final void r(int i10) {
        if (P(i10)) {
            m(true);
        } else {
            q(this.f38291f + i10);
        }
    }

    private final int u(Object obj) {
        int iC = C(obj);
        int i10 = this.f38290e;
        while (true) {
            int i11 = this.f38289d[iC];
            if (i11 == 0) {
                return -1;
            }
            if (i11 > 0) {
                int i12 = i11 - 1;
                if (q.b(this.f38286a[i12], obj)) {
                    return i12;
                }
            }
            i10--;
            if (i10 < 0) {
                return -1;
            }
            iC = iC == 0 ? y() - 1 : iC - 1;
        }
    }

    private final int v(Object obj) {
        int i10 = this.f38291f;
        while (true) {
            i10--;
            if (i10 < 0) {
                return -1;
            }
            if (this.f38288c[i10] >= 0) {
                Object[] objArr = this.f38287b;
                q.d(objArr);
                if (q.b(objArr[i10], obj)) {
                    return i10;
                }
            }
        }
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.f38298m) {
            return new i(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    private final int y() {
        return this.f38289d.length;
    }

    public int A() {
        return this.f38294i;
    }

    public Collection B() {
        g gVar = this.f38296k;
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(this);
        this.f38296k = gVar2;
        return gVar2;
    }

    public final boolean D() {
        return this.f38298m;
    }

    public final e E() {
        return new e(this);
    }

    public final boolean K(Map.Entry entry) {
        q.g(entry, "entry");
        l();
        int iU = u(entry.getKey());
        if (iU < 0) {
            return false;
        }
        Object[] objArr = this.f38287b;
        q.d(objArr);
        if (!q.b(objArr[iU], entry.getValue())) {
            return false;
        }
        L(iU);
        return true;
    }

    public final boolean N(Object obj) {
        l();
        int iU = u(obj);
        if (iU < 0) {
            return false;
        }
        L(iU);
        return true;
    }

    public final boolean O(Object obj) {
        l();
        int iV = v(obj);
        if (iV < 0) {
            return false;
        }
        L(iV);
        return true;
    }

    public final f Q() {
        return new f(this);
    }

    @Override // java.util.Map
    public void clear() {
        l();
        int i10 = this.f38291f - 1;
        if (i10 >= 0) {
            int i11 = 0;
            while (true) {
                int[] iArr = this.f38288c;
                int i12 = iArr[i11];
                if (i12 >= 0) {
                    this.f38289d[i12] = 0;
                    iArr[i11] = -1;
                }
                if (i11 == i10) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        p319xb.c.g(this.f38286a, 0, this.f38291f);
        Object[] objArr = this.f38287b;
        if (objArr != null) {
            p319xb.c.g(objArr, 0, this.f38291f);
        }
        this.f38294i = 0;
        this.f38291f = 0;
        I();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return u(obj) >= 0;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return v(obj) >= 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return x();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof Map) && p((Map) obj);
        }
        return true;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        int iU = u(obj);
        if (iU < 0) {
            return null;
        }
        Object[] objArr = this.f38287b;
        q.d(objArr);
        return objArr[iU];
    }

    @Override // java.util.Map
    public int hashCode() {
        b bVarT = t();
        int iL = 0;
        while (bVarT.hasNext()) {
            iL += bVarT.l();
        }
        return iL;
    }

    public final int i(Object obj) {
        l();
        while (true) {
            int iC = C(obj);
            int iG = k.g(this.f38290e * 2, y() / 2);
            int i10 = 0;
            while (true) {
                int i11 = this.f38289d[iC];
                if (i11 <= 0) {
                    if (this.f38291f >= w()) {
                        r(1);
                        break;
                    }
                    int i12 = this.f38291f;
                    int i13 = i12 + 1;
                    this.f38291f = i13;
                    this.f38286a[i12] = obj;
                    this.f38288c[i12] = iC;
                    this.f38289d[iC] = i13;
                    this.f38294i = size() + 1;
                    I();
                    if (i10 > this.f38290e) {
                        this.f38290e = i10;
                    }
                    return i12;
                }
                if (q.b(this.f38286a[i11 - 1], obj)) {
                    return -i11;
                }
                i10++;
                if (i10 > iG) {
                    J(y() * 2);
                    break;
                }
                iC = iC == 0 ? y() - 1 : iC - 1;
            }
        }
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    public final Map k() {
        l();
        this.f38298m = true;
        if (size() > 0) {
            return this;
        }
        d dVar = f38285o;
        q.e(dVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return dVar;
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return z();
    }

    public final void l() {
        if (this.f38298m) {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean n(Collection m10) {
        q.g(m10, "m");
        for (Object obj : m10) {
            if (obj != null) {
                try {
                    if (!o((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean o(Map.Entry entry) {
        q.g(entry, "entry");
        int iU = u(entry.getKey());
        if (iU < 0) {
            return false;
        }
        Object[] objArr = this.f38287b;
        q.d(objArr);
        return q.b(objArr[iU], entry.getValue());
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        l();
        int i10 = i(obj);
        Object[] objArrJ = j();
        if (i10 >= 0) {
            objArrJ[i10] = obj2;
            return null;
        }
        int i11 = (-i10) - 1;
        Object obj3 = objArrJ[i11];
        objArrJ[i11] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public void putAll(Map from) {
        q.g(from, "from");
        l();
        F(from.entrySet());
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        l();
        int iU = u(obj);
        if (iU < 0) {
            return null;
        }
        Object[] objArr = this.f38287b;
        q.d(objArr);
        Object obj2 = objArr[iU];
        L(iU);
        return obj2;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return A();
    }

    public final b t() {
        return new b(this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((size() * 3) + 2);
        sb2.append("{");
        b bVarT = t();
        int i10 = 0;
        while (bVarT.hasNext()) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            bVarT.k(sb2);
            i10++;
        }
        sb2.append("}");
        String string = sb2.toString();
        q.f(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return B();
    }

    public final int w() {
        return this.f38286a.length;
    }

    public Set x() {
        p319xb.e eVar = this.f38297l;
        if (eVar != null) {
            return eVar;
        }
        p319xb.e eVar2 = new p319xb.e(this);
        this.f38297l = eVar2;
        return eVar2;
    }

    public Set z() {
        p319xb.f fVar = this.f38295j;
        if (fVar != null) {
            return fVar;
        }
        p319xb.f fVar2 = new p319xb.f(this);
        this.f38295j = fVar2;
        return fVar2;
    }

    public d() {
        this(8);
    }

    public d(int i10) {
        this(p319xb.c.d(i10), null, new int[i10], new int[f38284n.c(i10)], 2, 0);
    }
}
