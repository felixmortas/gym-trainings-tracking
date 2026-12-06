package p152l0;

import android.net.Uri;
import java.util.Arrays;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: renamed from: l0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2195b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C2195b f31258g = new C2195b(null, new a[0], 0, -9223372036854775807L, 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a f31259h = new a(0).i(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f31260i = N.I0(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f31261j = N.I0(2);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f31262k = N.I0(3);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f31263l = N.I0(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f31264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f31266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f31267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a[] f31269f;

    /* JADX INFO: renamed from: l0.b$a */
    public static final class a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f31270j = N.I0(0);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f31271k = N.I0(1);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f31272l = N.I0(2);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f31273m = N.I0(3);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f31274n = N.I0(4);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f31275o = N.I0(5);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f31276p = N.I0(6);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f31277q = N.I0(7);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final String f31278r = N.I0(8);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f31279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f31280b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f31281c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Uri[] f31282d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final x[] f31283e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int[] f31284f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long[] f31285g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f31286h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f31287i;

        public a(long j10) {
            this(j10, -1, -1, new int[0], new x[0], new long[0], 0L, false);
        }

        private static long[] b(long[] jArr, int i10) {
            int length = jArr.length;
            int iMax = Math.max(i10, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, -9223372036854775807L);
            return jArrCopyOf;
        }

        private static int[] c(int[] iArr, int i10) {
            int length = iArr.length;
            int iMax = Math.max(i10, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean g() {
            return this.f31287i && this.f31279a == Long.MIN_VALUE && this.f31280b == -1;
        }

        public int d() {
            return e(-1);
        }

        public int e(int i10) {
            int i11;
            int i12 = i10 + 1;
            while (true) {
                int[] iArr = this.f31284f;
                if (i12 >= iArr.length || this.f31287i || (i11 = iArr[i12]) == 0 || i11 == 1) {
                    break;
                }
                i12++;
            }
            return i12;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f31279a == aVar.f31279a && this.f31280b == aVar.f31280b && this.f31281c == aVar.f31281c && Arrays.equals(this.f31283e, aVar.f31283e) && Arrays.equals(this.f31284f, aVar.f31284f) && Arrays.equals(this.f31285g, aVar.f31285g) && this.f31286h == aVar.f31286h && this.f31287i == aVar.f31287i) {
                    return true;
                }
            }
            return false;
        }

        public boolean f() {
            if (this.f31280b == -1) {
                return true;
            }
            for (int i10 = 0; i10 < this.f31280b; i10++) {
                int i11 = this.f31284f[i10];
                if (i11 == 0 || i11 == 1) {
                    return true;
                }
            }
            return false;
        }

        public boolean h() {
            return this.f31280b == -1 || d() < this.f31280b;
        }

        public int hashCode() {
            int i10 = ((this.f31280b * 31) + this.f31281c) * 31;
            long j10 = this.f31279a;
            int iHashCode = (((((((i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + Arrays.hashCode(this.f31283e)) * 31) + Arrays.hashCode(this.f31284f)) * 31) + Arrays.hashCode(this.f31285g)) * 31;
            long j11 = this.f31286h;
            return ((iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f31287i ? 1 : 0);
        }

        public a i(int i10) {
            int[] iArrC = c(this.f31284f, i10);
            long[] jArrB = b(this.f31285g, i10);
            return new a(this.f31279a, i10, this.f31281c, iArrC, (x[]) Arrays.copyOf(this.f31283e, i10), jArrB, this.f31286h, this.f31287i);
        }

        private a(long j10, int i10, int i11, int[] iArr, x[] xVarArr, long[] jArr, long j11, boolean z10) {
            int i12 = 0;
            AbstractC2240a.a(iArr.length == xVarArr.length);
            this.f31279a = j10;
            this.f31280b = i10;
            this.f31281c = i11;
            this.f31284f = iArr;
            this.f31283e = xVarArr;
            this.f31285g = jArr;
            this.f31286h = j11;
            this.f31287i = z10;
            this.f31282d = new Uri[xVarArr.length];
            while (true) {
                Uri[] uriArr = this.f31282d;
                if (i12 >= uriArr.length) {
                    return;
                }
                x xVar = xVarArr[i12];
                uriArr[i12] = xVar == null ? null : ((x.h) AbstractC2240a.e(xVar.f31494b)).f31587a;
                i12++;
            }
        }
    }

    private C2195b(Object obj, a[] aVarArr, long j10, long j11, int i10) {
        this.f31264a = obj;
        this.f31266c = j10;
        this.f31267d = j11;
        this.f31265b = aVarArr.length + i10;
        this.f31269f = aVarArr;
        this.f31268e = i10;
    }

    private boolean e(long j10, long j11, int i10) {
        if (j10 == Long.MIN_VALUE) {
            return false;
        }
        a aVarA = a(i10);
        long j12 = aVarA.f31279a;
        if (j12 == Long.MIN_VALUE) {
            return j11 == -9223372036854775807L || (aVarA.f31287i && aVarA.f31280b == -1) || j10 < j11;
        }
        return j10 < j12;
    }

    public a a(int i10) {
        int i11 = this.f31268e;
        return i10 < i11 ? f31259h : this.f31269f[i10 - i11];
    }

    public int b(long j10, long j11) {
        if (j10 != Long.MIN_VALUE && (j11 == -9223372036854775807L || j10 < j11)) {
            int i10 = this.f31268e;
            while (i10 < this.f31265b && ((a(i10).f31279a != Long.MIN_VALUE && a(i10).f31279a <= j10) || !a(i10).h())) {
                i10++;
            }
            if (i10 < this.f31265b) {
                return i10;
            }
        }
        return -1;
    }

    public int c(long j10, long j11) {
        int i10 = this.f31265b - 1;
        int i11 = i10 - (d(i10) ? 1 : 0);
        while (i11 >= 0) {
            long j12 = j10;
            long j13 = j11;
            if (!e(j12, j13, i11)) {
                break;
            }
            i11--;
            j10 = j12;
            j11 = j13;
        }
        if (i11 < 0 || !a(i11).f()) {
            return -1;
        }
        return i11;
    }

    public boolean d(int i10) {
        return i10 == this.f31265b - 1 && a(i10).g();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2195b.class == obj.getClass()) {
            C2195b c2195b = (C2195b) obj;
            if (N.c(this.f31264a, c2195b.f31264a) && this.f31265b == c2195b.f31265b && this.f31266c == c2195b.f31266c && this.f31267d == c2195b.f31267d && this.f31268e == c2195b.f31268e && Arrays.equals(this.f31269f, c2195b.f31269f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.f31265b * 31;
        Object obj = this.f31264a;
        return ((((((((i10 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f31266c)) * 31) + ((int) this.f31267d)) * 31) + this.f31268e) * 31) + Arrays.hashCode(this.f31269f);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("AdPlaybackState(adsId=");
        sb2.append(this.f31264a);
        sb2.append(", adResumePositionUs=");
        sb2.append(this.f31266c);
        sb2.append(", adGroups=[");
        for (int i10 = 0; i10 < this.f31269f.length; i10++) {
            sb2.append("adGroup(timeUs=");
            sb2.append(this.f31269f[i10].f31279a);
            sb2.append(", ads=[");
            for (int i11 = 0; i11 < this.f31269f[i10].f31284f.length; i11++) {
                sb2.append("ad(state=");
                int i12 = this.f31269f[i10].f31284f[i11];
                if (i12 == 0) {
                    sb2.append('_');
                } else if (i12 == 1) {
                    sb2.append('R');
                } else if (i12 == 2) {
                    sb2.append('S');
                } else if (i12 == 3) {
                    sb2.append('P');
                } else if (i12 != 4) {
                    sb2.append('?');
                } else {
                    sb2.append('!');
                }
                sb2.append(", durationUs=");
                sb2.append(this.f31269f[i10].f31285g[i11]);
                sb2.append(')');
                if (i11 < this.f31269f[i10].f31284f.length - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("])");
            if (i10 < this.f31269f.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("])");
        return sb2.toString();
    }
}
