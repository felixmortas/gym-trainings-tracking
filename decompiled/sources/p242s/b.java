package p242s;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2392i;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Collection, Set, Kb.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f35414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f35415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f35416c;

    private final class a extends g {
        public a() {
            super(b.this.g());
        }

        @Override // p242s.g
        protected Object b(int i10) {
            return b.this.n(i10);
        }

        @Override // p242s.g
        protected void d(int i10) {
            b.this.h(i10);
        }
    }

    public b() {
        this(0, 1, null);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i10;
        int iC;
        int iG = g();
        if (obj == null) {
            iC = d.d(this);
            i10 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i10 = iHashCode;
            iC = d.c(this, obj, iHashCode);
        }
        if (iC >= 0) {
            return false;
        }
        int i11 = ~iC;
        if (iG >= e().length) {
            int i12 = 8;
            if (iG >= 8) {
                i12 = (iG >> 1) + iG;
            } else if (iG < 4) {
                i12 = 4;
            }
            int[] iArrE = e();
            Object[] objArrC = c();
            d.a(this, i12);
            if (iG != g()) {
                throw new ConcurrentModificationException();
            }
            if (!(e().length == 0)) {
                AbstractC2392i.j(iArrE, e(), 0, 0, iArrE.length, 6, null);
                AbstractC2392i.k(objArrC, c(), 0, 0, objArrC.length, 6, null);
            }
        }
        if (i11 < iG) {
            int i13 = i11 + 1;
            AbstractC2392i.f(e(), e(), i13, i11, iG);
            AbstractC2392i.h(c(), c(), i13, i11, iG);
        }
        if (iG != g() || i11 >= e().length) {
            throw new ConcurrentModificationException();
        }
        e()[i11] = i10;
        c()[i11] = obj;
        m(g() + 1);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection elements) {
        q.g(elements, "elements");
        b(g() + elements.size());
        Iterator it = elements.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final void b(int i10) {
        int iG = g();
        if (e().length < i10) {
            int[] iArrE = e();
            Object[] objArrC = c();
            d.a(this, i10);
            if (g() > 0) {
                AbstractC2392i.j(iArrE, e(), 0, 0, g(), 6, null);
                AbstractC2392i.k(objArrC, c(), 0, 0, g(), 6, null);
            }
        }
        if (g() != iG) {
            throw new ConcurrentModificationException();
        }
    }

    public final Object[] c() {
        return this.f35415b;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        if (g() != 0) {
            l(p255t.a.f35813a);
            i(p255t.a.f35815c);
            m(0);
        }
        if (g() != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection elements) {
        q.g(elements, "elements");
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int[] e() {
        return this.f35414a;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || size() != ((Set) obj).size()) {
            return false;
        }
        try {
            int iG = g();
            for (int i10 = 0; i10 < iG; i10++) {
                if (!((Set) obj).contains(n(i10))) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public int f() {
        return this.f35416c;
    }

    public final int g() {
        return this.f35416c;
    }

    public final Object h(int i10) {
        int i11;
        Object[] objArr;
        int iG = g();
        Object obj = c()[i10];
        if (iG <= 1) {
            clear();
            return obj;
        }
        int i12 = iG - 1;
        if (e().length <= 8 || g() >= e().length / 3) {
            if (i10 < i12) {
                int i13 = i10 + 1;
                AbstractC2392i.f(e(), e(), i10, i13, iG);
                AbstractC2392i.h(c(), c(), i10, i13, iG);
            }
            c()[i12] = null;
        } else {
            int iG2 = g() > 8 ? g() + (g() >> 1) : 8;
            int[] iArrE = e();
            Object[] objArrC = c();
            d.a(this, iG2);
            if (i10 > 0) {
                AbstractC2392i.j(iArrE, e(), 0, 0, i10, 6, null);
                objArr = objArrC;
                AbstractC2392i.k(objArr, c(), 0, 0, i10, 6, null);
                i11 = i10;
            } else {
                i11 = i10;
                objArr = objArrC;
            }
            if (i11 < i12) {
                int i14 = i11 + 1;
                AbstractC2392i.f(iArrE, e(), i11, i14, iG);
                AbstractC2392i.h(objArr, c(), i11, i14, iG);
            }
        }
        if (iG != g()) {
            throw new ConcurrentModificationException();
        }
        m(i12);
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArrE = e();
        int iG = g();
        int i10 = 0;
        for (int i11 = 0; i11 < iG; i11++) {
            i10 += iArrE[i11];
        }
        return i10;
    }

    public final void i(Object[] objArr) {
        q.g(objArr, "<set-?>");
        this.f35415b = objArr;
    }

    public final int indexOf(Object obj) {
        return obj == null ? d.d(this) : d.c(this, obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return g() <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new a();
    }

    public final void l(int[] iArr) {
        q.g(iArr, "<set-?>");
        this.f35414a = iArr;
    }

    public final void m(int i10) {
        this.f35416c = i10;
    }

    public final Object n(int i10) {
        return c()[i10];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        h(iIndexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection elements) {
        q.g(elements, "elements");
        Iterator it = elements.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection elements) {
        q.g(elements, "elements");
        boolean z10 = false;
        for (int iG = g() - 1; -1 < iG; iG--) {
            if (!AbstractC2399p.V(elements, c()[iG])) {
                h(iG);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return f();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return AbstractC2392i.m(this.f35415b, 0, this.f35416c);
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(g() * 14);
        sb2.append('{');
        int iG = g();
        for (int i10 = 0; i10 < iG; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            Object objN = n(i10);
            if (objN != this) {
                sb2.append(objN);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        q.f(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public b(int i10) {
        this.f35414a = p255t.a.f35813a;
        this.f35415b = p255t.a.f35815c;
        if (i10 > 0) {
            d.a(this, i10);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] array) {
        q.g(array, "array");
        Object[] result = c.a(array, this.f35416c);
        AbstractC2392i.h(this.f35415b, result, 0, 0, this.f35416c);
        q.f(result, "result");
        return result;
    }

    public /* synthetic */ b(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}
