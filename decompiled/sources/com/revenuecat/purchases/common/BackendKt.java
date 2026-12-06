package com.revenuecat.purchases.common;

import com.revenuecat.purchases.models.PricingPhase;
import java.util.Map;
import kotlin.jvm.internal.q;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class BackendKt {
    public static final String ATTRIBUTES_ERROR_RESPONSE_KEY = "attributes_error_response";
    public static final String ATTRIBUTE_ERRORS_KEY = "attribute_errors";

    public static /* synthetic */ void CustomerCenterCallback$annotations() {
    }

    public static /* synthetic */ void OfferingsCallback$annotations() {
    }

    public static /* synthetic */ void ProductEntitlementCallback$annotations() {
    }

    public static final Map<String, Object> toMap(PricingPhase pricingPhase) {
        q.g(pricingPhase, "<this>");
        return L.k(w.a("billingPeriod", pricingPhase.getBillingPeriod().getIso8601()), w.a("billingCycleCount", pricingPhase.getBillingCycleCount()), w.a("recurrenceMode", pricingPhase.getRecurrenceMode().getIdentifier()), w.a("formattedPrice", pricingPhase.getPrice().getFormatted()), w.a("priceAmountMicros", Long.valueOf(pricingPhase.getPrice().getAmountMicros())), w.a("priceCurrencyCode", pricingPhase.getPrice().getCurrencyCode()));
    }
}
