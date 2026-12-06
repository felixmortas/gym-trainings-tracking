package p227qa;

import Cc.C0717h;
import Fa.e;
import Ga.a;
import X9.g;
import X9.p;
import Ya.f;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import p067ea.h;
import p095ga.i;
import p095ga.n;
import p228qb.c;
import p240ra.b;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d f34773a = new d();

    private static void d(a aVar, b.a aVar2, c cVar, f fVar) {
        g gVarL = p214pa.a.k().l(aVar.f3226j);
        aVar2.b(gVarL);
        aVar2.j(i.e(p214pa.c.a().b(aVar.f3229m), p214pa.c.a().b(aVar.f3230n), p253sa.a.a(aVar.f3228l), n.a()));
        aVar2.l(Integer.valueOf(aVar.f3227k + gVarL.size()));
        aVar2.g(cVar);
        aVar2.e(fVar);
        aVar2.d(aVar.f3231o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static p e(Fa.a aVar) {
        String str = aVar.f2884e;
        if (str != null) {
            return p.a(str);
        }
        Long l10 = aVar.f2886g;
        if (l10 != null) {
            return p.d(l10.longValue());
        }
        Double d10 = aVar.f2887h;
        if (d10 != null) {
            return p.c(d10.doubleValue());
        }
        Boolean bool = aVar.f2885f;
        if (bool != null) {
            return p.e(bool.booleanValue());
        }
        C0717h c0717h = aVar.f2890k;
        if (c0717h != null) {
            return p.f(c0717h.M());
        }
        Fa.f fVar = aVar.f2889j;
        if (fVar != null) {
            return p.g((Map) fVar.f2925e.stream().collect(Collectors.toMap(new Function() { // from class: qa.a
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((e) obj).f2920e;
                }
            }, new Function() { // from class: qa.b
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return d.e(((e) obj).f2921f);
                }
            })));
        }
        Fa.b bVar = aVar.f2888i;
        if (bVar != null) {
            return p.b((List) bVar.f2899e.stream().map(new Function() { // from class: qa.c
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return d.e((Fa.a) obj);
                }
            }).collect(Collectors.toList()));
        }
        throw new IllegalArgumentException("Unrecognized AnyValue type");
    }

    public static d f() {
        return f34773a;
    }

    private static h h(Ga.d dVar) {
        for (h hVar : h.values()) {
            if (hVar.b() == dVar.getValue()) {
                return hVar;
            }
        }
        throw new IllegalArgumentException();
    }

    public p040cb.a g(a aVar, c cVar, f fVar) {
        b.a aVarK = b.k();
        aVarK.k(Long.valueOf(aVar.f3221e));
        aVarK.f(Long.valueOf(aVar.f3222f));
        aVarK.h(h(aVar.f3223g));
        aVarK.i(aVar.f3224h);
        Fa.a aVar2 = aVar.f3225i;
        if (aVar2 != null) {
            aVarK.c(e(aVar2));
        }
        d(aVar, aVarK, cVar, fVar);
        return aVarK.a();
    }
}
