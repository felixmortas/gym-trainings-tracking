package S0;

/* JADX INFO: loaded from: classes.dex */
public abstract class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f6587a = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f6588b = {44100, 48000, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f6589c = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f6590d = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f6591e = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f6592f = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f6593g = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f6595b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f6596c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f6597d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f6598e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f6599f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f6600g;

        public a() {
        }

        public boolean a(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            if (!F.l(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
                return false;
            }
            this.f6594a = i11;
            this.f6595b = F.f6587a[3 - i12];
            int i15 = F.f6588b[i14];
            this.f6597d = i15;
            if (i11 == 2) {
                this.f6597d = i15 / 2;
            } else if (i11 == 0) {
                this.f6597d = i15 / 4;
            }
            int i16 = (i10 >>> 9) & 1;
            this.f6600g = F.k(i11, i12);
            if (i12 == 3) {
                int i17 = i11 == 3 ? F.f6589c[i13 - 1] : F.f6590d[i13 - 1];
                this.f6599f = i17;
                this.f6596c = (((i17 * 12) / this.f6597d) + i16) * 4;
            } else {
                if (i11 == 3) {
                    int i18 = i12 == 2 ? F.f6591e[i13 - 1] : F.f6592f[i13 - 1];
                    this.f6599f = i18;
                    this.f6596c = ((i18 * 144) / this.f6597d) + i16;
                } else {
                    int i19 = F.f6593g[i13 - 1];
                    this.f6599f = i19;
                    this.f6596c = (((i12 == 1 ? 72 : 144) * i19) / this.f6597d) + i16;
                }
            }
            this.f6598e = ((i10 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }

        public a(a aVar) {
            this.f6594a = aVar.f6594a;
            this.f6595b = aVar.f6595b;
            this.f6596c = aVar.f6596c;
            this.f6597d = aVar.f6597d;
            this.f6598e = aVar.f6598e;
            this.f6599f = aVar.f6599f;
            this.f6600g = aVar.f6600g;
        }
    }

    public static int j(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        if (!l(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return -1;
        }
        int i16 = f6588b[i14];
        if (i11 == 2) {
            i16 /= 2;
        } else if (i11 == 0) {
            i16 /= 4;
        }
        int i17 = (i10 >>> 9) & 1;
        if (i12 == 3) {
            return ((((i11 == 3 ? f6589c[i13 - 1] : f6590d[i13 - 1]) * 12) / i16) + i17) * 4;
        }
        if (i11 == 3) {
            i15 = i12 == 2 ? f6591e[i13 - 1] : f6592f[i13 - 1];
        } else {
            i15 = f6593g[i13 - 1];
        }
        if (i11 == 3) {
            return ((i15 * 144) / i16) + i17;
        }
        return (((i12 == 1 ? 72 : 144) * i15) / i16) + i17;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(int i10, int i11) {
        if (i11 == 1) {
            return i10 == 3 ? 1152 : 576;
        }
        if (i11 == 2) {
            return 1152;
        }
        if (i11 == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean l(int i10) {
        return (i10 & (-2097152)) == -2097152;
    }

    public static int m(int i10) {
        int i11;
        int i12;
        if (!l(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0) {
            return -1;
        }
        int i13 = (i10 >>> 12) & 15;
        int i14 = (i10 >>> 10) & 3;
        if (i13 == 0 || i13 == 15 || i14 == 3) {
            return -1;
        }
        return k(i11, i12);
    }
}
