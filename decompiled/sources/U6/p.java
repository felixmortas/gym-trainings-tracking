package U6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
abstract class p {

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C0994c f8455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set f8456b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set f8457c = new HashSet();

        b(C0994c c0994c) {
            this.f8455a = c0994c;
        }

        void a(b bVar) {
            this.f8456b.add(bVar);
        }

        void b(b bVar) {
            this.f8457c.add(bVar);
        }

        C0994c c() {
            return this.f8455a;
        }

        Set d() {
            return this.f8456b;
        }

        boolean e() {
            return this.f8456b.isEmpty();
        }

        boolean f() {
            return this.f8457c.isEmpty();
        }

        void g(b bVar) {
            this.f8457c.remove(bVar);
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final D f8458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f8459b;

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (cVar.f8458a.equals(this.f8458a) && cVar.f8459b == this.f8459b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((this.f8458a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f8459b).hashCode();
        }

        private c(D d10, boolean z10) {
            this.f8458a = d10;
            this.f8459b = z10;
        }
    }

    static void a(List list) {
        Set<b> setC = c(list);
        Set setB = b(setC);
        int i10 = 0;
        while (!setB.isEmpty()) {
            b bVar = (b) setB.iterator().next();
            setB.remove(bVar);
            i10++;
            for (b bVar2 : bVar.d()) {
                bVar2.g(bVar);
                if (bVar2.f()) {
                    setB.add(bVar2);
                }
            }
        }
        if (i10 == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar3 : setC) {
            if (!bVar3.f() && !bVar3.e()) {
                arrayList.add(bVar3.c());
            }
        }
        throw new r(arrayList);
    }

    private static Set b(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f()) {
                hashSet.add(bVar);
            }
        }
        return hashSet;
    }

    private static Set c(List list) {
        Set<b> set;
        HashMap map = new HashMap(list.size());
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (b bVar : (Set) it2.next()) {
                        for (q qVar : bVar.c().g()) {
                            if (qVar.d() && (set = (Set) map.get(new c(qVar.b(), qVar.f()))) != null) {
                                for (b bVar2 : set) {
                                    bVar.a(bVar2);
                                    bVar2.b(bVar);
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                return hashSet;
            }
            C0994c c0994c = (C0994c) it.next();
            b bVar3 = new b(c0994c);
            for (D d10 : c0994c.j()) {
                c cVar = new c(d10, !c0994c.p());
                if (!map.containsKey(cVar)) {
                    map.put(cVar, new HashSet());
                }
                Set set2 = (Set) map.get(cVar);
                if (!set2.isEmpty() && !cVar.f8459b) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", d10));
                }
                set2.add(bVar3);
            }
        }
    }
}
