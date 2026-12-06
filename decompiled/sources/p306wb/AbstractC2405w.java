package p306wb;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: wb.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2405w extends AbstractC2404v {
    public static final Collection A(Iterable iterable) {
        q.g(iterable, "<this>");
        return iterable instanceof Collection ? (Collection) iterable : z.F0(iterable);
    }

    private static final boolean B(Iterable iterable, Function1 function1, boolean z10) {
        Iterator it = iterable.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            if (((Boolean) function1.invoke(it.next())).booleanValue() == z10) {
                it.remove();
                z11 = true;
            }
        }
        return z11;
    }

    private static final boolean C(List list, Function1 function1, boolean z10) {
        int i10;
        if (!(list instanceof RandomAccess)) {
            q.e(list, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            return B(O.b(list), function1, z10);
        }
        int iM = r.m(list);
        if (iM >= 0) {
            int i11 = 0;
            i10 = 0;
            while (true) {
                Object obj = list.get(i11);
                if (((Boolean) function1.invoke(obj)).booleanValue() != z10) {
                    if (i10 != i11) {
                        list.set(i10, obj);
                    }
                    i10++;
                }
                if (i11 == iM) {
                    break;
                }
                i11++;
            }
        } else {
            i10 = 0;
        }
        if (i10 >= list.size()) {
            return false;
        }
        int iM2 = r.m(list);
        if (i10 > iM2) {
            return true;
        }
        while (true) {
            list.remove(iM2);
            if (iM2 == i10) {
                return true;
            }
            iM2--;
        }
    }

    public static final boolean D(Collection collection, Iterable elements) {
        q.g(collection, "<this>");
        q.g(elements, "elements");
        return collection.removeAll(A(elements));
    }

    public static boolean E(List list, Function1 predicate) {
        q.g(list, "<this>");
        q.g(predicate, "predicate");
        return C(list, predicate, true);
    }

    public static Object F(List list) {
        q.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(0);
    }

    public static Object G(List list) {
        q.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(r.m(list));
    }

    public static Object H(List list) {
        q.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(r.m(list));
    }

    public static boolean I(Iterable iterable, Function1 predicate) {
        q.g(iterable, "<this>");
        q.g(predicate, "predicate");
        return B(iterable, predicate, false);
    }

    public static boolean y(Collection collection, Iterable elements) {
        q.g(collection, "<this>");
        q.g(elements, "elements");
        if (elements instanceof Collection) {
            return collection.addAll((Collection) elements);
        }
        Iterator it = elements.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z10 = true;
            }
        }
        return z10;
    }

    public static boolean z(Collection collection, Object[] elements) {
        q.g(collection, "<this>");
        q.g(elements, "elements");
        return collection.addAll(AbstractC2395l.d(elements));
    }
}
