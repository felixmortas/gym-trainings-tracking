package p167m2;

/* JADX INFO: renamed from: m2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2213a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f32210a;

    /* JADX INFO: renamed from: m2.a$a, reason: collision with other inner class name */
    public static final class C0586a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f32211a;

        /* synthetic */ C0586a(q qVar) {
        }

        public C2213a a() {
            String str = this.f32211a;
            if (str == null) {
                throw new IllegalArgumentException("Purchase token must be set");
            }
            C2213a c2213a = new C2213a(null);
            c2213a.f32210a = str;
            return c2213a;
        }

        public C0586a b(String str) {
            this.f32211a = str;
            return this;
        }
    }

    /* synthetic */ C2213a(q qVar) {
    }

    public static C0586a b() {
        return new C0586a(null);
    }

    public String a() {
        return this.f32210a;
    }
}
