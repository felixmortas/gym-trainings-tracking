package com.android.billingclient.api;

import android.R;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.internal.play_billing.AbstractC1698s;
import com.google.android.gms.internal.play_billing.B0;
import com.google.android.gms.internal.play_billing.C1609a;
import com.google.android.gms.internal.play_billing.C1628d3;
import com.google.android.gms.internal.play_billing.C1638f3;
import com.google.android.gms.internal.play_billing.C1658j3;
import com.google.android.gms.internal.play_billing.C1673m3;
import com.google.android.gms.internal.play_billing.G0;
import com.google.android.gms.internal.play_billing.H2;
import com.google.android.gms.internal.play_billing.H3;
import com.google.android.gms.internal.play_billing.InterfaceC1634f;
import com.google.android.gms.internal.play_billing.J2;
import com.google.android.gms.internal.play_billing.J3;
import com.google.android.gms.internal.play_billing.L2;
import com.google.android.gms.internal.play_billing.O2;
import com.google.android.gms.internal.play_billing.O3;
import com.google.android.gms.internal.play_billing.P2;
import com.google.android.gms.internal.play_billing.Q3;
import com.google.android.gms.internal.play_billing.R0;
import com.google.android.gms.internal.play_billing.R2;
import com.google.android.gms.internal.play_billing.S0;
import com.google.android.gms.internal.play_billing.T2;
import com.google.android.gms.internal.play_billing.T3;
import com.google.android.gms.internal.play_billing.V;
import com.google.android.gms.internal.play_billing.Y2;
import com.revenuecat.purchases.api.BuildConfig;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import com.revenuecat.purchases.google.history.BillingConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;
import p167m2.C2213a;
import p167m2.C2218f;
import p167m2.C2220h;
import p167m2.InterfaceC2214b;
import p167m2.InterfaceC2216d;
import p167m2.InterfaceC2217e;
import p167m2.InterfaceC2219g;
import p167m2.InterfaceC2221i;
import p167m2.InterfaceC2223k;

