package p334z0;

import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;
import p152l0.C2212t;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i f39032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f39033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f39034c;

    public static abstract class a extends k {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f39035d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final long f39036e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final List f39037f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f39038g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final long f39039h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final long f39040i;

        public a(i iVar, long j10, long j11, long j12, long j13, List list, long j14, long j15, long j16) {
            super(iVar, j10, j11);
            this.f39035d = j12;
            this.f39036e = j13;
            this.f39037f = list;
            this.f39040i = j14;
            this.f39038g = j15;
            this.f39039h = j16;
        }

        public long c(long j10, long j11) {
            long jG = g(j10);
            return jG != -1 ? jG : (int) (i((j11 - this.f39039h) + this.f39040i, j10) - d(j10, j11));
        }

        public long d(long j10, long j11) {
            if (g(j10) == -1) {
                long j12 = this.f39038g;
                if (j12 != -9223372036854775807L) {
                    return Math.max(e(), i((j11 - this.f39039h) - j12, j10));
                }
            }
            return e();
        }

        public long e() {
            return this.f39035d;
        }

        public long f(long j10, long j11) {
            if (this.f39037f != null) {
                return -9223372036854775807L;
            }
            long jD = d(j10, j11) + c(j10, j11);
            return (j(jD) + h(jD, j10)) - this.f39040i;
        }

        public abstract long g(long j10);

        public final long h(long j10, long j11) {
            List list = this.f39037f;
            if (list != null) {
                return (((d) list.get((int) (j10 - this.f39035d))).f39046b * 1000000) / this.f39033b;
            }
            long jG = g(j11);
            return (jG == -1 || j10 != (e() + jG) - 1) ? (this.f39036e * 1000000) / this.f39033b : j11 - j(j10);
        }

        public long i(long j10, long j11) {
            long jE = e();
            long jG = g(j11);
            if (jG != 0) {
                if (this.f39037f != null) {
                    long j12 = (jG + jE) - 1;
                    long j13 = jE;
                    while (j13 <= j12) {
                        long j14 = ((j12 - j13) / 2) + j13;
                        long j15 = j(j14);
                        if (j15 < j10) {
                            j13 = j14 + 1;
                        } else {
                            if (j15 <= j10) {
                                return j14;
                            }
                            j12 = j14 - 1;
                        }
                    }
                    return j13 == jE ? j13 : j12;
                }
                long j16 = this.f39035d + (j10 / ((this.f39036e * 1000000) / this.f39033b));
                if (j16 >= jE) {
                    return jG == -1 ? j16 : Math.min(j16, (jE + jG) - 1);
                }
            }
            return jE;
        }

        public final long j(long j10) {
            List list = this.f39037f;
            return N.h1(list != null ? ((d) list.get((int) (j10 - this.f39035d))).f39045a - this.f39034c : (j10 - this.f39035d) * this.f39036e, 1000000L, this.f39033b);
        }

        public abstract i k(j jVar, long j10);

        public boolean l() {
            return this.f39037f != null;
        }
    }

    public static final class b extends a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final List f39041j;

        public b(i iVar, long j10, long j11, long j12, long j13, List list, long j14, List list2, long j15, long j16) {
            super(iVar, j10, j11, j12, j13, list, j14, j15, j16);
            this.f39041j = list2;
        }

        @Override // z0.k.a
        public long g(long j10) {
            return this.f39041j.size();
        }

        @Override // z0.k.a
        public i k(j jVar, long j10) {
            return (i) this.f39041j.get((int) (j10 - this.f39035d));
        }

        @Override // z0.k.a
        public boolean l() {
            return true;
        }
    }

    public static final class c extends a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final n f39042j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final n f39043k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final long f39044l;

        public c(i iVar, long j10, long j11, long j12, long j13, long j14, List list, long j15, n nVar, n nVar2, long j16, long j17) {
            super(iVar, j10, j11, j12, j14, list, j15, j16, j17);
            this.f39042j = nVar;
            this.f39043k = nVar2;
            this.f39044l = j13;
        }

        @Override // p334z0.k
        public i a(j jVar) {
            n nVar = this.f39042j;
            if (nVar == null) {
                return super.a(jVar);
            }
            C2212t c2212t = jVar.f39019b;
            return new i(nVar.a(c2212t.f31407a, 0L, c2212t.f31415i, 0L), 0L, -1L);
        }

        @Override // z0.k.a
        public long g(long j10) {
            List list = this.f39037f;
            if (list != null) {
                return list.size();
            }
            long j11 = this.f39044l;
            if (j11 != -1) {
                return (j11 - this.f39035d) + 1;
            }
            if (j10 != -9223372036854775807L) {
                return M6.a.a(BigInteger.valueOf(j10).multiply(BigInteger.valueOf(this.f39033b)), BigInteger.valueOf(this.f39036e).multiply(BigInteger.valueOf(1000000L)), RoundingMode.CEILING).longValue();
            }
            return -1L;
        }

        @Override // z0.k.a
        public i k(j jVar, long j10) {
            List list = this.f39037f;
            long j11 = list != null ? ((d) list.get((int) (j10 - this.f39035d))).f39045a : (j10 - this.f39035d) * this.f39036e;
            n nVar = this.f39043k;
            C2212t c2212t = jVar.f39019b;
            return new i(nVar.a(c2212t.f31407a, j10, c2212t.f31415i, j11), 0L, -1L);
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f39045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f39046b;

        public d(long j10, long j11) {
            this.f39045a = j10;
            this.f39046b = j11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.f39045a == dVar.f39045a && this.f39046b == dVar.f39046b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((int) this.f39045a) * 31) + ((int) this.f39046b);
        }
    }

    public k(i iVar, long j10, long j11) {
        this.f39032a = iVar;
        this.f39033b = j10;
        this.f39034c = j11;
    }

    public i a(j jVar) {
        return this.f39032a;
    }

    public long b() {
        return N.h1(this.f39034c, 1000000L, this.f39033b);
    }

    public static class e extends k {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f39047d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final long f39048e;

        public e(i iVar, long j10, long j11, long j12, long j13) {
            super(iVar, j10, j11);
            this.f39047d = j12;
            this.f39048e = j13;
        }

        public i c() {
            long j10 = this.f39048e;
            if (j10 <= 0) {
                return null;
            }
            return new i(null, this.f39047d, j10);
        }

        public e() {
            this(null, 1L, 0L, 0L, 0L);
        }
    }
}
