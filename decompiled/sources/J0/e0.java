package J0;

import android.net.Uri;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends p152l0.K {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Object f3951r = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final p152l0.x f3952s = new l0.x.c().c("SinglePeriodTimeline").h(Uri.EMPTY).a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f3953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f3954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f3955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f3956h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f3957i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f3958j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f3959k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f3960l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f3961m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f3962n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Object f3963o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p152l0.x f3964p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final l0.x.g f3965q;

    public e0(long j10, boolean z10, boolean z11, boolean z12, Object obj, p152l0.x xVar) {
        this(j10, j10, 0L, 0L, z10, z11, z12, obj, xVar);
    }

    @Override // p152l0.K
    public int b(Object obj) {
        return f3951r.equals(obj) ? 0 : -1;
    }

    @Override // p152l0.K
    public l0.K.b g(int i10, l0.K.b bVar, boolean z10) {
        AbstractC2240a.c(i10, 0, 1);
        return bVar.t(null, z10 ? f3951r : null, 0, this.f3956h, -this.f3958j);
    }

    @Override // p152l0.K
    public int i() {
        return 1;
    }

    @Override // p152l0.K
    public Object m(int i10) {
        AbstractC2240a.c(i10, 0, 1);
        return f3951r;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e A[PHI: r1
      0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x000d, B:5:0x0011, B:7:0x0017, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p152l0.K
    public l0.K.c o(int i10, l0.K.c cVar, long j10) {
        long j11;
        AbstractC2240a.c(i10, 0, 1);
        long j12 = this.f3959k;
        boolean z10 = this.f3961m;
        if (!z10 || this.f3962n || j10 == 0) {
            j11 = j12;
        } else {
            long j13 = this.f3957i;
            if (j13 != -9223372036854775807L) {
                j12 += j10;
                if (j12 <= j13) {
                    j11 = j12;
                }
            }
            j11 = -9223372036854775807L;
        }
        return cVar.g(l0.K.c.f31094q, this.f3964p, this.f3963o, this.f3953e, this.f3954f, this.f3955g, this.f3960l, z10, this.f3965q, j11, this.f3957i, 0, 0, this.f3958j);
    }

    @Override // p152l0.K
    public int p() {
        return 1;
    }

    public e0(long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, Object obj, p152l0.x xVar) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j10, j11, j12, j13, z10, z11, false, obj, xVar, z12 ? xVar.f31496d : null);
    }

    public e0(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, boolean z12, Object obj, p152l0.x xVar, l0.x.g gVar) {
        this.f3953e = j10;
        this.f3954f = j11;
        this.f3955g = j12;
        this.f3956h = j13;
        this.f3957i = j14;
        this.f3958j = j15;
        this.f3959k = j16;
        this.f3960l = z10;
        this.f3961m = z11;
        this.f3962n = z12;
        this.f3963o = obj;
        this.f3964p = (p152l0.x) AbstractC2240a.e(xVar);
        this.f3965q = gVar;
    }
}
