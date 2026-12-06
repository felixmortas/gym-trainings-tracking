package p306wb;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class X extends W {
    public static Set k(Set set, Iterable elements) {
        q.g(set, "<this>");
        q.g(elements, "elements");
        Collection<?> collectionA = AbstractC2405w.A(elements);
        if (collectionA.isEmpty()) {
            return z.J0(set);
        }
        if (!(collectionA instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionA);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj : set) {
            if (!collectionA.contains(obj)) {
                linkedHashSet2.add(obj);
            }
        }
        return linkedHashSet2;
    }

    public static Set l(Set set, Iterable elements) {
        int size;
        q.g(set, "<this>");
        q.g(elements, "elements");
        Integer numV = AbstractC2401s.v(elements);
        if (numV != null) {
            size = set.size() + numV.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(N.e(size));
        linkedHashSet.addAll(set);
        AbstractC2405w.y(linkedHashSet, elements);
        return linkedHashSet;
    }
}
