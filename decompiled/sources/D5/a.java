package D5;

import android.util.SparseArray;
import java.util.HashMap;
import p222q5.e;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SparseArray f1567a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static HashMap f1568b;

    static {
        HashMap map = new HashMap();
        f1568b = map;
        map.put(e.DEFAULT, 0);
        f1568b.put(e.VERY_LOW, 1);
        f1568b.put(e.HIGHEST, 2);
        for (e eVar : f1568b.keySet()) {
            f1567a.append(((Integer) f1568b.get(eVar)).intValue(), eVar);
        }
    }

    public static int a(e eVar) {
        Integer num = (Integer) f1568b.get(eVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + eVar);
    }

    public static e b(int i10) {
        e eVar = (e) f1567a.get(i10);
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i10);
    }
}
