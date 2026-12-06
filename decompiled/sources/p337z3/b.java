package p337z3;

import p285v3.k;
import p298w3.a;

/* JADX INFO: loaded from: classes.dex */
public class b extends a {
    private b(h hVar, a.c cVar, Throwable th) {
        super(hVar, cVar, th);
    }

    @Override // p337z3.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a clone() {
        k.i(X());
        return new b(this.f39122b, this.f39123c, this.f39124d != null ? new Throwable() : null);
    }

    protected void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (this.f39121a) {
                    super.finalize();
                    return;
                }
                Object objF = this.f39122b.f();
                a.K("DefaultCloseableReference", "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.f39122b)), objF == null ? null : objF.getClass().getName());
                a.c cVar = this.f39123c;
                if (cVar != null) {
                    cVar.a(this.f39122b, this.f39124d);
                }
                close();
                super.finalize();
            }
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    b(Object obj, g gVar, a.c cVar, Throwable th) {
        super(obj, gVar, cVar, th, true);
    }
}
