package p123ia;

/* JADX INFO: loaded from: classes2.dex */
public interface c {
    static c a() {
        c cVarA = e.get().a();
        return cVarA != null ? cVarA : b();
    }

    static c b() {
        return e.get().b();
    }

    static /* synthetic */ void f(c cVar, Runnable runnable) {
        j jVarMakeCurrent = cVar.makeCurrent();
        try {
            runnable.run();
            if (jVarMakeCurrent != null) {
                jVarMakeCurrent.close();
            }
        } catch (Throwable th) {
            if (jVarMakeCurrent != null) {
                try {
                    jVarMakeCurrent.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    default Runnable c(final Runnable runnable) {
        return new Runnable() { // from class: ia.b
            @Override // java.lang.Runnable
            public final void run() {
                c.f(this.f29617a, runnable);
            }
        };
    }

    Object d(d dVar);

    c e(d dVar, Object obj);

    default j makeCurrent() {
        return e.get().k(this);
    }
}
