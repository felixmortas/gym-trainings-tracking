package p306wb;

import Qb.g;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class O extends N {
    public static Map h() {
        C c10 = C.f37484a;
        q.e(c10, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return c10;
    }

    public static Object i(Map map, Object obj) {
        q.g(map, "<this>");
        return M.a(map, obj);
    }

    public static HashMap j(p293vb.q... pairs) {
        q.g(pairs, "pairs");
        HashMap map = new HashMap(N.e(pairs.length));
        s(map, pairs);
        return map;
    }

    public static Map k(p293vb.q... pairs) {
        q.g(pairs, "pairs");
        return pairs.length > 0 ? y(pairs, new LinkedHashMap(N.e(pairs.length))) : h();
    }

    public static Map l(Map map, Iterable keys) {
        q.g(map, "<this>");
        q.g(keys, "keys");
        Map mapZ = z(map);
        AbstractC2405w.D(mapZ.keySet(), keys);
        return n(mapZ);
    }

    public static Map m(p293vb.q... pairs) {
        q.g(pairs, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(N.e(pairs.length));
        s(linkedHashMap, pairs);
        return linkedHashMap;
    }

    public static final Map n(Map map) {
        q.g(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : N.g(map);
        }
        return h();
    }

    public static Map o(Map map, Map map2) {
        q.g(map, "<this>");
        q.g(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static Map p(Map map, p293vb.q pair) {
        q.g(map, "<this>");
        q.g(pair, "pair");
        if (map.isEmpty()) {
            return N.f(pair);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(pair.c(), pair.d());
        return linkedHashMap;
    }

    public static final void q(Map map, g pairs) {
        q.g(map, "<this>");
        q.g(pairs, "pairs");
        Iterator it = pairs.iterator();
        while (it.hasNext()) {
            p293vb.q qVar = (p293vb.q) it.next();
            map.put(qVar.a(), qVar.b());
        }
    }

    public static void r(Map map, Iterable pairs) {
        q.g(map, "<this>");
        q.g(pairs, "pairs");
        Iterator it = pairs.iterator();
        while (it.hasNext()) {
            p293vb.q qVar = (p293vb.q) it.next();
            map.put(qVar.a(), qVar.b());
        }
    }

    public static final void s(Map map, p293vb.q[] pairs) {
        q.g(map, "<this>");
        q.g(pairs, "pairs");
        for (p293vb.q qVar : pairs) {
            map.put(qVar.a(), qVar.b());
        }
    }

    public static Map t(g gVar) {
        q.g(gVar, "<this>");
        return n(u(gVar, new LinkedHashMap()));
    }

    public static final Map u(g gVar, Map destination) {
        q.g(gVar, "<this>");
        q.g(destination, "destination");
        q(destination, gVar);
        return destination;
    }

    public static Map v(Iterable iterable) {
        q.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return n(w(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return h();
        }
        if (size != 1) {
            return w(iterable, new LinkedHashMap(N.e(collection.size())));
        }
        return N.f((p293vb.q) (iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next()));
    }

    public static final Map w(Iterable iterable, Map destination) {
        q.g(iterable, "<this>");
        q.g(destination, "destination");
        r(destination, iterable);
        return destination;
    }

    public static Map x(Map map) {
        q.g(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? z(map) : N.g(map);
        }
        return h();
    }

    public static final Map y(p293vb.q[] qVarArr, Map destination) {
        q.g(qVarArr, "<this>");
        q.g(destination, "destination");
        s(destination, qVarArr);
        return destination;
    }

    public static Map z(Map map) {
        q.g(map, "<this>");
        return new LinkedHashMap(map);
    }
}
