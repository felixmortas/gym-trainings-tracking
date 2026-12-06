package p282v0;

import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final F f36297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F f36298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final F f36299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final F f36300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final F f36301g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f36302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f36303b;

    static {
        F f10 = new F(0L, 0L);
        f36297c = f10;
        f36298d = new F(Long.MAX_VALUE, Long.MAX_VALUE);
        f36299e = new F(Long.MAX_VALUE, 0L);
        f36300f = new F(0L, Long.MAX_VALUE);
        f36301g = f10;
    }

    public F(long j10, long j11) {
        AbstractC2240a.a(j10 >= 0);
        AbstractC2240a.a(j11 >= 0);
        this.f36302a = j10;
        this.f36303b = j11;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0051 A[RETURN] */
    public long a(long j10, long j11, long j12) {
        long j13 = this.f36302a;
        if (j13 == 0 && this.f36303b == 0) {
            return j10;
        }
        long jU1 = N.u1(j10, j13, Long.MIN_VALUE);
        long jB = N.b(j10, this.f36303b, Long.MAX_VALUE);
        boolean z10 = false;
        boolean z11 = jU1 <= j11 && j11 <= jB;
        if (jU1 <= j12 && j12 <= jB) {
            z10 = true;
        }
        if (z11 && z10) {
            if (Math.abs(j11 - j10) <= Math.abs(j12 - j10)) {
                return j11;
            }
            return j12;
        }
        if (!z11) {
            if (z10) {
                return j12;
            }
            return jU1;
        }
        return j11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && F.class == obj.getClass()) {
            F f10 = (F) obj;
            if (this.f36302a == f10.f36302a && this.f36303b == f10.f36303b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f36302a) * 31) + ((int) this.f36303b);
    }
}