/* JADX INFO: renamed from: com.android.billingclient.api.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1329b extends AbstractC1328a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f18568A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f18569B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f18570C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private C1334g f18571D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f18572E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f18573F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private volatile InterfaceC2216d f18574G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private ExecutorService f18575H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final Long f18576I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private com.google.android.gms.internal.play_billing.F f18577J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f18578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile int f18579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f18580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f18581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f18582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile e0 f18583f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f18584g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private V f18585h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile InterfaceC1634f f18586i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile E f18587j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f18588k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f18589l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f18590m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f18591n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f18592o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f18593p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f18594q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f18595r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f18596s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f18597t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f18598u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f18599v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f18600w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f18601x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f18602y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f18603z;

    C1329b(String str, Context context, V v10, ExecutorService executorService, AbstractC1328a.C0337a c0337a) {
        this.f18578a = new Object();
        this.f18579b = 0;
        this.f18582e = new Handler(Looper.getMainLooper());
        this.f18590m = 0;
        Long lValueOf = Long.valueOf(new Random().nextLong());
        this.f18576I = lValueOf;
        this.f18577J = AbstractC1698s.a();
        this.f18580c = BuildConfig.BILLING_CLIENT_VERSION;
        String strO0 = o0();
        this.f18581d = strO0;
        this.f18584g = context.getApplicationContext();
        C1628d3 c1628d3M = C1638f3.M();
        c1628d3M.v(BuildConfig.BILLING_CLIENT_VERSION);
        if (strO0 != null) {
            c1628d3M.w(strO0);
        }
        c1628d3M.t(this.f18584g.getPackageName());
        c1628d3M.q(lValueOf.longValue());
        c1628d3M.u(c0337a.f18566f);
        c1628d3M.n(Build.VERSION.SDK_INT);
        c1628d3M.s(772604006L);
        try {
            c1628d3M.o(this.f18584g.getPackageManager().getPackageInfo(this.f18584g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Error getting app version code.", th);
        }
        this.f18585h = new X(this.f18584g, (C1638f3) c1628d3M.j());
        this.f18584g.getPackageName();
        this.f18572E = c0337a.f18566f;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00b1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void B(p167m2.C2218f r10, p167m2.InterfaceC2219g r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.C1329b.B(m2.f, m2.g):void");
    }

    private final void C(InterfaceC2214b interfaceC2214b, C1332e c1332e, R2 r10, Exception exc) {
        com.google.android.gms.internal.play_billing.V.n("BillingClient", "Error in acknowledge purchase!", exc);
        v0(r10, 3, c1332e, U.a(exc));
        interfaceC2214b.a(c1332e);
    }

    private final void D(InterfaceC2219g interfaceC2219g, String str, C1332e c1332e, R2 r10, String str2, Exception exc) {
        com.google.android.gms.internal.play_billing.V.n("BillingClient", str2, exc);
        v0(r10, 4, c1332e, U.a(exc));
        interfaceC2219g.a(c1332e, str);
    }

    private final void E(InterfaceC2217e interfaceC2217e, C1332e c1332e, R2 r10, Exception exc) {
        com.google.android.gms.internal.play_billing.V.n("BillingClient", "getBillingConfig got an exception.", exc);
        v0(r10, 13, c1332e, U.a(exc));
        interfaceC2217e.a(c1332e, null);
    }

    private final void F(int i10, R2 r10, Exception exc) {
        J2 j10;
        com.google.android.gms.internal.play_billing.V.n("BillingClient", "showInAppMessages error.", exc);
        V v10 = this.f18585h;
        String strA = U.a(exc);
        try {
            P2 p2H = T2.H();
            p2H.r(i10);
            if (r10 != null) {
                p2H.q(r10);
            }
            if (strA != null) {
                p2H.n(strA);
            }
            H2 h2K = J2.K();
            h2K.o(p2H);
            h2K.s(30);
            j10 = (J2) h2K.j();
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingLogger", "Unable to create logging payload", th);
            j10 = null;
        }
        v10.b(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(J2 j10) {
        try {
            this.f18585h.k(j10, this.f18590m);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Unable to log.", th);
        }
    }

    private final void H(J2 j10, long j11, boolean z10) {
        try {
            this.f18585h.a(j10, this.f18590m, j11, z10);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I(O2 o10) {
        try {
            this.f18585h.f(o10, this.f18590m);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Unable to log.", th);
        }
    }

    static /* bridge */ /* synthetic */ C1332e I0(Exception exc) {
        return exc instanceof DeadObjectException ? W.f18540j : W.f18538h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(R2 r10, C1332e c1332e, int i10) {
        try {
            int i11 = U.f18523a;
            H2 h10 = (H2) U.b(r10, 6, c1332e, null, Y2.BROADCAST_ACTION_UNSPECIFIED).p();
            H3 h3G = J3.G();
            h3G.n(i10 > 0);
            h3G.o(i10);
            h10.r(h3G);
            G((J2) h10.j());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(int i10) {
        synchronized (this.f18578a) {
            try {
                if (this.f18579b == 3) {
                    return;
                }
                com.google.android.gms.internal.play_billing.V.l("BillingClient", "Setting clientState from " + R(this.f18579b) + " to " + R(i10));
                this.f18579b = i10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final synchronized void L() {
        ExecutorService executorService = this.f18575H;
        if (executorService != null) {
            executorService.shutdownNow();
            this.f18575H = null;
        }
    }

    private final void M(InterfaceC2216d interfaceC2216d, int i10) {
        R2 r10;
        C1332e c1332eH0;
        C1332e c1332e;
        synchronized (this.f18578a) {
            try {
                if (Q()) {
                    c1332eH0 = h0(i10);
                } else {
                    if (this.f18579b == 1) {
                        com.google.android.gms.internal.play_billing.V.m("BillingClient", "Client is already in the process of connecting to billing service.");
                        R2 r11 = R2.BILLING_CLIENT_CONNECTING;
                        c1332e = W.f18534d;
                        J(r11, c1332e, i10);
                    } else if (this.f18579b == 3) {
                        com.google.android.gms.internal.play_billing.V.m("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                        R2 r12 = R2.BILLING_CLIENT_CLOSED;
                        c1332e = W.f18540j;
                        J(r12, c1332e, i10);
                    } else {
                        K(1);
                        if (i10 == 0) {
                            this.f18574G = interfaceC2216d;
                            i10 = 0;
                        }
                        N();
                        com.google.android.gms.internal.play_billing.V.l("BillingClient", "Starting in-app billing setup.");
                        this.f18587j = new E(this, interfaceC2216d, i10, null);
                        this.f18587j.c();
                        Intent intent = new Intent(BillingConstants.BILLING_SERVICE_ACTION);
                        intent.setPackage(BillingConstants.VENDING_PACKAGE);
                        List<ResolveInfo> listQueryIntentServices = this.f18584g.getPackageManager().queryIntentServices(intent, 0);
                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                            r10 = R2.INTENT_SERVICE_NOT_FOUND;
                        } else {
                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (!Objects.equals(str, BillingConstants.VENDING_PACKAGE) || str2 == null) {
                                    r10 = R2.INVALID_PHONESKY_PACKAGE;
                                    com.google.android.gms.internal.play_billing.V.m("BillingClient", "The device doesn't have valid Play Store.");
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    intent2.putExtra("playBillingLibraryVersion", this.f18580c);
                                    synchronized (this.f18578a) {
                                        try {
                                            if (this.f18579b == 2) {
                                                c1332eH0 = h0(i10);
                                            } else if (this.f18579b != 1) {
                                                com.google.android.gms.internal.play_billing.V.m("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                                R2 r13 = R2.BILLING_CLIENT_TRANSITIONED_OUT_OF_CONNECTING;
                                                c1332e = W.f18540j;
                                                J(r13, c1332e, i10);
                                            } else {
                                                E e10 = this.f18587j;
                                                if ((i10 <= 0 || Build.VERSION.SDK_INT < 29) ? this.f18584g.bindService(intent2, e10, 1) : this.f18584g.bindService(intent2, 1, n(), e10)) {
                                                    com.google.android.gms.internal.play_billing.V.l("BillingClient", "Service was bonded successfully.");
                                                    c1332eH0 = null;
                                                } else {
                                                    r10 = R2.BILLING_SERVICE_BLOCKED;
                                                    com.google.android.gms.internal.play_billing.V.m("BillingClient", "Connection to Billing service is blocked.");
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                            } else {
                                r10 = R2.INVALID_PHONESKY_PACKAGE;
                                com.google.android.gms.internal.play_billing.V.m("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        }
                        K(0);
                        com.google.android.gms.internal.play_billing.V.l("BillingClient", "Billing service unavailable on device.");
                        C1332e c1332e2 = W.f18532b;
                        J(r10, c1332e2, i10);
                        c1332eH0 = c1332e2;
                    }
                    c1332eH0 = c1332e;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c1332eH0 != null) {
            interfaceC2216d.onBillingSetupFinished(c1332eH0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N() {
        synchronized (this.f18578a) {
            if (this.f18587j != null) {
                try {
                    this.f18584g.unbindService(this.f18587j);
                    this.f18586i = null;
                    this.f18587j = null;
                } catch (Throwable th) {
                    try {
                        com.google.android.gms.internal.play_billing.V.n("BillingClient", "There was an exception while unbinding service!", th);
                        this.f18586i = null;
                        this.f18587j = null;
                    } catch (Throwable th2) {
                        this.f18586i = null;
                        this.f18587j = null;
                        throw th2;
                    }
                }
            }
        }
    }

    public static /* synthetic */ Object N0(C1329b c1329b, int i10, O3 o10) {
        c1329b.M(new B(c1329b, o10), i10);
        return "reconnectIfNeeded";
    }

    private final boolean O(long j10) {
        try {
            C1332e c1332e = (C1332e) j0(1).get(Build.VERSION.SDK_INT < 29 ? 0L : 3000L, TimeUnit.MILLISECONDS);
            if (c1332e.c() == 0) {
                com.google.android.gms.internal.play_billing.V.l("BillingClient", "Reconnection succeeded with result: " + c1332e.c());
            } else {
                com.google.android.gms.internal.play_billing.V.m("BillingClient", "Reconnection failed with result: " + c1332e.c());
            }
        } catch (Exception e10) {
            if (e10 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Error during reconnection attempt: ", e10);
        }
        return Q();
    }

    public static /* synthetic */ Object O0(C1329b c1329b, InterfaceC2219g interfaceC2219g, C2218f c2218f) throws Throwable {
        if (c1329b.P(30000L)) {
            c1329b.B(c2218f, interfaceC2219g);
            return null;
        }
        R2 r10 = R2.SERVICE_CONNECTION_NOT_READY;
        C1332e c1332e = W.f18540j;
        c1329b.t0(r10, 4, c1332e);
        interfaceC2219g.a(c1332e, c2218f.a());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean P(long j10) {
        com.google.android.gms.internal.play_billing.C cB = com.google.android.gms.internal.play_billing.C.b(this.f18577J);
        long jA = 30000;
        for (int i10 = 1; i10 <= 3; i10++) {
            try {
                long jMax = Math.max(0L, jA);
                if (jMax <= 0) {
                    com.google.android.gms.internal.play_billing.V.m("BillingClient", "No time remaining for reconnection attempt.");
                    return Q();
                }
                C1332e c1332e = (C1332e) j0(i10).get(jMax, TimeUnit.MILLISECONDS);
                if (c1332e.c() == 0) {
                    com.google.android.gms.internal.play_billing.V.l("BillingClient", "Reconnection succeeded with result: " + c1332e.c());
                    return Q();
                }
                com.google.android.gms.internal.play_billing.V.m("BillingClient", "Reconnection failed with result: " + c1332e.c());
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                jA = 30000 - cB.a(timeUnit);
                long jPow = ((long) Math.pow(2.0d, i10 - 1)) * 1000;
                if (jA < jPow) {
                    com.google.android.gms.internal.play_billing.V.m("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return Q();
                }
                if (i10 < 3 && jPow > 0) {
                    try {
                        Thread.sleep(jPow);
                        jA = 30000 - cB.a(timeUnit);
                    } catch (InterruptedException e10) {
                        Thread.currentThread().interrupt();
                        com.google.android.gms.internal.play_billing.V.n("BillingClient", "Error sleeping during reconnection attempt: ", e10);
                    }
                }
            } catch (Exception e11) {
                if (e11 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                com.google.android.gms.internal.play_billing.V.n("BillingClient", "Error during reconnection attempt: ", e11);
            }
        }
        com.google.android.gms.internal.play_billing.V.m("BillingClient", "Max retries reached.");
        return Q();
    }

    public static /* synthetic */ Object P0(C1329b c1329b, InterfaceC2223k interfaceC2223k, C1336i c1336i) {
        if (!c1329b.P(30000L)) {
            R2 r10 = R2.SERVICE_CONNECTION_NOT_READY;
            C1332e c1332e = W.f18540j;
            c1329b.t0(r10, 7, c1332e);
            interfaceC2223k.a(c1332e, new C1337j(com.google.android.gms.internal.play_billing.N.n(), com.google.android.gms.internal.play_billing.N.n()));
            return null;
        }
        if (c1329b.f18598u) {
            H hD0 = c1329b.D0(c1336i);
            interfaceC2223k.a(W.a(hD0.a(), hD0.b()), new C1337j(hD0.c(), hD0.d()));
            return null;
        }
        com.google.android.gms.internal.play_billing.V.m("BillingClient", "Querying product details is not supported.");
        R2 r11 = R2.PRODUCT_DETAILS_NOT_SUPPORTED;
        C1332e c1332e2 = W.f18548r;
        c1329b.t0(r11, 7, c1332e2);
        interfaceC2223k.a(c1332e2, new C1337j(com.google.android.gms.internal.play_billing.N.n(), com.google.android.gms.internal.play_billing.N.n()));
        return null;
    }

    private final boolean Q() {
        boolean z10;
        synchronized (this.f18578a) {
            try {
                z10 = false;
                if (this.f18579b == 2 && this.f18586i != null && this.f18587j != null) {
                    z10 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public static /* synthetic */ Object Q0(C1329b c1329b, InterfaceC2214b interfaceC2214b, C2213a c2213a) {
        c1329b.k0(interfaceC2214b, c2213a);
        return null;
    }

    private static final String R(int i10) {
        if (i10 == 0) {
            return "DISCONNECTED";
        }
        if (i10 != 1) {
            return i10 != 2 ? "CLOSED" : "CONNECTED";
        }
        return "CONNECTING";
    }

    public static /* synthetic */ Object R0(C1329b c1329b, Bundle bundle, Activity activity, ResultReceiver resultReceiver) {
        c1329b.m0(bundle, activity, resultReceiver);
        return null;
    }

    public static /* synthetic */ Object S0(C1329b c1329b, InterfaceC2217e interfaceC2217e) {
        c1329b.l0(interfaceC2217e);
        return null;
    }

    static /* bridge */ /* synthetic */ void U(C1329b c1329b, int i10) {
        c1329b.f18590m = i10;
        c1329b.f18570C = i10 >= 26;
        c1329b.f18569B = i10 >= 24;
        c1329b.f18568A = i10 >= 23;
        c1329b.f18603z = i10 >= 22;
        c1329b.f18602y = i10 >= 21;
        c1329b.f18601x = i10 >= 20;
        c1329b.f18600w = i10 >= 19;
        c1329b.f18599v = i10 >= 18;
        c1329b.f18598u = i10 >= 17;
        c1329b.f18597t = i10 >= 16;
        c1329b.f18596s = i10 >= 15;
        c1329b.f18595r = i10 >= 14;
        c1329b.f18594q = i10 >= 12;
        c1329b.f18593p = i10 >= 9;
        c1329b.f18592o = i10 >= 8;
        c1329b.f18591n = i10 >= 6;
    }

    static /* bridge */ /* synthetic */ void W(C1329b c1329b, int i10) {
        if (i10 != 0) {
            c1329b.K(0);
            return;
        }
        synchronized (c1329b.f18578a) {
            try {
                if (c1329b.f18579b == 3) {
                    return;
                }
                c1329b.K(2);
                e0 e0Var = c1329b.f18583f != null ? c1329b.f18583f : null;
                if (e0Var != null) {
                    e0Var.g(c1329b.f18602y);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static /* bridge */ /* synthetic */ boolean a0(C1329b c1329b) {
        boolean z10;
        synchronized (c1329b.f18578a) {
            z10 = true;
            if (c1329b.f18579b != 1) {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final /* synthetic */ Bundle d0(int i10, String str, String str2, C1331d c1331d, Bundle bundle) {
        InterfaceC1634f interfaceC1634f;
        try {
            synchronized (this.f18578a) {
                interfaceC1634f = this.f18586i;
            }
            return interfaceC1634f == null ? com.google.android.gms.internal.play_billing.V.d(W.f18540j, R2.SERVICE_RESET_TO_NULL) : interfaceC1634f.y(i10, this.f18584g.getPackageName(), str, str2, null, bundle);
        } catch (DeadObjectException e10) {
            return com.google.android.gms.internal.play_billing.V.e(W.f18540j, R2.LAUNCH_BILLING_FLOW_EXCEPTION, U.a(e10));
        } catch (Exception e11) {
            return com.google.android.gms.internal.play_billing.V.e(W.f18538h, R2.LAUNCH_BILLING_FLOW_EXCEPTION, U.a(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final /* synthetic */ Bundle e0(String str, String str2) {
        InterfaceC1634f interfaceC1634f;
        try {
            synchronized (this.f18578a) {
                interfaceC1634f = this.f18586i;
            }
            return interfaceC1634f == null ? com.google.android.gms.internal.play_billing.V.d(W.f18540j, R2.SERVICE_RESET_TO_NULL) : interfaceC1634f.S(3, this.f18584g.getPackageName(), str, str2, null);
        } catch (DeadObjectException e10) {
            return com.google.android.gms.internal.play_billing.V.e(W.f18540j, R2.LAUNCH_BILLING_FLOW_EXCEPTION, U.a(e10));
        } catch (Exception e11) {
            return com.google.android.gms.internal.play_billing.V.e(W.f18538h, R2.LAUNCH_BILLING_FLOW_EXCEPTION, U.a(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler f0() {
        return Looper.myLooper() == null ? this.f18582e : new Handler(Looper.myLooper());
    }

    private final H g0(C1332e c1332e, R2 r10, String str, Exception exc) {
        com.google.android.gms.internal.play_billing.V.n("BillingClient", str, exc);
        v0(r10, 7, c1332e, U.a(exc));
        return new H(c1332e.c(), c1332e.a(), new ArrayList(), new ArrayList());
    }

    private final C1332e h0(int i10) {
        com.google.android.gms.internal.play_billing.V.l("BillingClient", "Service connection is valid. No need to re-initialize.");
        L2 l2I = O2.I();
        l2I.r(6);
        H3 h3G = J3.G();
        h3G.q(true);
        h3G.n(i10 > 0);
        h3G.o(i10);
        l2I.q(h3G);
        I((O2) l2I.j());
        return W.f18539i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C1332e i0() {
        int[] iArr = {0, 3};
        synchronized (this.f18578a) {
            for (int i10 = 0; i10 < 2; i10++) {
                if (this.f18579b == iArr[i10]) {
                    return W.f18540j;
                }
            }
            return W.f18538h;
        }
    }

    private final G0 j0(final int i10) {
        if (this.f18572E && !Q()) {
            return T3.a(new Q3() { // from class: com.android.billingclient.api.f0
                @Override // com.google.android.gms.internal.play_billing.Q3
                public final Object a(O3 o10) {
                    return C1329b.N0(this.f18648a, i10, o10);
                }
            });
        }
        com.google.android.gms.internal.play_billing.V.l("BillingClient", "Already connected or not opted into auto reconnection.");
        return B0.a(W.f18539i);
    }

    private final /* synthetic */ Object k0(InterfaceC2214b interfaceC2214b, C2213a c2213a) {
        InterfaceC1634f interfaceC1634f;
        try {
            if (!P(30000L)) {
                R2 r10 = R2.SERVICE_CONNECTION_NOT_READY;
                C1332e c1332e = W.f18540j;
                t0(r10, 3, c1332e);
                interfaceC2214b.a(c1332e);
            } else if (TextUtils.isEmpty(c2213a.a())) {
                com.google.android.gms.internal.play_billing.V.m("BillingClient", "Please provide a valid purchase token.");
                R2 r11 = R2.EMPTY_PURCHASE_TOKEN;
                C1332e c1332e2 = W.f18537g;
                t0(r11, 3, c1332e2);
                interfaceC2214b.a(c1332e2);
            } else if (this.f18593p) {
                synchronized (this.f18578a) {
                    interfaceC1634f = this.f18586i;
                }
                if (interfaceC1634f != null) {
                    String packageName = this.f18584g.getPackageName();
                    String strA = c2213a.a();
                    String str = this.f18580c;
                    String str2 = this.f18581d;
                    long jLongValue = this.f18576I.longValue();
                    int i10 = com.google.android.gms.internal.play_billing.V.f21652a;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.V.c(bundle, str, str2, jLongValue);
                    Bundle bundleJ0 = interfaceC1634f.j0(9, packageName, strA, bundle);
                    interfaceC2214b.a(W.a(com.google.android.gms.internal.play_billing.V.b(bundleJ0, "BillingClient"), com.google.android.gms.internal.play_billing.V.i(bundleJ0, "BillingClient")));
                    return null;
                }
                C(interfaceC2214b, W.f18540j, R2.SERVICE_RESET_TO_NULL, null);
            } else {
                R2 r12 = R2.API_VERSION_NOT_V9;
                C1332e c1332e3 = W.f18531a;
                t0(r12, 3, c1332e3);
                interfaceC2214b.a(c1332e3);
            }
            return null;
        } catch (DeadObjectException e10) {
            C(interfaceC2214b, W.f18540j, R2.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e10);
            return null;
        } catch (Exception e11) {
            C(interfaceC2214b, W.f18538h, R2.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e11);
            return null;
        }
    }

    private final /* synthetic */ Object l0(InterfaceC2217e interfaceC2217e) {
        InterfaceC1634f interfaceC1634f;
        p167m2.t tVar = null;
        try {
            if (!P(30000L)) {
                com.google.android.gms.internal.play_billing.V.m("BillingClient", "Service disconnected.");
                R2 r10 = R2.SERVICE_CONNECTION_NOT_READY;
                C1332e c1332e = W.f18540j;
                t0(r10, 13, c1332e);
                interfaceC2217e.a(c1332e, null);
            } else if (this.f18599v) {
                synchronized (this.f18578a) {
                    interfaceC1634f = this.f18586i;
                }
                if (interfaceC1634f == null) {
                    E(interfaceC2217e, W.f18540j, R2.SERVICE_RESET_TO_NULL, null);
                } else {
                    String packageName = this.f18584g.getPackageName();
                    String str = this.f18580c;
                    String str2 = this.f18581d;
                    long jLongValue = this.f18576I.longValue();
                    int i10 = com.google.android.gms.internal.play_billing.V.f21652a;
                    Bundle bundle = new Bundle();
                    com.google.android.gms.internal.play_billing.V.c(bundle, str, str2, jLongValue);
                    interfaceC1634f.A(18, packageName, bundle, new F(interfaceC2217e, this.f18585h, this.f18590m, tVar));
                }
            } else {
                com.google.android.gms.internal.play_billing.V.m("BillingClient", "Current client doesn't support get billing config.");
                R2 r11 = R2.GET_BILLING_CONFIG_NOT_SUPPORTED;
                C1332e c1332e2 = W.f18555y;
                t0(r11, 13, c1332e2);
                interfaceC2217e.a(c1332e2, null);
            }
        } catch (DeadObjectException e10) {
            E(interfaceC2217e, W.f18540j, R2.GET_BILLING_CONFIG_SERVICE_CALL_EXCEPTION, e10);
        } catch (Exception e11) {
            E(interfaceC2217e, W.f18538h, R2.GET_BILLING_CONFIG_SERVICE_CALL_EXCEPTION, e11);
        }
        return null;
    }

    private void m(Context context, p167m2.m mVar, C1334g c1334g, p167m2.s sVar, String str, V v10, AbstractC1328a.C0337a c0337a) {
        this.f18584g = context.getApplicationContext();
        C1628d3 c1628d3M = C1638f3.M();
        c1628d3M.v(str);
        String str2 = this.f18581d;
        if (str2 != null) {
            c1628d3M.w(str2);
        }
        c1628d3M.t(this.f18584g.getPackageName());
        c1628d3M.q(this.f18576I.longValue());
        c1628d3M.u(c0337a.f18566f);
        c1628d3M.n(Build.VERSION.SDK_INT);
        c1628d3M.s(772604006L);
        try {
            c1628d3M.o(this.f18584g.getPackageManager().getPackageInfo(this.f18584g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Error getting app version code.", th);
        }
        if (v10 != null) {
            this.f18585h = v10;
        } else {
            this.f18585h = new X(this.f18584g, (C1638f3) c1628d3M.j());
        }
        if (mVar == null) {
            com.google.android.gms.internal.play_billing.V.m("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f18583f = new e0(this.f18584g, mVar, null, sVar, null, this.f18585h);
        this.f18571D = c1334g;
        this.f18573F = sVar != null;
        this.f18584g.getPackageName();
        this.f18572E = c0337a.f18566f;
    }

    private final /* synthetic */ Object m0(Bundle bundle, Activity activity, ResultReceiver resultReceiver) {
        InterfaceC1634f interfaceC1634f;
        try {
            synchronized (this.f18578a) {
                interfaceC1634f = this.f18586i;
            }
            if (interfaceC1634f == null) {
                F(-1, R2.SERVICE_RESET_TO_NULL, null);
            } else {
                interfaceC1634f.T(12, this.f18584g.getPackageName(), bundle, new G(new WeakReference(activity), resultReceiver, null));
            }
        } catch (DeadObjectException e10) {
            F(-1, R2.SERVICE_CALL_EXCEPTION, e10);
        } catch (Exception e11) {
            F(6, R2.SERVICE_CALL_EXCEPTION, e11);
        }
        return null;
    }

    private final String n0(C1336i c1336i) {
        if (TextUtils.isEmpty(null)) {
            return this.f18584g.getPackageName();
        }
        return null;
    }

    static Future o(Callable callable, long j10, final Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            final Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new Runnable() { // from class: m2.r
                @Override // java.lang.Runnable
                public final void run() {
                    Future future = futureSubmit;
                    if (future.isDone() || future.isCancelled()) {
                        return;
                    }
                    Runnable runnable2 = runnable;
                    future.cancel(true);
                    V.m("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }, (long) (j10 * 0.95d));
            return futureSubmit;
        } catch (Exception e10) {
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Async task throws exception!", e10);
            return null;
        }
    }

    private static String o0() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* synthetic */ void p(C1329b c1329b, InterfaceC2219g interfaceC2219g, C2218f c2218f) {
        R2 r10 = R2.EXECUTE_ASYNC_TIMEOUT;
        C1332e c1332e = W.f18541k;
        c1329b.t0(r10, 4, c1332e);
        interfaceC2219g.a(c1332e, c2218f.a());
    }

    public static /* synthetic */ void q(C1329b c1329b, p167m2.l lVar) {
        R2 r10 = R2.EXECUTE_ASYNC_TIMEOUT;
        C1332e c1332e = W.f18541k;
        c1329b.t0(r10, 9, c1332e);
        lVar.a(c1332e, com.google.android.gms.internal.play_billing.N.n());
    }

    private final p167m2.F q0(int i10, C1332e c1332e, R2 r10, String str, Exception exc) {
        v0(r10, 9, c1332e, U.a(exc));
        com.google.android.gms.internal.play_billing.V.n("BillingClient", str, exc);
        return new p167m2.F(c1332e, null);
    }

    public static /* synthetic */ void r(C1329b c1329b, InterfaceC2217e interfaceC2217e) {
        R2 r10 = R2.EXECUTE_ASYNC_TIMEOUT;
        C1332e c1332e = W.f18541k;
        c1329b.t0(r10, 13, c1332e);
        interfaceC2217e.a(c1332e, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x01c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0171  */
    /* JADX WARN: Code duplicated, block: B:67:0x018c  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:78:0x01df  */
    /* JADX WARN: Code duplicated, block: B:96:0x0165 A[SYNTHETIC] */
    public final p167m2.F r0(String str, boolean z10, int i10) {
        InterfaceC1634f interfaceC1634f;
        int i11;
        int i12;
        Bundle bundleF;
        C1332e c1332eA;
        R2 r10;
        ArrayList<String> stringArrayList;
        ArrayList<String> stringArrayList2;
        ArrayList<String> stringArrayList3;
        int i13;
        boolean z11;
        Purchase purchase;
        C1329b c1329b = this;
        com.google.android.gms.internal.play_billing.V.l("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(str)));
        ArrayList arrayList = new ArrayList();
        boolean z12 = c1329b.f18593p;
        boolean z13 = c1329b.f18600w;
        boolean zA = c1329b.f18571D.a();
        boolean zB = c1329b.f18571D.b();
        long jLongValue = c1329b.f18576I.longValue();
        Bundle bundle = new Bundle();
        com.google.android.gms.internal.play_billing.V.c(bundle, c1329b.f18580c, c1329b.f18581d, jLongValue);
        if (z12 && zA) {
            bundle.putBoolean(com.amazon.a.a.o.b.f17853ac, true);
        }
        if (z13 && zB) {
            bundle.putBoolean("enablePendingPurchaseForSubscriptions", true);
        }
        String string = null;
        do {
            try {
                synchronized (c1329b.f18578a) {
                    interfaceC1634f = c1329b.f18586i;
                }
                if (interfaceC1634f == null) {
                    return c1329b.q0(9, W.f18540j, R2.SERVICE_RESET_TO_NULL, "Service has been reset to null", null);
                }
                if (c1329b.f18593p) {
                    if (c1329b.f18570C) {
                        i12 = 26;
                    } else if (c1329b.f18569B) {
                        i12 = 24;
                    } else {
                        if (c1329b.f18600w) {
                            i12 = 19;
                        } else {
                            i11 = 9;
                        }
                        bundleF = interfaceC1634f.F(i11, c1329b.f18584g.getPackageName(), str, string, bundle);
                    }
                    i11 = i12;
                    bundleF = interfaceC1634f.F(i11, c1329b.f18584g.getPackageName(), str, string, bundle);
                } else {
                    bundleF = interfaceC1634f.v(3, c1329b.f18584g.getPackageName(), str, string);
                }
                C1332e c1332e = W.f18538h;
                if (bundleF == null) {
                    com.google.android.gms.internal.play_billing.V.m("BillingClient", String.format("%s got null owned items list", "getPurchase()"));
                    r10 = R2.NULL_OWNED_ITEMS_LIST;
                } else {
                    int iB = com.google.android.gms.internal.play_billing.V.b(bundleF, "BillingClient");
                    String strI = com.google.android.gms.internal.play_billing.V.i(bundleF, "BillingClient");
                    C1332e.a aVarD = C1332e.d();
                    aVarD.d(iB);
                    aVarD.b(strI);
                    c1332eA = aVarD.a();
                    if (iB != 0) {
                        com.google.android.gms.internal.play_billing.V.m("BillingClient", String.format("%s failed. Response code: %s", "getPurchase()", Integer.valueOf(iB)));
                        r10 = R2.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                    } else if (bundleF.containsKey("INAPP_PURCHASE_ITEM_LIST") && bundleF.containsKey(BillingConstants.INAPP_PURCHASE_DATA_LIST) && bundleF.containsKey(BillingConstants.INAPP_DATA_SIGNATURE_LIST)) {
                        ArrayList<String> stringArrayList4 = bundleF.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        ArrayList<String> stringArrayList5 = bundleF.getStringArrayList(BillingConstants.INAPP_PURCHASE_DATA_LIST);
                        ArrayList<String> stringArrayList6 = bundleF.getStringArrayList(BillingConstants.INAPP_DATA_SIGNATURE_LIST);
                        if (stringArrayList4 == null) {
                            com.google.android.gms.internal.play_billing.V.m("BillingClient", String.format("Bundle returned from %s contains null SKUs list.", "getPurchase()"));
                            r10 = R2.NULL_SKUS_LIST;
                        } else if (stringArrayList5 == null) {
                            com.google.android.gms.internal.play_billing.V.m("BillingClient", String.format("Bundle returned from %s contains null purchases list.", "getPurchase()"));
                            r10 = R2.NULL_PURCHASES_LIST;
                        } else if (stringArrayList6 == null) {
                            com.google.android.gms.internal.play_billing.V.m("BillingClient", String.format("Bundle returned from %s contains null signatures list.", "getPurchase()"));
                            r10 = R2.NULL_SIGNATURES_LIST;
                        } else {
                            c1332eA = W.f18539i;
                            r10 = R2.REASON_UNSPECIFIED;
                        }
                    } else {
                        com.google.android.gms.internal.play_billing.V.m("BillingClient", String.format("Bundle returned from %s doesn't contain required fields.", "getPurchase()"));
                        r10 = R2.MISSING_REQUIRED_PURCHASE_KEY;
                    }
                    if (c1332eA != W.f18539i) {
                        return c1329b.q0(9, c1332eA, r10, "Purchase bundle invalid", null);
                    }
                    stringArrayList = bundleF.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                    stringArrayList2 = bundleF.getStringArrayList(BillingConstants.INAPP_PURCHASE_DATA_LIST);
                    stringArrayList3 = bundleF.getStringArrayList(BillingConstants.INAPP_DATA_SIGNATURE_LIST);
                    z11 = false;
                    for (i13 = 0; i13 < stringArrayList2.size(); i13++) {
                        String str2 = stringArrayList2.get(i13);
                        String str3 = stringArrayList3.get(i13);
                        com.google.android.gms.internal.play_billing.V.l("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i13))));
                        try {
                            purchase = new Purchase(str2, str3);
                            if (TextUtils.isEmpty(purchase.f())) {
                                com.google.android.gms.internal.play_billing.V.m("BillingClient", "BUG: empty/null token!");
                                z11 = true;
                            }
                            arrayList.add(purchase);
                        } catch (JSONException e10) {
                            return q0(9, W.f18538h, R2.ERROR_DECODING_PURCHASE_DATA, "Got an exception trying to decode the purchase!", e10);
                        }
                    }
                    c1329b = this;
                    if (z11) {
                        c1329b.t0(R2.EMPTY_PURCHASE_TOKEN, 9, c1332e);
                    }
                    string = bundleF.getString(BillingConstants.INAPP_CONTINUATION_TOKEN);
                    com.google.android.gms.internal.play_billing.V.l("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
                }
                c1332eA = c1332e;
                if (c1332eA != W.f18539i) {
                    return c1329b.q0(9, c1332eA, r10, "Purchase bundle invalid", null);
                }
                stringArrayList = bundleF.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                stringArrayList2 = bundleF.getStringArrayList(BillingConstants.INAPP_PURCHASE_DATA_LIST);
                stringArrayList3 = bundleF.getStringArrayList(BillingConstants.INAPP_DATA_SIGNATURE_LIST);
                z11 = false;
                while (i13 < stringArrayList2.size()) {
                    String str4 = stringArrayList2.get(i13);
                    String str5 = stringArrayList3.get(i13);
                    com.google.android.gms.internal.play_billing.V.l("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i13))));
                    purchase = new Purchase(str4, str5);
                    if (TextUtils.isEmpty(purchase.f())) {
                        com.google.android.gms.internal.play_billing.V.m("BillingClient", "BUG: empty/null token!");
                        z11 = true;
                    }
                    arrayList.add(purchase);
                }
                c1329b = this;
                if (z11) {
                    c1329b.t0(R2.EMPTY_PURCHASE_TOKEN, 9, c1332e);
                }
                string = bundleF.getString(BillingConstants.INAPP_CONTINUATION_TOKEN);
                com.google.android.gms.internal.play_billing.V.l("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
            } catch (DeadObjectException e11) {
                return q0(9, W.f18540j, R2.GET_PURCHASE_SERVICE_CALL_EXCEPTION, "Got exception trying to get purchases try to reconnect", e11);
            } catch (Exception e12) {
                return c1329b.q0(9, W.f18538h, R2.GET_PURCHASE_SERVICE_CALL_EXCEPTION, "Got exception trying to get purchases try to reconnect", e12);
            }
        } while (!TextUtils.isEmpty(string));
        return new p167m2.F(W.f18539i, arrayList);
    }

    public static /* synthetic */ void s(C1329b c1329b, InterfaceC2214b interfaceC2214b) {
        R2 r10 = R2.EXECUTE_ASYNC_TIMEOUT;
        C1332e c1332e = W.f18541k;
        c1329b.t0(r10, 3, c1332e);
        interfaceC2214b.a(c1332e);
    }

    private final void s0(C1332e c1332e, R2 r10, int i10) {
        O2 o10 = null;
        J2 j10 = null;
        if (c1332e.c() == 0) {
            int i11 = U.f18523a;
            try {
                L2 l2I = O2.I();
                l2I.r(5);
                C1658j3 c1658j3D = C1673m3.D();
                c1658j3D.n(i10);
                l2I.o((C1673m3) c1658j3D.j());
                o10 = (O2) l2I.j();
            } catch (Exception e10) {
                com.google.android.gms.internal.play_billing.V.n("BillingLogger", "Unable to create logging payload", e10);
            }
            I(o10);
            return;
        }
        int i12 = U.f18523a;
        try {
            H2 h2K = J2.K();
            P2 p2H = T2.H();
            p2H.r(c1332e.c());
            p2H.o(c1332e.a());
            p2H.q(r10);
            h2K.o(p2H);
            h2K.s(5);
            C1658j3 c1658j3D2 = C1673m3.D();
            c1658j3D2.n(i10);
            h2K.p((C1673m3) c1658j3D2.j());
            j10 = (J2) h2K.j();
        } catch (Exception e11) {
            com.google.android.gms.internal.play_billing.V.n("BillingLogger", "Unable to create logging payload", e11);
        }
        G(j10);
    }

    public static /* synthetic */ void t(C1329b c1329b, InterfaceC2223k interfaceC2223k) {
        R2 r10 = R2.EXECUTE_ASYNC_TIMEOUT;
        C1332e c1332e = W.f18541k;
        c1329b.t0(r10, 7, c1332e);
        interfaceC2223k.a(c1332e, new C1337j(com.google.android.gms.internal.play_billing.N.n(), com.google.android.gms.internal.play_billing.N.n()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0(R2 r10, int i10, C1332e c1332e) {
        try {
            int i11 = U.f18523a;
            G(U.b(r10, i10, c1332e, null, Y2.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Unable to log.", th);
        }
    }

    public static /* synthetic */ void u(C1329b c1329b, C1332e c1332e) {
        if (c1329b.f18583f.d() != null) {
            c1329b.f18583f.d().onPurchasesUpdated(c1332e, null);
        } else {
            com.google.android.gms.internal.play_billing.V.m("BillingClient", "No valid listener is set in BroadcastManager");
        }
    }

    private final void u0(R2 r10, int i10, C1332e c1332e, long j10) {
        try {
            int i11 = U.f18523a;
            try {
                this.f18585h.d(U.b(r10, 2, c1332e, null, Y2.BROADCAST_ACTION_UNSPECIFIED), this.f18590m, j10);
            } catch (Throwable th) {
                com.google.android.gms.internal.play_billing.V.n("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Unable to log.", th2);
        }
    }

    private final void v0(R2 r10, int i10, C1332e c1332e, String str) {
        try {
            int i11 = U.f18523a;
            G(U.b(r10, i10, c1332e, str, Y2.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Unable to log.", th);
        }
    }

    private final void w0(R2 r10, int i10, C1332e c1332e, long j10, boolean z10) {
        try {
            int i11 = U.f18523a;
            H(U.b(r10, 2, c1332e, null, Y2.BROADCAST_ACTION_UNSPECIFIED), j10, z10);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Unable to log.", th);
        }
    }

    private final void x0(R2 r10, int i10, C1332e c1332e, String str, long j10, boolean z10) {
        try {
            int i11 = U.f18523a;
            H(U.b(r10, 2, c1332e, str, Y2.BROADCAST_ACTION_UNSPECIFIED), j10, z10);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Unable to log.", th);
        }
    }

    private void y0(int i10) {
        try {
            int i11 = U.f18523a;
            I(U.c(i10, Y2.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Unable to log.", th);
        }
    }

    final H D0(C1336i c1336i) {
        InterfaceC1634f interfaceC1634f;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String strC = c1336i.c();
        com.google.android.gms.internal.play_billing.N nB = c1336i.b();
        int size = nB.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 20;
            ArrayList<C1336i.b> arrayList3 = new ArrayList(nB.subList(i10, i11 > size ? size : i11));
            ArrayList<String> arrayList4 = new ArrayList<>();
            int size2 = arrayList3.size();
            for (int i12 = 0; i12 < size2; i12++) {
                arrayList4.add(((C1336i.b) arrayList3.get(i12)).b());
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList4);
            String str = this.f18580c;
            bundle.putString("playBillingLibraryVersion", str);
            try {
                synchronized (this.f18578a) {
                    interfaceC1634f = this.f18586i;
                }
                if (interfaceC1634f == null) {
                    return g0(W.f18540j, R2.SERVICE_RESET_TO_NULL, "Service has been reset to null.", null);
                }
                boolean z10 = this.f18600w && this.f18571D.b();
                n0(c1336i);
                n0(c1336i);
                n0(c1336i);
                n0(c1336i);
                Bundle bundleB0 = interfaceC1634f.b0(true != this.f18601x ? 17 : 20, this.f18584g.getPackageName(), strC, bundle, com.google.android.gms.internal.play_billing.V.f(str, this.f18581d, arrayList3, null, null, C1609a.a(z10, true, false, true, false, true), this.f18576I.longValue()));
                if (bundleB0 == null) {
                    return g0(W.f18526B, R2.NULL_BUNDLE_FROM_GET_SKU_DETAILS_SERVICE_CALL, "queryProductDetailsAsync got empty product details response.", null);
                }
                if (!bundleB0.containsKey("DETAILS_LIST")) {
                    int iB = com.google.android.gms.internal.play_billing.V.b(bundleB0, "BillingClient");
                    String strI = com.google.android.gms.internal.play_billing.V.i(bundleB0, "BillingClient");
                    if (iB == 0) {
                        return g0(W.a(6, strI), R2.MISSING_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                    }
                    return g0(W.a(iB, strI), R2.BILLING_RESULT_RECEIVED_FROM_PHONESKY, "getSkuDetails() failed for queryProductDetailsAsync. Response code: " + iB, null);
                }
                ArrayList<String> stringArrayList = bundleB0.getStringArrayList("DETAILS_LIST");
                if (stringArrayList == null) {
                    return g0(W.f18526B, R2.NULL_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "queryProductDetailsAsync got null response list", null);
                }
                ArrayList arrayList5 = new ArrayList();
                int size3 = stringArrayList.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    try {
                        C1335h c1335h = new C1335h(stringArrayList.get(i13));
                        com.google.android.gms.internal.play_billing.V.l("BillingClient", "Got product details: ".concat(c1335h.toString()));
                        arrayList5.add(c1335h);
                    } catch (JSONException e10) {
                        return g0(W.a(6, "Error trying to decode SkuDetails."), R2.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e10);
                    }
                }
                ArrayList<String> stringArrayList2 = bundleB0.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                new ArrayList();
                try {
                    ArrayList arrayList6 = new ArrayList();
                    if (stringArrayList2 == null) {
                        for (C1336i.b bVar : arrayList3) {
                            Iterator it = arrayList5.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    arrayList6.add(new C1338k(new JSONObject().put("productId", bVar.b()).put("type", bVar.c()).put("statusCode", 0).toString()));
                                    break;
                                }
                                C1335h c1335h2 = (C1335h) it.next();
                                if (bVar.b().equals(c1335h2.e()) && bVar.c().equals(c1335h2.f())) {
                                    break;
                                }
                            }
                        }
                    } else {
                        Iterator<String> it2 = stringArrayList2.iterator();
                        while (it2.hasNext()) {
                            C1338k c1338k = new C1338k(it2.next());
                            com.google.android.gms.internal.play_billing.V.l("BillingClient", "Got unfetchedProduct: ".concat(c1338k.toString()));
                            arrayList6.add(c1338k);
                        }
                    }
                    arrayList.addAll(arrayList5);
                    arrayList2.addAll(arrayList6);
                    i10 = i11;
                } catch (JSONException e11) {
                    return g0(W.a(6, "Error trying to decode SkuDetails."), R2.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e11);
                }
            } catch (DeadObjectException e12) {
                return g0(W.f18540j, R2.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e12);
            } catch (Exception e13) {
                return g0(W.f18538h, R2.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e13);
            }
        }
        return new H(0, "", arrayList, arrayList2);
    }

    final V G0() {
        return this.f18585h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final C1332e J0(final C1332e c1332e) {
        if (Thread.interrupted()) {
            return c1332e;
        }
        this.f18582e.post(new Runnable() { // from class: com.android.billingclient.api.n
            @Override // java.lang.Runnable
            public final void run() {
                C1329b.u(this.f18732a, c1332e);
            }
        });
        return c1332e;
    }

    public final void Y(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.f18582e.post(runnable);
        }
    }

    @Override // com.android.billingclient.api.AbstractC1328a
    public void a(final C2213a c2213a, final InterfaceC2214b interfaceC2214b) {
        if (o(new Callable() { // from class: com.android.billingclient.api.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1329b.Q0(this.f18727a, interfaceC2214b, c2213a);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.m
            @Override // java.lang.Runnable
            public final void run() {
                C1329b.s(this.f18730a, interfaceC2214b);
            }
        }, f0(), n()) == null) {
            C1332e c1332eI0 = i0();
            t0(R2.MISSING_RESULT_FROM_EXECUTE_ASYNC, 3, c1332eI0);
            interfaceC2214b.a(c1332eI0);
        }
    }

    @Override // com.android.billingclient.api.AbstractC1328a
    public void b(final C2218f c2218f, final InterfaceC2219g interfaceC2219g) {
        if (o(new Callable() { // from class: com.android.billingclient.api.q
            @Override // java.util.concurrent.Callable
            public final Object call() throws Throwable {
                C1329b.O0(this.f18738a, interfaceC2219g, c2218f);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.s
            @Override // java.lang.Runnable
            public final void run() {
                C1329b.p(this.f18744a, interfaceC2219g, c2218f);
            }
        }, f0(), n()) == null) {
            C1332e c1332eI0 = i0();
            t0(R2.MISSING_RESULT_FROM_EXECUTE_ASYNC, 4, c1332eI0);
            interfaceC2219g.a(c1332eI0, c2218f.a());
        }
    }

    @Override // com.android.billingclient.api.AbstractC1328a
    public void c() {
        y0(12);
        synchronized (this.f18578a) {
            try {
                if (this.f18583f != null) {
                    this.f18583f.f();
                    try {
                        com.google.android.gms.internal.play_billing.V.l("BillingClient", "Unbinding from service.");
                        N();
                    } catch (Throwable th) {
                        com.google.android.gms.internal.play_billing.V.n("BillingClient", "There was an exception while unbinding from the service while ending connection!", th);
                    }
                    try {
                        L();
                        K(3);
                    } catch (Throwable th2) {
                        try {
                            com.google.android.gms.internal.play_billing.V.n("BillingClient", "There was an exception while shutting down the executor service while ending connection!", th2);
                            K(3);
                        } catch (Throwable th3) {
                            K(3);
                            this.f18574G = null;
                            throw th3;
                        }
                    }
                    this.f18574G = null;
                } else {
                    com.google.android.gms.internal.play_billing.V.l("BillingClient", "Unbinding from service.");
                    N();
                    L();
                    K(3);
                    this.f18574G = null;
                }
            } catch (Throwable th4) {
                com.google.android.gms.internal.play_billing.V.n("BillingClient", "There was an exception while shutting down broadcast manager while ending connection!", th4);
            }
            throw th;
        }
    }

    @Override // com.android.billingclient.api.AbstractC1328a
    public void d(C2220h c2220h, final InterfaceC2217e interfaceC2217e) {
        if (o(new Callable() { // from class: com.android.billingclient.api.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1329b.S0(this.f18734a, interfaceC2217e);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.p
            @Override // java.lang.Runnable
            public final void run() {
                C1329b.r(this.f18736a, interfaceC2217e);
            }
        }, f0(), n()) == null) {
            C1332e c1332eI0 = i0();
            t0(R2.MISSING_RESULT_FROM_EXECUTE_ASYNC, 13, c1332eI0);
            interfaceC2217e.a(c1332eI0, null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:64:0x00f1  */
    @Override // com.android.billingclient.api.AbstractC1328a
    public final C1332e e(String str) {
        if (!O(3000L)) {
            C1332e c1332e = W.f18540j;
            R2 r10 = R2.SERVICE_CONNECTION_NOT_READY;
            if (c1332e.c() != 0) {
                t0(r10, 5, c1332e);
                return c1332e;
            }
            y0(5);
            return c1332e;
        }
        C1332e c1332e2 = W.f18531a;
        switch (str) {
            case "subscriptions":
                C1332e c1332e3 = this.f18588k ? W.f18539i : W.f18542l;
                s0(c1332e3, R2.SUBSCRIPTIONS_NOT_SUPPORTED, 2);
                return c1332e3;
            case "subscriptionsUpdate":
                C1332e c1332e4 = this.f18589l ? W.f18539i : W.f18543m;
                s0(c1332e4, R2.SUBSCRIPTIONS_UPDATE_NOT_SUPPORTED, 3);
                return c1332e4;
            case "priceChangeConfirmation":
                C1332e c1332e5 = this.f18592o ? W.f18539i : W.f18544n;
                s0(c1332e5, R2.PRICE_CHANGE_CONFIRMATION_NOT_SUPPORTED, 4);
                return c1332e5;
            case "bbb":
                C1332e c1332e6 = this.f18594q ? W.f18539i : W.f18549s;
                s0(c1332e6, R2.IN_APP_MESSAGE_NOT_SUPPORTED, 5);
                return c1332e6;
            case "aaa":
                C1332e c1332e7 = this.f18596s ? W.f18539i : W.f18545o;
                s0(c1332e7, R2.CROSS_APP_NOT_SUPPORTED, 6);
                return c1332e7;
            case "ddd":
                C1332e c1332e8 = this.f18595r ? W.f18539i : W.f18547q;
                s0(c1332e8, R2.OFFER_ID_TOKEN_NOT_SUPPORTED, 7);
                return c1332e8;
            case "ccc":
                C1332e c1332e9 = this.f18597t ? W.f18539i : W.f18546p;
                s0(c1332e9, R2.MULTI_ITEM_NOT_SUPPORTED, 8);
                return c1332e9;
            case "eee":
                C1332e c1332e10 = this.f18597t ? W.f18539i : W.f18546p;
                s0(c1332e10, R2.PBL_FOR_PAYMENTS_GATEWAY_BUYFLOW_NOT_SUPPORTED, 9);
                return c1332e10;
            case "fff":
                C1332e c1332e11 = this.f18598u ? W.f18539i : W.f18548r;
                s0(c1332e11, R2.PRODUCT_DETAILS_NOT_SUPPORTED, 10);
                return c1332e11;
            case "ggg":
                C1332e c1332e12 = this.f18599v ? W.f18539i : W.f18555y;
                s0(c1332e12, R2.GET_BILLING_CONFIG_NOT_SUPPORTED, 11);
                return c1332e12;
            case "hhh":
                C1332e c1332e13 = this.f18599v ? W.f18539i : W.f18556z;
                s0(c1332e13, R2.QUERY_PRODUCT_DETAILS_WITH_SERIALIZED_DOCID_NOT_SUPPORTED, 12);
                return c1332e13;
            case "iii":
                C1332e c1332e14 = this.f18601x ? W.f18539i : W.f18527C;
                s0(c1332e14, R2.QUERY_PRODUCT_DETAILS_WITH_DEVELOPER_SPECIFIED_ACCOUNT_NOT_SUPPORTED, 13);
                return c1332e14;
            case "jjj":
                C1332e c1332e15 = this.f18602y ? W.f18539i : W.f18528D;
                s0(c1332e15, R2.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED, 14);
                return c1332e15;
            case "kkk":
                C1332e c1332e16 = this.f18569B ? W.f18539i : W.f18525A;
                s0(c1332e16, R2.LAUNCH_EXTERNAL_OFFER_FLOW_NOT_SUPPORTED, 18);
                return c1332e16;
            case "lll":
                C1332e c1332e17 = this.f18568A ? W.f18539i : W.f18551u;
                s0(c1332e17, R2.MULTI_ITEM_WITH_SEASON_PASS_NOT_SUPPORTED, 19);
                return c1332e17;
            case "mmm":
                C1332e c1332e18 = this.f18569B ? W.f18539i : W.f18552v;
                s0(c1332e18, R2.AUTO_PAY_NOT_SUPPORTED, 20);
                return c1332e18;
            case "nnn":
                C1332e c1332e19 = this.f18570C ? W.f18539i : W.f18553w;
                s0(c1332e19, R2.INCLUDE_SUSPENDED_SUBSCRIPTIONS_NOT_SUPPORTED, 21);
                return c1332e19;
            default:
                com.google.android.gms.internal.play_billing.V.m("BillingClient", "Unsupported feature: ".concat(str));
                C1332e c1332e20 = W.f18554x;
                s0(c1332e20, R2.UNKNOWN_FEATURE, 1);
                return c1332e20;
        }
    }

    @Override // com.android.billingclient.api.AbstractC1328a
    public final boolean f() {
        if (this.f18572E) {
            return true;
        }
        return Q();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v0, types: [com.android.billingclient.api.b] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r6v0, types: [long] */
    /* JADX WARN: Type inference failed for: r6v1, types: [long] */
    @Override // com.android.billingclient.api.AbstractC1328a
    public C1332e g(Activity activity, C1331d c1331d) {
        boolean zD;
        long j10;
        Future futureO;
        ?? r10;
        ?? r11;
        ?? r12;
        R2 r2B;
        Object obj;
        String str;
        boolean z10;
        boolean z11;
        long j11;
        boolean z12;
        int i10;
        long jNextLong = new Random().nextLong();
        if (this.f18583f == null || this.f18583f.d() == null) {
            R2 r13 = R2.MISSING_LISTENER;
            C1332e c1332e = W.f18529E;
            u0(r13, 2, c1332e, jNextLong);
            return c1332e;
        }
        if (!O(3000L)) {
            R2 r14 = R2.SERVICE_CONNECTION_NOT_READY;
            C1332e c1332e2 = W.f18540j;
            u0(r14, 2, c1332e2, jNextLong);
            J0(c1332e2);
            return c1332e2;
        }
        synchronized (this.f18578a) {
            try {
                zD = this.f18587j != null ? this.f18587j.d() : false;
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayListK = c1331d.k();
        List listL = c1331d.l();
        String string = null;
        android.support.v4.media.session.b.a(com.google.android.gms.internal.play_billing.T.a(arrayListK, null));
        C1331d.b bVar = (C1331d.b) com.google.android.gms.internal.play_billing.T.a(listL, null);
        final String strE = bVar.b().e();
        final String strF = bVar.b().f();
        if (strF.equals("subs") && !this.f18588k) {
            com.google.android.gms.internal.play_billing.V.m("BillingClient", "Current client doesn't support subscriptions.");
            R2 r15 = R2.SUBSCRIPTIONS_NOT_SUPPORTED;
            C1332e c1332e3 = W.f18542l;
            w0(r15, 2, c1332e3, jNextLong, zD);
            J0(c1332e3);
            return c1332e3;
        }
        if (c1331d.u() && !this.f18591n) {
            com.google.android.gms.internal.play_billing.V.m("BillingClient", "Current client doesn't support extra params for buy intent.");
            R2 r16 = R2.EXTRA_PARAMS_NOT_SUPPORTED;
            C1332e c1332e4 = W.f18536f;
            w0(r16, 2, c1332e4, jNextLong, zD);
            J0(c1332e4);
            return c1332e4;
        }
        if (arrayListK.size() > 1 && !this.f18597t) {
            com.google.android.gms.internal.play_billing.V.m("BillingClient", "Current client doesn't support multi-item purchases.");
            R2 r17 = R2.MULTI_ITEM_NOT_SUPPORTED;
            C1332e c1332e5 = W.f18546p;
            w0(r17, 2, c1332e5, jNextLong, zD);
            J0(c1332e5);
            return c1332e5;
        }
        if (!listL.isEmpty() && !this.f18598u) {
            com.google.android.gms.internal.play_billing.V.m("BillingClient", "Current client doesn't support purchases with ProductDetails.");
            R2 r18 = R2.PRODUCT_DETAILS_NOT_SUPPORTED;
            C1332e c1332e6 = W.f18548r;
            w0(r18, 2, c1332e6, jNextLong, zD);
            J0(c1332e6);
            return c1332e6;
        }
        C1332e c1332eE = c1331d.e();
        if (c1332eE != W.f18539i) {
            w0(R2.INVALID_BILLING_FLOW_PARAMS, 2, c1332eE, jNextLong, zD);
            J0(c1332eE);
            return c1332eE;
        }
        if (this.f18591n) {
            boolean z13 = this.f18593p;
            boolean z14 = this.f18600w;
            boolean zA = this.f18571D.a();
            boolean zB = this.f18571D.b();
            boolean z15 = this.f18573F;
            String str2 = this.f18580c;
            String str3 = this.f18581d;
            boolean z16 = zD;
            long jLongValue = this.f18576I.longValue();
            this.f18584g.getPackageName();
            int i11 = com.google.android.gms.internal.play_billing.V.f21652a;
            final Bundle bundle = new Bundle();
            com.google.android.gms.internal.play_billing.V.c(bundle, str2, str3, jLongValue);
            bundle.putLong("billingClientTransactionId", jNextLong);
            if (c1331d.c() != 0) {
                bundle.putInt(com.amazon.a.a.o.b.f17864l, c1331d.c());
            }
            if (!TextUtils.isEmpty(c1331d.f())) {
                bundle.putString("accountId", c1331d.f());
            }
            if (!TextUtils.isEmpty(c1331d.g())) {
                bundle.putString("obfuscatedProfileId", c1331d.g());
            }
            if (c1331d.t()) {
                bundle.putBoolean("isOfferPersonalizedByDeveloper", true);
            }
            if (!TextUtils.isEmpty(null)) {
                bundle.putStringArrayList("skusToReplace", new ArrayList<>(Arrays.asList(null)));
            }
            if (!TextUtils.isEmpty(c1331d.i())) {
                bundle.putString("oldSkuPurchaseToken", c1331d.i());
            }
            c1331d.h();
            if (TextUtils.isEmpty(null)) {
                str = null;
            } else {
                c1331d.h();
                str = null;
                bundle.putString("oldSkuPurchaseId", null);
            }
            if (!TextUtils.isEmpty(c1331d.j())) {
                bundle.putString("originalExternalTransactionId", c1331d.j());
            }
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("paymentsPurchaseParams", str);
            }
            if (z13 && zA) {
                z10 = true;
                bundle.putBoolean(com.amazon.a.a.o.b.f17853ac, true);
            } else {
                z10 = true;
            }
            if (z14 && zB) {
                bundle.putBoolean("enablePendingPurchaseForSubscriptions", z10);
            }
            if (z15) {
                bundle.putBoolean("enableAlternativeBilling", z10);
            }
            c1331d.d();
            c1331d.b();
            ArrayList arrayList = new ArrayList();
            for (C1331d.b bVar2 : c1331d.l()) {
            }
            if (!arrayList.isEmpty()) {
                R0 r0C = S0.C();
                r0C.n(arrayList);
                bundle.putByteArray("subscriptionProductReplacementParamsList", ((S0) r0C.j()).f());
            }
            if (arrayListK.isEmpty()) {
                ArrayList<String> arrayList2 = new ArrayList<>(listL.size() - 1);
                ArrayList<String> arrayList3 = new ArrayList<>(listL.size() - 1);
                ArrayList<String> arrayList4 = new ArrayList<>();
                ArrayList<String> arrayList5 = new ArrayList<>();
                ArrayList<String> arrayList6 = new ArrayList<>();
                ArrayList<Integer> arrayList7 = new ArrayList<>();
                int i12 = 0;
                long j12 = jNextLong;
                while (i12 < listL.size()) {
                    C1331d.b bVar3 = (C1331d.b) listL.get(i12);
                    C1335h c1335hB = bVar3.b();
                    long j13 = j12;
                    if (!c1335hB.j().isEmpty()) {
                        arrayList4.add(c1335hB.j());
                    }
                    arrayList5.add(bVar3.c());
                    String strK = c1335hB.k();
                    if (c1335hB.l() != null && !c1335hB.l().isEmpty()) {
                        for (C1335h.b bVar4 : c1335hB.l()) {
                            if (!TextUtils.isEmpty(bVar4.f())) {
                                strK = bVar4.f();
                                break;
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(strK)) {
                        arrayList6.add(strK);
                    }
                    if (i12 > 0) {
                        arrayList2.add(((C1331d.b) listL.get(i12)).b().e());
                        arrayList3.add(((C1331d.b) listL.get(i12)).b().f());
                    }
                    i12++;
                    j12 = j13;
                }
                long j14 = j12;
                z11 = true;
                bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList5);
                if (!arrayList7.isEmpty()) {
                    bundle.putIntegerArrayList("autoPayBalanceThresholdList", arrayList7);
                }
                if (!arrayList4.isEmpty()) {
                    bundle.putStringArrayList("skuDetailsTokens", arrayList4);
                }
                if (!arrayList6.isEmpty()) {
                    bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList6);
                }
                j11 = j14;
                if (!arrayList2.isEmpty()) {
                    bundle.putStringArrayList("additionalSkus", arrayList2);
                    bundle.putStringArrayList("additionalSkuTypes", arrayList3);
                    j11 = j14;
                }
            } else {
                ArrayList<String> arrayList8 = new ArrayList<>();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                Iterator it = arrayListK.iterator();
                if (it.hasNext()) {
                    android.support.v4.media.session.b.a(it.next());
                    throw null;
                }
                if (!arrayList8.isEmpty()) {
                    bundle.putStringArrayList("skuDetailsTokens", arrayList8);
                }
                if (arrayListK.size() > 1) {
                    ArrayList<String> arrayList9 = new ArrayList<>(arrayListK.size() - 1);
                    ArrayList<String> arrayList10 = new ArrayList<>(arrayListK.size() - 1);
                    if (1 < arrayListK.size()) {
                        android.support.v4.media.session.b.a(arrayListK.get(1));
                        throw null;
                    }
                    bundle.putStringArrayList("additionalSkus", arrayList9);
                    bundle.putStringArrayList("additionalSkuTypes", arrayList10);
                }
                z11 = true;
                j11 = jNextLong;
            }
            if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.f18595r) {
                R2 r19 = R2.OFFER_ID_TOKEN_NOT_SUPPORTED;
                C1332e c1332e7 = W.f18547q;
                w0(r19, 2, c1332e7, j11, z16);
                J0(c1332e7);
                return c1332e7;
            }
            zD = z16;
            if (bVar == null || TextUtils.isEmpty(bVar.b().i())) {
                z12 = false;
            } else {
                bundle.putString("skuPackageName", bVar.b().i());
                z12 = z11;
            }
            string = null;
            if (!TextUtils.isEmpty(null)) {
                bundle.putString("accountName", null);
            }
            Intent intent = activity.getIntent();
            if (intent == null) {
                com.google.android.gms.internal.play_billing.V.m("BillingClient", "Activity's intent is null.");
            } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                bundle.putString("proxyPackage", stringExtra);
                try {
                    bundle.putString("proxyPackageVersion", this.f18584g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                } catch (PackageManager.NameNotFoundException unused) {
                    bundle.putString("proxyPackageVersion", "package not found");
                }
            }
            if (this.f18598u && !listL.isEmpty()) {
                i10 = 17;
            } else if (this.f18596s && z12) {
                i10 = 15;
            } else {
                i10 = this.f18593p ? 9 : 6;
            }
            final int i13 = i10;
            final C1331d c1331d2 = c1331d;
            futureO = o(new Callable() { // from class: com.android.billingclient.api.g0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f18654a.d0(i13, strE, strF, c1331d2, bundle);
                }
            }, HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS, null, this.f18582e, n());
            r10 = c1331d2;
            j10 = j11;
        } else {
            j10 = jNextLong;
            futureO = o(new Callable() { // from class: com.android.billingclient.api.h0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f18711a.e0(strE, strF);
                }
            }, HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS, null, this.f18582e, n());
            r10 = jNextLong;
        }
        try {
            if (futureO != null) {
                long j15 = j10;
                Bundle bundle2 = (Bundle) futureO.get(HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS, TimeUnit.MILLISECONDS);
                int iB = com.google.android.gms.internal.play_billing.V.b(bundle2, "BillingClient");
                String strI = com.google.android.gms.internal.play_billing.V.i(bundle2, "BillingClient");
                if (iB == 0) {
                    Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                    intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                    intent2.putExtra("billingClientTransactionId", j15);
                    intent2.putExtra("wasServiceAutoReconnected", zD);
                    activity.startActivity(intent2);
                    return W.f18539i;
                }
                com.google.android.gms.internal.play_billing.V.m("BillingClient", "Unable to buy item, Error response code: " + iB);
                C1332e c1332eA = W.a(iB, strI);
                try {
                    if (bundle2 == null || (obj = bundle2.get("LOG_REASON")) == null) {
                        r2B = R2.REASON_UNSPECIFIED;
                    } else if (obj instanceof Integer) {
                        r2B = R2.b(((Integer) obj).intValue());
                    } else {
                        com.google.android.gms.internal.play_billing.V.m("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                        r2B = R2.REASON_UNSPECIFIED;
                    }
                } catch (Throwable th2) {
                    com.google.android.gms.internal.play_billing.V.m("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th2.getMessage())));
                    r2B = R2.REASON_UNSPECIFIED;
                }
                if (r2B == R2.REASON_UNSPECIFIED) {
                    r2B = R2.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                }
                R2 r20 = r2B;
                if (bundle2 != null) {
                    try {
                        string = bundle2.getString("ADDITIONAL_LOG_DETAILS");
                    } catch (Throwable th3) {
                        com.google.android.gms.internal.play_billing.V.m("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th3.getMessage())));
                    }
                }
                try {
                    x0(r20, 2, c1332eA, string, j15, zD);
                    J0(c1332eA);
                    return c1332eA;
                } catch (CancellationException e10) {
                    e = e10;
                    r12 = j15;
                    com.google.android.gms.internal.play_billing.V.n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    R2 r21 = R2.LAUNCH_BILLING_FLOW_TIMEOUT;
                    C1332e c1332e8 = W.f18541k;
                    x0(r21, 2, c1332e8, U.a(e), r12, zD);
                    J0(c1332e8);
                    return c1332e8;
                } catch (TimeoutException e11) {
                    e = e11;
                    r12 = j15;
                    com.google.android.gms.internal.play_billing.V.n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    R2 r22 = R2.LAUNCH_BILLING_FLOW_TIMEOUT;
                    C1332e c1332e9 = W.f18541k;
                    x0(r22, 2, c1332e9, U.a(e), r12, zD);
                    J0(c1332e9);
                    return c1332e9;
                } catch (Exception e12) {
                    e = e12;
                    r11 = j15;
                    com.google.android.gms.internal.play_billing.V.n("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                    R2 r23 = R2.LAUNCH_BILLING_FLOW_EXCEPTION;
                    C1332e c1332e10 = W.f18540j;
                    x0(r23, 2, c1332e10, U.a(e), r11, zD);
                    J0(c1332e10);
                    return c1332e10;
                }
            }
            try {
                R2 r24 = R2.MISSING_RESULT_FROM_EXECUTE_ASYNC;
                C1332e c1332e11 = W.f18533c;
                boolean z17 = zD;
                long j16 = j10;
                try {
                    w0(r24, 2, c1332e11, j16, z17);
                    J0(c1332e11);
                    return c1332e11;
                } catch (CancellationException e13) {
                    e = e13;
                    zD = z17;
                    r12 = j16;
                    com.google.android.gms.internal.play_billing.V.n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    R2 r25 = R2.LAUNCH_BILLING_FLOW_TIMEOUT;
                    C1332e c1332e12 = W.f18541k;
                    x0(r25, 2, c1332e12, U.a(e), r12, zD);
                    J0(c1332e12);
                    return c1332e12;
                } catch (TimeoutException e14) {
                    e = e14;
                    zD = z17;
                    r12 = j16;
                    com.google.android.gms.internal.play_billing.V.n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    R2 r26 = R2.LAUNCH_BILLING_FLOW_TIMEOUT;
                    C1332e c1332e13 = W.f18541k;
                    x0(r26, 2, c1332e13, U.a(e), r12, zD);
                    J0(c1332e13);
                    return c1332e13;
                } catch (Exception e15) {
                    e = e15;
                    zD = z17;
                    r11 = j16;
                    com.google.android.gms.internal.play_billing.V.n("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                    R2 r27 = R2.LAUNCH_BILLING_FLOW_EXCEPTION;
                    C1332e c1332e14 = W.f18540j;
                    x0(r27, 2, c1332e14, U.a(e), r11, zD);
                    J0(c1332e14);
                    return c1332e14;
                }
            } catch (CancellationException e16) {
                e = e16;
                r12 = j10;
                com.google.android.gms.internal.play_billing.V.n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                R2 r28 = R2.LAUNCH_BILLING_FLOW_TIMEOUT;
                C1332e c1332e15 = W.f18541k;
                x0(r28, 2, c1332e15, U.a(e), r12, zD);
                J0(c1332e15);
                return c1332e15;
            } catch (TimeoutException e17) {
                e = e17;
                r12 = j10;
                com.google.android.gms.internal.play_billing.V.n("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                R2 r29 = R2.LAUNCH_BILLING_FLOW_TIMEOUT;
                C1332e c1332e16 = W.f18541k;
                x0(r29, 2, c1332e16, U.a(e), r12, zD);
                J0(c1332e16);
                return c1332e16;
            } catch (Exception e18) {
                e = e18;
                r11 = j10;
            }
        } catch (CancellationException e19) {
            e = e19;
            r12 = r10;
        } catch (TimeoutException e20) {
            e = e20;
            r12 = r10;
        } catch (Exception e21) {
            e = e21;
            r11 = r10;
        }
    }

    @Override // com.android.billingclient.api.AbstractC1328a
    public void i(final C1336i c1336i, final InterfaceC2223k interfaceC2223k) {
        if (o(new Callable() { // from class: com.android.billingclient.api.r
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1329b.P0(this.f18741a, interfaceC2223k, c1336i);
                return null;
            }
        }, 30000L, new Runnable() { // from class: com.android.billingclient.api.t
            @Override // java.lang.Runnable
            public final void run() {
                C1329b.t(this.f18747a, interfaceC2223k);
            }
        }, f0(), n()) == null) {
            C1332e c1332eI0 = i0();
            t0(R2.MISSING_RESULT_FROM_EXECUTE_ASYNC, 7, c1332eI0);
            interfaceC2223k.a(c1332eI0, new C1337j(com.google.android.gms.internal.play_billing.N.n(), com.google.android.gms.internal.play_billing.N.n()));
        }
    }

    @Override // com.android.billingclient.api.AbstractC1328a
    public final void j(p167m2.o oVar, final p167m2.l lVar) {
        if (o(new CallableC1350x(this, lVar, oVar.b(), false), 30000L, new Runnable() { // from class: com.android.billingclient.api.v
            @Override // java.lang.Runnable
            public final void run() {
                C1329b.q(this.f18753a, lVar);
            }
        }, f0(), n()) == null) {
            C1332e c1332eI0 = i0();
            t0(R2.MISSING_RESULT_FROM_EXECUTE_ASYNC, 9, c1332eI0);
            lVar.a(c1332eI0, com.google.android.gms.internal.play_billing.N.n());
        }
    }

    @Override // com.android.billingclient.api.AbstractC1328a
    public final C1332e k(final Activity activity, C1333f c1333f, InterfaceC2221i interfaceC2221i) {
        if (!O(3000L)) {
            com.google.android.gms.internal.play_billing.V.m("BillingClient", "Service disconnected.");
            return W.f18540j;
        }
        if (!this.f18594q) {
            com.google.android.gms.internal.play_billing.V.m("BillingClient", "Current client doesn't support showing in-app messages.");
            return W.f18549s;
        }
        View viewFindViewById = activity.findViewById(R.id.content);
        IBinder windowToken = viewFindViewById.getWindowToken();
        Rect rect = new Rect();
        viewFindViewById.getGlobalVisibleRect(rect);
        final Bundle bundle = new Bundle();
        androidx.core.app.g.a(bundle, "KEY_WINDOW_TOKEN", windowToken);
        bundle.putInt("KEY_DIMEN_LEFT", rect.left);
        bundle.putInt("KEY_DIMEN_TOP", rect.top);
        bundle.putInt("KEY_DIMEN_RIGHT", rect.right);
        bundle.putInt("KEY_DIMEN_BOTTOM", rect.bottom);
        bundle.putString("playBillingLibraryVersion", this.f18580c);
        String str = this.f18581d;
        if (str != null) {
            bundle.putString("playBillingLibraryWrapperVersion", str);
        }
        bundle.putIntegerArrayList("KEY_CATEGORY_IDS", c1333f.b());
        Handler handler = this.f18582e;
        final ResultReceiverC1351y resultReceiverC1351y = new ResultReceiverC1351y(this, handler, interfaceC2221i);
        o(new Callable() { // from class: com.android.billingclient.api.u
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1329b.R0(this.f18749a, bundle, activity, resultReceiverC1351y);
                return null;
            }
        }, HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS, null, handler, n());
        return W.f18539i;
    }

    @Override // com.android.billingclient.api.AbstractC1328a
    public void l(InterfaceC2216d interfaceC2216d) {
        M(interfaceC2216d, 0);
    }

    final synchronized ExecutorService n() {
        try {
            if (this.f18575H == null) {
                this.f18575H = Executors.newFixedThreadPool(com.google.android.gms.internal.play_billing.V.f21652a, new ThreadFactoryC1349w(this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f18575H;
    }

    C1329b(String str, C1334g c1334g, Context context, p167m2.B b10, V v10, ExecutorService executorService, AbstractC1328a.C0337a c0337a) {
        this.f18578a = new Object();
        this.f18579b = 0;
        this.f18582e = new Handler(Looper.getMainLooper());
        this.f18590m = 0;
        Long lValueOf = Long.valueOf(new Random().nextLong());
        this.f18576I = lValueOf;
        this.f18577J = AbstractC1698s.a();
        this.f18580c = BuildConfig.BILLING_CLIENT_VERSION;
        String strO0 = o0();
        this.f18581d = strO0;
        this.f18584g = context.getApplicationContext();
        C1628d3 c1628d3M = C1638f3.M();
        c1628d3M.v(BuildConfig.BILLING_CLIENT_VERSION);
        if (strO0 != null) {
            c1628d3M.w(strO0);
        }
        c1628d3M.t(this.f18584g.getPackageName());
        c1628d3M.q(lValueOf.longValue());
        c1628d3M.u(c0337a.f18566f);
        c1628d3M.n(Build.VERSION.SDK_INT);
        c1628d3M.s(772604006L);
        try {
            c1628d3M.o(this.f18584g.getPackageManager().getPackageInfo(this.f18584g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Error getting app version code.", th);
        }
        this.f18585h = new X(this.f18584g, (C1638f3) c1628d3M.j());
        com.google.android.gms.internal.play_billing.V.m("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f18583f = new e0(this.f18584g, null, null, null, null, this.f18585h);
        this.f18571D = c1334g;
        this.f18584g.getPackageName();
        this.f18572E = c0337a.f18566f;
    }

    C1329b(String str, C1334g c1334g, Context context, p167m2.m mVar, p167m2.s sVar, V v10, ExecutorService executorService, AbstractC1328a.C0337a c0337a) {
        this.f18578a = new Object();
        this.f18579b = 0;
        this.f18582e = new Handler(Looper.getMainLooper());
        this.f18590m = 0;
        this.f18576I = Long.valueOf(new Random().nextLong());
        this.f18577J = AbstractC1698s.a();
        this.f18580c = BuildConfig.BILLING_CLIENT_VERSION;
        this.f18581d = o0();
        m(context, mVar, c1334g, null, BuildConfig.BILLING_CLIENT_VERSION, null, c0337a);
    }
}
