package p325y4;

import A4.a;
import android.app.ActivityManager;
import android.os.Looper;
import android.os.Process;
import com.facebook.M;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.q;
import p312x4.c;
import p312x4.k;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f38877a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f38878b = Process.myUid();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ScheduledExecutorService f38879c = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f38880d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Runnable f38881e = new Runnable() { // from class: y4.a
        @Override // java.lang.Runnable
        public final void run() {
            b.b();
        }
    };

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b() {
        if (a.c(b.class)) {
            return;
        }
        try {
            Object systemService = M.m().getSystemService("activity");
            q.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            c((ActivityManager) systemService);
        } catch (Exception unused) {
        } catch (Throwable th) {
            a.b(th, b.class);
        }
    }

    public static final void c(ActivityManager activityManager) {
        if (a.c(b.class) || activityManager == null) {
            return;
        }
        try {
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState != null) {
                for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                    if (processErrorStateInfo.condition == 2 && processErrorStateInfo.uid == f38878b) {
                        Thread thread = Looper.getMainLooper().getThread();
                        q.f(thread, "getMainLooper().thread");
                        String strG = k.g(thread);
                        if (!q.b(strG, f38880d) && k.k(thread)) {
                            f38880d = strG;
                            c.a.a(processErrorStateInfo.shortMsg, strG).g();
                        }
                    }
                }
            }
        } catch (Throwable th) {
            a.b(th, b.class);
        }
    }

    public static final void d() {
        if (a.c(b.class)) {
            return;
        }
        try {
            f38879c.scheduleWithFixedDelay(f38881e, 0L, 500L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            a.b(th, b.class);
        }
    }
}
