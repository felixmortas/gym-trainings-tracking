package androidx.work.impl;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f16746a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f16747b = new LinkedHashMap();

    public final boolean a(Y1.m id) {
        boolean zContainsKey;
        kotlin.jvm.internal.q.g(id, "id");
        synchronized (this.f16746a) {
            zContainsKey = this.f16747b.containsKey(id);
        }
        return zContainsKey;
    }

    public final v b(Y1.m id) {
        v vVar;
        kotlin.jvm.internal.q.g(id, "id");
        synchronized (this.f16746a) {
            vVar = (v) this.f16747b.remove(id);
        }
        return vVar;
    }

    public final List c(String workSpecId) {
        List listF0;
        kotlin.jvm.internal.q.g(workSpecId, "workSpecId");
        synchronized (this.f16746a) {
            try {
                Map map = this.f16747b;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (kotlin.jvm.internal.q.b(((Y1.m) entry.getKey()).b(), workSpecId)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap.keySet().iterator();
                while (it.hasNext()) {
                    this.f16747b.remove((Y1.m) it.next());
                }
                listF0 = AbstractC2399p.F0(linkedHashMap.values());
            } catch (Throwable th) {
                throw th;
            }
        }
        return listF0;
    }

    public final v d(Y1.m id) {
        v vVar;
        kotlin.jvm.internal.q.g(id, "id");
        synchronized (this.f16746a) {
            try {
                Map map = this.f16747b;
                Object vVar2 = map.get(id);
                if (vVar2 == null) {
                    vVar2 = new v(id);
                    map.put(id, vVar2);
                }
                vVar = (v) vVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return vVar;
    }

    public final v e(Y1.u spec) {
        kotlin.jvm.internal.q.g(spec, "spec");
        return d(Y1.x.a(spec));
    }
}
