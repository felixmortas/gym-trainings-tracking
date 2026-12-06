package p337z3;

import p298w3.a;

/* JADX INFO: loaded from: classes.dex */
public class c extends a {
    c(Object obj, g gVar, a.c cVar, Throwable th) {
        super(obj, gVar, cVar, th, true);
    }

    protected void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (this.f39121a) {
                    super.finalize();
                    return;
                }
                Object objF = this.f39122b.f();
                a.K("FinalizerCloseableReference", "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.f39122b)), objF == null ? null : objF.getClass().getName());
                this.f39122b.d();
                super.finalize();
            }
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    @Override // p337z3.a
    /* JADX INFO: renamed from: b */
    public a clone() {
        return this;
    }

    @Override // p337z3.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
