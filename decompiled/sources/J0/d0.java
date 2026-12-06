package J0;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public interface d0 {

    public static class a implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Random f3938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f3939b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f3940c;

        public a(int i10) {
            this(i10, new Random());
        }

        private static int[] h(int i10, Random random) {
            int[] iArr = new int[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i11 + 1;
                int iNextInt = random.nextInt(i12);
                iArr[i11] = iArr[iNextInt];
                iArr[iNextInt] = i11;
                i11 = i12;
            }
            return iArr;
        }

        @Override // J0.d0
        public d0 a(int i10, int i11) {
            int i12 = i11 - i10;
            int[] iArr = new int[this.f3939b.length - i12];
            int i13 = 0;
            int i14 = 0;
            while (true) {
                int[] iArr2 = this.f3939b;
                if (i13 >= iArr2.length) {
                    return new a(iArr, new Random(this.f3938a.nextLong()));
                }
                int i15 = iArr2[i13];
                if (i15 < i10 || i15 >= i11) {
                    int i16 = i13 - i14;
                    if (i15 >= i10) {
                        i15 -= i12;
                    }
                    iArr[i16] = i15;
                } else {
                    i14++;
                }
                i13++;
            }
        }

        @Override // J0.d0
        public int b(int i10) {
            int i11 = this.f3940c[i10] - 1;
            if (i11 >= 0) {
                return this.f3939b[i11];
            }
            return -1;
        }

        @Override // J0.d0
        public int c(int i10) {
            int i11 = this.f3940c[i10] + 1;
            int[] iArr = this.f3939b;
            if (i11 < iArr.length) {
                return iArr[i11];
            }
            return -1;
        }

        @Override // J0.d0
        public int d() {
            int[] iArr = this.f3939b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // J0.d0
        public d0 e() {
            return new a(0, new Random(this.f3938a.nextLong()));
        }

        @Override // J0.d0
        public int f() {
            int[] iArr = this.f3939b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // J0.d0
        public d0 g(int i10, int i11) {
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int i12 = 0;
            int i13 = 0;
            while (i13 < i11) {
                iArr[i13] = this.f3938a.nextInt(this.f3939b.length + 1);
                int i14 = i13 + 1;
                int iNextInt = this.f3938a.nextInt(i14);
                iArr2[i13] = iArr2[iNextInt];
                iArr2[iNextInt] = i13 + i10;
                i13 = i14;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f3939b.length + i11];
            int i15 = 0;
            int i16 = 0;
            while (true) {
                int[] iArr4 = this.f3939b;
                if (i12 >= iArr4.length + i11) {
                    return new a(iArr3, new Random(this.f3938a.nextLong()));
                }
                if (i15 >= i11 || i16 != iArr[i15]) {
                    int i17 = i16 + 1;
                    int i18 = iArr4[i16];
                    iArr3[i12] = i18;
                    if (i18 >= i10) {
                        iArr3[i12] = i18 + i11;
                    }
                    i16 = i17;
                } else {
                    iArr3[i12] = iArr2[i15];
                    i15++;
                }
                i12++;
            }
        }

        @Override // J0.d0
        public int getLength() {
            return this.f3939b.length;
        }

        private a(int i10, Random random) {
            this(h(i10, random), random);
        }

        private a(int[] iArr, Random random) {
            this.f3939b = iArr;
            this.f3938a = random;
            this.f3940c = new int[iArr.length];
            for (int i10 = 0; i10 < iArr.length; i10++) {
                this.f3940c[iArr[i10]] = i10;
            }
        }
    }

    d0 a(int i10, int i11);

    int b(int i10);

    int c(int i10);

    int d();

    d0 e();

    int f();

    d0 g(int i10, int i11);

    int getLength();
}
