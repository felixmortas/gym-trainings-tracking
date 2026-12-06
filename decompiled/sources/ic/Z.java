package ic;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p097gc.e[] f29696a = new p097gc.e[0];

    public static final Set a(p097gc.e eVar) {
        kotlin.jvm.internal.q.g(eVar, "<this>");
        if (eVar instanceof InterfaceC2050l) {
            return ((InterfaceC2050l) eVar).a();
        }
        HashSet hashSet = new HashSet(eVar.e());
        int iE = eVar.e();
        for (int i10 = 0; i10 < iE; i10++) {
            hashSet.add(eVar.f(i10));
        }
        return hashSet;
    }

    public static final p097gc.e[] b(List list) {
        p097gc.e[] eVarArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (eVarArr = (p097gc.e[]) list.toArray(new p097gc.e[0])) == null) ? f29696a : eVarArr;
    }
}
