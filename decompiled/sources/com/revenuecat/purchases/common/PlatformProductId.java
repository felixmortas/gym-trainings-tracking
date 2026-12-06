package com.revenuecat.purchases.common;

import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import java.util.Map;
import kotlin.jvm.internal.q;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
class PlatformProductId {
    private final String productId;

    public PlatformProductId(String productId) {
        q.g(productId, "productId");
        this.productId = productId;
    }

    public Map<String, String> getAsMap() {
        return L.f(w.a(DiagnosticsTracker.PRODUCT_ID_KEY, getProductId()));
    }

    public String getProductId() {
        return this.productId;
    }
}
