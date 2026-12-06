package androidx.work.impl;

/* JADX INFO: loaded from: classes.dex */
public class o implements T1.n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.lifecycle.u f16683c = new androidx.lifecycle.u();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.work.impl.utils.futures.c f16684d = androidx.work.impl.utils.futures.c.u();

    public o() {
        a(T1.n.f7603b);
    }

    public void a(T1.n.b bVar) {
        this.f16683c.l(bVar);
        if (bVar instanceof T1.n.b.c) {
            this.f16684d.q((T1.n.b.c) bVar);
        } else if (bVar instanceof T1.n.b.a) {
            this.f16684d.r(((T1.n.b.a) bVar).a());
        }
    }
}
