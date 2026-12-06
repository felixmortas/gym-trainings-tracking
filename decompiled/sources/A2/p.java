package A2;

/* JADX INFO: loaded from: classes.dex */
class p implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p323y2.f f414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f416g;

    interface a {
        void a(p323y2.f fVar, p pVar);
    }

    p(v vVar, boolean z10, boolean z11, p323y2.f fVar, a aVar) {
        this.f412c = (v) S2.k.d(vVar);
        this.f410a = z10;
        this.f411b = z11;
        this.f414e = fVar;
        this.f413d = (a) S2.k.d(aVar);
    }

    @Override // A2.v
    public int a() {
        return this.f412c.a();
    }

    synchronized void b() {
        if (this.f416g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f415f++;
    }

    @Override // A2.v
    public Class c() {
        return this.f412c.c();
    }

    v d() {
        return this.f412c;
    }

    boolean e() {
        return this.f410a;
    }

    void f() {
        boolean z10;
        synchronized (this) {
            int i10 = this.f415f;
            if (i10 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z10 = true;
            int i11 = i10 - 1;
            this.f415f = i11;
            if (i11 != 0) {
                z10 = false;
            }
        }
        if (z10) {
            this.f413d.a(this.f414e, this);
        }
    }

    @Override // A2.v
    public Object get() {
        return this.f412c.get();
    }

    @Override // A2.v
    public synchronized void recycle() {
        if (this.f415f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f416g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f416g = true;
        if (this.f411b) {
            this.f412c.recycle();
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f410a + ", listener=" + this.f413d + ", key=" + this.f414e + ", acquired=" + this.f415f + ", isRecycled=" + this.f416g + ", resource=" + this.f412c + '}';
    }
}
