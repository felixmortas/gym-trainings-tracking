package p310x2;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f38147c = new b().f().c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f38148d = new b().e().c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o f38149e = new b().d().c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f38150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f38151b;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c f38152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f38153b;

        public o c() {
            return new o(this);
        }

        public b d() {
            this.f38152a = c.CACHE_ALL;
            return this;
        }

        public b e() {
            this.f38152a = c.CACHE_AUTO;
            return this;
        }

        public b f() {
            this.f38152a = c.CACHE_NONE;
            return this;
        }
    }

    public enum c {
        CACHE_NONE,
        CACHE_LIMITED,
        CACHE_AUTO,
        CACHE_ALL
    }

    public boolean a() {
        return this.f38150a == c.CACHE_ALL;
    }

    public int b() {
        return this.f38151b;
    }

    public boolean c() {
        return this.f38150a == c.CACHE_NONE;
    }

    private o(b bVar) {
        this.f38150a = bVar.f38152a;
        this.f38151b = bVar.f38153b;
    }
}
