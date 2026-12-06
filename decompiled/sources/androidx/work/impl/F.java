package androidx.work.impl;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class F extends G1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f16516c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(Context context) {
        super(9, 10);
        kotlin.jvm.internal.q.g(context, "context");
        this.f16516c = context;
    }

    @Override // G1.b
    public void a(J1.g db2) {
        kotlin.jvm.internal.q.g(db2, "db");
        db2.u("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        Z1.q.c(this.f16516c, db2);
        Z1.l.c(this.f16516c, db2);
    }
}
