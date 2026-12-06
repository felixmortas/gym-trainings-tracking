package androidx.media3.exoplayer.dash;

import J0.b0;
import p152l0.C2212t;
import p191o0.N;
import p282v0.A;

/* JADX INFO: loaded from: classes.dex */
final class e implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2212t f14629a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f14631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f14632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p334z0.f f14633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f14634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f14635g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p044d1.c f14630b = new p044d1.c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f14636h = -9223372036854775807L;

    public e(p334z0.f fVar, C2212t c2212t, boolean z10) {
        this.f14629a = c2212t;
        this.f14633e = fVar;
        this.f14631c = fVar.f39000b;
        e(fVar, z10);
    }

    public String a() {
        return this.f14633e.a();
    }

    @Override // J0.b0
    public boolean b() {
        return true;
    }

    @Override // J0.b0
    public void c() {
    }

    public void d(long j10) {
        int iD = N.d(this.f14631c, j10, true, false);
        this.f14635g = iD;
        if (!this.f14632d || iD != this.f14631c.length) {
            j10 = -9223372036854775807L;
        }
        this.f14636h = j10;
    }

    public void e(p334z0.f fVar, boolean z10) {
        int i10 = this.f14635g;
        long j10 = i10 == 0 ? -9223372036854775807L : this.f14631c[i10 - 1];
        this.f14632d = z10;
        this.f14633e = fVar;
        long[] jArr = fVar.f39000b;
        this.f14631c = jArr;
        long j11 = this.f14636h;
        if (j11 != -9223372036854775807L) {
            d(j11);
        } else if (j10 != -9223372036854775807L) {
            this.f14635g = N.d(jArr, j10, false, false);
        }
    }

    @Override // J0.b0
    public int j(A a10, p269u0.f fVar, int i10) {
        int i11 = this.f14635g;
        boolean z10 = i11 == this.f14631c.length;
        if (z10 && !this.f14632d) {
            fVar.p(4);
            return -4;
        }
        if ((i10 & 2) != 0 || !this.f14634f) {
            a10.f36293b = this.f14629a;
            this.f14634f = true;
            return -5;
        }
        if (z10) {
            return -3;
        }
        if ((i10 & 1) == 0) {
            this.f14635g = i11 + 1;
        }
        if ((i10 & 4) == 0) {
            byte[] bArrA = this.f14630b.a(this.f14633e.f38999a[i11]);
            fVar.r(bArrA.length);
            fVar.f36089d.put(bArrA);
        }
        fVar.f36091f = this.f14631c[i11];
        fVar.p(1);
        return -4;
    }

    @Override // J0.b0
    public int r(long j10) {
        int iMax = Math.max(this.f14635g, N.d(this.f14631c, j10, true, false));
        int i10 = iMax - this.f14635g;
        this.f14635g = iMax;
        return i10;
    }
}
