package T1;

/* JADX INFO: loaded from: classes.dex */
public interface n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b.c f7602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b.C0162b f7603b;

    public static abstract class b {

        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Throwable f7604a;

            public a(Throwable th) {
                this.f7604a = th;
            }

            public Throwable a() {
                return this.f7604a;
            }

            public String toString() {
                return "FAILURE (" + this.f7604a.getMessage() + ")";
            }
        }

        /* JADX INFO: renamed from: T1.n$b$b, reason: collision with other inner class name */
        public static final class C0162b extends b {
            public String toString() {
                return "IN_PROGRESS";
            }

            private C0162b() {
            }
        }

        public static final class c extends b {
            public String toString() {
                return "SUCCESS";
            }

            private c() {
            }
        }

        b() {
        }
    }

    static {
        f7602a = new b.c();
        f7603b = new b.C0162b();
    }
}
