package com.revenuecat.purchases.hybridcommon.mappers;

import com.revenuecat.purchases.EntitlementInfo;
import com.revenuecat.purchases.common.responses.ProductResponseJsonKeys;
import io.sentry.protocol.ViewHierarchyNode;
import java.util.Date;
import java.util.Map;
import kotlin.jvm.internal.q;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class EntitlementInfoMapperKt {
    public static final Map<String, Object> map(EntitlementInfo entitlementInfo) {
        q.g(entitlementInfo, "<this>");
        p293vb.q qVarA = w.a(ViewHierarchyNode.JsonKeys.IDENTIFIER, entitlementInfo.getIdentifier());
        p293vb.q qVarA2 = w.a("isActive", Boolean.valueOf(entitlementInfo.isActive()));
        p293vb.q qVarA3 = w.a("willRenew", Boolean.valueOf(entitlementInfo.getWillRenew()));
        p293vb.q qVarA4 = w.a("periodType", entitlementInfo.getPeriodType().name());
        p293vb.q qVarA5 = w.a("latestPurchaseDateMillis", Long.valueOf(MappersHelpersKt.toMillis(entitlementInfo.getLatestPurchaseDate())));
        p293vb.q qVarA6 = w.a("latestPurchaseDate", MappersHelpersKt.toIso8601(entitlementInfo.getLatestPurchaseDate()));
        p293vb.q qVarA7 = w.a("originalPurchaseDateMillis", Long.valueOf(MappersHelpersKt.toMillis(entitlementInfo.getOriginalPurchaseDate())));
        p293vb.q qVarA8 = w.a("originalPurchaseDate", MappersHelpersKt.toIso8601(entitlementInfo.getOriginalPurchaseDate()));
        Date expirationDate = entitlementInfo.getExpirationDate();
        p293vb.q qVarA9 = w.a("expirationDateMillis", expirationDate != null ? Long.valueOf(MappersHelpersKt.toMillis(expirationDate)) : null);
        Date expirationDate2 = entitlementInfo.getExpirationDate();
        p293vb.q qVarA10 = w.a("expirationDate", expirationDate2 != null ? MappersHelpersKt.toIso8601(expirationDate2) : null);
        p293vb.q qVarA11 = w.a(ProductResponseJsonKeys.STORE, entitlementInfo.getStore().name());
        p293vb.q qVarA12 = w.a("productIdentifier", entitlementInfo.getProductIdentifier());
        p293vb.q qVarA13 = w.a("productPlanIdentifier", entitlementInfo.getProductPlanIdentifier());
        p293vb.q qVarA14 = w.a("isSandbox", Boolean.valueOf(entitlementInfo.isSandbox()));
        Date unsubscribeDetectedAt = entitlementInfo.getUnsubscribeDetectedAt();
        p293vb.q qVarA15 = w.a("unsubscribeDetectedAt", unsubscribeDetectedAt != null ? MappersHelpersKt.toIso8601(unsubscribeDetectedAt) : null);
        Date unsubscribeDetectedAt2 = entitlementInfo.getUnsubscribeDetectedAt();
        p293vb.q qVarA16 = w.a("unsubscribeDetectedAtMillis", unsubscribeDetectedAt2 != null ? Long.valueOf(MappersHelpersKt.toMillis(unsubscribeDetectedAt2)) : null);
        Date billingIssueDetectedAt = entitlementInfo.getBillingIssueDetectedAt();
        p293vb.q qVarA17 = w.a("billingIssueDetectedAt", billingIssueDetectedAt != null ? MappersHelpersKt.toIso8601(billingIssueDetectedAt) : null);
        Date billingIssueDetectedAt2 = entitlementInfo.getBillingIssueDetectedAt();
        return L.k(qVarA, qVarA2, qVarA3, qVarA4, qVarA5, qVarA6, qVarA7, qVarA8, qVarA9, qVarA10, qVarA11, qVarA12, qVarA13, qVarA14, qVarA15, qVarA16, qVarA17, w.a("billingIssueDetectedAtMillis", billingIssueDetectedAt2 != null ? Long.valueOf(MappersHelpersKt.toMillis(billingIssueDetectedAt2)) : null), w.a("ownershipType", entitlementInfo.getOwnershipType().name()), w.a("verification", entitlementInfo.getVerification().name()));
    }
}
