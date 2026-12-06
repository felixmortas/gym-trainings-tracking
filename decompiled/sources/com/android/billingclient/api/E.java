package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.A3;
import com.google.android.gms.internal.play_billing.AbstractBinderC1629e;
import com.google.android.gms.internal.play_billing.C3;
import com.google.android.gms.internal.play_billing.G3;
import com.google.android.gms.internal.play_billing.H2;
import com.google.android.gms.internal.play_billing.H3;
import com.google.android.gms.internal.play_billing.InterfaceC1634f;
import com.google.android.gms.internal.play_billing.J2;
import com.google.android.gms.internal.play_billing.J3;
import com.google.android.gms.internal.play_billing.L2;
import com.google.android.gms.internal.play_billing.O2;
import com.google.android.gms.internal.play_billing.P2;
import com.google.android.gms.internal.play_billing.R2;
import com.google.android.gms.internal.play_billing.T2;
import com.google.android.gms.internal.play_billing.W2;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import p167m2.InterfaceC2216d;

/* JADX INFO: loaded from: classes.dex */
final class E implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2216d f18467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.C f18468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.C f18469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f18470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ C1329b f18471e;

    /* synthetic */ E(C1329b c1329b, InterfaceC2216d interfaceC2216d, int i10, p167m2.t tVar) {
        Objects.requireNonNull(c1329b);
        this.f18471e = c1329b;
        this.f18468b = com.google.android.gms.internal.play_billing.C.c(c1329b.f18577J);
        this.f18469c = com.google.android.gms.internal.play_billing.C.c(c1329b.f18577J);
        this.f18467a = interfaceC2216d;
        this.f18470d = i10;
    }

    public static /* synthetic */ Object a(E e10) {
        Bundle bundle;
        InterfaceC1634f interfaceC1634f;
        R2 r10;
        C1329b c1329b = e10.f18471e;
        synchronized (c1329b.f18578a) {
            try {
                if (c1329b.f18579b != 3) {
                    boolean z10 = c1329b.f18579b == 1;
                    if (TextUtils.isEmpty(null)) {
                        bundle = null;
                    } else {
                        bundle = new Bundle();
                        bundle.putString("accountName", null);
                        com.google.android.gms.internal.play_billing.V.c(bundle, c1329b.f18580c, c1329b.f18581d, c1329b.f18576I.longValue());
                    }
                    R2 r11 = R2.REASON_UNSPECIFIED;
                    synchronized (c1329b.f18578a) {
                        interfaceC1634f = c1329b.f18586i;
                    }
                    if (interfaceC1634f == null) {
                        C1329b c1329b2 = e10.f18471e;
                        c1329b2.K(0);
                        int i10 = e10.f18470d;
                        R2 r12 = R2.SERVICE_RESET_TO_NULL;
                        C1332e c1332e = W.f18540j;
                        c1329b2.J(r12, c1332e, i10);
                        e10.g(c1332e);
                    } else {
                        C1329b c1329b3 = e10.f18471e;
                        String packageName = c1329b3.f18584g.getPackageName();
                        int iK = 3;
                        int i11 = 25;
                        while (true) {
                            if (i11 < 3) {
                                i11 = 0;
                                break;
                            }
                            if (bundle == null) {
                                try {
                                    iK = interfaceC1634f.K(i11, packageName, "subs");
                                } catch (Exception e11) {
                                    com.google.android.gms.internal.play_billing.V.n("BillingClient", "Exception while checking if billing is supported; try to reconnect", e11);
                                    if (e11 instanceof DeadObjectException) {
                                        r10 = R2.IS_BILLING_SUPPORTED_DEAD_OBJECT_EXCEPTION;
                                    } else if (e11 instanceof RemoteException) {
                                        r10 = R2.IS_BILLING_SUPPORTED_REMOTE_EXCEPTION;
                                    } else {
                                        r10 = e11 instanceof SecurityException ? R2.IS_BILLING_SUPPORTED_SECURITY_EXCEPTION : R2.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION;
                                    }
                                    String strA = r10.equals(R2.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION) ? U.a(e11) : null;
                                    e10.f18471e.K(0);
                                    e10.f(C1329b.I0(e11), r10, strA, z10);
                                    e10.g(C1329b.I0(e11));
                                }
                            } else {
                                iK = interfaceC1634f.a0(i11, packageName, "subs", bundle);
                            }
                            if (iK == 0) {
                                com.google.android.gms.internal.play_billing.V.l("BillingClient", "highestLevelSupportedForSubs: " + i11);
                                break;
                            }
                            i11--;
                        }
                        c1329b3.f18589l = i11 >= 5;
                        c1329b3.f18588k = i11 >= 3;
                        if (i11 < 3) {
                            r11 = R2.SUBSCRIPTIONS_NOT_SUPPORTED;
                            com.google.android.gms.internal.play_billing.V.l("BillingClient", "In-app billing API does not support subscription on this device.");
                        }
                        for (int i12 = 25; i12 >= 3; i12--) {
                            iK = bundle == null ? interfaceC1634f.K(i12, packageName, "inapp") : interfaceC1634f.a0(i12, packageName, "inapp", bundle);
                            if (iK == 0) {
                                c1329b3.f18590m = i12;
                                com.google.android.gms.internal.play_billing.V.l("BillingClient", "mHighestLevelSupportedForInApp: " + c1329b3.f18590m);
                                break;
                            }
                        }
                        C1329b.U(c1329b3, c1329b3.f18590m);
                        if (c1329b3.f18590m < 3) {
                            r11 = R2.ONE_TIME_PRODUCT_NOT_SUPPORTED;
                            com.google.android.gms.internal.play_billing.V.m("BillingClient", "In-app billing API version 3 is not supported on this device.");
                        }
                        C1329b.W(c1329b3, iK);
                        if (iK != 0) {
                            C1332e c1332e2 = W.f18532b;
                            e10.f(c1332e2, r11, null, z10);
                            e10.g(c1332e2);
                        } else {
                            try {
                                Long lE = e10.e(z10);
                                if (z10) {
                                    L2 l2I = O2.I();
                                    l2I.r(6);
                                    H3 h3G = J3.G();
                                    int i13 = e10.f18470d;
                                    h3G.n(i13 > 0);
                                    h3G.o(i13);
                                    if (lE != null) {
                                        h3G.p(lE.longValue());
                                    }
                                    C1329b c1329b4 = e10.f18471e;
                                    l2I.q(h3G);
                                    c1329b4.I((O2) l2I.j());
                                } else {
                                    A3 a3E = C3.E();
                                    P2 p2H = T2.H();
                                    p2H.r(0);
                                    a3E.n(p2H);
                                    if (lE != null) {
                                        a3E.o(lE.longValue());
                                    }
                                    e10.f18471e.f18585h.g((C3) a3E.j());
                                }
                            } catch (Throwable th) {
                                com.google.android.gms.internal.play_billing.V.n("BillingClient", "Unable to log.", th);
                            }
                            e10.g(W.f18539i);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return null;
    }

    public static /* synthetic */ void b(E e10) {
        C1329b c1329b = e10.f18471e;
        c1329b.K(0);
        R2 r10 = R2.EXECUTE_ASYNC_TIMEOUT;
        C1332e c1332e = W.f18541k;
        c1329b.J(r10, c1332e, e10.f18470d);
        e10.g(c1332e);
    }

    private final Long e(boolean z10) {
        if (z10) {
            com.google.android.gms.internal.play_billing.C c10 = this.f18468b;
            if (!c10.g()) {
                return null;
            }
            c10.f();
            return Long.valueOf(c10.a(TimeUnit.MILLISECONDS));
        }
        com.google.android.gms.internal.play_billing.C c11 = this.f18469c;
        if (!c11.g()) {
            return null;
        }
        c11.f();
        return Long.valueOf(c11.a(TimeUnit.MILLISECONDS));
    }

    private final void f(C1332e c1332e, R2 r10, String str, boolean z10) {
        try {
            P2 p2H = T2.H();
            p2H.r(c1332e.c());
            p2H.o(c1332e.a());
            p2H.q(r10);
            if (str != null) {
                p2H.n(str);
            }
            Long lE = e(z10);
            if (!z10) {
                A3 a3E = C3.E();
                a3E.n(p2H);
                if (lE != null) {
                    a3E.o(lE.longValue());
                }
                this.f18471e.f18585h.g((C3) a3E.j());
                return;
            }
            H3 h3G = J3.G();
            int i10 = this.f18470d;
            h3G.n(i10 > 0);
            h3G.o(i10);
            if (lE != null) {
                h3G.p(lE.longValue());
            }
            C1329b c1329b = this.f18471e;
            H2 h2K = J2.K();
            h2K.o(p2H);
            h2K.s(6);
            h2K.r(h3G);
            c1329b.G((J2) h2K.j());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Unable to log.", th);
        }
    }

    private final void g(C1332e c1332e) {
        C1329b c1329b = this.f18471e;
        synchronized (c1329b.f18578a) {
            try {
                if (c1329b.f18579b == 3) {
                    return;
                }
                try {
                    this.f18467a.onBillingSetupFinished(c1332e);
                } catch (Throwable th) {
                    com.google.android.gms.internal.play_billing.V.n("BillingClient", "Exception while calling onBillingSetupFinished.", th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c() {
        com.google.android.gms.internal.play_billing.C c10 = this.f18468b;
        c10.d();
        c10.e();
    }

    final boolean d() {
        return this.f18470d > 0;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.V.m("BillingClient", "Billing service died.");
        try {
            C1329b c1329b = this.f18471e;
            if (C1329b.a0(c1329b)) {
                V v10 = c1329b.f18585h;
                H2 h2K = J2.K();
                h2K.s(6);
                P2 p2H = T2.H();
                p2H.q(R2.BINDING_DIED);
                h2K.o(p2H);
                H3 h3G = J3.G();
                int i10 = this.f18470d;
                h3G.n(i10 > 0);
                h3G.o(i10);
                h2K.r(h3G);
                v10.b((J2) h2K.j());
            } else {
                c1329b.f18585h.e(W2.D());
            }
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Unable to log.", th);
        }
        C1329b c1329b2 = this.f18471e;
        synchronized (c1329b2.f18578a) {
            if (c1329b2.f18579b != 3 && c1329b2.f18579b != 0) {
                c1329b2.K(0);
                c1329b2.N();
                try {
                    this.f18467a.onBillingServiceDisconnected();
                } catch (Throwable th2) {
                    com.google.android.gms.internal.play_billing.V.n("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.internal.play_billing.V.l("BillingClient", "Billing service connected.");
        C1329b c1329b = this.f18471e;
        synchronized (c1329b.f18578a) {
            try {
                if (c1329b.f18579b == 3) {
                    return;
                }
                c1329b.f18586i = AbstractBinderC1629e.b(iBinder);
                if (C1329b.o(new Callable() { // from class: com.android.billingclient.api.C
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        E.a(this.f18465a);
                        return null;
                    }
                }, 30000L, new Runnable() { // from class: com.android.billingclient.api.D
                    @Override // java.lang.Runnable
                    public final void run() {
                        E.b(this.f18466a);
                    }
                }, c1329b.f0(), c1329b.n()) == null) {
                    int i10 = this.f18470d;
                    C1332e c1332eI0 = c1329b.i0();
                    c1329b.J(R2.MISSING_RESULT_FROM_EXECUTE_ASYNC, c1332eI0, i10);
                    g(c1332eI0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.V.m("BillingClient", "Billing service disconnected.");
        try {
            C1329b c1329b = this.f18471e;
            if (C1329b.a0(c1329b)) {
                V v10 = c1329b.f18585h;
                H2 h2K = J2.K();
                h2K.s(6);
                P2 p2H = T2.H();
                p2H.q(R2.SERVICE_DISCONNECTED);
                h2K.o(p2H);
                H3 h3G = J3.G();
                int i10 = this.f18470d;
                h3G.n(i10 > 0);
                h3G.o(i10);
                h2K.r(h3G);
                v10.b((J2) h2K.j());
            } else {
                c1329b.f18585h.j(G3.D());
            }
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingClient", "Unable to log.", th);
        }
        com.google.android.gms.internal.play_billing.C c10 = this.f18469c;
        c10.d();
        c10.e();
        C1329b c1329b2 = this.f18471e;
        synchronized (c1329b2.f18578a) {
            try {
                if (c1329b2.f18579b == 3) {
                    return;
                }
                c1329b2.K(0);
                try {
                    this.f18467a.onBillingServiceDisconnected();
                } catch (Throwable th2) {
                    com.google.android.gms.internal.play_billing.V.n("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
