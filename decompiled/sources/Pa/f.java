package Pa;

import Ma.C;
import Ma.n;
import Ma.w;
import Ma.y;
import Oa.C0833b;
import Oa.u;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class f implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5876a = p095ga.m.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f5877b = p095ga.k.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final f f5878c = new f();

    f() {
    }

    @Override // Ma.y
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int b(p040cb.a aVar, Ma.k kVar) {
        int iN;
        int iP;
        int i10 = n.i(Va.a.f8764a, aVar.e()) + n.i(Va.a.f8765b, aVar.c()) + n.g(Va.a.f8766c, c.g(aVar.a())) + C.q(Va.a.f8767d, aVar.i(), kVar);
        if (aVar.b() != null) {
            i10 += C.l(Va.a.f8768e, aVar.b(), C0833b.f5538a, kVar);
        }
        if (u.g(aVar)) {
            iN = i10 + u.i(aVar, kVar);
            iP = n.p(Va.a.f8770g, aVar.d() - u.e(aVar));
        } else {
            iN = i10 + C.n(Va.a.f8769f, aVar.getAttributes(), Oa.k.f5545a, kVar);
            iP = n.p(Va.a.f8770g, aVar.d() - aVar.getAttributes().size());
        }
        int i11 = iN + iP;
        p095ga.i spanContext = aVar.getSpanContext();
        int iH = i11 + n.h(Va.a.f8771h, spanContext.d().b());
        if (!spanContext.g().equals(f5876a)) {
            iH += n.o(Va.a.f8772i, spanContext.g());
        }
        if (!spanContext.f().equals(f5877b)) {
            iH += n.n(Va.a.f8773j, spanContext.f());
        }
        return iH + C.q(Va.a.f8774k, aVar.g(), kVar);
    }

    @Override // Ma.y
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(w wVar, p040cb.a aVar, Ma.k kVar) throws IOException {
        int iD;
        int size;
        wVar.k(Va.a.f8764a, aVar.e());
        wVar.k(Va.a.f8765b, aVar.c());
        wVar.i(Va.a.f8766c, c.g(aVar.a()));
        wVar.j0(Va.a.f8767d, aVar.i(), kVar);
        if (aVar.b() != null) {
            wVar.v(Va.a.f8768e, aVar.b(), C0833b.f5538a, kVar);
        }
        if (u.g(aVar)) {
            u.h(wVar, aVar, kVar);
            iD = aVar.d();
            size = u.e(aVar);
        } else {
            wVar.Y(Va.a.f8769f, aVar.getAttributes(), Oa.k.f5545a, kVar);
            iD = aVar.d();
            size = aVar.getAttributes().size();
        }
        wVar.N0(Va.a.f8770g, iD - size);
        p095ga.i spanContext = aVar.getSpanContext();
        wVar.j(Va.a.f8771h, spanContext.d().b());
        if (!spanContext.g().equals(f5876a)) {
            wVar.B0(Va.a.f8772i, spanContext.g(), kVar);
        }
        if (!spanContext.f().equals(f5877b)) {
            wVar.f0(Va.a.f8773j, spanContext.f(), kVar);
        }
        wVar.j0(Va.a.f8774k, aVar.g(), kVar);
    }
}
