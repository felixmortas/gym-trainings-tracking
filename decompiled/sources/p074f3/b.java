package p074f3;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.facebook.M;
import com.revenuecat.purchases.google.history.BillingConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;
import p102h3.k;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f27877a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f27878b = b.class.getCanonicalName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicBoolean f27879c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Boolean f27880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Boolean f27881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static ServiceConnection f27882f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Application.ActivityLifecycleCallbacks f27883g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Intent f27884h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Object f27885i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static u.a f27886j;

    public static final class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            q.g(name, "name");
            q.g(service, "service");
            b bVar = b.f27877a;
            b.f27885i = q.a(M.m(), service);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            q.g(name, "name");
        }
    }

    /* JADX INFO: renamed from: f3.b$b, reason: collision with other inner class name */
    public static final class C0536b implements Application.ActivityLifecycleCallbacks {
        C0536b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c() {
            Context contextM = M.m();
            ArrayList arrayListI = q.i(contextM, b.f27885i);
            b bVar = b.f27877a;
            bVar.f(contextM, arrayListI, false);
            bVar.f(contextM, q.j(contextM, b.f27885i), true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d() {
            Context contextM = M.m();
            ArrayList arrayListI = q.i(contextM, b.f27885i);
            if (arrayListI.isEmpty()) {
                arrayListI = q.g(contextM, b.f27885i);
            }
            b.f27877a.f(contextM, arrayListI, false);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            q.g(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            q.g(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            q.g(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            q.g(activity, "activity");
            try {
                M.u().execute(new Runnable() { // from class: f3.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.C0536b.c();
                    }
                });
            } catch (Exception unused) {
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            q.g(activity, "activity");
            q.g(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            q.g(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            q.g(activity, "activity");
            try {
                if (q.b(b.f27881e, Boolean.TRUE) && q.b(activity.getLocalClassName(), "com.android.billingclient.api.ProxyBillingActivity")) {
                    M.u().execute(new Runnable() { // from class: f3.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            b.C0536b.d();
                        }
                    });
                }
            } catch (Exception unused) {
            }
        }
    }

    private b() {
    }

    private final void e() {
        if (f27880d != null) {
            return;
        }
        Boolean boolValueOf = Boolean.valueOf(u.a("com.android.vending.billing.IInAppBillingService$Stub") != null);
        f27880d = boolValueOf;
        if (q.b(boolValueOf, Boolean.FALSE)) {
            return;
        }
        f27881e = Boolean.valueOf(u.a("com.android.billingclient.api.ProxyBillingActivity") != null);
        q.b();
        Intent intent = new Intent(BillingConstants.BILLING_SERVICE_ACTION).setPackage(BillingConstants.VENDING_PACKAGE);
        q.f(intent, "Intent(\"com.android.vend…ge(\"com.android.vending\")");
        f27884h = intent;
        f27882f = new a();
        f27883g = new C0536b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(Context context, ArrayList arrayList, boolean z10) {
        if (arrayList.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String purchase = (String) it.next();
            try {
                String sku = new JSONObject(purchase).getString("productId");
                q.f(sku, "sku");
                q.f(purchase, "purchase");
                map.put(sku, purchase);
                arrayList2.add(sku);
            } catch (JSONException e10) {
                Log.e(f27878b, "Error parsing in-app purchase data.", e10);
            }
        }
        for (Map.Entry entry : q.k(context, arrayList2, f27885i, z10).entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            String str3 = (String) map.get(str);
            if (str3 != null) {
                k.k(str3, str2, z10, f27886j, false, 16, null);
            }
        }
    }

    public static final void g(u.a billingClientVersion) {
        q.g(billingClientVersion, "billingClientVersion");
        b bVar = f27877a;
        bVar.e();
        if (!q.b(f27880d, Boolean.FALSE) && k.g()) {
            f27886j = billingClientVersion;
            bVar.h();
        }
    }

    private final void h() {
        if (f27879c.compareAndSet(false, true)) {
            Context contextM = M.m();
            if (contextM instanceof Application) {
                Application application = (Application) contextM;
                Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = f27883g;
                ServiceConnection serviceConnection = null;
                if (activityLifecycleCallbacks == null) {
                    q.v("callbacks");
                    activityLifecycleCallbacks = null;
                }
                application.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
                Intent intent = f27884h;
                if (intent == null) {
                    q.v("intent");
                    intent = null;
                }
                ServiceConnection serviceConnection2 = f27882f;
                if (serviceConnection2 == null) {
                    q.v("serviceConnection");
                } else {
                    serviceConnection = serviceConnection2;
                }
                contextM.bindService(intent, serviceConnection, 1);
            }
        }
    }
}
