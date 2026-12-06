package com.revenuecat.purchases;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class WebPurchaseRedemption {
    private final String redemptionToken;

    public WebPurchaseRedemption(String redemptionToken) {
        q.g(redemptionToken, "redemptionToken");
        this.redemptionToken = redemptionToken;
    }

    public final String getRedemptionToken$purchases_defaultsBc8Release() {
        return this.redemptionToken;
    }
}
