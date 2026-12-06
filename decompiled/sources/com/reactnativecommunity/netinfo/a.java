package com.reactnativecommunity.netinfo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f26265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f26266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0482a f26267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f26268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f26269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f26270f = false;

    /* JADX INFO: renamed from: com.reactnativecommunity.netinfo.a$a, reason: collision with other inner class name */
    public interface InterfaceC0482a {
        void a(boolean z10);
    }

    private class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f26270f) {
                a.this.f26266b.sendBroadcast(new Intent("com.amazon.tv.networkmonitor.CONNECTIVITY_CHECK"));
                a.this.f26269e.postDelayed(a.this.f26268d, 10000L);
            }
        }

        private b() {
        }
    }

    private class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f26272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Boolean f26273b;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean z10;
            String action = intent == null ? null : intent.getAction();
            if ("com.amazon.tv.networkmonitor.INTERNET_DOWN".equals(action)) {
                z10 = false;
            } else if (!"com.amazon.tv.networkmonitor.INTERNET_UP".equals(action)) {
                return;
            } else {
                z10 = true;
            }
            Boolean bool = this.f26273b;
            if (bool == null || bool.booleanValue() != z10) {
                this.f26273b = Boolean.valueOf(z10);
                a.this.f26267c.a(z10);
            }
        }

        private c() {
            this.f26272a = false;
        }
    }

    a(Context context, InterfaceC0482a interfaceC0482a) {
        this.f26265a = new c();
        this.f26268d = new b();
        this.f26266b = context;
        this.f26267c = interfaceC0482a;
    }

    private boolean f() {
        if (!Build.MANUFACTURER.equals("Amazon")) {
            return false;
        }
        String str = Build.MODEL;
        return str.startsWith("AF") || str.startsWith("KF");
    }

    private void h() {
        if (this.f26265a.f26272a) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.amazon.tv.networkmonitor.INTERNET_DOWN");
        intentFilter.addAction("com.amazon.tv.networkmonitor.INTERNET_UP");
        i.a(this.f26266b, this.f26265a, intentFilter, false);
        this.f26265a.f26272a = true;
    }

    private void i() {
        if (this.f26270f) {
            return;
        }
        Handler handler = new Handler();
        this.f26269e = handler;
        this.f26270f = true;
        handler.post(this.f26268d);
    }

    private void j() {
        if (this.f26270f) {
            this.f26270f = false;
            this.f26269e.removeCallbacksAndMessages(null);
            this.f26269e = null;
        }
    }

    private void l() {
        c cVar = this.f26265a;
        if (cVar.f26272a) {
            this.f26266b.unregisterReceiver(cVar);
            this.f26265a.f26272a = false;
        }
    }

    public void g() {
        if (f()) {
            h();
            i();
        }
    }

    public void k() {
        if (f()) {
            j();
            l();
        }
    }
}
