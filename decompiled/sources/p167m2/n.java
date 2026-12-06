package p167m2;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f32216a;

        /* synthetic */ a(H h10) {
        }

        public n a() {
            if (this.f32216a != null) {
                return new n(this, null);
            }
            throw new IllegalArgumentException("Product type must be set");
        }

        public a b(String str) {
            this.f32216a = str;
            return this;
        }
    }

    /* synthetic */ n(a aVar, H h10) {
    }

    public static a a() {
        return new a(null);
    }
}
