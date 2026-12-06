package com.revenuecat.purchases;

import android.content.Intent;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class IntentExtensionsKt {
    public static final /* synthetic */ WebPurchaseRedemption asWebPurchaseRedemption(Intent intent) {
        q.g(intent, "<this>");
        return Purchases.Companion.parseAsWebPurchaseRedemption(intent);
    }
}
