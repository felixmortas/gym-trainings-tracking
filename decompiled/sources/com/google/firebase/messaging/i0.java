package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.TimeUnit;
import p197o6.AbstractC2263i;
import p197o6.InterfaceC2258d;

/* JADX INFO: loaded from: classes2.dex */
abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f23553a = TimeUnit.MINUTES.toMillis(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f23554b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static p184n6.a f23555c;

    private static void b(Context context) {
        if (f23555c == null) {
            p184n6.a aVar = new p184n6.a(context, 1, "wake:com.google.firebase.iid.WakeLockHolder");
            f23555c = aVar;
            aVar.d(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(Intent intent) {
        synchronized (f23554b) {
            try {
                if (f23555c != null && d(intent)) {
                    f(intent, false);
                    f23555c.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static boolean d(Intent intent) {
        return intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }

    static void e(Context context, n0 n0Var, final Intent intent) {
        synchronized (f23554b) {
            try {
                b(context);
                boolean zD = d(intent);
                f(intent, true);
                if (!zD) {
                    f23555c.a(f23553a);
                }
                n0Var.c(intent).c(new InterfaceC2258d() { // from class: com.google.firebase.messaging.h0
                    @Override // p197o6.InterfaceC2258d
                    public final void a(AbstractC2263i abstractC2263i) {
                        i0.c(intent);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void f(Intent intent, boolean z10) {
        intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", z10);
    }

    static ComponentName g(Context context, Intent intent) {
        synchronized (f23554b) {
            try {
                b(context);
                boolean zD = d(intent);
                f(intent, true);
                ComponentName componentNameStartService = context.startService(intent);
                if (componentNameStartService == null) {
                    return null;
                }
                if (!zD) {
                    f23555c.a(f23553a);
                }
                return componentNameStartService;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
