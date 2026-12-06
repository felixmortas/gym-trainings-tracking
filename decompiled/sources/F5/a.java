package F5;

import P5.ServiceConnectionC0837a;
import P5.i;
import P5.j;
import S5.AbstractC0905q;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import app.notifee.core.event.LogEvent;
import com.revenuecat.purchases.google.history.BillingConstants;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import p021b6.e;
import p021b6.f;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ServiceConnectionC0837a f2612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    f f2613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f2614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f2615d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    c f2616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f2617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final long f2618g;

    /* JADX INFO: renamed from: F5.a$a, reason: collision with other inner class name */
    public static final class C0059a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f2619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f2620b;

        public C0059a(String str, boolean z10) {
            this.f2619a = str;
            this.f2620b = z10;
        }

        public String a() {
            return this.f2619a;
        }

        public boolean b() {
            return this.f2620b;
        }

        public String toString() {
            String str = this.f2619a;
            boolean z10 = this.f2620b;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 7);
            sb2.append("{");
            sb2.append(str);
            sb2.append("}");
            sb2.append(z10);
            return sb2.toString();
        }
    }

    public a(Context context, long j10, boolean z10, boolean z11) {
        Context applicationContext;
        AbstractC0905q.l(context);
        if (z10 && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f2617f = context;
        this.f2614c = false;
        this.f2618g = j10;
    }

    public static C0059a a(Context context) {
        a aVar = new a(context, -1L, true, false);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aVar.d(false);
            C0059a c0059aB = aVar.b();
            aVar.e(c0059aB, true, 0.0f, SystemClock.elapsedRealtime() - jElapsedRealtime, "", null);
            aVar.c();
            return c0059aB;
        } catch (Throwable th) {
            try {
                aVar.e(null, true, 0.0f, -1L, "", th);
                throw th;
            } catch (Throwable th2) {
                aVar.c();
                throw th2;
            }
        }
    }

    private final void f() {
        synchronized (this.f2615d) {
            c cVar = this.f2616e;
            if (cVar != null) {
                cVar.f2624c.countDown();
                try {
                    this.f2616e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j10 = this.f2618g;
            if (j10 > 0) {
                this.f2616e = new c(this, j10);
            }
        }
    }

    public C0059a b() {
        C0059a c0059a;
        AbstractC0905q.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.f2614c) {
                    synchronized (this.f2615d) {
                        c cVar = this.f2616e;
                        if (cVar == null || !cVar.f2625d) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        d(false);
                        if (!this.f2614c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e10) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e10);
                    }
                }
                AbstractC0905q.l(this.f2612a);
                AbstractC0905q.l(this.f2613b);
                try {
                    c0059a = new C0059a(this.f2613b.j(), this.f2613b.o(true));
                } catch (RemoteException e11) {
                    Log.i("AdvertisingIdClient", "GMS remote exception ", e11);
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        f();
        return c0059a;
    }

    public final void c() {
        AbstractC0905q.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f2617f == null || this.f2612a == null) {
                    return;
                }
                try {
                    if (this.f2614c) {
                        W5.a.b().c(this.f2617f, this.f2612a);
                    }
                } catch (Throwable th) {
                    Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
                }
                this.f2614c = false;
                this.f2613b = null;
                this.f2612a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    protected final void d(boolean z10) {
        AbstractC0905q.k("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f2614c) {
                    c();
                }
                Context context = this.f2617f;
                try {
                    context.getPackageManager().getPackageInfo(BillingConstants.VENDING_PACKAGE, 0);
                    int i10 = i.g().i(context, 12451000);
                    if (i10 != 0 && i10 != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    ServiceConnectionC0837a serviceConnectionC0837a = new ServiceConnectionC0837a();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!W5.a.b().a(context, intent, serviceConnectionC0837a, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.f2612a = serviceConnectionC0837a;
                        try {
                            this.f2613b = e.a(serviceConnectionC0837a.b(10000L, TimeUnit.MILLISECONDS));
                            this.f2614c = true;
                            if (z10) {
                                f();
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th) {
                            throw new IOException(th);
                        }
                    } catch (Throwable th2) {
                        throw new IOException(th2);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new j(9);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    final boolean e(C0059a c0059a, boolean z10, float f10, long j10, String str, Throwable th) {
        if (Math.random() > 0.0d) {
            return false;
        }
        HashMap map = new HashMap();
        map.put("app_context", "1");
        if (c0059a != null) {
            map.put("limit_ad_tracking", true != c0059a.b() ? "0" : "1");
            String strA = c0059a.a();
            if (strA != null) {
                map.put("ad_id_size", Integer.toString(strA.length()));
            }
        }
        if (th != null) {
            map.put(LogEvent.LEVEL_ERROR, th.getClass().getName());
        }
        map.put("tag", "AdvertisingIdClient");
        map.put("time_spent", Long.toString(j10));
        new b(this, map).start();
        return true;
    }

    protected final void finalize() throws Throwable {
        c();
        super.finalize();
    }
}
