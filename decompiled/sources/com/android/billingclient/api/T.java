package com.android.billingclient.api;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.android.billingclient.api.C1332e;
import com.google.android.gms.internal.play_billing.B0;
import com.google.android.gms.internal.play_billing.G0;
import com.google.android.gms.internal.play_billing.InterfaceC1674n;
import com.google.android.gms.internal.play_billing.J2;
import com.google.android.gms.internal.play_billing.O2;
import com.google.android.gms.internal.play_billing.O3;
import com.google.android.gms.internal.play_billing.Q3;
import com.google.android.gms.internal.play_billing.R2;
import com.google.android.gms.internal.play_billing.T3;
import com.google.android.gms.internal.play_billing.Y2;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p167m2.C2213a;
import p167m2.C2218f;
import p167m2.InterfaceC2214b;
import p167m2.InterfaceC2216d;
import p167m2.InterfaceC2219g;
import p167m2.InterfaceC2223k;

/* JADX INFO: loaded from: classes.dex */
final class T extends C1329b {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final Context f18518K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private volatile int f18519L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private volatile InterfaceC1674n f18520M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private volatile S f18521N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private volatile ScheduledExecutorService f18522O;

    T(String str, Context context, V v10, ExecutorService executorService, AbstractC1328a.C0337a c0337a) {
        super(null, context, null, null, c0337a);
        this.f18519L = 0;
        this.f18518K = context;
    }

    private final synchronized void W0() {
        c1(27);
        try {
            try {
                p167m2.w wVar = null;
                if (this.f18521N != null && this.f18520M != null) {
                    com.google.android.gms.internal.play_billing.V.l("BillingClientTesting", "Unbinding from Billing Override Service.");
                    this.f18518K.unbindService(this.f18521N);
                    this.f18521N = new S(this, wVar);
                }
                this.f18520M = null;
                if (this.f18522O != null) {
                    this.f18522O.shutdownNow();
                    this.f18522O = null;
                }
            } catch (RuntimeException e10) {
                com.google.android.gms.internal.play_billing.V.n("BillingClientTesting", "There was an exception while ending Billing Override Service connection!", e10);
            }
            this.f18519L = 3;
        } catch (Throwable th) {
            this.f18519L = 3;
            throw th;
        }
    }

