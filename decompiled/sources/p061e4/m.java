package p061e4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p285v3.l;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D f27624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedHashMap f27625b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27626c = 0;

    public m(D d10) {
        this.f27624a = d10;
    }

    private int f(Object obj) {
        if (obj == null) {
            return 0;
        }
        return this.f27624a.a(obj);
    }

    public synchronized Object a(Object obj) {
        return this.f27625b.get(obj);
    }

    public synchronized int b() {
        return this.f27625b.size();
    }

    public synchronized Object c() {
        return this.f27625b.isEmpty() ? null : this.f27625b.keySet().iterator().next();
    }

    public synchronized ArrayList d(l lVar) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList(this.f27625b.entrySet().size());
            for (Map.Entry entry : this.f27625b.entrySet()) {
                if (lVar == null || lVar.apply(entry.getKey())) {
                    arrayList.add(entry);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized int e() {
        return this.f27626c;
    }

    public synchronized Object g(Object obj, Object obj2) {
        Object objRemove;
        objRemove = this.f27625b.remove(obj);
        this.f27626c -= f(objRemove);
        this.f27625b.put(obj, obj2);
        this.f27626c += f(obj2);
        return objRemove;
    }

    public synchronized Object h(Object obj) {
        Object objRemove;
        objRemove = this.f27625b.remove(obj);
        this.f27626c -= f(objRemove);
        return objRemove;
    }

    public synchronized ArrayList i(l lVar) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            Iterator it = this.f27625b.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (lVar == null || lVar.apply(entry.getKey())) {
                    arrayList.add(entry.getValue());
                    this.f27626c -= f(entry.getValue());
                    it.remove();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized void j() {
        if (this.f27625b.isEmpty()) {
            this.f27626c = 0;
        }
    }
}
