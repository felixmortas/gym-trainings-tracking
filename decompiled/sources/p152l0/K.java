package p152l0;

import android.net.Uri;
import android.util.Pair;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public abstract class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final K f31072a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f31073b = N.I0(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f31074c = N.I0(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f31075d = N.I0(2);

    class a extends K {
        a() {
        }

        @Override // p152l0.K
        public int b(Object obj) {
            return -1;
        }

        @Override // p152l0.K
        public b g(int i10, b bVar, boolean z10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p152l0.K
        public int i() {
            return 0;
        }

        @Override // p152l0.K
        public Object m(int i10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p152l0.K
        public c o(int i10, c cVar, long j10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p152l0.K
        public int p() {
            return 0;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f31076h = N.I0(0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f31077i = N.I0(1);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f31078j = N.I0(2);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f31079k = N.I0(3);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f31080l = N.I0(4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f31081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f31082b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f31083c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f31084d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f31085e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f31086f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private C2195b f31087g = C2195b.f31258g;

        public int a(int i10) {
            return this.f31087g.a(i10).f31280b;
        }

        public long b(int i10, int i11) {
            C2195b.a aVarA = this.f31087g.a(i10);
            if (aVarA.f31280b != -1) {
                return aVarA.f31285g[i11];
            }
            return -9223372036854775807L;
        }

        public int c() {
            return this.f31087g.f31265b;
        }

        public int d(long j10) {
            return this.f31087g.b(j10, this.f31084d);
        }

        public int e(long j10) {
            return this.f31087g.c(j10, this.f31084d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class.equals(obj.getClass())) {
                b bVar = (b) obj;
                if (N.c(this.f31081a, bVar.f31081a) && N.c(this.f31082b, bVar.f31082b) && this.f31083c == bVar.f31083c && this.f31084d == bVar.f31084d && this.f31085e == bVar.f31085e && this.f31086f == bVar.f31086f && N.c(this.f31087g, bVar.f31087g)) {
                    return true;
                }
            }
            return false;
        }

        public long f(int i10) {
            return this.f31087g.a(i10).f31279a;
        }

        public long g() {
            return this.f31087g.f31266c;
        }

        public int h(int i10, int i11) {
            C2195b.a aVarA = this.f31087g.a(i10);
            if (aVarA.f31280b != -1) {
                return aVarA.f31284f[i11];
            }
            return 0;
        }

        public int hashCode() {
            Object obj = this.f31081a;
            int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f31082b;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f31083c) * 31;
            long j10 = this.f31084d;
            int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f31085e;
            return ((((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f31086f ? 1 : 0)) * 31) + this.f31087g.hashCode();
        }

        public long i(int i10) {
            return this.f31087g.a(i10).f31286h;
        }

        public long j() {
            return N.A1(this.f31084d);
        }

        public long k() {
            return this.f31084d;
        }

        public int l(int i10) {
            return this.f31087g.a(i10).d();
        }

        public int m(int i10, int i11) {
            return this.f31087g.a(i10).e(i11);
        }

        public long n() {
            return N.A1(this.f31085e);
        }

        public long o() {
            return this.f31085e;
        }

        public int p() {
            return this.f31087g.f31268e;
        }

        public boolean q(int i10) {
            return !this.f31087g.a(i10).f();
        }

        public boolean r(int i10) {
            return i10 == c() - 1 && this.f31087g.d(i10);
        }

        public boolean s(int i10) {
            return this.f31087g.a(i10).f31287i;
        }

        public b t(Object obj, Object obj2, int i10, long j10, long j11) {
            return u(obj, obj2, i10, j10, j11, C2195b.f31258g, false);
        }

        public b u(Object obj, Object obj2, int i10, long j10, long j11, C2195b c2195b, boolean z10) {
            this.f31081a = obj;
            this.f31082b = obj2;
            this.f31083c = i10;
            this.f31084d = j10;
            this.f31085e = j11;
            this.f31087g = c2195b;
            this.f31086f = z10;
            return this;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f31105b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f31107d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f31108e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f31109f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f31110g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f31111h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f31112i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public x.g f31113j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f31114k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f31115l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f31116m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f31117n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f31118o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public long f31119p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final Object f31094q = new Object();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final Object f31095r = new Object();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final x f31096s = new x.c().c("androidx.media3.common.Timeline").h(Uri.EMPTY).a();

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final String f31097t = N.I0(1);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final String f31098u = N.I0(2);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final String f31099v = N.I0(3);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final String f31100w = N.I0(4);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f31101x = N.I0(5);

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f31102y = N.I0(6);

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final String f31103z = N.I0(7);

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        private static final String f31088A = N.I0(8);

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        private static final String f31089B = N.I0(9);

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private static final String f31090C = N.I0(10);

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private static final String f31091D = N.I0(11);

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private static final String f31092E = N.I0(12);

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private static final String f31093F = N.I0(13);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f31104a = f31094q;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public x f31106c = f31096s;

        public long a() {
            return N.k0(this.f31110g);
        }

        public long b() {
            return N.A1(this.f31115l);
        }

        public long c() {
            return this.f31115l;
        }

        public long d() {
            return N.A1(this.f31116m);
        }

        public long e() {
            return this.f31119p;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class.equals(obj.getClass())) {
                c cVar = (c) obj;
                if (N.c(this.f31104a, cVar.f31104a) && N.c(this.f31106c, cVar.f31106c) && N.c(this.f31107d, cVar.f31107d) && N.c(this.f31113j, cVar.f31113j) && this.f31108e == cVar.f31108e && this.f31109f == cVar.f31109f && this.f31110g == cVar.f31110g && this.f31111h == cVar.f31111h && this.f31112i == cVar.f31112i && this.f31114k == cVar.f31114k && this.f31115l == cVar.f31115l && this.f31116m == cVar.f31116m && this.f31117n == cVar.f31117n && this.f31118o == cVar.f31118o && this.f31119p == cVar.f31119p) {
                    return true;
                }
            }
            return false;
        }

        public boolean f() {
            return this.f31113j != null;
        }

        public c g(Object obj, x xVar, Object obj2, long j10, long j11, long j12, boolean z10, boolean z11, x.g gVar, long j13, long j14, int i10, int i11, long j15) {
            x.h hVar;
            this.f31104a = obj;
            this.f31106c = xVar != null ? xVar : f31096s;
            this.f31105b = (xVar == null || (hVar = xVar.f31494b) == null) ? null : hVar.f31595i;
            this.f31107d = obj2;
            this.f31108e = j10;
            this.f31109f = j11;
            this.f31110g = j12;
            this.f31111h = z10;
            this.f31112i = z11;
            this.f31113j = gVar;
            this.f31115l = j13;
            this.f31116m = j14;
            this.f31117n = i10;
            this.f31118o = i11;
            this.f31119p = j15;
            this.f31114k = false;
            return this;
        }

        public int hashCode() {
            int iHashCode = (((217 + this.f31104a.hashCode()) * 31) + this.f31106c.hashCode()) * 31;
            Object obj = this.f31107d;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            x.g gVar = this.f31113j;
            int iHashCode3 = (iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31;
            long j10 = this.f31108e;
            int i10 = (iHashCode3 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f31109f;
            int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f31110g;
            int i12 = (((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f31111h ? 1 : 0)) * 31) + (this.f31112i ? 1 : 0)) * 31) + (this.f31114k ? 1 : 0)) * 31;
            long j13 = this.f31115l;
            int i13 = (i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
            long j14 = this.f31116m;
            int i14 = (((((i13 + ((int) (j14 ^ (j14 >>> 32)))) * 31) + this.f31117n) * 31) + this.f31118o) * 31;
            long j15 = this.f31119p;
            return i14 + ((int) (j15 ^ (j15 >>> 32)));
        }
    }

    protected K() {
    }

    public int a(boolean z10) {
        return q() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z10) {
        if (q()) {
            return -1;
        }
        return p() - 1;
    }

    public final int d(int i10, b bVar, c cVar, int i11, boolean z10) {
        int i12 = f(i10, bVar).f31083c;
        if (n(i12, cVar).f31118o != i10) {
            return i10 + 1;
        }
        int iE = e(i12, i11, z10);
        if (iE == -1) {
            return -1;
        }
        return n(iE, cVar).f31117n;
    }

    public int e(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == c(z10)) {
                return -1;
            }
            return i10 + 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == c(z10) ? a(z10) : i10 + 1;
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        int iC;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k10 = (K) obj;
        if (k10.p() != p() || k10.i() != i()) {
            return false;
        }
        c cVar = new c();
        b bVar = new b();
        c cVar2 = new c();
        b bVar2 = new b();
        for (int i10 = 0; i10 < p(); i10++) {
            if (!n(i10, cVar).equals(k10.n(i10, cVar2))) {
                return false;
            }
        }
        for (int i11 = 0; i11 < i(); i11++) {
            if (!g(i11, bVar, true).equals(k10.g(i11, bVar2, true))) {
                return false;
            }
        }
        int iA = a(true);
        if (iA != k10.a(true) || (iC = c(true)) != k10.c(true)) {
            return false;
        }
        while (iA != iC) {
            int iE = e(iA, 0, true);
            if (iE != k10.e(iA, 0, true)) {
                return false;
            }
            iA = iE;
        }
        return true;
    }

    public final b f(int i10, b bVar) {
        return g(i10, bVar, false);
    }

    public abstract b g(int i10, b bVar, boolean z10);

    public b h(Object obj, b bVar) {
        return g(b(obj), bVar, true);
    }

    public int hashCode() {
        c cVar = new c();
        b bVar = new b();
        int iP = 217 + p();
        for (int i10 = 0; i10 < p(); i10++) {
            iP = (iP * 31) + n(i10, cVar).hashCode();
        }
        int i11 = (iP * 31) + i();
        for (int i12 = 0; i12 < i(); i12++) {
            i11 = (i11 * 31) + g(i12, bVar, true).hashCode();
        }
        int iA = a(true);
        while (iA != -1) {
            i11 = (i11 * 31) + iA;
            iA = e(iA, 0, true);
        }
        return i11;
    }

    public abstract int i();

    public final Pair j(c cVar, b bVar, int i10, long j10) {
        return (Pair) AbstractC2240a.e(k(cVar, bVar, i10, j10, 0L));
    }

    public final Pair k(c cVar, b bVar, int i10, long j10, long j11) {
        AbstractC2240a.c(i10, 0, p());
        o(i10, cVar, j11);
        if (j10 == -9223372036854775807L) {
            j10 = cVar.c();
            if (j10 == -9223372036854775807L) {
                return null;
            }
        }
        int i11 = cVar.f31117n;
        f(i11, bVar);
        while (i11 < cVar.f31118o && bVar.f31085e != j10) {
            int i12 = i11 + 1;
            if (f(i12, bVar).f31085e > j10) {
                break;
            }
            i11 = i12;
        }
        g(i11, bVar, true);
        long jMin = j10 - bVar.f31085e;
        long j12 = bVar.f31084d;
        if (j12 != -9223372036854775807L) {
            jMin = Math.min(jMin, j12 - 1);
        }
        return Pair.create(AbstractC2240a.e(bVar.f31082b), Long.valueOf(Math.max(0L, jMin)));
    }

    public int l(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == a(z10)) {
                return -1;
            }
            return i10 - 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == a(z10) ? c(z10) : i10 - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object m(int i10);

    public final c n(int i10, c cVar) {
        return o(i10, cVar, 0L);
    }

    public abstract c o(int i10, c cVar, long j10);

    public abstract int p();

    public final boolean q() {
        return p() == 0;
    }

    public final boolean r(int i10, b bVar, c cVar, int i11, boolean z10) {
        return d(i10, bVar, cVar, i11, z10) == -1;
    }
}
