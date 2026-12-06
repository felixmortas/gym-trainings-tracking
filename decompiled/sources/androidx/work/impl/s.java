package androidx.work.impl;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class s extends G1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f16707c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Context mContext, int i10, int i11) {
        super(i10, i11);
        kotlin.jvm.internal.q.g(mContext, "mContext");
        this.f16707c = mContext;
    }

    @Override // G1.b
    public void a(J1.g db2) {
        kotlin.jvm.internal.q.g(db2, "db");
        if (this.f3015b >= 10) {
            db2.K("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
        } else {
            this.f16707c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
        }
    }
}
