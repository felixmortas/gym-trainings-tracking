package com.revenuecat.purchases.common;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import com.revenuecat.purchases.PresentedOfferingContext;
import com.revenuecat.purchases.PresentedOfferingContextSerializer;
import com.revenuecat.purchases.ReplacementMode;
import com.revenuecat.purchases.ReplacementModeSerializer;
import com.revenuecat.purchases.models.Period;
import com.revenuecat.purchases.models.PeriodSerializer;
import com.revenuecat.purchases.models.Price;
import com.revenuecat.purchases.models.PricingPhase;
import com.revenuecat.purchases.models.PricingPhaseSerializer;
import com.revenuecat.purchases.models.StoreProduct;
import com.revenuecat.purchases.models.StoreTransaction;
import com.revenuecat.purchases.models.SubscriptionOption;
import com.revenuecat.purchases.models.SubscriptionOptions;
import ic.AbstractC2036a0;
import ic.C2043e;
import ic.C2057t;
import ic.K;
import ic.O;
import ic.k0;
import ic.o0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p097gc.e;
import p111hc.d;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class ReceiptInfo {
    private static final p069ec.b[] $childSerializers;
    public static final Companion Companion = new Companion(null);
    private final String currency;
    private final String duration;
    private final String formattedPrice;
    private final String marketplace;
    private final Period period;
    private final List<Map<String, String>> platformProductIds;
    private final PresentedOfferingContext presentedOfferingContext;
    private final Double price;
    private final List<PricingPhase> pricingPhases;
    private final List<String> productIDs;
    private final Long purchaseTime;
    private final ReplacementMode replacementMode;
    private final boolean sdkOriginated;
    private final String storeUserID;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ReceiptInfo from$default(Companion companion, StoreTransaction storeTransaction, StoreProduct storeProduct, Map map, boolean z10, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                z10 = false;
            }
            return companion.from(storeTransaction, storeProduct, map, z10);
        }

        public final ReceiptInfo from(StoreTransaction storeTransaction, StoreProduct storeProduct, Map<String, ? extends SubscriptionOption> map, boolean z10) {
            SubscriptionOption subscriptionOption;
            PlatformProductId platformProductId;
            Price price;
            Price price2;
            Price price3;
            SubscriptionOption subscriptionOption2;
            PlatformProductId platformProductId2;
            Map<String, String> asMap;
            SubscriptionOptions subscriptionOptions;
            SubscriptionOption next;
            q.g(storeTransaction, "storeTransaction");
            if (storeProduct == null || (subscriptionOptions = storeProduct.getSubscriptionOptions()) == null) {
                subscriptionOption = null;
            } else {
                Iterator<SubscriptionOption> it = subscriptionOptions.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!q.b(next.getId(), storeTransaction.getSubscriptionOptionId()));
                subscriptionOption = next;
            }
            if (subscriptionOption == null || (platformProductId = ReceiptInfoKt.platformProductId(subscriptionOption)) == null) {
                platformProductId = storeProduct != null ? ReceiptInfoKt.platformProductId(storeProduct) : null;
            }
            List<String> productIds = storeTransaction.getProductIds();
            ArrayList arrayList = new ArrayList(AbstractC2399p.u(productIds, 10));
            for (String str : productIds) {
                arrayList.add(q.b(str, platformProductId != null ? platformProductId.getProductId() : null) ? platformProductId.getAsMap() : (map == null || (subscriptionOption2 = map.get(str)) == null || (platformProductId2 = ReceiptInfoKt.platformProductId(subscriptionOption2)) == null || (asMap = platformProductId2.getAsMap()) == null) ? new PlatformProductId(str).getAsMap() : asMap);
            }
            return new ReceiptInfo(storeTransaction.getProductIds(), Long.valueOf(storeTransaction.getPurchaseTime()), storeTransaction.getPresentedOfferingContext(), (storeProduct == null || (price3 = storeProduct.getPrice()) == null) ? null : Double.valueOf(price3.getAmountMicros() / 1000000.0d), (storeProduct == null || (price2 = storeProduct.getPrice()) == null) ? null : price2.getFormatted(), (storeProduct == null || (price = storeProduct.getPrice()) == null) ? null : price.getCurrencyCode(), storeProduct != null ? storeProduct.getPeriod() : null, subscriptionOption != null ? subscriptionOption.getPricingPhases() : null, storeTransaction.getReplacementMode(), arrayList, z10, storeTransaction.getStoreUserID(), storeTransaction.getMarketplace());
        }

        public final p069ec.b serializer() {
            return ReceiptInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    static {
        o0 o0Var = o0.f29743a;
        $childSerializers = new p069ec.b[]{new C2043e(o0Var), null, null, null, null, null, null, new C2043e(PricingPhaseSerializer.INSTANCE), null, new C2043e(new K(o0Var, p083fc.a.p(o0Var))), null, null, null, null};
    }

    public /* synthetic */ ReceiptInfo(int i10, List list, Long l10, PresentedOfferingContext presentedOfferingContext, Double d10, String str, String str2, Period period, List list2, ReplacementMode replacementMode, List list3, boolean z10, String str3, String str4, String str5, k0 k0Var) {
        String iso8601;
        if (1 != (i10 & 1)) {
            AbstractC2036a0.a(i10, 1, ReceiptInfo$$serializer.INSTANCE.getDescriptor());
        }
        this.productIDs = list;
        String str6 = null;
        if ((i10 & 2) == 0) {
            this.purchaseTime = null;
        } else {
            this.purchaseTime = l10;
        }
        if ((i10 & 4) == 0) {
            this.presentedOfferingContext = null;
        } else {
            this.presentedOfferingContext = presentedOfferingContext;
        }
        if ((i10 & 8) == 0) {
            this.price = null;
        } else {
            this.price = d10;
        }
        if ((i10 & 16) == 0) {
            this.formattedPrice = null;
        } else {
            this.formattedPrice = str;
        }
        if ((i10 & 32) == 0) {
            this.currency = null;
        } else {
            this.currency = str2;
        }
        if ((i10 & 64) == 0) {
            this.period = null;
        } else {
            this.period = period;
        }
        if ((i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 0) {
            this.pricingPhases = null;
        } else {
            this.pricingPhases = list2;
        }
        if ((i10 & 256) == 0) {
            this.replacementMode = null;
        } else {
            this.replacementMode = replacementMode;
        }
        if ((i10 & 512) == 0) {
            this.platformProductIds = AbstractC2399p.k();
        } else {
            this.platformProductIds = list3;
        }
        if ((i10 & 1024) == 0) {
            this.sdkOriginated = false;
        } else {
            this.sdkOriginated = z10;
        }
        if ((i10 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) == 0) {
            this.storeUserID = null;
        } else {
            this.storeUserID = str3;
        }
        if ((i10 & 4096) == 0) {
            this.marketplace = null;
        } else {
            this.marketplace = str4;
        }
        if ((i10 & 8192) != 0) {
            this.duration = str5;
            return;
        }
        Period period2 = this.period;
        if (period2 != null && (iso8601 = period2.getIso8601()) != null && iso8601.length() != 0) {
            str6 = iso8601;
        }
        this.duration = str6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReceiptInfo copy$default(ReceiptInfo receiptInfo, List list, Long l10, PresentedOfferingContext presentedOfferingContext, Double d10, String str, String str2, Period period, List list2, ReplacementMode replacementMode, List list3, boolean z10, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = receiptInfo.productIDs;
        }
        return receiptInfo.copy(list, (i10 & 2) != 0 ? receiptInfo.purchaseTime : l10, (i10 & 4) != 0 ? receiptInfo.presentedOfferingContext : presentedOfferingContext, (i10 & 8) != 0 ? receiptInfo.price : d10, (i10 & 16) != 0 ? receiptInfo.formattedPrice : str, (i10 & 32) != 0 ? receiptInfo.currency : str2, (i10 & 64) != 0 ? receiptInfo.period : period, (i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? receiptInfo.pricingPhases : list2, (i10 & 256) != 0 ? receiptInfo.replacementMode : replacementMode, (i10 & 512) != 0 ? receiptInfo.platformProductIds : list3, (i10 & 1024) != 0 ? receiptInfo.sdkOriginated : z10, (i10 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) != 0 ? receiptInfo.storeUserID : str3, (i10 & 4096) != 0 ? receiptInfo.marketplace : str4);
    }

    public static /* synthetic */ void getDuration$annotations() {
    }

    public static /* synthetic */ void getPeriod$annotations() {
    }

    public static /* synthetic */ void getPresentedOfferingContext$annotations() {
    }

    public static /* synthetic */ void getReplacementMode$annotations() {
    }

    public static final /* synthetic */ void write$Self$purchases_defaultsBc8Release(ReceiptInfo receiptInfo, d dVar, e eVar) {
        String iso8601;
        p069ec.b[] bVarArr = $childSerializers;
        dVar.e(eVar, 0, bVarArr[0], receiptInfo.productIDs);
        if (dVar.s(eVar, 1) || receiptInfo.purchaseTime != null) {
            dVar.f(eVar, 1, O.f29673a, receiptInfo.purchaseTime);
        }
        if (dVar.s(eVar, 2) || receiptInfo.presentedOfferingContext != null) {
            dVar.f(eVar, 2, PresentedOfferingContextSerializer.INSTANCE, receiptInfo.presentedOfferingContext);
        }
        if (dVar.s(eVar, 3) || receiptInfo.price != null) {
            dVar.f(eVar, 3, C2057t.f29761a, receiptInfo.price);
        }
        if (dVar.s(eVar, 4) || receiptInfo.formattedPrice != null) {
            dVar.f(eVar, 4, o0.f29743a, receiptInfo.formattedPrice);
        }
        if (dVar.s(eVar, 5) || receiptInfo.currency != null) {
            dVar.f(eVar, 5, o0.f29743a, receiptInfo.currency);
        }
        if (dVar.s(eVar, 6) || receiptInfo.period != null) {
            dVar.f(eVar, 6, PeriodSerializer.INSTANCE, receiptInfo.period);
        }
        if (dVar.s(eVar, 7) || receiptInfo.pricingPhases != null) {
            dVar.f(eVar, 7, bVarArr[7], receiptInfo.pricingPhases);
        }
        if (dVar.s(eVar, 8) || receiptInfo.replacementMode != null) {
            dVar.f(eVar, 8, ReplacementModeSerializer.INSTANCE, receiptInfo.replacementMode);
        }
        if (dVar.s(eVar, 9) || !q.b(receiptInfo.platformProductIds, AbstractC2399p.k())) {
            dVar.e(eVar, 9, bVarArr[9], receiptInfo.platformProductIds);
        }
        if (dVar.s(eVar, 10) || receiptInfo.sdkOriginated) {
            dVar.o(eVar, 10, receiptInfo.sdkOriginated);
        }
        if (dVar.s(eVar, 11) || receiptInfo.storeUserID != null) {
            dVar.f(eVar, 11, o0.f29743a, receiptInfo.storeUserID);
        }
        if (dVar.s(eVar, 12) || receiptInfo.marketplace != null) {
            dVar.f(eVar, 12, o0.f29743a, receiptInfo.marketplace);
        }
        if (!dVar.s(eVar, 13)) {
            String str = receiptInfo.duration;
            Period period = receiptInfo.period;
            String str2 = null;
            if (period != null && (iso8601 = period.getIso8601()) != null && iso8601.length() != 0) {
                str2 = iso8601;
            }
            if (q.b(str, str2)) {
                return;
            }
        }
        dVar.f(eVar, 13, o0.f29743a, receiptInfo.duration);
    }

    public final List<String> component1() {
        return this.productIDs;
    }

    public final List<Map<String, String>> component10() {
        return this.platformProductIds;
    }

    public final boolean component11() {
        return this.sdkOriginated;
    }

    public final String component12() {
        return this.storeUserID;
    }

    public final String component13() {
        return this.marketplace;
    }

    public final Long component2() {
        return this.purchaseTime;
    }

    public final PresentedOfferingContext component3() {
        return this.presentedOfferingContext;
    }

    public final Double component4() {
        return this.price;
    }

    public final String component5() {
        return this.formattedPrice;
    }

    public final String component6() {
        return this.currency;
    }

    public final Period component7() {
        return this.period;
    }

    public final List<PricingPhase> component8() {
        return this.pricingPhases;
    }

    public final ReplacementMode component9() {
        return this.replacementMode;
    }

    public final ReceiptInfo copy(List<String> productIDs, Long l10, PresentedOfferingContext presentedOfferingContext, Double d10, String str, String str2, Period period, List<PricingPhase> list, ReplacementMode replacementMode, List<? extends Map<String, String>> platformProductIds, boolean z10, String str3, String str4) {
        q.g(productIDs, "productIDs");
        q.g(platformProductIds, "platformProductIds");
        return new ReceiptInfo(productIDs, l10, presentedOfferingContext, d10, str, str2, period, list, replacementMode, platformProductIds, z10, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReceiptInfo)) {
            return false;
        }
        ReceiptInfo receiptInfo = (ReceiptInfo) obj;
        return q.b(this.productIDs, receiptInfo.productIDs) && q.b(this.purchaseTime, receiptInfo.purchaseTime) && q.b(this.presentedOfferingContext, receiptInfo.presentedOfferingContext) && q.b(this.price, receiptInfo.price) && q.b(this.formattedPrice, receiptInfo.formattedPrice) && q.b(this.currency, receiptInfo.currency) && q.b(this.period, receiptInfo.period) && q.b(this.pricingPhases, receiptInfo.pricingPhases) && q.b(this.replacementMode, receiptInfo.replacementMode) && q.b(this.platformProductIds, receiptInfo.platformProductIds) && this.sdkOriginated == receiptInfo.sdkOriginated && q.b(this.storeUserID, receiptInfo.storeUserID) && q.b(this.marketplace, receiptInfo.marketplace);
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final String getFormattedPrice() {
        return this.formattedPrice;
    }

    public final String getMarketplace() {
        return this.marketplace;
    }

    public final Period getPeriod() {
        return this.period;
    }

    public final List<Map<String, String>> getPlatformProductIds() {
        return this.platformProductIds;
    }

    public final PresentedOfferingContext getPresentedOfferingContext() {
        return this.presentedOfferingContext;
    }

    public final Double getPrice() {
        return this.price;
    }

    public final List<PricingPhase> getPricingPhases() {
        return this.pricingPhases;
    }

    public final List<String> getProductIDs() {
        return this.productIDs;
    }

    public final Long getPurchaseTime() {
        return this.purchaseTime;
    }

    public final ReplacementMode getReplacementMode() {
        return this.replacementMode;
    }

    public final boolean getSdkOriginated() {
        return this.sdkOriginated;
    }

    public final String getStoreUserID() {
        return this.storeUserID;
    }

    public int hashCode() {
        int iHashCode = this.productIDs.hashCode() * 31;
        Long l10 = this.purchaseTime;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        PresentedOfferingContext presentedOfferingContext = this.presentedOfferingContext;
        int iHashCode3 = (iHashCode2 + (presentedOfferingContext == null ? 0 : presentedOfferingContext.hashCode())) * 31;
        Double d10 = this.price;
        int iHashCode4 = (iHashCode3 + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str = this.formattedPrice;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.currency;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Period period = this.period;
        int iHashCode7 = (iHashCode6 + (period == null ? 0 : period.hashCode())) * 31;
        List<PricingPhase> list = this.pricingPhases;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        ReplacementMode replacementMode = this.replacementMode;
        int iHashCode9 = (((((iHashCode8 + (replacementMode == null ? 0 : replacementMode.hashCode())) * 31) + this.platformProductIds.hashCode()) * 31) + Boolean.hashCode(this.sdkOriginated)) * 31;
        String str3 = this.storeUserID;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.marketplace;
        return iHashCode10 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "ReceiptInfo(productIDs=" + this.productIDs + ", purchaseTime=" + this.purchaseTime + ", presentedOfferingContext=" + this.presentedOfferingContext + ", price=" + this.price + ", formattedPrice=" + this.formattedPrice + ", currency=" + this.currency + ", period=" + this.period + ", pricingPhases=" + this.pricingPhases + ", replacementMode=" + this.replacementMode + ", platformProductIds=" + this.platformProductIds + ", sdkOriginated=" + this.sdkOriginated + ", storeUserID=" + this.storeUserID + ", marketplace=" + this.marketplace + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReceiptInfo(List<String> productIDs, Long l10, PresentedOfferingContext presentedOfferingContext, Double d10, String str, String str2, Period period, List<PricingPhase> list, ReplacementMode replacementMode, List<? extends Map<String, String>> platformProductIds, boolean z10, String str3, String str4) {
        String iso8601;
        q.g(productIDs, "productIDs");
        q.g(platformProductIds, "platformProductIds");
        this.productIDs = productIDs;
        this.purchaseTime = l10;
        this.presentedOfferingContext = presentedOfferingContext;
        this.price = d10;
        this.formattedPrice = str;
        this.currency = str2;
        this.period = period;
        this.pricingPhases = list;
        this.replacementMode = replacementMode;
        this.platformProductIds = platformProductIds;
        this.sdkOriginated = z10;
        this.storeUserID = str3;
        this.marketplace = str4;
        String str5 = null;
        if (period != null && (iso8601 = period.getIso8601()) != null && iso8601.length() != 0) {
            str5 = iso8601;
        }
        this.duration = str5;
    }

    public /* synthetic */ ReceiptInfo(List list, Long l10, PresentedOfferingContext presentedOfferingContext, Double d10, String str, String str2, Period period, List list2, ReplacementMode replacementMode, List list3, boolean z10, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i10 & 2) != 0 ? null : l10, (i10 & 4) != 0 ? null : presentedOfferingContext, (i10 & 8) != 0 ? null : d10, (i10 & 16) != 0 ? null : str, (i10 & 32) != 0 ? null : str2, (i10 & 64) != 0 ? null : period, (i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? null : list2, (i10 & 256) != 0 ? null : replacementMode, (i10 & 512) != 0 ? AbstractC2399p.k() : list3, (i10 & 1024) != 0 ? false : z10, (i10 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) != 0 ? null : str3, (i10 & 4096) != 0 ? null : str4);
    }
}
