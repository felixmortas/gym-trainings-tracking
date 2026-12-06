package p026bb;

import X9.e;
import X9.p;
import Ya.f;
import java.time.Instant;
import p012ab.r;
import p095ga.h;
import p123ia.c;

/* JADX INFO: loaded from: classes2.dex */
final class d extends p implements p011aa.d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private r f17007l;

    d(l lVar, f fVar) {
        super(lVar, fVar);
    }

    @Override // p026bb.p, p067ea.d
    public void f() {
        if (this.f17023a.e()) {
            return;
        }
        c cVarA = this.f17028f;
        if (cVarA == null) {
            cVarA = c.a();
        }
        long jNow = this.f17027e;
        if (jNow == 0) {
            jNow = this.f17023a.a().now();
        }
        this.f17023a.c().V0(cVarA, g.d(this.f17023a.b(), this.f17023a.d(), this.f17025c, this.f17032j, this.f17026d, jNow, h.b(cVarA).getSpanContext(), this.f17029g, this.f17030h, this.f17031i, this.f17007l));
    }

    @Override // p026bb.p
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public d b(e eVar, Object obj) {
        return (eVar == null || eVar.getKey().isEmpty() || obj == null) ? this : p(Y9.e.a(eVar), obj);
    }

    public d p(Y9.e eVar, Object obj) {
        if (eVar != null && !eVar.getKey().isEmpty() && obj != null) {
            if (this.f17007l == null) {
                this.f17007l = r.c(this.f17024b.e(), this.f17024b.d());
            }
            this.f17007l.put(eVar, obj);
        }
        return this;
    }

    @Override // p026bb.p
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public d k(p pVar) {
        super.k(pVar);
        return this;
    }

    @Override // p026bb.p
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public d g(String str) {
        super.g(str);
        return this;
    }

    @Override // p026bb.p
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public d e(p067ea.h hVar) {
        super.e(hVar);
        return this;
    }

    @Override // p026bb.p
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public d c(Instant instant) {
        super.c(instant);
        return this;
    }
}
