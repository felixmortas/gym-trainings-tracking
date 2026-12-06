package L0;

import S0.C0877i;
import S0.O;
import com.facebook.react.uimanager.ViewDefaults;
import p152l0.C2212t;

/* JADX INFO: loaded from: classes.dex */
public final class o extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f4418o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final C2212t f4419p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f4420q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f4421r;

    public o(p230r0.g gVar, p230r0.k kVar, C2212t c2212t, int i10, Object obj, long j10, long j11, long j12, int i11, C2212t c2212t2) {
        super(gVar, kVar, c2212t, i10, obj, j10, j11, -9223372036854775807L, -9223372036854775807L, j12);
        this.f4418o = i11;
        this.f4419p = c2212t2;
    }

    @Override // L0.m
    public boolean g() {
        return this.f4421r;
    }

    @Override // O0.l.e
    public void load() {
        c cVarI = i();
        cVarI.c(0L);
        O oB = cVarI.b(0, this.f4418o);
        oB.d(this.f4419p);
        try {
            long jA = this.f4373i.a(this.f4366b.e(this.f4420q));
            if (jA != -1) {
                jA += this.f4420q;
            }
            C0877i c0877i = new C0877i(this.f4373i, this.f4420q, jA);
            for (int iF = 0; iF != -1; iF = oB.f(c0877i, ViewDefaults.NUMBER_OF_LINES, true)) {
                this.f4420q += (long) iF;
            }
            oB.a(this.f4371g, 1, (int) this.f4420q, 0, null);
            p230r0.j.a(this.f4373i);
            this.f4421r = true;
        } catch (Throwable th) {
            p230r0.j.a(this.f4373i);
            throw th;
        }
    }

    @Override // O0.l.e
    public void b() {
    }
}
