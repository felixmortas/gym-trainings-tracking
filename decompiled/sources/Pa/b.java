package Pa;

import Ma.C;
import Ma.n;
import Ma.w;
import Ma.x;
import Oa.v;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class b implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final b f5856a = new b();

    b() {
    }

    @Override // Ma.x
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int b(Ya.f fVar, List list, Ma.k kVar) {
        v vVarE = v.e(fVar);
        kVar.b(vVarE);
        return n.k(Va.c.f8778a, vVarE) + C.o(Va.c.f8779b, list, f.f5878c, kVar) + C.q(Va.c.f8780c, fVar.f(), kVar);
    }

    @Override // Ma.x
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(w wVar, Ya.f fVar, List list, Ma.k kVar) {
        wVar.o(Va.c.f8778a, (v) kVar.e(v.class));
        wVar.a0(Va.c.f8779b, list, f.f5878c, kVar);
        wVar.j0(Va.c.f8780c, fVar.f(), kVar);
    }
}
