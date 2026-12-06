package p167m2;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32217a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f32218a;

        /* synthetic */ a(I i10) {
        }

        public o a() {
            if (this.f32218a != null) {
                return new o(this, null);
            }
            throw new IllegalArgumentException("Product type must be set");
        }

        public a b(String str) {
            this.f32218a = str;
            return this;
        }
    }

    /* synthetic */ o(a aVar, I i10) {
        this.f32217a = aVar.f32218a;
    }

    public static a a() {
        return new a(null);
    }

    public final String b() {
        return this.f32217a;
    }
}
