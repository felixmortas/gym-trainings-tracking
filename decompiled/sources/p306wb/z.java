package p306wb;

import Ob.k;
import Qb.g;
import Rb.m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import p293vb.w;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class z extends y {

    public static final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterable f37515a;

        public a(Iterable iterable) {
            this.f37515a = iterable;
        }

        @Override // Qb.g
        public Iterator iterator() {
            return this.f37515a.iterator();
        }
    }

    public static boolean[] A0(Collection collection) {
        q.g(collection, "<this>");
        boolean[] zArr = new boolean[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            zArr[i10] = ((Boolean) it.next()).booleanValue();
            i10++;
        }
        return zArr;
    }

    public static final Collection B0(Iterable iterable, Collection destination) {
        q.g(iterable, "<this>");
        q.g(destination, "destination");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    public static float[] C0(Collection collection) {
        q.g(collection, "<this>");
        float[] fArr = new float[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            fArr[i10] = ((Number) it.next()).floatValue();
            i10++;
        }
        return fArr;
    }

    public static HashSet D0(Iterable iterable) {
        q.g(iterable, "<this>");
        return (HashSet) B0(iterable, new HashSet(N.e(AbstractC2401s.u(iterable, 12))));
    }

    public static int[] E0(Collection collection) {
        q.g(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            iArr[i10] = ((Number) it.next()).intValue();
            i10++;
        }
        return iArr;
    }

    public static List F0(Iterable iterable) {
        q.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return r.q(G0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return r.k();
        }
        if (size != 1) {
            return H0(collection);
        }
        return AbstractC2400q.e(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static final List G0(Iterable iterable) {
        q.g(iterable, "<this>");
        return iterable instanceof Collection ? H0((Collection) iterable) : (List) B0(iterable, new ArrayList());
    }

    public static List H0(Collection collection) {
        q.g(collection, "<this>");
        return new ArrayList(collection);
    }

    public static Set I0(Iterable iterable) {
        q.g(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) B0(iterable, new LinkedHashSet());
    }

    public static Set J0(Iterable iterable) {
        q.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return W.h((Set) B0(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return W.e();
        }
        if (size != 1) {
            return (Set) B0(iterable, new LinkedHashSet(N.e(collection.size())));
        }
        return V.d(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static List K0(Iterable iterable, Iterable other) {
        q.g(iterable, "<this>");
        q.g(other, "other");
        Iterator it = iterable.iterator();
        Iterator it2 = other.iterator();
        ArrayList arrayList = new ArrayList(Math.min(AbstractC2401s.u(iterable, 10), AbstractC2401s.u(other, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(w.a(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static boolean S(Iterable iterable) {
        q.g(iterable, "<this>");
        return iterable instanceof Collection ? !((Collection) iterable).isEmpty() : iterable.iterator().hasNext();
    }

    public static g T(Iterable iterable) {
        q.g(iterable, "<this>");
        return new a(iterable);
    }

    public static double U(Iterable iterable) {
        q.g(iterable, "<this>");
        Iterator it = iterable.iterator();
        double dFloatValue = 0.0d;
        int i10 = 0;
        while (it.hasNext()) {
            dFloatValue += (double) ((Number) it.next()).floatValue();
            i10++;
            if (i10 < 0) {
                r.s();
            }
        }
        if (i10 == 0) {
            return Double.NaN;
        }
        return dFloatValue / ((double) i10);
    }

    public static boolean V(Iterable iterable, Object obj) {
        q.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        return g0(iterable, obj) >= 0;
    }

    public static List W(Iterable iterable) {
        q.g(iterable, "<this>");
        return F0(I0(iterable));
    }

    public static List X(Iterable iterable, int i10) {
        ArrayList arrayList;
        q.g(iterable, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return F0(iterable);
        }
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size() - i10;
            if (size <= 0) {
                return r.k();
            }
            if (size == 1) {
                return AbstractC2400q.e(l0(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    int size2 = collection.size();
                    while (i10 < size2) {
                        arrayList.add(((List) iterable).get(i10));
                        i10++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i10);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i11 = 0;
        for (Object obj : iterable) {
            if (i11 >= i10) {
                arrayList.add(obj);
            } else {
                i11++;
            }
        }
        return r.q(arrayList);
    }

    public static List Y(List list, int i10) {
        q.g(list, "<this>");
        if (i10 >= 0) {
            return z0(list, k.d(list.size() - i10, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    public static List Z(Iterable iterable) {
        q.g(iterable, "<this>");
        return (List) a0(iterable, new ArrayList());
    }

    public static Collection a0(Iterable iterable, Collection destination) {
        q.g(iterable, "<this>");
        q.g(destination, "destination");
        for (Object obj : iterable) {
            if (obj != null) {
                destination.add(obj);
            }
        }
        return destination;
    }

    public static Object b0(Iterable iterable) {
        q.g(iterable, "<this>");
        if (iterable instanceof List) {
            return c0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static Object c0(List list) {
        q.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static Object d0(Iterable iterable) {
        q.g(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static Object e0(List list) {
        q.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object f0(List list, int i10) {
        q.g(list, "<this>");
        if (i10 < 0 || i10 >= list.size()) {
            return null;
        }
        return list.get(i10);
    }

    public static final int g0(Iterable iterable, Object obj) {
        q.g(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i10 = 0;
        for (Object obj2 : iterable) {
            if (i10 < 0) {
                r.t();
            }
            if (q.b(obj, obj2)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static final Appendable h0(Iterable iterable, Appendable buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1 function1) throws IOException {
        q.g(iterable, "<this>");
        q.g(buffer, "buffer");
        q.g(separator, "separator");
        q.g(prefix, "prefix");
        q.g(postfix, "postfix");
        q.g(truncated, "truncated");
        buffer.append(prefix);
        int i11 = 0;
        for (Object obj : iterable) {
            i11++;
            if (i11 > 1) {
                buffer.append(separator);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            m.a(buffer, obj, function1);
        }
        if (i10 >= 0 && i11 > i10) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final String j0(Iterable iterable, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1 function1) {
        q.g(iterable, "<this>");
        q.g(separator, "separator");
        q.g(prefix, "prefix");
        q.g(postfix, "postfix");
        q.g(truncated, "truncated");
        String string = ((StringBuilder) h0(iterable, new StringBuilder(), separator, prefix, postfix, i10, truncated, function1)).toString();
        q.f(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String k0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        CharSequence charSequence5 = charSequence4;
        Function1 function2 = function1;
        return j0(iterable, charSequence, charSequence2, charSequence3, i10, charSequence5, function2);
    }

    public static final Object l0(Iterable iterable) {
        q.g(iterable, "<this>");
        if (iterable instanceof List) {
            return m0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static Object m0(List list) {
        q.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(r.m(list));
    }

    public static Object n0(List list) {
        q.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static Comparable o0(Iterable iterable) {
        q.g(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static List p0(Iterable iterable, Iterable elements) {
        q.g(iterable, "<this>");
        q.g(elements, "elements");
        if (iterable instanceof Collection) {
            return q0((Collection) iterable, elements);
        }
        ArrayList arrayList = new ArrayList();
        AbstractC2405w.y(arrayList, iterable);
        AbstractC2405w.y(arrayList, elements);
        return arrayList;
    }

    public static List q0(Collection collection, Iterable elements) {
        q.g(collection, "<this>");
        q.g(elements, "elements");
        if (!(elements instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            AbstractC2405w.y(arrayList, elements);
            return arrayList;
        }
        Collection collection2 = (Collection) elements;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static List r0(Collection collection, Object obj) {
        q.g(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static List s0(Iterable iterable) {
        q.g(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return F0(iterable);
        }
        List listG0 = G0(iterable);
        y.R(listG0);
        return listG0;
    }

    public static Object t0(Iterable iterable) {
        q.g(iterable, "<this>");
        if (iterable instanceof List) {
            return u0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    public static final Object u0(List list) {
        q.g(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    public static Object v0(List list) {
        q.g(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static List w0(List list, Ob.g indices) {
        q.g(list, "<this>");
        q.g(indices, "indices");
        return indices.isEmpty() ? r.k() : F0(list.subList(indices.b().intValue(), indices.c().intValue() + 1));
    }

    public static List x0(Iterable iterable) {
        q.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List listG0 = G0(iterable);
            AbstractC2404v.w(listG0);
            return listG0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return F0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        AbstractC2395l.s((Comparable[]) array);
        return AbstractC2395l.d(array);
    }

    public static List y0(Iterable iterable, Comparator comparator) {
        q.g(iterable, "<this>");
        q.g(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List listG0 = G0(iterable);
            AbstractC2404v.x(listG0, comparator);
            return listG0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return F0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        AbstractC2395l.t(array, comparator);
        return AbstractC2395l.d(array);
    }

    public static List z0(Iterable iterable, int i10) {
        q.g(iterable, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return r.k();
        }
        if (iterable instanceof Collection) {
            if (i10 >= ((Collection) iterable).size()) {
                return F0(iterable);
            }
            if (i10 == 1) {
                return AbstractC2400q.e(b0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i10);
        Iterator it = iterable.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i11++;
            if (i11 == i10) {
                break;
            }
        }
        return r.q(arrayList);
    }
}
