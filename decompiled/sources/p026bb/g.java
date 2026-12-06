package p026bb;

import X9.p;
import Ya.f;
import p012ab.r;
import p054db.a;
import p067ea.h;
import p095ga.i;
import p228qb.c;

/* JADX INFO: loaded from: classes2.dex */
class g extends x implements o {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object f17008m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private r f17009n;

    private g(i iVar, c cVar, f fVar, String str, long j10, long j11, i iVar2, h hVar, String str2, p pVar, r rVar) {
        super(iVar, cVar, fVar, j10, j11, iVar2, hVar, str2, pVar, null, str);
        this.f17008m = new Object();
        this.f17009n = rVar;
    }

    static g d(i iVar, c cVar, f fVar, String str, long j10, long j11, i iVar2, h hVar, String str2, p pVar, r rVar) {
        return new g(iVar, cVar, fVar, str, j10, j11, iVar2, hVar, str2, pVar, rVar);
    }

    private Y9.g e() {
        synchronized (this.f17008m) {
            try {
                r rVar = this.f17009n;
                if (rVar == null) {
                    return Y9.g.b();
                }
                return rVar.g();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p026bb.x, p026bb.o
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a a() {
        e eVarK;
        synchronized (this.f17008m) {
            c cVar = this.f17056b;
            f fVar = this.f17057c;
            String str = this.f17064j;
            long j10 = this.f17058d;
            long j11 = this.f17059e;
            i iVar = this.f17060f;
            h hVar = this.f17061g;
            String str2 = this.f17062h;
            p pVar = this.f17063i;
            Y9.g gVarE = e();
            r rVar = this.f17009n;
            eVarK = e.k(cVar, fVar, str, j10, j11, iVar, hVar, str2, pVar, gVarE, rVar == null ? 0 : rVar.e());
        }
        return eVarK;
    }
}
