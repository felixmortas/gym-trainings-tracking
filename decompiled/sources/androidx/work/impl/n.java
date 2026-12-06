package androidx.work.impl;

/* JADX INFO: loaded from: classes.dex */
public final class n extends G1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f16682c = new n();

    private n() {
        super(8, 9);
    }

    @Override // G1.b
    public void a(J1.g db2) {
        kotlin.jvm.internal.q.g(db2, "db");
        db2.u("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
    }
}
