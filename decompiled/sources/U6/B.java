package U6;

/* JADX INFO: loaded from: classes2.dex */
class B implements p078f7.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final p078f7.a f8399c = new p078f7.a() { // from class: U6.z
        @Override // p078f7.a
        public final void a(p078f7.b bVar) {
            B.b(bVar);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final p078f7.b f8400d = new p078f7.b() { // from class: U6.A
        @Override // p078f7.b
        public final Object get() {
            return B.a();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p078f7.a f8401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile p078f7.b f8402b;

    private B(p078f7.a aVar, p078f7.b bVar) {
        this.f8401a = aVar;
        this.f8402b = bVar;
    }

    public static /* synthetic */ Object a() {
        return null;
    }

    public static /* synthetic */ void b(p078f7.b bVar) {
    }

    static B c() {
        return new B(f8399c, f8400d);
    }

    void d(p078f7.b bVar) {
        p078f7.a aVar;
        if (this.f8402b != f8400d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            aVar = this.f8401a;
            this.f8401a = null;
            this.f8402b = bVar;
        }
        aVar.a(bVar);
    }

    @Override // p078f7.b
    public Object get() {
        return this.f8402b.get();
    }
}
