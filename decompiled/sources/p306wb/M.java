package p306wb;

import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
abstract class M {
    public static final Object a(Map map, Object obj) {
        q.g(map, "<this>");
        if (map instanceof K) {
            return ((K) map).s(obj);
        }
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }
}
