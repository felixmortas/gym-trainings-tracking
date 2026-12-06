package p276u7;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f36201h = new a(4201, 4096, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f36202i = new a(1033, 1024, 1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f36203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f36204k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f36205l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f36206m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f36207n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f36208o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f36209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f36210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f36211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f36212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f36213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f36214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f36215g;

    static {
        a aVar = new a(67, 64, 1);
        f36203j = aVar;
        f36204k = new a(19, 16, 1);
        f36205l = new a(285, 256, 0);
        a aVar2 = new a(301, 256, 1);
        f36206m = aVar2;
        f36207n = aVar2;
        f36208o = aVar;
    }

    public a(int i10, int i11, int i12) {
        this.f36214f = i10;
        this.f36213e = i11;
        this.f36215g = i12;
        this.f36209a = new int[i11];
        this.f36210b = new int[i11];
        int i13 = 1;
        for (int i14 = 0; i14 < i11; i14++) {
            this.f36209a[i14] = i13;
            i13 <<= 1;
            if (i13 >= i11) {
                i13 = (i13 ^ i10) & (i11 - 1);
            }
        }
        for (int i15 = 0; i15 < i11 - 1; i15++) {
            this.f36210b[this.f36209a[i15]] = i15;
        }
        this.f36211c = new b(this, new int[]{0});
        this.f36212d = new b(this, new int[]{1});
    }

    static int a(int i10, int i11) {
        return i10 ^ i11;
    }

    b b(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        if (i11 == 0) {
            return this.f36211c;
        }
        int[] iArr = new int[i10 + 1];
        iArr[0] = i11;
        return new b(this, iArr);
    }

    int c(int i10) {
        return this.f36209a[i10];
    }

    public int d() {
        return this.f36215g;
    }

    b e() {
        return this.f36211c;
    }

    int f(int i10) {
        if (i10 != 0) {
            return this.f36209a[(this.f36213e - this.f36210b[i10]) - 1];
        }
        throw new ArithmeticException();
    }

    int g(int i10) {
        if (i10 != 0) {
            return this.f36210b[i10];
        }
        throw new IllegalArgumentException();
    }

    int h(int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return 0;
        }
        int[] iArr = this.f36209a;
        int[] iArr2 = this.f36210b;
        return iArr[(iArr2[i10] + iArr2[i11]) % (this.f36213e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f36214f) + ',' + this.f36213e + ')';
    }
}
