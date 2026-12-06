package Fc;

/* JADX INFO: loaded from: classes3.dex */
class a implements Runnable, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f2929a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f2930b;

    a(c cVar) {
        this.f2930b = cVar;
    }

    @Override // Fc.l
    public void a(q qVar, Object obj) {
        this.f2929a.a(j.a(qVar, obj));
        this.f2930b.d().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVarB = this.f2929a.b();
        if (jVarB == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.f2930b.g(jVarB);
    }
}
