package com.google.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class g0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f23533f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Boolean f23534g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Boolean f23535h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f23536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I f23537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PowerManager.WakeLock f23538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f0 f23539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f23540e;

    class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g0 f23541a;

        public a(g0 g0Var) {
            this.f23541a = g0Var;
        }

        public void a() {
            if (g0.j()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            g0.this.f23536a.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            try {
                g0 g0Var = this.f23541a;
                if (g0Var == null) {
                    return;
                }
                if (g0Var.i()) {
                    if (g0.j()) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    this.f23541a.f23539d.k(this.f23541a, 0L);
                    context.unregisterReceiver(this);
                    this.f23541a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    g0(f0 f0Var, Context context, I i10, long j10) {
        this.f23539d = f0Var;
        this.f23536a = context;
        this.f23540e = j10;
        this.f23537b = i10;
        this.f23538c = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    private static String e(String str) {
        return "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest";
    }

    private static boolean f(Context context) {
        boolean zBooleanValue;
        synchronized (f23533f) {
            try {
                Boolean bool = f23535h;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? g(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
                f23535h = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    private static boolean g(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z10 = context.checkCallingOrSelfPermission(str) == 0;
        if (!z10 && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", e(str));
        }
        return z10;
    }

    private static boolean h(Context context) {
        boolean zBooleanValue;
        synchronized (f23533f) {
            try {
                Boolean bool = f23534g;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? g(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
                f23534g = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean i() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f23536a.getSystemService("connectivity");
            activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        } catch (Throwable th) {
            throw th;
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean j() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    @Override // java.lang.Runnable
    public void run() {
        PowerManager.WakeLock wakeLock;
        if (h(this.f23536a)) {
            this.f23538c.acquire(AbstractC1775e.f23513a);
        }
        try {
            try {
                try {
                    this.f23539d.l(true);
                    if (!this.f23537b.g()) {
                        this.f23539d.l(false);
                        if (!h(this.f23536a)) {
                            return;
                        } else {
                            wakeLock = this.f23538c;
                        }
                    } else if (!f(this.f23536a) || i()) {
                        if (this.f23539d.o()) {
                            this.f23539d.l(false);
                        } else {
                            this.f23539d.p(this.f23540e);
                        }
                        if (!h(this.f23536a)) {
                            return;
                        } else {
                            wakeLock = this.f23538c;
                        }
                    } else {
                        new a(this).a();
                        if (!h(this.f23536a)) {
                            return;
                        } else {
                            wakeLock = this.f23538c;
                        }
                    }
                    wakeLock.release();
                } catch (RuntimeException unused) {
                    Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                }
            } catch (IOException e10) {
                Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e10.getMessage());
                this.f23539d.l(false);
                if (h(this.f23536a)) {
                    this.f23538c.release();
                }
            }
        } catch (Throwable th) {
            if (h(this.f23536a)) {
                try {
                    this.f23538c.release();
                } catch (RuntimeException unused2) {
                    Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                }
            }
            throw th;
        }
    }
}
