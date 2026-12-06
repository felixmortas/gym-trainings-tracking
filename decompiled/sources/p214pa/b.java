package p214pa;

import Fa.d;
import Ha.a;
import X9.g;
import Ya.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p228qb.c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    private static g g(List list) {
        return a.k().l(list);
    }

    public List a(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : c(obj)) {
            c cVarD = d(obj2);
            for (Object obj3 : e(obj2)) {
                f fVarB = b(obj3);
                Iterator it = f(obj3).iterator();
                while (it.hasNext()) {
                    arrayList.add(j(it.next(), cVarD, fVarB));
                }
            }
        }
        return arrayList;
    }

    protected abstract f b(Object obj);

    protected abstract List c(Object obj);

    protected abstract c d(Object obj);

    protected abstract List e(Object obj);

    protected abstract List f(Object obj);

    protected f h(d dVar, String str) {
        Ya.g gVarA = f.a(dVar.f2911e);
        gVarA.b(g(dVar.f2913g));
        if (!dVar.f2912f.isEmpty()) {
            gVarA.d(dVar.f2912f);
        }
        if (str != null) {
            gVarA.c(str);
        }
        return gVarA.a();
    }

    protected c i(a aVar, String str) {
        d dVarA = d.a();
        if (str.isEmpty()) {
            str = null;
        }
        return dVarA.b(aVar, str);
    }

    protected abstract Object j(Object obj, c cVar, f fVar);
}
