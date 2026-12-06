package p026bb;

import X9.g;
import X9.p;
import Ya.f;
import p012ab.C1055c;
import p040cb.a;
import p067ea.h;
import p095ga.i;
import p228qb.c;

/* JADX INFO: loaded from: classes2.dex */
class x implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final i f17055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final c f17056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final f f17057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final long f17058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final long f17059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final i f17060f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final h f17061g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final String f17062h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final p f17063i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected String f17064j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f17065k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private C1055c f17066l;

    protected x(i iVar, c cVar, f fVar, long j10, long j11, i iVar2, h hVar, String str, p pVar, C1055c c1055c, String str2) {
        this.f17055a = iVar;
        this.f17056b = cVar;
        this.f17057c = fVar;
        this.f17058d = j10;
        this.f17059e = j11;
        this.f17060f = iVar2;
        this.f17061g = hVar;
        this.f17062h = str;
        this.f17063i = pVar;
        this.f17064j = str2;
        this.f17066l = c1055c;
    }

    static x b(i iVar, c cVar, f fVar, long j10, long j11, i iVar2, h hVar, String str, p pVar, C1055c c1055c, String str2) {
        return new x(iVar, cVar, fVar, j10, j11, iVar2, hVar, str, pVar, c1055c, str2);
    }

    private g c() {
        synchronized (this.f17065k) {
            try {
                C1055c c1055c = this.f17066l;
                if (c1055c != null && !c1055c.isEmpty()) {
                    return this.f17066l.j();
                }
                return g.b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p026bb.o
    public a a() {
        q qVarK;
        synchronized (this.f17065k) {
            c cVar = this.f17056b;
            f fVar = this.f17057c;
            long j10 = this.f17058d;
            long j11 = this.f17059e;
            i iVar = this.f17060f;
            h hVar = this.f17061g;
            String str = this.f17062h;
            p pVar = this.f17063i;
            g gVarC = c();
            C1055c c1055c = this.f17066l;
            qVarK = q.k(cVar, fVar, j10, j11, iVar, hVar, str, pVar, gVarC, c1055c == null ? 0 : c1055c.h(), this.f17064j);
        }
        return qVarK;
    }
}
