package ic;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: ic.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2040c0 {
    public static final int a(p097gc.e eVar, p097gc.e[] typeParams) {
        kotlin.jvm.internal.q.g(eVar, "<this>");
        kotlin.jvm.internal.q.g(typeParams, "typeParams");
        int iHashCode = (eVar.i().hashCode() * 31) + Arrays.hashCode(typeParams);
        Iterable iterableA = p097gc.g.a(eVar);
        Iterator it = iterableA.iterator();
        int iHashCode2 = 1;
        int i10 = 1;
        while (true) {
            int iHashCode3 = 0;
            if (!it.hasNext()) {
                break;
            }
            int i11 = i10 * 31;
            String strI = ((p097gc.e) it.next()).i();
            if (strI != null) {
                iHashCode3 = strI.hashCode();
            }
            i10 = i11 + iHashCode3;
        }
        Iterator it2 = iterableA.iterator();
        while (it2.hasNext()) {
            int i12 = iHashCode2 * 31;
            p097gc.i iVarD = ((p097gc.e) it2.next()).d();
            iHashCode2 = i12 + (iVarD != null ? iVarD.hashCode() : 0);
        }
        return (((iHashCode * 31) + i10) * 31) + iHashCode2;
    }
}
