package Tb;

import Yb.C1043j;

/* JADX INFO: loaded from: classes3.dex */
public abstract class N {
    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String c(Ab.d dVar) {
        Object objB;
        if (dVar instanceof C1043j) {
            return dVar.toString();
        }
        try {
            vb.r.a aVar = p293vb.r.f36884b;
            objB = p293vb.r.b(dVar + '@' + b(dVar));
        } catch (Throwable th) {
            vb.r.a aVar2 = p293vb.r.f36884b;
            objB = p293vb.r.b(p293vb.s.a(th));
        }
        if (p293vb.r.e(objB) != null) {
            objB = dVar.getClass().getName() + '@' + b(dVar);
        }
        return (String) objB;
    }
}
