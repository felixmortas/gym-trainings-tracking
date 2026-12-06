package Pa;

import Ma.n;
import Ma.w;
import Ma.x;
import Oa.C;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final m f5888a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Ma.k.b f5889b = Ma.k.n();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Ma.k.b f5890c = Ma.k.n();

    @Override // Ma.x
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int b(p228qb.c cVar, Map map, Ma.k kVar) {
        C cE = C.e(cVar);
        kVar.b(cE);
        return n.k(Va.b.f8775a, cE) + Ma.C.p(Va.b.f8776b, map, b.f5856a, kVar, f5890c) + Ma.C.q(Va.b.f8777c, cVar.h(), kVar);
    }

    @Override // Ma.x
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(w wVar, p228qb.c cVar, Map map, Ma.k kVar) throws IOException {
        wVar.o(Va.b.f8775a, (C) kVar.e(C.class));
        wVar.b0(Va.b.f8776b, map, b.f5856a, kVar, f5889b);
        wVar.j0(Va.b.f8777c, cVar.h(), kVar);
    }
}
