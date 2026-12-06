package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.H2;
import com.google.android.gms.internal.play_billing.J2;
import com.google.android.gms.internal.play_billing.L2;
import com.google.android.gms.internal.play_billing.O2;
import com.google.android.gms.internal.play_billing.P2;
import com.google.android.gms.internal.play_billing.R2;
import com.google.android.gms.internal.play_billing.T2;
import com.google.android.gms.internal.play_billing.Y2;
import com.revenuecat.purchases.common.Constants;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f18523a = 0;

    static {
        int i10 = V.f18524a;
    }

    public static String a(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String str = exc.getClass().getSimpleName() + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + com.google.android.gms.internal.play_billing.D.b(exc.getMessage());
            int i10 = com.google.android.gms.internal.play_billing.V.f21652a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static J2 b(R2 r10, int i10, C1332e c1332e, String str, Y2 y10) {
        try {
            P2 p2H = T2.H();
            p2H.r(c1332e.c());
            p2H.o(c1332e.a());
            if (c1332e.b() != 0) {
                p2H.p(c1332e.b());
            }
            if (r10 != null) {
                p2H.q(r10);
            }
            if (str != null) {
                p2H.n(str);
            }
            H2 h2K = J2.K();
            h2K.o(p2H);
            h2K.s(i10);
            if (!y10.equals(Y2.BROADCAST_ACTION_UNSPECIFIED)) {
                h2K.n(y10);
            }
            return (J2) h2K.j();
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.V.n("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static O2 c(int i10, Y2 y10) {
        try {
            L2 l2I = O2.I();
            l2I.r(i10);
            if (!y10.equals(Y2.BROADCAST_ACTION_UNSPECIFIED)) {
                l2I.n(y10);
            }
            return (O2) l2I.j();
        } catch (Exception e10) {
            com.google.android.gms.internal.play_billing.V.n("BillingLogger", "Unable to create logging payload", e10);
            return null;
        }
    }
}
