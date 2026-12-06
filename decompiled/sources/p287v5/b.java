package p287v5;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f36763b = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f36764a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f36765a = null;

        a() {
        }

        public b a() {
            return new b(this.f36765a);
        }

        public a b(e eVar) {
            this.f36765a = eVar;
            return this;
        }
    }

    b(e eVar) {
        this.f36764a = eVar;
    }

    public static a b() {
        return new a();
    }

    public e a() {
        return this.f36764a;
    }
}
