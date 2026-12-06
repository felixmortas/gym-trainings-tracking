package com.android.billingclient.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.internal.play_billing.C1731z1;
import com.google.android.gms.internal.play_billing.J2;
import com.google.android.gms.internal.play_billing.R2;
import com.google.android.gms.internal.play_billing.Y2;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class d0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f18631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f18632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ e0 f18633c;

    d0(e0 e0Var, boolean z10) {
        Objects.requireNonNull(e0Var);
        this.f18633c = e0Var;
        this.f18632b = z10;
    }

    private final void d(Bundle bundle, C1332e c1332e, int i10, Y2 y10, long j10, boolean z10) {
        try {
            if (bundle.getByteArray("FAILURE_LOGGING_PAYLOAD") != null) {
                this.f18633c.f18642c.c(J2.C(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD"), C1731z1.a()), j10, z10);
            } else {
                this.f18633c.f18642c.c(U.b(R2.BILLING_RESULT_RECEIVED_FROM_PHONESKY, i10, c1332e, null, y10), j10, z10);
            }
        } catch (Throwable unused) {
            com.google.android.gms.internal.play_billing.V.m("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    public final synchronized void a(Context context, IntentFilter intentFilter) {
        try {
            if (this.f18631a) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.f18632b ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.f18631a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(Context context, IntentFilter intentFilter, String str) {
        d0 d0Var;
        try {
            try {
                if (this.f18631a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    d0Var = this;
                    context.registerReceiver(d0Var, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.f18632b ? 4 : 2);
                } else {
                    d0Var = this;
                    context.registerReceiver(this, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                d0Var.f18631a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized void c(Context context) {
        if (!this.f18631a) {
            com.google.android.gms.internal.play_billing.V.m("BillingBroadcastManager", "Receiver is not registered.");
        } else {
            context.unregisterReceiver(this);
            this.f18631a = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        byte b10;
        Y2 y10;
        int i10;
        C1332e c1332eG;
        int iIntValue;
        String action = intent.getAction();
        int iHashCode = action.hashCode();
        if (iHashCode != -1484087650) {
            if (iHashCode != -337612916) {
                if (iHashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                    b10 = 2;
                } else {
                    b10 = -1;
                }
            } else if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                b10 = 1;
            } else {
                b10 = -1;
            }
        } else if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
            b10 = 0;
        } else {
            b10 = -1;
        }
        if (b10 == 0) {
            y10 = Y2.PURCHASES_UPDATED_ACTION;
        } else if (b10 != 1) {
            y10 = b10 != 2 ? Y2.BROADCAST_ACTION_UNSPECIFIED : Y2.ALTERNATIVE_BILLING_ACTION;
        } else {
            y10 = Y2.LOCAL_PURCHASES_UPDATED_ACTION;
        }
        Y2 y11 = y10;
        Y2 y12 = Y2.LOCAL_PURCHASES_UPDATED_ACTION;
        if (y11.equals(y12) || y11.equals(Y2.ALTERNATIVE_BILLING_ACTION)) {
            i10 = 2;
        } else {
            i10 = y11.equals(Y2.PURCHASES_UPDATED_ACTION) ? 32 : 1;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            com.google.android.gms.internal.play_billing.V.m("BillingBroadcastManager", "Bundle is null.");
            e0 e0Var = this.f18633c;
            V v10 = e0Var.f18642c;
            R2 r10 = R2.NULL_BUNDLE_IN_BROADCAST_RECEIVER;
            C1332e c1332e = W.f18538h;
            v10.b(U.b(r10, i10, c1332e, null, y11));
            if (e0Var.f18641b != null) {
                e0Var.f18641b.onPurchasesUpdated(c1332e, null);
            }
        } else {
            if (i10 == 2) {
                int i11 = com.google.android.gms.internal.play_billing.V.f21652a;
                C1332e.a aVarD = C1332e.d();
                aVarD.d(com.google.android.gms.internal.play_billing.V.b(intent.getExtras(), "BillingBroadcastManager"));
                Bundle extras2 = intent.getExtras();
                if (extras2 == null) {
                    com.google.android.gms.internal.play_billing.V.m("BillingBroadcastManager", "Unexpected null bundle received!");
                } else {
                    Object obj = extras2.get("SUB_RESPONSE_CODE");
                    if (obj == null) {
                        com.google.android.gms.internal.play_billing.V.l("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                    } else {
                        if (obj instanceof Integer) {
                            iIntValue = ((Integer) obj).intValue();
                        } else {
                            com.google.android.gms.internal.play_billing.V.m("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                        }
                        aVarD.c(iIntValue);
                        aVarD.b(com.google.android.gms.internal.play_billing.V.i(intent.getExtras(), "BillingBroadcastManager"));
                        c1332eG = aVarD.a();
                    }
                }
                iIntValue = 0;
                aVarD.c(iIntValue);
                aVarD.b(com.google.android.gms.internal.play_billing.V.i(intent.getExtras(), "BillingBroadcastManager"));
                c1332eG = aVarD.a();
            } else {
                c1332eG = com.google.android.gms.internal.play_billing.V.g(intent, "BillingBroadcastManager");
            }
            C1332e c1332e2 = c1332eG;
            long j10 = extras.getLong("billingClientTransactionId", 0L);
            boolean z10 = extras.getBoolean("wasServiceAutoReconnected", false);
            if (y11.equals(Y2.PURCHASES_UPDATED_ACTION) || y11.equals(y12)) {
                List listK = com.google.android.gms.internal.play_billing.V.k(extras);
                if (c1332e2.c() == 0) {
                    this.f18633c.f18642c.h(U.c(i10, y11), j10, z10);
                } else {
                    d(extras, c1332e2, i10, y11, j10, z10);
                }
                this.f18633c.f18641b.onPurchasesUpdated(c1332e2, listK);
                return;
            }
            if (y11.equals(Y2.ALTERNATIVE_BILLING_ACTION)) {
                if (c1332e2.c() != 0) {
                    d(extras, c1332e2, i10, y11, j10, z10);
                    this.f18633c.f18641b.onPurchasesUpdated(c1332e2, com.google.android.gms.internal.play_billing.N.n());
                    return;
                }
                e0 e0Var2 = this.f18633c;
                e0.a(e0Var2);
                e0.e(e0Var2);
                com.google.android.gms.internal.play_billing.V.m("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                e0 e0Var3 = this.f18633c;
                V v11 = e0Var3.f18642c;
                R2 r11 = R2.MISSING_USER_CHOICE_BILLING_LISTENER;
                C1332e c1332e3 = W.f18538h;
                v11.c(U.b(r11, i10, c1332e3, null, y11), j10, z10);
                e0Var3.f18641b.onPurchasesUpdated(c1332e3, com.google.android.gms.internal.play_billing.N.n());
            }
        }
    }
}
