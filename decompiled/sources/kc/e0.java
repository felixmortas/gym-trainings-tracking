package kc;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e0 {
    public static final p097gc.e a(p097gc.e eVar, lc.e module) {
        p097gc.e eVarA;
        kotlin.jvm.internal.q.g(eVar, "<this>");
        kotlin.jvm.internal.q.g(module, "module");
        if (!kotlin.jvm.internal.q.b(eVar.d(), gc.i.a.f28834a)) {
            return eVar.isInline() ? a(eVar.h(0), module) : eVar;
        }
        p097gc.e eVarB = p097gc.b.b(module, eVar);
        return (eVarB == null || (eVarA = a(eVarB, module)) == null) ? eVar : eVarA;
    }

    public static final d0 b(jc.b bVar, p097gc.e desc) {
        kotlin.jvm.internal.q.g(bVar, "<this>");
        kotlin.jvm.internal.q.g(desc, "desc");
        p097gc.i iVarD = desc.d();
        if (iVarD instanceof p097gc.c) {
            return d0.POLY_OBJ;
        }
        if (kotlin.jvm.internal.q.b(iVarD, gc.j.b.f28837a)) {
            return d0.LIST;
        }
        if (!kotlin.jvm.internal.q.b(iVarD, gc.j.c.f28838a)) {
            return d0.OBJ;
        }
        p097gc.e eVarA = a(desc.h(0), bVar.a());
        p097gc.i iVarD2 = eVarA.d();
        if ((iVarD2 instanceof p097gc.d) || kotlin.jvm.internal.q.b(iVarD2, gc.i.b.f28835a)) {
            return d0.MAP;
        }
        if (bVar.f().b()) {
            return d0.LIST;
        }
        throw F.d(eVarA);
    }
}
