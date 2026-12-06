package p306wb;

import com.facebook.react.uimanager.ViewDefaults;
import java.util.Collections;
import java.util.Map;
import kotlin.jvm.internal.q;
import p319xb.d;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class N extends M {
    public static Map b(Map builder) {
        q.g(builder, "builder");
        return ((d) builder).k();
    }

    public static Map c() {
        return new d();
    }

    public static Map d(int i10) {
        return new d(i10);
    }

    public static int e(int i10) {
        if (i10 < 0) {
            return i10;
        }
        if (i10 < 3) {
            return i10 + 1;
        }
        return i10 < 1073741824 ? (int) ((i10 / 0.75f) + 1.0f) : ViewDefaults.NUMBER_OF_LINES;
    }

    public static Map f(p293vb.q pair) {
        q.g(pair, "pair");
        Map mapSingletonMap = Collections.singletonMap(pair.c(), pair.d());
        q.f(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    public static final Map g(Map map) {
        q.g(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        q.f(mapSingletonMap, "with(...)");
        return mapSingletonMap;
    }
}
