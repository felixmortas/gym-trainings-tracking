package O2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p323y2.k;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f5389a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f5390b = new HashMap();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f5391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class f5392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final k f5393c;

        public a(Class cls, Class cls2, k kVar) {
            this.f5391a = cls;
            this.f5392b = cls2;
            this.f5393c = kVar;
        }

        public boolean a(Class cls, Class cls2) {
            return this.f5391a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f5392b);
        }
    }

    private synchronized List c(String str) {
        List arrayList;
        try {
            if (!this.f5389a.contains(str)) {
                this.f5389a.add(str);
            }
            arrayList = (List) this.f5390b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f5390b.put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized void a(String str, k kVar, Class cls, Class cls2) {
        c(str).add(new a(cls, cls2, kVar));
    }

    public synchronized List b(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f5389a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f5390b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if (aVar.a(cls, cls2)) {
                        arrayList.add(aVar.f5393c);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized List d(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f5389a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f5390b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f5392b)) {
                        arrayList.add(aVar.f5392b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized void e(String str, k kVar, Class cls, Class cls2) {
        c(str).add(0, new a(cls, cls2, kVar));
    }

    public synchronized void f(List list) {
        try {
            ArrayList<String> arrayList = new ArrayList(this.f5389a);
            this.f5389a.clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f5389a.add((String) it.next());
            }
            for (String str : arrayList) {
                if (!list.contains(str)) {
                    this.f5389a.add(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
