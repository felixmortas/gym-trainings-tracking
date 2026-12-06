package androidx.work.impl;

/* JADX INFO: loaded from: classes.dex */
public final class l extends G1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f16680c = new l();

    private l() {
        super(6, 7);
    }

    @Override // G1.b
    public void a(J1.g db2) {
        kotlin.jvm.internal.q.g(db2, "db");
        db2.u("\n    CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress`\n    BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    ");
    }
}
