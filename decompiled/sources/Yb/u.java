package Yb;

import Tb.G0;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;

/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f9951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G0 f9952b;

    static {
        u uVar = new u();
        f9951a = uVar;
        G.f("kotlinx.coroutines.fast.service.loader", true);
        f9952b = uVar.a();
    }

    private u() {
    }

    private final G0 a() {
        Object next;
        G0 g0E;
        try {
            List listV = Qb.j.v(Qb.j.c(ServiceLoader.load(t.class, t.class.getClassLoader()).iterator()));
            Iterator it = listV.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iC = ((t) next).c();
                    do {
                        Object next2 = it.next();
                        int iC2 = ((t) next2).c();
                        if (iC < iC2) {
                            next = next2;
                            iC = iC2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            t tVar = (t) next;
            if (tVar != null && (g0E = v.e(tVar, listV)) != null) {
                return g0E;
            }
            v.b(null, null, 3, null);
            return null;
        } catch (Throwable th) {
            v.b(th, null, 2, null);
            return null;
        }
    }
}
