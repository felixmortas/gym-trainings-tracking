package androidx.work.impl;

/* JADX INFO: renamed from: androidx.work.impl.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1278j extends G1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1278j f16678c = new C1278j();

    private C1278j() {
        super(3, 4);
    }

    @Override // G1.b
    public void a(J1.g db2) {
        kotlin.jvm.internal.q.g(db2, "db");
        db2.u("\n    UPDATE workspec SET schedule_requested_at = 0\n    WHERE state NOT IN (2, 3, 5)\n        AND schedule_requested_at = -1\n        AND interval_duration <> 0\n    ");
    }
}
