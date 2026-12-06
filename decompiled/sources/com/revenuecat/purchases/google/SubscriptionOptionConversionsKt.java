package com.revenuecat.purchases.google;

import com.android.billingclient.api.C1335h;
import com.revenuecat.purchases.models.GoogleInstallmentsInfo;
import com.revenuecat.purchases.models.GoogleSubscriptionOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class SubscriptionOptionConversionsKt {
    private static final GoogleInstallmentsInfo getInstallmentsInfo(C1335h.a aVar) {
        return new GoogleInstallmentsInfo(aVar.a(), aVar.b());
    }

    public static final String getSubscriptionBillingPeriod(C1335h.e eVar) {
        q.g(eVar, "<this>");
        List listA = eVar.f().a();
        q.f(listA, "this.pricingPhases.pricingPhaseList");
        C1335h.c cVar = (C1335h.c) AbstractC2399p.n0(listA);
        if (cVar != null) {
            return cVar.b();
        }
        return null;
    }

    public static final boolean isBasePlan(C1335h.e eVar) {
        q.g(eVar, "<this>");
        return eVar.f().a().size() == 1;
    }

    public static final GoogleSubscriptionOption toSubscriptionOption(C1335h.e eVar, String productId, C1335h productDetails) {
        q.g(eVar, "<this>");
        q.g(productId, "productId");
        q.g(productDetails, "productDetails");
        List<C1335h.c> listA = eVar.f().a();
        q.f(listA, "pricingPhases.pricingPhaseList");
        ArrayList arrayList = new ArrayList(AbstractC2399p.u(listA, 10));
        for (C1335h.c it : listA) {
            q.f(it, "it");
            arrayList.add(PricingPhaseConversionsKt.toRevenueCatPricingPhase(it));
        }
        String basePlanId = eVar.a();
        q.f(basePlanId, "basePlanId");
        String strC = eVar.c();
        List offerTags = eVar.d();
        q.f(offerTags, "offerTags");
        String offerToken = eVar.e();
        q.f(offerToken, "offerToken");
        C1335h.a aVarB = eVar.b();
        return new GoogleSubscriptionOption(productId, basePlanId, strC, arrayList, offerTags, productDetails, offerToken, null, aVarB != null ? getInstallmentsInfo(aVarB) : null);
    }
}
