package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p197o6.AbstractC2263i;
import p197o6.InterfaceC2258d;

/* JADX INFO: loaded from: classes2.dex */
class n0 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f23569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Intent f23570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f23571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Queue f23572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k0 f23573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f23574f;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Intent f23575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p197o6.j f23576b = new p197o6.j();

        a(Intent intent) {
            this.f23575a = intent;
        }

        public static /* synthetic */ void b(a aVar) {
            aVar.getClass();
            Log.w("FirebaseMessaging", "Service took too long to process intent: " + aVar.f23575a.getAction() + " finishing.");
            aVar.d();
        }

        void c(ScheduledExecutorService scheduledExecutorService) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: com.google.firebase.messaging.l0
                @Override // java.lang.Runnable
                public final void run() {
                    n0.a.b(this.f23563a);
                }
            }, 20L, TimeUnit.SECONDS);
            e().b(scheduledExecutorService, new InterfaceC2258d() { // from class: com.google.firebase.messaging.m0
                @Override // p197o6.InterfaceC2258d
                public final void a(AbstractC2263i abstractC2263i) {
                    scheduledFutureSchedule.cancel(false);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void d() {
            this.f23576b.e(null);
        }

        AbstractC2263i e() {
            return this.f23576b.a();
        }
    }

    n0(Context context, String str) {
        this(context, str, new ScheduledThreadPoolExecutor(0, new Y5.b("Firebase-FirebaseInstanceIdServiceConnection")));
    }

    private void a() {
        while (!this.f23572d.isEmpty()) {
            ((a) this.f23572d.poll()).d();
        }
    }

    private synchronized void b() {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "flush queue called");
            }
            while (!this.f23572d.isEmpty()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "found intent to be delivered");
                }
                k0 k0Var = this.f23573e;
                if (k0Var == null || !k0Var.isBinderAlive()) {
                    d();
                    return;
                }
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "binder is alive, sending the intent.");
                }
                this.f23573e.b((a) this.f23572d.poll());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void d() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("binder is dead. start connection? ");
            sb2.append(!this.f23574f);
            Log.d("FirebaseMessaging", sb2.toString());
        }
        if (this.f23574f) {
            return;
        }
        this.f23574f = true;
        try {
            if (W5.a.b().a(this.f23569a, this.f23570b, this, 65)) {
                return;
            } else {
                Log.e("FirebaseMessaging", "binding to the service failed");
            }
        } catch (SecurityException e10) {
            Log.e("FirebaseMessaging", "Exception while binding the service", e10);
        }
        this.f23574f = false;
        a();
    }

    synchronized AbstractC2263i c(Intent intent) {
        a aVar;
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");
            }
            aVar = new a(intent);
            aVar.c(this.f23571c);
            this.f23572d.add(aVar);
            b();
        } catch (Throwable th) {
            throw th;
        }
        return aVar.e();
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "onServiceConnected: " + componentName);
            }
            this.f23574f = false;
            if (iBinder instanceof k0) {
                this.f23573e = (k0) iBinder;
                b();
                return;
            }
            Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
            a();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "onServiceDisconnected: " + componentName);
        }
        b();
    }

    n0(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.f23572d = new ArrayDeque();
        this.f23574f = false;
        Context applicationContext = context.getApplicationContext();
        this.f23569a = applicationContext;
        this.f23570b = new Intent(str).setPackage(applicationContext.getPackageName());
        this.f23571c = scheduledExecutorService;
    }
}
