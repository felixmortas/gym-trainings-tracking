package p307x;

import p294w.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean[] f37718a = new boolean[3];

    static void a(f fVar, d dVar, e eVar) {
        eVar.f37607j = -1;
        eVar.f37609k = -1;
        e.b bVar = fVar.f37575M[0];
        e.b bVar2 = e.b.WRAP_CONTENT;
        if (bVar != bVar2 && eVar.f37575M[0] == e.b.MATCH_PARENT) {
            int i10 = eVar.f37564B.f37548e;
            int iP = fVar.P() - eVar.f37566D.f37548e;
            d dVar2 = eVar.f37564B;
            dVar2.f37550g = dVar.q(dVar2);
            d dVar3 = eVar.f37566D;
            dVar3.f37550g = dVar.q(dVar3);
            dVar.f(eVar.f37564B.f37550g, i10);
            dVar.f(eVar.f37566D.f37550g, iP);
            eVar.f37607j = 2;
            eVar.k0(i10, iP);
        }
        if (fVar.f37575M[1] == bVar2 || eVar.f37575M[1] != e.b.MATCH_PARENT) {
            return;
        }
        int i11 = eVar.f37565C.f37548e;
        int iV = fVar.v() - eVar.f37567E.f37548e;
        d dVar4 = eVar.f37565C;
        dVar4.f37550g = dVar.q(dVar4);
        d dVar5 = eVar.f37567E;
        dVar5.f37550g = dVar.q(dVar5);
        dVar.f(eVar.f37565C.f37550g, i11);
        dVar.f(eVar.f37567E.f37550g, iV);
        if (eVar.f37587Y > 0 || eVar.O() == 8) {
            d dVar6 = eVar.f37568F;
            dVar6.f37550g = dVar.q(dVar6);
            dVar.f(eVar.f37568F.f37550g, eVar.f37587Y + i11);
        }
        eVar.f37609k = 2;
        eVar.z0(i11, iV);
    }

    public static final boolean b(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
