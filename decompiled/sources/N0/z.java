package N0;

import J0.l0;
import android.util.Pair;
import androidx.media3.exoplayer.u0;
import java.util.Arrays;
import p152l0.K;
import p152l0.L;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public abstract class z extends D {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f5122c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f5123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f5124b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f5125c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final l0[] f5126d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f5127e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[][][] f5128f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final l0 f5129g;

        a(String[] strArr, int[] iArr, l0[] l0VarArr, int[] iArr2, int[][][] iArr3, l0 l0Var) {
            this.f5124b = strArr;
            this.f5125c = iArr;
            this.f5126d = l0VarArr;
            this.f5128f = iArr3;
            this.f5127e = iArr2;
            this.f5129g = l0Var;
            this.f5123a = iArr.length;
        }

        public int a(int i10, int i11, boolean z10) {
            int i12 = this.f5126d[i10].b(i11).f31122a;
            int[] iArr = new int[i12];
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                int iG = g(i10, i11, i14);
                if (iG == 4 || (z10 && iG == 3)) {
                    iArr[i13] = i14;
                    i13++;
                }
            }
            return b(i10, i11, Arrays.copyOf(iArr, i13));
        }

        public int b(int i10, int i11, int[] iArr) {
            int i12 = 0;
            int iMin = 16;
            String str = null;
            boolean z10 = false;
            int i13 = 0;
            while (i12 < iArr.length) {
                String str2 = this.f5126d[i10].b(i11).a(iArr[i12]).f31420n;
                int i14 = i13 + 1;
                if (i13 == 0) {
                    str = str2;
                } else {
                    z10 |= !N.c(str, str2);
                }
                iMin = Math.min(iMin, u0.r(this.f5128f[i10][i11][i12]));
                i12++;
                i13 = i14;
            }
            return z10 ? Math.min(iMin, this.f5127e[i10]) : iMin;
        }

        public int c(int i10, int i11, int i12) {
            return this.f5128f[i10][i11][i12];
        }

        public int d() {
            return this.f5123a;
        }

        public int e(int i10) {
            return this.f5125c[i10];
        }

        public l0 f(int i10) {
            return this.f5126d[i10];
        }

        public int g(int i10, int i11, int i12) {
            return u0.Q(c(i10, i11, i12));
        }

        public l0 h() {
            return this.f5129g;
        }
    }

    private static int n(u0[] u0VarArr, L l10, int[] iArr, boolean z10) {
        int length = u0VarArr.length;
        int i10 = 0;
        boolean z11 = true;
        for (int i11 = 0; i11 < u0VarArr.length; i11++) {
            u0 u0Var = u0VarArr[i11];
            int iMax = 0;
            for (int i12 = 0; i12 < l10.f31122a; i12++) {
                iMax = Math.max(iMax, u0.Q(u0Var.a(l10.a(i12))));
            }
            boolean z12 = iArr[i11] == 0;
            if (iMax > i10 || (iMax == i10 && z10 && !z11 && z12)) {
                length = i11;
                z11 = z12;
                i10 = iMax;
            }
        }
        return length;
    }

    private static int[] p(u0 u0Var, L l10) {
        int[] iArr = new int[l10.f31122a];
        for (int i10 = 0; i10 < l10.f31122a; i10++) {
            iArr[i10] = u0Var.a(l10.a(i10));
        }
        return iArr;
    }

    private static int[] q(u0[] u0VarArr) {
        int length = u0VarArr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = u0VarArr[i10].L();
        }
        return iArr;
    }

    @Override // N0.D
    public final void i(Object obj) {
        this.f5122c = (a) obj;
    }

    @Override // N0.D
    public final E k(u0[] u0VarArr, l0 l0Var, J0.D.b bVar, K k10) {
        int[] iArr = new int[u0VarArr.length + 1];
        int length = u0VarArr.length + 1;
        L[][] lArr = new L[length][];
        int[][][] iArr2 = new int[u0VarArr.length + 1][][];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = l0Var.f4046a;
            lArr[i10] = new L[i11];
            iArr2[i10] = new int[i11][];
        }
        int[] iArrQ = q(u0VarArr);
        for (int i12 = 0; i12 < l0Var.f4046a; i12++) {
            L lB = l0Var.b(i12);
            int iN = n(u0VarArr, lB, iArr, lB.f31124c == 5);
            int[] iArrP = iN == u0VarArr.length ? new int[lB.f31122a] : p(u0VarArr[iN], lB);
            int i13 = iArr[iN];
            lArr[iN][i13] = lB;
            iArr2[iN][i13] = iArrP;
            iArr[iN] = i13 + 1;
        }
        l0[] l0VarArr = new l0[u0VarArr.length];
        String[] strArr = new String[u0VarArr.length];
        int[] iArr3 = new int[u0VarArr.length];
        for (int i14 = 0; i14 < u0VarArr.length; i14++) {
            int i15 = iArr[i14];
            l0VarArr[i14] = new l0((L[]) N.Z0(lArr[i14], i15));
            iArr2[i14] = (int[][]) N.Z0(iArr2[i14], i15);
            strArr[i14] = u0VarArr[i14].getName();
            iArr3[i14] = u0VarArr[i14].g();
        }
        a aVar = new a(strArr, iArr3, l0VarArr, iArrQ, iArr2, new l0((L[]) N.Z0(lArr[u0VarArr.length], iArr[u0VarArr.length])));
        Pair pairR = r(aVar, iArr2, iArrQ, bVar, k10);
        return new E((p282v0.D[]) pairR.first, (x[]) pairR.second, C.a(aVar, (A[]) pairR.second), aVar);
    }

    public final a o() {
        return this.f5122c;
    }

    protected abstract Pair r(a aVar, int[][][] iArr, int[] iArr2, J0.D.b bVar, K k10);
}
