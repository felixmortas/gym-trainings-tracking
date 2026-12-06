package androidx.work.impl.background.systemalarm;

import T1.k;
import Y1.i;
import Y1.j;
import Y1.l;
import Y1.m;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.work.impl.WorkDatabase;

/* JADX INFO: loaded from: classes.dex */
abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f16589a = k.i("Alarms");

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.a$a, reason: collision with other inner class name */
    static class C0292a {
        static void a(AlarmManager alarmManager, int i10, long j10, PendingIntent pendingIntent) {
            alarmManager.setExact(i10, j10, pendingIntent);
        }
    }

    public static void a(Context context, WorkDatabase workDatabase, m mVar) {
        j jVarG = workDatabase.G();
        i iVarB = jVarG.b(mVar);
        if (iVarB != null) {
            b(context, mVar, iVarB.f9683c);
            k.e().a(f16589a, "Removing SystemIdInfo for workSpecId (" + mVar + ")");
            jVarG.e(mVar);
        }
    }

    private static void b(Context context, m mVar, int i10) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i10, b.b(context, mVar), 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        k.e().a(f16589a, "Cancelling existing alarm with (workSpecId, systemId) (" + mVar + ", " + i10 + ")");
        alarmManager.cancel(service);
    }

    public static void c(Context context, WorkDatabase workDatabase, m mVar, long j10) {
        j jVarG = workDatabase.G();
        i iVarB = jVarG.b(mVar);
        if (iVarB != null) {
            b(context, mVar, iVarB.f9683c);
            d(context, mVar, iVarB.f9683c, j10);
        } else {
            int iC = new Z1.k(workDatabase).c();
            jVarG.d(l.a(mVar, iC));
            d(context, mVar, iC, j10);
        }
    }

    private static void d(Context context, m mVar, int i10, long j10) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i10, b.b(context, mVar), 201326592);
        if (alarmManager != null) {
            C0292a.a(alarmManager, 0, j10, service);
        }
    }
}
