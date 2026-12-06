package p026bb;

import X9.e;
import Ya.f;
import java.time.Instant;
import java.util.concurrent.TimeUnit;
import p012ab.C1055c;
import p067ea.d;
import p067ea.h;
import p123ia.c;

/* JADX INFO: loaded from: classes2.dex */
class p implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final l f17023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final i f17024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final f f17025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected long f17026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected long f17027e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected c f17028f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected h f17029g = h.UNDEFINED_SEVERITY_NUMBER;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected String f17030h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected X9.p f17031i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected String f17032j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private C1055c f17033k;

    p(l lVar, f fVar) {
        this.f17023a = lVar;
        this.f17024b = lVar.b();
        this.f17025c = fVar;
    }

    @Override // p067ea.d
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
        this.f17023a.c().V0(cVarA, x.b(this.f17023a.b(), this.f17023a.d(), this.f17025c, this.f17026d, jNow, p095ga.h.b(cVarA).getSpanContext(), this.f17029g, this.f17030h, this.f17031i, this.f17033k, this.f17032j));
    }

    @Override // p067ea.d
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public p b(e eVar, Object obj) {
        if (eVar != null && !eVar.getKey().isEmpty() && obj != null) {
            if (this.f17033k == null) {
                this.f17033k = C1055c.f(this.f17024b.e(), this.f17024b.d());
            }
            this.f17033k.put(eVar, obj);
        }
        return this;
    }

    public p k(X9.p pVar) {
        this.f17031i = pVar;
        return this;
    }

    @Override // p067ea.d
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public p g(String str) {
        return k(X9.p.a(str));
    }

    @Override // p067ea.d
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public p e(h hVar) {
        this.f17029g = hVar;
        return this;
    }

    @Override // p067ea.d
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public p c(Instant instant) {
        this.f17026d = TimeUnit.SECONDS.toNanos(instant.getEpochSecond()) + ((long) instant.getNano());
        return this;
    }
}
