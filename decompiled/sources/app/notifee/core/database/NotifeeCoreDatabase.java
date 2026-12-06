package app.notifee.core.database;

import F1.t;
import F1.u;
import G1.b;
import J1.g;
import android.content.Context;
import com.google.common.util.concurrent.r;
import com.google.common.util.concurrent.s;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public abstract class NotifeeCoreDatabase extends u {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile NotifeeCoreDatabase f16790p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final r f16791q = s.b(Executors.newCachedThreadPool());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final b f16792r = new a(1, 2);

    public class a extends b {
        public a(int i10, int i11) {
            super(i10, i11);
        }

        @Override // G1.b
        public void a(g gVar) {
            gVar.u("ALTER TABLE work_data ADD COLUMN with_alarm_manager INTEGER NOT NULL DEFAULT 0");
        }
    }

    public static NotifeeCoreDatabase D(Context context) {
        if (f16790p == null) {
            synchronized (NotifeeCoreDatabase.class) {
                try {
                    if (f16790p == null) {
                        f16790p = (NotifeeCoreDatabase) t.a(context.getApplicationContext(), NotifeeCoreDatabase.class, "notifee_core_database").b(f16792r).d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f16790p;
    }

    public abstract mc.t E();
}
