package androidx.coordinatorlayout.widget;

import L.e;
import androidx.core.util.Pools$SimplePool;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p242s.k;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f12677a = new Pools$SimplePool(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f12678b = new k();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList f12679c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet f12680d = new HashSet();

    private void e(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) this.f12678b.get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                e(arrayList2.get(i10), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    private ArrayList f() {
        ArrayList arrayList = (ArrayList) this.f12677a.acquire();
        return arrayList == null ? new ArrayList() : arrayList;
    }

    private void l(ArrayList arrayList) {
        arrayList.clear();
        this.f12677a.release(arrayList);
    }

    public void a(Object obj, Object obj2) {
        if (!this.f12678b.containsKey(obj) || !this.f12678b.containsKey(obj2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList arrayListF = (ArrayList) this.f12678b.get(obj);
        if (arrayListF == null) {
            arrayListF = f();
            this.f12678b.put(obj, arrayListF);
        }
        arrayListF.add(obj2);
    }

    public void b(Object obj) {
        if (this.f12678b.containsKey(obj)) {
            return;
        }
        this.f12678b.put(obj, null);
    }

    public void c() {
        int size = this.f12678b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList = (ArrayList) this.f12678b.j(i10);
            if (arrayList != null) {
                l(arrayList);
            }
        }
        this.f12678b.clear();
    }

    public boolean d(Object obj) {
        return this.f12678b.containsKey(obj);
    }

    public List g(Object obj) {
        ArrayList arrayListH = h(obj);
        if (arrayListH == null) {
            return null;
        }
        return new ArrayList(arrayListH);
    }

    ArrayList h(Object obj) {
        return (ArrayList) this.f12678b.get(obj);
    }

    public List i(Object obj) {
        int size = this.f12678b.size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList2 = (ArrayList) this.f12678b.j(i10);
            if (arrayList2 != null && arrayList2.contains(obj)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f12678b.f(i10));
            }
        }
        return arrayList;
    }

    public ArrayList j() {
        this.f12679c.clear();
        this.f12680d.clear();
        int size = this.f12678b.size();
        for (int i10 = 0; i10 < size; i10++) {
            e(this.f12678b.f(i10), this.f12679c, this.f12680d);
        }
        return this.f12679c;
    }

    public boolean k(Object obj) {
        int size = this.f12678b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList = (ArrayList) this.f12678b.j(i10);
            if (arrayList != null && arrayList.contains(obj)) {
                return true;
            }
        }
        return false;
    }
}
