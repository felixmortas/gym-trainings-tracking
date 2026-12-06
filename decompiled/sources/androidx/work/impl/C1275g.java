package androidx.work.impl;

/* JADX INFO: renamed from: androidx.work.impl.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1275g extends G1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1275g f16675c = new C1275g();

    private C1275g() {
        super(12, 13);
    }

    @Override // G1.b
    public void a(J1.g db2) {
        kotlin.jvm.internal.q.g(db2, "db");
        db2.u("UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL ");
        db2.u("UPDATE workspec SET content_uri_triggers = x'' WHERE content_uri_triggers is NULL");
    }
}
