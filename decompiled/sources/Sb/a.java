package Sb;

import Ob.j;
import Ob.k;
import Rb.m;
import com.airbnb.lottie.utils.Utils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0152a f7295b = new C0152a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f7296c = i(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f7297d = c.j(4611686018427387903L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f7298e = c.j(-4611686018427387903L);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f7299a;

    /* JADX INFO: renamed from: Sb.a$a, reason: collision with other inner class name */
    public static final class C0152a {
        public /* synthetic */ C0152a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long a() {
            return a.f7297d;
        }

        public final long b() {
            return a.f7296c;
        }

        public final long c(String value) {
            q.g(value, "value");
            try {
                return c.p(value, true);
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException("Invalid ISO duration string format: '" + value + "'.", e10);
            }
        }

        private C0152a() {
        }
    }

    private /* synthetic */ a(long j10) {
        this.f7299a = j10;
    }

    public static final boolean A(long j10) {
        return !D(j10);
    }

    private static final boolean B(long j10) {
        return (((int) j10) & 1) == 1;
    }

    private static final boolean C(long j10) {
        return (((int) j10) & 1) == 0;
    }

    public static final boolean D(long j10) {
        return j10 == f7297d || j10 == f7298e;
    }

    public static final boolean E(long j10) {
        return j10 < 0;
    }

    public static final long F(long j10, long j11) {
        if (D(j10)) {
            if (A(j11) || (j11 ^ j10) >= 0) {
                return j10;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (D(j11)) {
            return j11;
        }
        if ((((int) j10) & 1) != (((int) j11) & 1)) {
            return B(j10) ? c(j10, y(j10), y(j11)) : c(j10, y(j11), y(j10));
        }
        long jY = y(j10) + y(j11);
        return C(j10) ? c.m(jY) : c.k(jY);
    }

    public static final long G(long j10, int i10) {
        if (D(j10)) {
            if (i10 != 0) {
                return i10 > 0 ? j10 : K(j10);
            }
            throw new IllegalArgumentException("Multiplying infinite duration by zero yields an undefined result.");
        }
        if (i10 == 0) {
            return f7296c;
        }
        long jY = y(j10);
        long j11 = i10;
        long j12 = jY * j11;
        if (!C(j10)) {
            if (j12 / j11 == jY) {
                return c.j(k.l(j12, new j(-4611686018427387903L, 4611686018427387903L)));
            }
            return Lb.a.b(jY) * Lb.a.a(i10) > 0 ? f7297d : f7298e;
        }
        if (-2147483647L <= jY && jY < 2147483648L) {
            return c.l(j12);
        }
        if (j12 / j11 == jY) {
            return c.m(j12);
        }
        long jO = c.o(jY);
        long j13 = jO * j11;
        long jO2 = c.o((jY - c.n(jO)) * j11) + j13;
        if (j13 / j11 != jO || (jO2 ^ j13) < 0) {
            return Lb.a.b(jY) * Lb.a.a(i10) > 0 ? f7297d : f7298e;
        }
        return c.j(k.l(jO2, new j(-4611686018427387903L, 4611686018427387903L)));
    }

    public static final String H(long j10) {
        StringBuilder sb2 = new StringBuilder();
        if (E(j10)) {
            sb2.append('-');
        }
        sb2.append("PT");
        long jL = l(j10);
        long jP = p(jL);
        int iT = t(jL);
        int iW = w(jL);
        int iU = u(jL);
        long j11 = D(j10) ? 9999999999999L : jP;
        boolean z10 = false;
        boolean z11 = j11 != 0;
        boolean z12 = (iW == 0 && iU == 0) ? false : true;
        if (iT != 0 || (z12 && z11)) {
            z10 = true;
        }
        if (z11) {
            sb2.append(j11);
            sb2.append('H');
        }
        if (z10) {
            sb2.append(iT);
            sb2.append('M');
        }
        if (z12 || (!z11 && !z10)) {
            e(j10, sb2, iW, iU, 9, "S", true);
        }
        String string = sb2.toString();
        q.f(string, "toString(...)");
        return string;
    }

    public static final long I(long j10, d unit) {
        q.g(unit, "unit");
        if (j10 == f7297d) {
            return Long.MAX_VALUE;
        }
        if (j10 == f7298e) {
            return Long.MIN_VALUE;
        }
        return e.b(y(j10), x(j10), unit);
    }

    public static String J(long j10) {
        if (j10 == 0) {
            return "0s";
        }
        if (j10 == f7297d) {
            return "Infinity";
        }
        if (j10 == f7298e) {
            return "-Infinity";
        }
        boolean zE = E(j10);
        StringBuilder sb2 = new StringBuilder();
        if (zE) {
            sb2.append('-');
        }
        long jL = l(j10);
        long jN = n(jL);
        int iM = m(jL);
        int iT = t(jL);
        int iW = w(jL);
        int iU = u(jL);
        int i10 = 0;
        boolean z10 = jN != 0;
        boolean z11 = iM != 0;
        boolean z12 = iT != 0;
        boolean z13 = (iW == 0 && iU == 0) ? false : true;
        if (z10) {
            sb2.append(jN);
            sb2.append('d');
            i10 = 1;
        }
        if (z11 || (z10 && (z12 || z13))) {
            int i11 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iM);
            sb2.append('h');
            i10 = i11;
        }
        if (z12 || (z13 && (z11 || z10))) {
            int i12 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iT);
            sb2.append('m');
            i10 = i12;
        }
        if (z13) {
            int i13 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            if (iW != 0 || z10 || z11 || z12) {
                e(j10, sb2, iW, iU, 9, "s", false);
            } else if (iU >= 1000000) {
                e(j10, sb2, iU / 1000000, iU % 1000000, 6, "ms", false);
            } else if (iU >= 1000) {
                e(j10, sb2, iU / 1000, iU % 1000, 3, "us", false);
            } else {
                sb2.append(iU);
                sb2.append("ns");
            }
            i10 = i13;
        }
        if (zE && i10 > 1) {
            sb2.insert(1, '(').append(')');
        }
        String string = sb2.toString();
        q.f(string, "toString(...)");
        return string;
    }

    public static final long K(long j10) {
        return c.i(-y(j10), ((int) j10) & 1);
    }

    private static final long c(long j10, long j11, long j12) {
        long jO = c.o(j12);
        long j13 = j11 + jO;
        if (-4611686018426L > j13 || j13 >= 4611686018427L) {
            return c.j(k.k(j13, -4611686018427387903L, 4611686018427387903L));
        }
        return c.l(c.n(j13) + (j12 - c.n(jO)));
    }

    private static final void e(long j10, StringBuilder sb2, int i10, int i11, int i12, String str, boolean z10) {
        sb2.append(i10);
        if (i11 != 0) {
            sb2.append(com.amazon.a.a.o.c.a.b.f17916a);
            String strK0 = m.k0(String.valueOf(i11), i12, '0');
            int i13 = -1;
            int length = strK0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i14 = length - 1;
                    if (strK0.charAt(length) != '0') {
                        i13 = length;
                        break;
                    } else if (i14 < 0) {
                        break;
                    } else {
                        length = i14;
                    }
                }
            }
            int i15 = i13 + 1;
            if (z10 || i15 >= 3) {
                sb2.append((CharSequence) strK0, 0, ((i13 + 3) / 3) * 3);
                q.f(sb2, "append(...)");
            } else {
                sb2.append((CharSequence) strK0, 0, i15);
                q.f(sb2, "append(...)");
            }
        }
        sb2.append(str);
    }

    public static final /* synthetic */ a f(long j10) {
        return new a(j10);
    }

    public static int h(long j10, long j11) {
        long j12 = j10 ^ j11;
        if (j12 < 0 || (((int) j12) & 1) == 0) {
            return q.j(j10, j11);
        }
        int i10 = (((int) j10) & 1) - (((int) j11) & 1);
        return E(j10) ? -i10 : i10;
    }

    public static long i(long j10) {
        if (!b.a()) {
            return j10;
        }
        if (C(j10)) {
            long jY = y(j10);
            if (-4611686018426999999L <= jY && jY < 4611686018427000000L) {
                return j10;
            }
            throw new AssertionError(y(j10) + " ns is out of nanoseconds range");
        }
        long jY2 = y(j10);
        if (-4611686018427387903L > jY2 || jY2 >= 4611686018427387904L) {
            throw new AssertionError(y(j10) + " ms is out of milliseconds range");
        }
        long jY3 = y(j10);
        if (-4611686018426L > jY3 || jY3 >= 4611686018427L) {
            return j10;
        }
        throw new AssertionError(y(j10) + " ms is denormalized");
    }

    public static boolean k(long j10, Object obj) {
        return (obj instanceof a) && j10 == ((a) obj).L();
    }

    public static final long l(long j10) {
        return E(j10) ? K(j10) : j10;
    }

    public static final int m(long j10) {
        if (D(j10)) {
            return 0;
        }
        return (int) (p(j10) % ((long) 24));
    }

    public static final long n(long j10) {
        return I(j10, d.DAYS);
    }

    public static final long p(long j10) {
        return I(j10, d.HOURS);
    }

    public static final long q(long j10) {
        return (B(j10) && A(j10)) ? y(j10) : I(j10, d.MILLISECONDS);
    }

    public static final long r(long j10) {
        return I(j10, d.MINUTES);
    }

    public static final long s(long j10) {
        return I(j10, d.SECONDS);
    }

    public static final int t(long j10) {
        if (D(j10)) {
            return 0;
        }
        return (int) (r(j10) % ((long) 60));
    }

    public static final int u(long j10) {
        if (D(j10)) {
            return 0;
        }
        return (int) (B(j10) ? c.n(y(j10) % ((long) 1000)) : y(j10) % ((long) Utils.SECOND_IN_NANOS));
    }

    public static final int w(long j10) {
        if (D(j10)) {
            return 0;
        }
        return (int) (s(j10) % ((long) 60));
    }

    private static final d x(long j10) {
        return C(j10) ? d.NANOSECONDS : d.MILLISECONDS;
    }

    private static final long y(long j10) {
        return j10 >> 1;
    }

    public static int z(long j10) {
        return Long.hashCode(j10);
    }

    public final /* synthetic */ long L() {
        return this.f7299a;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return g(((a) obj).L());
    }

    public boolean equals(Object obj) {
        return k(this.f7299a, obj);
    }

    public int g(long j10) {
        return h(this.f7299a, j10);
    }

    public int hashCode() {
        return z(this.f7299a);
    }

    public String toString() {
        return J(this.f7299a);
    }
}
