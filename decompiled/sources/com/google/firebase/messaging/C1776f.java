package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.google.firebase.messaging.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C1776f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f23519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f23520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final J f23521c;

    public C1776f(Context context, J j10, ExecutorService executorService) {
        this.f23519a = executorService;
        this.f23520b = context;
        this.f23521c = j10;
    }

    private boolean b() {
        if (((KeyguardManager) this.f23520b.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        if (!X5.j.f()) {
            SystemClock.sleep(10L);
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.f23520b.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    if (runningAppProcessInfo.importance == 100) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void c(AbstractC1774d.a aVar) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) this.f23520b.getSystemService("notification")).notify(aVar.f23507b, aVar.f23508c, aVar.f23506a.d());
    }

    private F d() {
        F fI = F.i(this.f23521c.p("gcm.n.image"));
        if (fI != null) {
            fI.k(this.f23519a);
        }
        return fI;
    }

    private void e(androidx.core.app.l.e eVar, F f10) {
        if (f10 == null) {
            return;
        }
        try {
            Bitmap bitmap = (Bitmap) p197o6.l.b(f10.j(), 5L, TimeUnit.SECONDS);
            eVar.A(bitmap);
            eVar.P(new androidx.core.app.l.b().i(bitmap).h(null));
        } catch (InterruptedException unused) {
            Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
            f10.close();
            Thread.currentThread().interrupt();
        } catch (ExecutionException e10) {
            Log.w("FirebaseMessaging", "Failed to download image: " + e10.getCause());
        } catch (TimeoutException unused2) {
            Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
            f10.close();
        }
    }

    boolean a() {
        if (this.f23521c.a("gcm.n.noui")) {
            return true;
        }
        if (b()) {
            return false;
        }
        F fD = d();
        AbstractC1774d.a aVarE = AbstractC1774d.e(this.f23520b, this.f23521c);
        e(aVarE.f23506a, fD);
        c(aVarE);
        return true;
    }
}
