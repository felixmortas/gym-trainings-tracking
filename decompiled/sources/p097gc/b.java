package p097gc;

import Pb.c;
import ic.j0;
import kotlin.jvm.internal.q;
import lc.e;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static final c a(e eVar) {
        q.g(eVar, "<this>");
        if (eVar instanceof j0) {
            return a(((j0) eVar).k());
        }
        return null;
    }

    public static final e b(e eVar, e descriptor) {
        p069ec.b bVarC;
        q.g(eVar, "<this>");
        q.g(descriptor, "descriptor");
        c cVarA = a(descriptor);
        if (cVarA == null || (bVarC = e.c(eVar, cVarA, null, 2, null)) == null) {
            return null;
        }
        return bVarC.getDescriptor();
    }
}
