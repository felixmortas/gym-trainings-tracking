package androidx.work.impl;

/* JADX INFO: renamed from: androidx.work.impl.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1277i extends G1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1277i f16677c = new C1277i();

    private C1277i() {
        super(1, 2);
    }

    @Override // G1.b
    public void a(J1.g db2) {
        kotlin.jvm.internal.q.g(db2, "db");
        db2.u("\n    CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id`\n    INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    ");
        db2.u("\n    INSERT INTO SystemIdInfo(work_spec_id, system_id)\n    SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo\n    ");
        db2.u("DROP TABLE IF EXISTS alarmInfo");
        db2.u("\n                INSERT OR IGNORE INTO worktag(tag, work_spec_id)\n                SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec\n                ");
    }
}
