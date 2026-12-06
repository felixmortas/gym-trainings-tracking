package L0;

import S0.C0877i;
import S0.O;
import p152l0.B;
import p152l0.C2212t;
import p230r0.A;

/* JADX INFO: loaded from: classes.dex */
public class j extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f4404o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f4405p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final f f4406q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f4407r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile boolean f4408s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f4409t;

    public j(p230r0.g gVar, p230r0.k kVar, C2212t c2212t, int i10, Object obj, long j10, long j11, long j12, long j13, long j14, int i11, long j15, f fVar) {
        super(gVar, kVar, c2212t, i10, obj, j10, j11, j12, j13, j14);
        this.f4404o = i11;
        this.f4405p = j15;
        this.f4406q = fVar;
    }

    private void l(c cVar) {
        if (B.p(this.f4368d.f31419m)) {
            C2212t c2212t = this.f4368d;
            int i10 = c2212t.f31403I;
            if ((i10 <= 1 && c2212t.f31404J <= 1) || i10 == -1 || c2212t.f31404J == -1) {
                return;
            }
            O oB = cVar.b(0, 4);
            C2212t c2212t2 = this.f4368d;
            int i11 = c2212t2.f31403I * c2212t2.f31404J;
            long j10 = (this.f4372h - this.f4371g) / ((long) i11);
            for (int i12 = 1; i12 < i11; i12++) {
                oB.c(new p191o0.B(), 0);
                oB.a(((long) i12) * j10, 0, 0, 0, null);
            }
        }
    }

    @Override // O0.l.e
    public final void b() {
        this.f4408s = true;
    }

    @Override // L0.m
    public long f() {
        return this.f4416j + ((long) this.f4404o);
    }

    @Override // L0.m
    public boolean g() {
        return this.f4409t;
    }

    @Override // O0.l.e
    public final void load() {
        c cVarI = i();
        if (this.f4407r == 0) {
            cVarI.c(this.f4405p);
            f fVar = this.f4406q;
            f.b bVarK = k(cVarI);
            long j10 = this.f4336k;
            long j11 = j10 == -9223372036854775807L ? -9223372036854775807L : j10 - this.f4405p;
            long j12 = this.f4337l;
            fVar.c(bVarK, j11, j12 != -9223372036854775807L ? j12 - this.f4405p : -9223372036854775807L);
        }
        try {
            p230r0.k kVarE = this.f4366b.e(this.f4407r);
            A a10 = this.f4373i;
            C0877i c0877i = new C0877i(a10, kVarE.f34937g, a10.a(kVarE));
            do {
                try {
                    if (this.f4408s) {
                        break;
                    }
                } catch (Throwable th) {
                    this.f4407r = c0877i.getPosition() - this.f4366b.f34937g;
                    throw th;
                }
            } while (this.f4406q.a(c0877i));
            l(cVarI);
            this.f4407r = c0877i.getPosition() - this.f4366b.f34937g;
            p230r0.j.a(this.f4373i);
            this.f4409t = !this.f4408s;
        } catch (Throwable th2) {
            p230r0.j.a(this.f4373i);
            throw th2;
        }
    }

    protected f.b k(c cVar) {
        return cVar;
    }
}