    private final synchronized void X0() {
        if (m1()) {
            com.google.android.gms.internal.play_billing.V.l("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
            c1(26);
            return;
        }
        if (this.f18519L == 1) {
            com.google.android.gms.internal.play_billing.V.m("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
            return;
        }
        if (this.f18519L == 3) {
            com.google.android.gms.internal.play_billing.V.m("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
            b1(R2.BILLING_CLIENT_CLOSED, 26, W.a(-1, "Billing Override Service connection is disconnected."));
            return;
        }
        this.f18519L = 1;
        com.google.android.gms.internal.play_billing.V.l("BillingClientTesting", "Starting Billing Override Service setup.");
        this.f18521N = new S(this, null);
        Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
        intent.setPackage("com.google.android.apps.play.billingtestcompanion");
        Context context = this.f18518K;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        R2 r10 = R2.REASON_UNSPECIFIED;
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            r10 = R2.INTENT_SERVICE_NOT_FOUND;
        } else {
            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
            if (serviceInfo != null) {
                String str = serviceInfo.packageName;
                String str2 = serviceInfo.name;
                if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                    r10 = R2.BILLING_SERVICE_BLOCKED;
                    com.google.android.gms.internal.play_billing.V.m("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                } else {
                    ComponentName componentName = new ComponentName(str, str2);
                    Intent intent2 = new Intent(intent);
                    intent2.setComponent(componentName);
                    if (context.bindService(intent2, this.f18521N, 1)) {
                        com.google.android.gms.internal.play_billing.V.l("BillingClientTesting", "Billing Override Service was bonded successfully.");
                        return;
                    } else {
                        r10 = R2.BILLING_SERVICE_BLOCKED;
                        com.google.android.gms.internal.play_billing.V.m("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                    }
                }
            }
        }
        this.f18519L = 0;
        com.google.android.gms.internal.play_billing.V.l("BillingClientTesting", "Billing Override Service unavailable on device.");
        b1(r10, 26, W.a(2, "Billing Override Service unavailable on device."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Y0(int i10) {
        return i10 > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C1332e Z0(int i10, int i11) {
        C1332e c1332eA = W.a(i11, "Billing override value was set by a license tester.");
        b1(R2.LICENSE_TESTER_BILLING_OVERRIDE, i10, c1332eA);
        return c1332eA;
    }

    private final G0 a1(final int i10) {
        if (m1()) {
            return T3.a(new Q3() { // from class: com.android.billingclient.api.L
                @Override // com.google.android.gms.internal.play_billing.Q3
                public final Object a(O3 o10) {
                    return T.o1(this.f18488a, i10, o10);
                }
            });
        }
        com.google.android.gms.internal.play_billing.V.m("BillingClientTesting", "Billing Override Service is not ready.");
        b1(R2.BILLING_OVERRIDE_SERVICE_CONNECTION_NOT_READY, 28, W.a(-1, "Billing Override Service connection is disconnected."));
        return B0.a(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b1(R2 r10, int i10, C1332e c1332e) {
        int i11 = U.f18523a;
        J2 j2B = U.b(r10, i10, c1332e, null, Y2.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(j2B, "ApiFailure should not be null");
        G0().b(j2B);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c1(int i10) {
        int i11 = U.f18523a;
        O2 o2C = U.c(i10, Y2.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(o2C, "ApiSuccess should not be null");
        G0().i(o2C);
    }

    private final void d1(int i10, L.a aVar, Runnable runnable) {
        B0.c(B0.b(a1(i10), 28500L, TimeUnit.MILLISECONDS, s1()), new P(this, i10, aVar, runnable), n());
    }

    public static /* synthetic */ Object o1(T t10, int i10, O3 o10) {
        String str;
        try {
            if (t10.f18520M == null) {
                throw null;
            }
            InterfaceC1674n interfaceC1674n = t10.f18520M;
            String packageName = t10.f18518K.getPackageName();
            if (i10 == 2) {
                str = "LAUNCH_BILLING_FLOW";
            } else if (i10 == 3) {
                str = "ACKNOWLEDGE_PURCHASE";
            } else if (i10 == 4) {
                str = "CONSUME_ASYNC";
            } else if (i10 != 5) {
                str = i10 != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION";
            } else {
                str = "IS_FEATURE_SUPPORTED";
            }
            interfaceC1674n.H(packageName, str, new Q(o10));
            return "billingOverrideService.getBillingOverride";
        } catch (Exception e10) {
            t10.b1(R2.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, W.f18530F);
            com.google.android.gms.internal.play_billing.V.n("BillingClientTesting", "An error occurred while retrieving billing override.", e10);
            o10.b(0);
            return "billingOverrideService.getBillingOverride";
        }
    }

    private final int r1(G0 g10) {
        try {
            return ((Integer) g10.get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e10) {
            b1(R2.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT, 28, W.f18530F);
            com.google.android.gms.internal.play_billing.V.n("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e10);
            return 0;
        } catch (Exception e11) {
            if (e11 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            b1(R2.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, W.f18530F);
            com.google.android.gms.internal.play_billing.V.n("BillingClientTesting", "An error occurred while retrieving billing override.", e11);
            return 0;
        }
    }

    private final synchronized ScheduledExecutorService s1() {
        try {
            if (this.f18522O == null) {
                this.f18522O = Executors.newSingleThreadScheduledExecutor();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f18522O;
    }

    @Override // com.android.billingclient.api.C1329b, com.android.billingclient.api.AbstractC1328a
    public final void a(final C2213a c2213a, final InterfaceC2214b interfaceC2214b) {
        Objects.requireNonNull(interfaceC2214b);
        d1(3, new L.a() { // from class: m2.v
            @Override // L.a
            public final void accept(Object obj) {
                interfaceC2214b.a((C1332e) obj);
            }
        }, new Runnable() { // from class: com.android.billingclient.api.M
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.b*/.a(c2213a, interfaceC2214b);
            }
        });
    }

    @Override // com.android.billingclient.api.C1329b, com.android.billingclient.api.AbstractC1328a
    public final void b(final C2218f c2218f, final InterfaceC2219g interfaceC2219g) {
        d1(4, new L.a() { // from class: m2.u
            @Override // L.a
            public final void accept(Object obj) {
                interfaceC2219g.a((C1332e) obj, c2218f.a());
            }
        }, new Runnable() { // from class: com.android.billingclient.api.K
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.b*/.b(c2218f, interfaceC2219g);
            }
        });
    }

    @Override // com.android.billingclient.api.C1329b, com.android.billingclient.api.AbstractC1328a
    public final void c() {
        W0();
        super.c();
    }

    @Override // com.android.billingclient.api.C1329b, com.android.billingclient.api.AbstractC1328a
    public final C1332e g(final Activity activity, final C1331d c1331d) {
        L.a aVar = new L.a() { // from class: com.android.billingclient.api.N
            @Override // L.a
            public final void accept(Object obj) {
                super/*com.android.billingclient.api.b*/.J0((C1332e) obj);
            }
        };
        Callable callable = new Callable() { // from class: com.android.billingclient.api.O
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return super/*com.android.billingclient.api.b*/.g(activity, c1331d);
            }
        };
        int iR1 = r1(a1(2));
        if (Y0(iR1)) {
            C1332e c1332eZ0 = Z0(2, iR1);
            aVar.accept(c1332eZ0);
            return c1332eZ0;
        }
        try {
            return (C1332e) callable.call();
        } catch (Exception e10) {
            R2 r10 = R2.BILLING_OVERRIDE_SERVICE_FALLBACK_ERROR;
            C1332e c1332e = W.f18538h;
            b1(r10, 2, c1332e);
            com.google.android.gms.internal.play_billing.V.n("BillingClientTesting", "An internal error occurred.", e10);
            return c1332e;
        }
    }

    @Override // com.android.billingclient.api.C1329b, com.android.billingclient.api.AbstractC1328a
    public final void i(final C1336i c1336i, final InterfaceC2223k interfaceC2223k) {
        d1(7, new L.a() { // from class: com.android.billingclient.api.I
            @Override // L.a
            public final void accept(Object obj) {
                C1337j c1337j = new C1337j(new ArrayList(), new ArrayList());
                interfaceC2223k.a((C1332e) obj, c1337j);
            }
        }, new Runnable() { // from class: com.android.billingclient.api.J
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.b*/.i(c1336i, interfaceC2223k);
            }
        });
    }

    @Override // com.android.billingclient.api.C1329b, com.android.billingclient.api.AbstractC1328a
    public final void l(InterfaceC2216d interfaceC2216d) {
        X0();
        super.l(interfaceC2216d);
    }

    public final synchronized boolean m1() {
        return (this.f18519L != 2 || this.f18520M == null || this.f18521N == null) ? false : true;
    }

    T(String str, C1334g c1334g, Context context, p167m2.B b10, V v10, ExecutorService executorService, AbstractC1328a.C0337a c0337a) {
        super(null, c1334g, context, null, null, null, c0337a);
        this.f18519L = 0;
        this.f18518K = context;
    }

    T(String str, C1334g c1334g, Context context, p167m2.m mVar, p167m2.s sVar, V v10, ExecutorService executorService, AbstractC1328a.C0337a c0337a) {
        super(null, c1334g, context, mVar, null, null, null, c0337a);
        this.f18519L = 0;
        this.f18518K = context;
    }
}
