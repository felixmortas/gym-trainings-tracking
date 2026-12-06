package F1;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends A {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(u database) {
        super(database);
        kotlin.jvm.internal.q.g(database, "database");
    }

    protected abstract void i(J1.k kVar, Object obj);

    public final void j(Object obj) {
        J1.k kVarB = b();
        try {
            i(kVarB, obj);
            kVarB.n0();
        } finally {
            h(kVarB);
        }
    }
}
