package p306wb;

import Qb.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Q extends P {
    public static g A(Map map) {
        q.g(map, "<this>");
        return z.T(map.entrySet());
    }

    public static List B(Map map) {
        q.g(map, "<this>");
        if (map.size() == 0) {
            return r.k();
        }
        Iterator it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return r.k();
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (!it.hasNext()) {
            return AbstractC2400q.e(new p293vb.q(entry.getKey(), entry.getValue()));
        }
        ArrayList arrayList = new ArrayList(map.size());
        arrayList.add(new p293vb.q(entry.getKey(), entry.getValue()));
        do {
            Map.Entry entry2 = (Map.Entry) it.next();
            arrayList.add(new p293vb.q(entry2.getKey(), entry2.getValue()));
        } while (it.hasNext());
        return arrayList;
    }
}
