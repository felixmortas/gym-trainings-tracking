package p061e4;

import p285v3.l;
import p337z3.a;

/* JADX INFO: loaded from: classes.dex */
public class u implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f27638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z f27639b;

    public u(x xVar, z zVar) {
        this.f27638a = xVar;
        this.f27639b = zVar;
    }

    @Override // p061e4.x
    public void a(Object obj) {
        this.f27638a.a(obj);
    }

    @Override // p061e4.x
    public int b(l lVar) {
        return this.f27638a.b(lVar);
    }

    @Override // p061e4.x
    public boolean c(l lVar) {
        return this.f27638a.c(lVar);
    }

    @Override // p061e4.x
    public a d(Object obj, a aVar) {
        this.f27639b.c(obj);
        return this.f27638a.d(obj, aVar);
    }

    @Override // p061e4.x
    public a get(Object obj) {
        a aVar = this.f27638a.get(obj);
        if (aVar == null) {
            this.f27639b.b(obj);
            return aVar;
        }
        this.f27639b.a(obj);
        return aVar;
    }
}
