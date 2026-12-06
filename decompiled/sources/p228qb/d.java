package p228qb;

import X9.e;
import X9.g;
import X9.h;

/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f34786a = g.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f34787b;

    public c a() {
        return c.e(this.f34786a.a(), this.f34787b);
    }

    public d b(e eVar, Object obj) {
        if (eVar != null && eVar.getKey() != null && !eVar.getKey().isEmpty() && obj != null) {
            this.f34786a.b(eVar, obj);
        }
        return this;
    }

    public d c(String str, String str2) {
        if (str != null && str2 != null) {
            this.f34786a.d(str, str2);
        }
        return this;
    }

    public d d(g gVar) {
        if (gVar != null) {
            this.f34786a.c(gVar);
        }
        return this;
    }

    public d e(c cVar) {
        if (cVar != null) {
            this.f34786a.c(cVar.f());
        }
        return this;
    }

    public d f(String str) {
        this.f34787b = str;
        return this;
    }
}
