package androidx.work.impl;

/* JADX INFO: renamed from: androidx.work.impl.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1274f extends G1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1274f f16646c = new C1274f();

    private C1274f() {
        super(11, 12);
    }

    @Override // G1.b
    public void a(J1.g db2) {
        kotlin.jvm.internal.q.g(db2, "db");
        db2.u("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
    }
}
