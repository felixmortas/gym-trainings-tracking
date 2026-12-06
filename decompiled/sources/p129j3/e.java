package p129j3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.facebook.M;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.q;
import p102h3.h;
import p286v4.C2313p;
import p286v4.Y;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f30499a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f30500b = e.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Boolean f30501c;

    public enum a {
        MOBILE_APP_INSTALL("MOBILE_APP_INSTALL"),
        CUSTOM_APP_EVENTS("CUSTOM_APP_EVENTS");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f30505a;

        a(String str) {
            this.f30505a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f30505a;
        }
    }

    private static final class b implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CountDownLatch f30506a = new CountDownLatch(1);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IBinder f30507b;

        public final IBinder a() throws InterruptedException {
            this.f30506a.await(5L, TimeUnit.SECONDS);
            return this.f30507b;
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName name) {
            q.g(name, "name");
            this.f30506a.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder serviceBinder) {
            q.g(name, "name");
            q.g(serviceBinder, "serviceBinder");
            this.f30507b = serviceBinder;
            this.f30506a.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            q.g(name, "name");
        }
    }

    public enum c {
        OPERATION_SUCCESS,
        SERVICE_NOT_AVAILABLE,
        SERVICE_ERROR
    }

    private e() {
    }

    private final Intent a(Context context) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                Intent intent = new Intent("ReceiverService");
                intent.setPackage("com.facebook.katana");
                if (packageManager.resolveService(intent, 0) != null && C2313p.a(context, "com.facebook.katana")) {
                    return intent;
                }
                Intent intent2 = new Intent("ReceiverService");
                intent2.setPackage("com.facebook.wakizashi");
                if (packageManager.resolveService(intent2, 0) != null && C2313p.a(context, "com.facebook.wakizashi")) {
                    return intent2;
                }
            }
            return null;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public static final boolean b() {
        if (A4.a.c(e.class)) {
            return false;
        }
        try {
            if (f30501c == null) {
                f30501c = Boolean.valueOf(f30499a.a(M.m()) != null);
            }
            Boolean bool = f30501c;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Throwable th) {
            A4.a.b(th, e.class);
            return false;
        }
    }

    public static final c c(String applicationId, List appEvents) {
        if (A4.a.c(e.class)) {
            return null;
        }
        try {
            q.g(applicationId, "applicationId");
            q.g(appEvents, "appEvents");
            return f30499a.d(a.CUSTOM_APP_EVENTS, applicationId, appEvents);
        } catch (Throwable th) {
            A4.a.b(th, e.class);
            return null;
        }
    }

    private final c d(a aVar, String str, List list) {
        c cVar;
        String str2;
        if (A4.a.c(this)) {
            return null;
        }
        try {
            c cVar2 = c.SERVICE_NOT_AVAILABLE;
            h.b();
            Context contextM = M.m();
            Intent intentA = a(contextM);
            if (intentA == null) {
                return cVar2;
            }
            b bVar = new b();
            try {
                if (!contextM.bindService(intentA, bVar, 1)) {
                    return c.SERVICE_ERROR;
                }
                try {
                    IBinder iBinderA = bVar.a();
                    if (iBinderA != null) {
                        H4.a aVarA = H4.a.AbstractBinderC0070a.a(iBinderA);
                        Bundle bundleA = d.a(aVar, str, list);
                        if (bundleA != null) {
                            aVarA.i(bundleA);
                            Y.l0(f30500b, "Successfully sent events to the remote service: " + bundleA);
                        }
                        cVar2 = c.OPERATION_SUCCESS;
                    }
                    return cVar2;
                } catch (RemoteException e10) {
                    cVar = c.SERVICE_ERROR;
                    str2 = f30500b;
                    Y.k0(str2, e10);
                    contextM.unbindService(bVar);
                    Y.l0(str2, "Unbound from the remote service");
                    return cVar;
                } catch (InterruptedException e11) {
                    cVar = c.SERVICE_ERROR;
                    str2 = f30500b;
                    Y.k0(str2, e11);
                    contextM.unbindService(bVar);
                    Y.l0(str2, "Unbound from the remote service");
                    return cVar;
                }
            } finally {
                contextM.unbindService(bVar);
                Y.l0(f30500b, "Unbound from the remote service");
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public static final c e(String applicationId) {
        if (A4.a.c(e.class)) {
            return null;
        }
        try {
            q.g(applicationId, "applicationId");
            return f30499a.d(a.MOBILE_APP_INSTALL, applicationId, AbstractC2399p.k());
        } catch (Throwable th) {
            A4.a.b(th, e.class);
            return null;
        }
    }
}
