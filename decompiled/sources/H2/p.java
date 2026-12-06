package H2;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f3420a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f3421b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f3422c = new e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f3423d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p f3424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p f3425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p f3426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p323y2.h f3427h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final boolean f3428i;

    private static class a extends p {
        a() {
        }

        @Override // H2.p
        public g a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // H2.p
        public float b(int i10, int i11, int i12, int i13) {
            int iMin = Math.min(i11 / i13, i10 / i12);
            if (iMin == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMin);
        }
    }

    private static class b extends p {
        b() {
        }

        @Override // H2.p
        public g a(int i10, int i11, int i12, int i13) {
            return g.MEMORY;
        }

        @Override // H2.p
        public float b(int i10, int i11, int i12, int i13) {
            int iCeil = (int) Math.ceil(Math.max(i11 / i13, i10 / i12));
            int iMax = Math.max(1, Integer.highestOneBit(iCeil));
            return 1.0f / (iMax << (iMax >= iCeil ? 0 : 1));
        }
    }

    private static class c extends p {
        c() {
        }

        @Override // H2.p
        public g a(int i10, int i11, int i12, int i13) {
            return b(i10, i11, i12, i13) == 1.0f ? g.QUALITY : p.f3422c.a(i10, i11, i12, i13);
        }

        @Override // H2.p
        public float b(int i10, int i11, int i12, int i13) {
            return Math.min(1.0f, p.f3422c.b(i10, i11, i12, i13));
        }
    }

    private static class d extends p {
        d() {
        }

        @Override // H2.p
        public g a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // H2.p
        public float b(int i10, int i11, int i12, int i13) {
            return Math.max(i12 / i10, i13 / i11);
        }
    }

    private static class e extends p {
        e() {
        }

        @Override // H2.p
        public g a(int i10, int i11, int i12, int i13) {
            return p.f3428i ? g.QUALITY : g.MEMORY;
        }

        @Override // H2.p
        public float b(int i10, int i11, int i12, int i13) {
            if (p.f3428i) {
                return Math.min(i12 / i10, i13 / i11);
            }
            int iMax = Math.max(i11 / i13, i10 / i12);
            if (iMax == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMax);
        }
    }

    private static class f extends p {
        f() {
        }

        @Override // H2.p
        public g a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // H2.p
        public float b(int i10, int i11, int i12, int i13) {
            return 1.0f;
        }
    }

    public enum g {
        MEMORY,
        QUALITY
    }

    static {
        d dVar = new d();
        f3424e = dVar;
        f3425f = new f();
        f3426g = dVar;
        f3427h = p323y2.h.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", dVar);
        f3428i = true;
    }

    public abstract g a(int i10, int i11, int i12, int i13);

    public abstract float b(int i10, int i11, int i12, int i13);
}
