package p235r5;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k {

    public static abstract class a {
        public abstract k a();

        public abstract a b(p235r5.a aVar);

        public abstract a c(b bVar);
    }

    public enum b {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f35231a;

        b(int i10) {
            this.f35231a = i10;
        }
    }

    public static a a() {
        return new e.b();
    }

    public abstract p235r5.a b();

    public abstract b c();
}
