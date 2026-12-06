package p337z3;

import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public class f extends a {
    private f(h hVar, a.c cVar, Throwable th) {
        super(hVar, cVar, th);
    }

    @Override // p337z3.a
    /* JADX INFO: renamed from: b */
    public a clone() {
        k.i(X());
        return new f(this.f39122b, this.f39123c, this.f39124d);
    }

    f(Object obj, g gVar, a.c cVar, Throwable th) {
        super(obj, gVar, cVar, th, false);
    }
}
