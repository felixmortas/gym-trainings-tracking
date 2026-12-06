package L0;

import S0.C0877i;
import p152l0.C2212t;
import p230r0.A;

/* JADX INFO: loaded from: classes.dex */
public final class l extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f f4412j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private f.b f4413k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f4414l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile boolean f4415m;

    public l(p230r0.g gVar, p230r0.k kVar, C2212t c2212t, int i10, Object obj, f fVar) {
        super(gVar, kVar, 2, c2212t, i10, obj, -9223372036854775807L, -9223372036854775807L);
        this.f4412j = fVar;
    }

    @Override // O0.l.e
    public void b() {
        this.f4415m = true;
    }

    public void f(f.b bVar) {
        this.f4413k = bVar;
    }

    @Override // O0.l.e
    public void load() {
        if (this.f4414l == 0) {
            this.f4412j.c(this.f4413k, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            p230r0.k kVarE = this.f4366b.e(this.f4414l);
            A a10 = this.f4373i;
            C0877i c0877i = new C0877i(a10, kVarE.f34937g, a10.a(kVarE));
            while (!this.f4415m && this.f4412j.a(c0877i)) {
                try {
                } catch (Throwable th) {
                    this.f4414l = c0877i.getPosition() - this.f4366b.f34937g;
                    throw th;
                }
            }
            this.f4414l = c0877i.getPosition() - this.f4366b.f34937g;
            p230r0.j.a(this.f4373i);
        } catch (Throwable th2) {
            p230r0.j.a(this.f4373i);
            throw th2;
        }
    }
}
