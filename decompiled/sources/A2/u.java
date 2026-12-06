package A2;

/* JADX INFO: loaded from: classes.dex */
final class u implements v, T2.a.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final L.e f432e = T2.a.d(20, new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T2.c f433a = T2.c.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private v f434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f436d;

    class a implements T2.a.d {
        a() {
        }

        @Override // T2.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u create() {
            return new u();
        }
    }

    u() {
    }

    private void d(v vVar) {
        this.f436d = false;
        this.f435c = true;
        this.f434b = vVar;
    }

    static u e(v vVar) {
        u uVar = (u) S2.k.d((u) f432e.acquire());
        uVar.d(vVar);
        return uVar;
    }

    private void f() {
        this.f434b = null;
        f432e.release(this);
    }

    @Override // A2.v
    public int a() {
        return this.f434b.a();
    }

    @Override // T2.a.f
    public T2.c b() {
        return this.f433a;
    }

    @Override // A2.v
    public Class c() {
        return this.f434b.c();
    }

    synchronized void g() {
        this.f433a.c();
        if (!this.f435c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f435c = false;
        if (this.f436d) {
            recycle();
        }
    }

    @Override // A2.v
    public Object get() {
        return this.f434b.get();
    }

    @Override // A2.v
    public synchronized void recycle() {
        this.f433a.c();
        this.f436d = true;
        if (!this.f435c) {
            this.f434b.recycle();
            f();
        }
    }
}
