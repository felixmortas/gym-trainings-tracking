package androidx.work.impl;

/* JADX INFO: renamed from: androidx.work.impl.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1276h extends G1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1276h f16676c = new C1276h();

    private C1276h() {
        super(15, 16);
    }

    @Override // G1.b
    public void a(J1.g db2) {
        kotlin.jvm.internal.q.g(db2, "db");
        db2.u("DELETE FROM SystemIdInfo WHERE work_spec_id IN (SELECT work_spec_id FROM SystemIdInfo LEFT JOIN WorkSpec ON work_spec_id = id WHERE WorkSpec.id IS NULL)");
        db2.u("ALTER TABLE `WorkSpec` ADD COLUMN `generation` INTEGER NOT NULL DEFAULT 0");
        db2.u("CREATE TABLE IF NOT EXISTS `_new_SystemIdInfo` (\n            `work_spec_id` TEXT NOT NULL, \n            `generation` INTEGER NOT NULL DEFAULT 0, \n            `system_id` INTEGER NOT NULL, \n            PRIMARY KEY(`work_spec_id`, `generation`), \n            FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) \n                ON UPDATE CASCADE ON DELETE CASCADE )");
        db2.u("INSERT INTO `_new_SystemIdInfo` (`work_spec_id`,`system_id`) SELECT `work_spec_id`,`system_id` FROM `SystemIdInfo`");
        db2.u("DROP TABLE `SystemIdInfo`");
        db2.u("ALTER TABLE `_new_SystemIdInfo` RENAME TO `SystemIdInfo`");
    }
}
