package p306wb;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class W extends V {
    public static Set e() {
        return D.f37485a;
    }

    public static HashSet f(Object... elements) {
        q.g(elements, "elements");
        return (HashSet) AbstractC2396m.d0(elements, new HashSet(N.e(elements.length)));
    }

    public static Set g(Object... elements) {
        q.g(elements, "elements");
        return (Set) AbstractC2396m.d0(elements, new LinkedHashSet(N.e(elements.length)));
    }

    public static final Set h(Set set) {
        q.g(set, "<this>");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : V.d(set.iterator().next());
        }
        return e();
    }

    public static Set i(Object... elements) {
        q.g(elements, "elements");
        return AbstractC2396m.h0(elements);
    }

    public static Set j(Object... elements) {
        q.g(elements, "elements");
        return (Set) AbstractC2396m.A(elements, new LinkedHashSet());
    }
}
