package com.revenuecat.purchases.google;

import com.android.billingclient.api.C1332e;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class BillingResultExtensionsKt {
    public static final boolean isSuccessful(C1332e c1332e) {
        q.g(c1332e, "<this>");
        return c1332e.c() == 0;
    }
}
