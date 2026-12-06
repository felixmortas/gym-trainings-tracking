package androidx.work.impl.utils;

import T1.k;
import Y1.r;
import Y1.u;
import Y1.v;
import Z1.f;
import Z1.q;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.a;
import androidx.work.impl.A;
import androidx.work.impl.E;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.g;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f16709e = k.i("ForceStopRunnable");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f16710f = TimeUnit.DAYS.toMillis(3650);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f16711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E f16712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q f16713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f16714d = 0;

    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f16715a = k.i("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            k.e().j(f16715a, "Rescheduling alarm that keeps track of force-stops.");
            ForceStopRunnable.g(context);
        }
    }

    public ForceStopRunnable(Context context, E e10) {
        this.f16711a = context.getApplicationContext();
        this.f16712b = e10;
        this.f16713c = e10.r();
    }

    static Intent c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    private static PendingIntent d(Context context, int i10) {
        return PendingIntent.getBroadcast(context, -1, c(context), i10);
    }

    static void g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentD = d(context, Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + f16710f;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentD);
        }
    }

    public boolean a() {
        boolean zI = g.i(this.f16711a, this.f16712b);
        WorkDatabase workDatabaseV = this.f16712b.v();
        v vVarJ = workDatabaseV.J();
        r rVarI = workDatabaseV.I();
        workDatabaseV.e();
        try {
            List<u> listU = vVarJ.u();
            boolean z10 = (listU == null || listU.isEmpty()) ? false : true;
            if (z10) {
                for (u uVar : listU) {
                    vVarJ.t(T1.u.ENQUEUED, uVar.f9708a);
                    vVarJ.p(uVar.f9708a, -1L);
                }
            }
            rVarI.b();
            workDatabaseV.B();
            workDatabaseV.i();
            return z10 || zI;
        } catch (Throwable th) {
            workDatabaseV.i();
            throw th;
        }
    }

    public void b() {
        boolean zA = a();
        if (h()) {
            k.e().a(f16709e, "Rescheduling Workers.");
            this.f16712b.z();
            this.f16712b.r().e(false);
        } else if (e()) {
            k.e().a(f16709e, "Application was force-stopped, rescheduling.");
            this.f16712b.z();
            this.f16713c.d(System.currentTimeMillis());
        } else if (zA) {
            k.e().a(f16709e, "Found unfinished work, scheduling it.");
            androidx.work.impl.u.b(this.f16712b.o(), this.f16712b.v(), this.f16712b.t());
        }
    }

    public boolean e() {
        try {
            int i10 = Build.VERSION.SDK_INT;
            PendingIntent pendingIntentD = d(this.f16711a, i10 >= 31 ? 570425344 : 536870912);
            if (i10 >= 30) {
                if (pendingIntentD != null) {
                    pendingIntentD.cancel();
                }
                List historicalProcessExitReasons = ((ActivityManager) this.f16711a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    long jA = this.f16713c.a();
                    for (int i11 = 0; i11 < historicalProcessExitReasons.size(); i11++) {
                        ApplicationExitInfo applicationExitInfoA = f.a(historicalProcessExitReasons.get(i11));
                        if (applicationExitInfoA.getReason() == 10 && applicationExitInfoA.getTimestamp() >= jA) {
                            return true;
                        }
                    }
                }
            } else if (pendingIntentD == null) {
                g(this.f16711a);
                return true;
            }
            return false;
        } catch (IllegalArgumentException e10) {
            e = e10;
            k.e().l(f16709e, "Ignoring exception", e);
            return true;
        } catch (SecurityException e11) {
            e = e11;
            k.e().l(f16709e, "Ignoring exception", e);
            return true;
        }
    }

    public boolean f() {
        a aVarO = this.f16712b.o();
        if (TextUtils.isEmpty(aVarO.c())) {
            k.e().a(f16709e, "The default process name was not specified.");
            return true;
        }
        boolean zB = Z1.r.b(this.f16711a, aVarO);
        k.e().a(f16709e, "Is default app process = " + zB);
        return zB;
    }

    public boolean h() {
        return this.f16712b.r().b();
    }

    public void i(long j10) {
        try {
            Thread.sleep(j10);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i10;
        try {
            if (!f()) {
                this.f16712b.y();
                return;
            }
            while (true) {
                try {
                    A.d(this.f16711a);
                    k.e().a(f16709e, "Performing cleanup operations.");
                    try {
                        b();
                        break;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteTableLockedException e10) {
                        i10 = this.f16714d + 1;
                        this.f16714d = i10;
                        if (i10 >= 3) {
                            k kVarE = k.e();
                            String str = f16709e;
                            kVarE.d(str, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e10);
                            IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e10);
                            L.a aVarE = this.f16712b.o().e();
                            if (aVarE == null) {
                                throw illegalStateException;
                            }
                            k.e().b(str, "Routing exception to the specified exception handler", illegalStateException);
                            aVarE.accept(illegalStateException);
                            break;
                        }
                        k.e().b(f16709e, "Retrying after " + (((long) i10) * 300), e10);
                        i(((long) this.f16714d) * 300);
                    }
                    k.e().b(f16709e, "Retrying after " + (((long) i10) * 300), e10);
                    i(((long) this.f16714d) * 300);
                } catch (SQLiteException e11) {
                    k.e().c(f16709e, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e11);
                    L.a aVarE2 = this.f16712b.o().e();
                    if (aVarE2 == null) {
                        throw illegalStateException2;
                    }
                    aVarE2.accept(illegalStateException2);
                }
            }
            this.f16712b.y();
        } catch (Throwable th) {
            this.f16712b.y();
            throw th;
        }
    }
}
