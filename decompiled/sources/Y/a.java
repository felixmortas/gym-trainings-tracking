package Y;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final Set a(Set set) {
        q.g(set, "set");
        Set setUnmodifiableSet = Collections.unmodifiableSet(AbstractC2399p.J0(set));
        q.f(setUnmodifiableSet, "unmodifiableSet(set.toSet())");
        return setUnmodifiableSet;
    }

    public static final Map b(Map map) {
        q.g(map, "map");
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        q.f(mapUnmodifiableMap, "unmodifiableMap(map)");
        return mapUnmodifiableMap;
    }
}
