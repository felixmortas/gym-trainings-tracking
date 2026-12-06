package L0;

import p152l0.C2212t;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f4416j;

    public m(p230r0.g gVar, p230r0.k kVar, C2212t c2212t, int i10, Object obj, long j10, long j11, long j12) {
        super(gVar, kVar, 1, c2212t, i10, obj, j10, j11);
        AbstractC2240a.e(c2212t);
        this.f4416j = j12;
    }

    public long f() {
        long j10 = this.f4416j;
        if (j10 != -1) {
            return j10 + 1;
        }
        return -1L;
    }

    public abstract boolean g();
}
