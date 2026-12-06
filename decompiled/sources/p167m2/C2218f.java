package p167m2;

/* JADX INFO: renamed from: m2.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2218f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f32212a;

    /* JADX INFO: renamed from: m2.f$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f32213a;

        /* synthetic */ a(z zVar) {
        }

        public C2218f a() {
            String str = this.f32213a;
            if (str == null) {
                throw new IllegalArgumentException("Purchase token must be set");
            }
            C2218f c2218f = new C2218f(null);
            c2218f.f32212a = str;
            return c2218f;
        }

        public a b(String str) {
            this.f32213a = str;
            return this;
        }
    }

    /* synthetic */ C2218f(z zVar) {
    }

    public static a b() {
        return new a(null);
    }

    public String a() {
        return this.f32212a;
    }
}
