package androidx.work.impl;

/* JADX INFO: renamed from: androidx.work.impl.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1271c extends F1.u.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1271c f16643a = new C1271c();

    private C1271c() {
    }

    private final String e() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + d() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    @Override // F1.u.b
    public void c(J1.g db2) {
        kotlin.jvm.internal.q.g(db2, "db");
        super.c(db2);
        db2.q();
        try {
            db2.u(e());
            db2.J();
        } finally {
            db2.Q();
        }
    }

    public final long d() {
        return System.currentTimeMillis() - z.f16764a;
    }
}
