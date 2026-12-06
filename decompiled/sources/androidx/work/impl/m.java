package androidx.work.impl;

/* JADX INFO: loaded from: classes.dex */
public final class m extends G1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f16681c = new m();

    private m() {
        super(7, 8);
    }

    @Override // G1.b
    public void a(J1.g db2) {
        kotlin.jvm.internal.q.g(db2, "db");
        db2.u("\n    CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec`(`period_start_time`)\n    ");
    }
}
