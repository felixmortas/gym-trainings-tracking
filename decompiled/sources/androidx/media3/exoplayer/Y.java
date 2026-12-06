package androidx.media3.exoplayer;

import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J0.D.b f14437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f14438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f14439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f14440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f14441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f14442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f14443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f14444h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f14445i;

    Y(J0.D.b bVar, long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14 = true;
        AbstractC2240a.a(!z13 || z11);
        AbstractC2240a.a(!z12 || z11);
        if (z10 && (z11 || z12 || z13)) {
            z14 = false;
        }
        AbstractC2240a.a(z14);
        this.f14437a = bVar;
        this.f14438b = j10;
        this.f14439c = j11;
        this.f14440d = j12;
        this.f14441e = j13;
        this.f14442f = z10;
        this.f14443g = z11;
        this.f14444h = z12;
        this.f14445i = z13;
    }

    public Y a(long j10) {
        return j10 == this.f14439c ? this : new Y(this.f14437a, this.f14438b, j10, this.f14440d, this.f14441e, this.f14442f, this.f14443g, this.f14444h, this.f14445i);
    }

    public Y b(long j10) {
        return j10 == this.f14438b ? this : new Y(this.f14437a, j10, this.f14439c, this.f14440d, this.f14441e, this.f14442f, this.f14443g, this.f14444h, this.f14445i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Y.class == obj.getClass()) {
            Y y10 = (Y) obj;
            if (this.f14438b == y10.f14438b && this.f14439c == y10.f14439c && this.f14440d == y10.f14440d && this.f14441e == y10.f14441e && this.f14442f == y10.f14442f && this.f14443g == y10.f14443g && this.f14444h == y10.f14444h && this.f14445i == y10.f14445i && p191o0.N.c(this.f14437a, y10.f14437a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.f14437a.hashCode()) * 31) + ((int) this.f14438b)) * 31) + ((int) this.f14439c)) * 31) + ((int) this.f14440d)) * 31) + ((int) this.f14441e)) * 31) + (this.f14442f ? 1 : 0)) * 31) + (this.f14443g ? 1 : 0)) * 31) + (this.f14444h ? 1 : 0)) * 31) + (this.f14445i ? 1 : 0);
    }
}
