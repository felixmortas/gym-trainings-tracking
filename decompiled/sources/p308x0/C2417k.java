package p308x0;

/* JADX INFO: renamed from: x0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2417k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2417k f37975d = new b().d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f37976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f37977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f37978c;

    /* JADX INFO: renamed from: x0.k$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f37979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f37980b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f37981c;

        public C2417k d() {
            if (this.f37979a || !(this.f37980b || this.f37981c)) {
                return new C2417k(this);
            }
            throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
        }

        public b e(boolean z10) {
            this.f37979a = z10;
            return this;
        }

        public b f(boolean z10) {
            this.f37980b = z10;
            return this;
        }

        public b g(boolean z10) {
            this.f37981c = z10;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2417k.class == obj.getClass()) {
            C2417k c2417k = (C2417k) obj;
            if (this.f37976a == c2417k.f37976a && this.f37977b == c2417k.f37977b && this.f37978c == c2417k.f37978c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f37976a ? 1 : 0) << 2) + ((this.f37977b ? 1 : 0) << 1) + (this.f37978c ? 1 : 0);
    }

    private C2417k(b bVar) {
        this.f37976a = bVar.f37979a;
        this.f37977b = bVar.f37980b;
        this.f37978c = bVar.f37981c;
    }
}
