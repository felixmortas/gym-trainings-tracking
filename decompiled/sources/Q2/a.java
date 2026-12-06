package Q2;

/* JADX INFO: loaded from: classes.dex */
public class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f6119c;

    /* JADX INFO: renamed from: Q2.a$a, reason: collision with other inner class name */
    public static class C0131a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f6120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f6121b;

        public C0131a() {
            this(300);
        }

        public a a() {
            return new a(this.f6120a, this.f6121b);
        }

        public C0131a(int i10) {
            this.f6120a = i10;
        }
    }

    protected a(int i10, boolean z10) {
        this.f6117a = i10;
        this.f6118b = z10;
    }

    private d b() {
        if (this.f6119c == null) {
            this.f6119c = new b(this.f6117a, this.f6118b);
        }
        return this.f6119c;
    }

    @Override // Q2.e
    public d a(p323y2.a aVar, boolean z10) {
        return aVar == p323y2.a.MEMORY_CACHE ? c.b() : b();
    }
}
