package p166m1;

import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
abstract class e {

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f32053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f32054b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32055c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long[] f32056d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f32057e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f32058f;

        private b(long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, long j10) {
            this.f32053a = jArr;
            this.f32054b = iArr;
            this.f32055c = i10;
            this.f32056d = jArr2;
            this.f32057e = iArr2;
            this.f32058f = j10;
        }
    }

    public static b a(int i10, long[] jArr, int[] iArr, long j10) {
        int i11 = 8192 / i10;
        int iK = 0;
        for (int i12 : iArr) {
            iK += N.k(i12, i11);
        }
        long[] jArr2 = new long[iK];
        int[] iArr2 = new int[iK];
        long[] jArr3 = new long[iK];
        int[] iArr3 = new int[iK];
        int i13 = 0;
        int i14 = 0;
        int iMax = 0;
        for (int i15 = 0; i15 < iArr.length; i15++) {
            int i16 = iArr[i15];
            long j11 = jArr[i15];
            while (i16 > 0) {
                int iMin = Math.min(i11, i16);
                jArr2[i14] = j11;
                int i17 = i10 * iMin;
                iArr2[i14] = i17;
                iMax = Math.max(iMax, i17);
                jArr3[i14] = ((long) i13) * j10;
                iArr3[i14] = 1;
                j11 += (long) iArr2[i14];
                i13 += iMin;
                i16 -= iMin;
                i14++;
            }
        }
        return new b(jArr2, iArr2, iMax, jArr3, iArr3, j10 * ((long) i13));
    }
}
