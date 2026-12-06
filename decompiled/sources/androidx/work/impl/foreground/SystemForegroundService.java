package androidx.work.impl.foreground;

import T1.k;
import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.r;

/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends r implements androidx.work.impl.foreground.b.InterfaceC0293b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f16647f = k.i("SystemFgService");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static SystemForegroundService f16648g = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f16649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    androidx.work.impl.foreground.b f16651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    NotificationManager f16652e;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f16653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Notification f16654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f16655c;

        a(int i10, Notification notification, int i11) {
            this.f16653a = i10;
            this.f16654b = notification;
            this.f16655c = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 31) {
                e.a(SystemForegroundService.this, this.f16653a, this.f16654b, this.f16655c);
            } else if (i10 >= 29) {
                d.a(SystemForegroundService.this, this.f16653a, this.f16654b, this.f16655c);
            } else {
                SystemForegroundService.this.startForeground(this.f16653a, this.f16654b);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f16657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Notification f16658b;

        b(int i10, Notification notification) {
            this.f16657a = i10;
            this.f16658b = notification;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f16652e.notify(this.f16657a, this.f16658b);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f16660a;

        c(int i10) {
            this.f16660a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f16652e.cancel(this.f16660a);
        }
    }

    static class d {
        static void a(Service service, int i10, Notification notification, int i11) {
            service.startForeground(i10, notification, i11);
        }
    }

    static class e {
        static void a(Service service, int i10, Notification notification, int i11) {
            try {
                service.startForeground(i10, notification, i11);
            } catch (ForegroundServiceStartNotAllowedException e10) {
                k.e().l(SystemForegroundService.f16647f, "Unable to start foreground service", e10);
            }
        }
    }

    private void f() {
        this.f16649b = new Handler(Looper.getMainLooper());
        this.f16652e = (NotificationManager) getApplicationContext().getSystemService("notification");
        androidx.work.impl.foreground.b bVar = new androidx.work.impl.foreground.b(getApplicationContext());
        this.f16651d = bVar;
        bVar.n(this);
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0293b
    public void a(int i10, Notification notification) {
        this.f16649b.post(new b(i10, notification));
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0293b
    public void c(int i10, int i11, Notification notification) {
        this.f16649b.post(new a(i10, notification, i11));
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0293b
    public void d(int i10) {
        this.f16649b.post(new c(i10));
    }

    @Override // androidx.lifecycle.r, android.app.Service
    public void onCreate() {
        super.onCreate();
        f16648g = this;
        f();
    }

    @Override // androidx.lifecycle.r, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f16651d.l();
    }

    @Override // androidx.lifecycle.r, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f16650c) {
            k.e().f(f16647f, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f16651d.l();
            f();
            this.f16650c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f16651d.m(intent);
        return 3;
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0293b
    public void stop() {
        this.f16650c = true;
        k.e().a(f16647f, "All commands completed.");
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
        f16648g = null;
        stopSelf();
    }
}
