package p215pb;

import Ya.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import p096gb.M;
import p096gb.q;
import p096gb.s;
import p110hb.a;
import p110hb.b;
import p150kb.c;
import p163lb.e;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final M f34579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final j f34580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f34581e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f34582a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f34583b;

    static {
        M mA = M.a().a();
        f34579c = mA;
        f34580d = j.a(q.a().b("*").a(), mA, i.f34575a, 2000, c.b());
        f34581e = Logger.getLogger(l.class.getName());
    }

    l(b bVar, a aVar, List list) {
        for (s sVar : s.values()) {
            this.f34582a.put(sVar, j.a(q.a().b("*").a(), M.a().b(bVar.a(sVar)).a(), b.a(), aVar.a(sVar), c.b()));
        }
        this.f34583b = list;
    }

    private static j a(j jVar, p163lb.a aVar) {
        q qVarC = jVar.c();
        M mD = jVar.d();
        List listB = aVar.b();
        Objects.requireNonNull(listB);
        return j.a(qVarC, mD, new a(listB), jVar.b(), jVar.f());
    }

    public static l b(b bVar, a aVar, List list) {
        return new l(bVar, aVar, new ArrayList(list));
    }

    private static boolean d(q qVar, f fVar) {
        if (qVar.f() != null && !qVar.f().equals(fVar.e())) {
            return false;
        }
        if (qVar.h() == null || qVar.h().equals(fVar.g())) {
            return qVar.g() == null || qVar.g().equals(fVar.f());
        }
        return false;
    }

    private static boolean e(q qVar, e eVar, f fVar) {
        if (qVar.d() != null && qVar.d() != eVar.f()) {
            return false;
        }
        if (qVar.e() != null && !qVar.e().equals(eVar.g())) {
            return false;
        }
        if (qVar.c() == null || p012ab.s.a(qVar.c()).test(eVar.d())) {
            return d(qVar, fVar);
        }
        return false;
    }

    public List c(e eVar, f fVar) {
        ArrayList arrayList = new ArrayList();
        for (j jVar : this.f34583b) {
            if (e(jVar.c(), eVar, fVar)) {
                if (((p137jb.b) jVar.d().c()).b(eVar)) {
                    arrayList.add(jVar);
                } else {
                    f34581e.log(Level.WARNING, "View aggregation " + p137jb.a.a(jVar.d().c()) + " is incompatible with instrument " + eVar.d() + " of type " + eVar.f());
                }
            }
        }
        if (!arrayList.isEmpty()) {
            return Collections.unmodifiableList(arrayList);
        }
        j jVarA = (j) this.f34582a.get(eVar.f());
        Objects.requireNonNull(jVarA);
        if (!((p137jb.b) jVarA.d().c()).b(eVar)) {
            f34581e.log(Level.WARNING, "Instrument default aggregation " + p137jb.a.a(jVarA.d().c()) + " is incompatible with instrument " + eVar.d() + " of type " + eVar.f());
            jVarA = f34580d;
        }
        if (eVar.b().d()) {
            jVarA = a(jVarA, eVar.b());
        }
        return Collections.singletonList(jVarA);
    }
}
