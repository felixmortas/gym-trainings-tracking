package p123ia;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
enum m implements e {
    INSTANCE;


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f29638b = Logger.getLogger(m.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadLocal f29639c = new ThreadLocal();

    private class c implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p123ia.c f29643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p123ia.c f29644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f29645c;

        @Override // p123ia.j, java.lang.AutoCloseable
        public void close() {
            if (this.f29645c || m.this.a() != this.f29644b) {
                m.f29638b.log(Level.FINE, " Trying to close scope which does not represent current context. Ignoring the call.");
            } else {
                this.f29645c = true;
                m.f29639c.set(this.f29643a);
            }
        }

        private c(p123ia.c cVar, p123ia.c cVar2) {
            this.f29643a = cVar;
            this.f29644b = cVar2;
        }
    }

    @Override // p123ia.e
    public p123ia.c a() {
        return (p123ia.c) f29639c.get();
    }

    @Override // p123ia.e
    public j k(p123ia.c cVar) {
        if (cVar == null) {
            return b.INSTANCE;
        }
        p123ia.c cVarA = a();
        if (cVar == cVarA) {
            return b.INSTANCE;
        }
        f29639c.set(cVar);
        return new c(cVarA, cVar);
    }

    enum b implements j {
        INSTANCE;

        @Override // p123ia.j, java.lang.AutoCloseable
        public void close() {
        }
    }
}
