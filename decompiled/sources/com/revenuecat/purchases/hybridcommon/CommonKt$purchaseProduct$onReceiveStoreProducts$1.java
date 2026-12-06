package com.revenuecat.purchases.hybridcommon;

import Rb.m;
import android.app.Activity;
import com.revenuecat.purchases.ListenerConversionsCommonKt;
import com.revenuecat.purchases.Offerings;
import com.revenuecat.purchases.Package;
import com.revenuecat.purchases.PresentedOfferingContext;
import com.revenuecat.purchases.ProductType;
import com.revenuecat.purchases.PurchaseParams;
import com.revenuecat.purchases.Purchases;
import com.revenuecat.purchases.PurchasesError;
import com.revenuecat.purchases.PurchasesErrorCode;
import com.revenuecat.purchases.hybridcommon.mappers.PurchasesErrorKt;
import com.revenuecat.purchases.models.GoogleReplacementMode;
import com.revenuecat.purchases.models.StoreProduct;
import com.revenuecat.purchases.models.SubscriptionOption;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
final class CommonKt$purchaseProduct$onReceiveStoreProducts$1 extends r implements Function1 {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ List<Map<String, Object>> $addOnPackages;
    final /* synthetic */ List<Map<String, Object>> $addOnStoreProducts;
    final /* synthetic */ List<Map<String, Object>> $addOnSubscriptionOptions;
    final /* synthetic */ String $googleBasePlanId;
    final /* synthetic */ Boolean $googleIsPersonalizedPrice;
    final /* synthetic */ String $googleOldProductId;
    final /* synthetic */ GoogleReplacementMode $googleReplacementMode;
    final /* synthetic */ OnResult $onResult;
    final /* synthetic */ Map<String, Object> $presentedOfferingContext;
    final /* synthetic */ String $productIdentifier;
    final /* synthetic */ ProductType $productType;

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$purchaseProduct$onReceiveStoreProducts$1$7, reason: invalid class name */
    static final class AnonymousClass7 extends r implements Function1 {
        final /* synthetic */ OnResult $onResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass7(OnResult onResult) {
            super(1);
            this.$onResult = onResult;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((PurchasesError) obj);
            return H.f36859a;
        }

        public final void invoke(PurchasesError it) {
            q.g(it, "it");
            this.$onResult.onError(PurchasesErrorKt.map$default(it, null, 1, null));
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$purchaseProduct$onReceiveStoreProducts$1$8, reason: invalid class name */
    static final class AnonymousClass8 extends r implements Function1 {
        final /* synthetic */ List<Map<String, Object>> $addOnPackages;
        final /* synthetic */ OnResult $onResult;
        final /* synthetic */ Map<String, Object> $presentedOfferingContext;
        final /* synthetic */ PurchaseParams.Builder $purchaseParams;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass8(Map<String, ? extends Object> map, OnResult onResult, List<? extends Map<String, ? extends Object>> list, PurchaseParams.Builder builder) {
            super(1);
            this.$presentedOfferingContext = map;
            this.$onResult = onResult;
            this.$addOnPackages = list;
            this.$purchaseParams = builder;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Offerings) obj);
            return H.f36859a;
        }

        public final void invoke(Offerings offerings) {
            q.g(offerings, "offerings");
            Map<String, Object> map = this.$presentedOfferingContext;
            if ((map != null ? CommonKt.toPresentedOfferingContext(map) : null) == null) {
                this.$onResult.onError(PurchasesErrorKt.map$default(new PurchasesError(PurchasesErrorCode.PurchaseInvalidError, "There is no or invalid presented offering context data provided to make this purchase"), null, 1, null));
                return;
            }
            try {
                List<Package> listCreateAddOnPackages = CommonKt.createAddOnPackages(this.$addOnPackages, offerings);
                if (listCreateAddOnPackages == null || listCreateAddOnPackages.isEmpty()) {
                    listCreateAddOnPackages = null;
                }
                if (listCreateAddOnPackages != null) {
                    this.$purchaseParams.addOnPackages(listCreateAddOnPackages);
                }
                ListenerConversionsCommonKt.purchaseWith(Purchases.Companion.getSharedInstance(), this.$purchaseParams.build(), CommonKt.getPurchaseErrorFunction(this.$onResult), CommonKt.getPurchaseCompletedFunction(this.$onResult));
            } catch (IllegalArgumentException e10) {
                this.$onResult.onError(PurchasesErrorKt.map$default(new PurchasesError(PurchasesErrorCode.PurchaseInvalidError, e10.getLocalizedMessage()), null, 1, null));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CommonKt$purchaseProduct$onReceiveStoreProducts$1(String str, ProductType productType, String str2, Activity activity, Map<String, ? extends Object> map, String str3, GoogleReplacementMode googleReplacementMode, Boolean bool, List<? extends Map<String, ? extends Object>> list, List<? extends Map<String, ? extends Object>> list2, List<? extends Map<String, ? extends Object>> list3, OnResult onResult) {
        super(1);
        this.$productIdentifier = str;
        this.$productType = productType;
        this.$googleBasePlanId = str2;
        this.$activity = activity;
        this.$presentedOfferingContext = map;
        this.$googleOldProductId = str3;
        this.$googleReplacementMode = googleReplacementMode;
        this.$googleIsPersonalizedPrice = bool;
        this.$addOnStoreProducts = list;
        this.$addOnSubscriptionOptions = list2;
        this.$addOnPackages = list3;
        this.$onResult = onResult;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((List<? extends StoreProduct>) obj);
        return H.f36859a;
    }

    public final void invoke(List<? extends StoreProduct> storeProducts) {
        PresentedOfferingContext presentedOfferingContext;
        q.g(storeProducts, "storeProducts");
        StoreProduct storeProductStoreProductForProductId = CommonKt.storeProductForProductId(this.$productIdentifier, this.$productType, this.$googleBasePlanId, storeProducts);
        List<? extends SubscriptionOption> list = null;
        if (storeProductStoreProductForProductId == null) {
            this.$onResult.onError(PurchasesErrorKt.map$default(new PurchasesError(PurchasesErrorCode.ProductNotAvailableForPurchaseError, "Couldn't find product " + this.$productIdentifier), null, 1, null));
            return;
        }
        PurchaseParams.Builder builder = new PurchaseParams.Builder(this.$activity, storeProductStoreProductForProductId);
        Map<String, Object> map = this.$presentedOfferingContext;
        if (map != null && (presentedOfferingContext = CommonKt.toPresentedOfferingContext(map)) != null) {
            builder.presentedOfferingContext(presentedOfferingContext);
        }
        String str = this.$googleOldProductId;
        if (str != null && !m.b0(str)) {
            builder.oldProductId(this.$googleOldProductId);
            GoogleReplacementMode googleReplacementMode = this.$googleReplacementMode;
            if (googleReplacementMode != null) {
                builder.googleReplacementMode(googleReplacementMode);
            }
        }
        Boolean bool = this.$googleIsPersonalizedPrice;
        if (bool != null) {
            builder.isPersonalizedPrice(bool.booleanValue());
        }
        List<? extends StoreProduct> listCreateAddOnStoreProducts = CommonKt.createAddOnStoreProducts(this.$addOnStoreProducts, storeProducts);
        if (listCreateAddOnStoreProducts == null || listCreateAddOnStoreProducts.isEmpty()) {
            listCreateAddOnStoreProducts = null;
        }
        if (listCreateAddOnStoreProducts != null) {
            builder.addOnStoreProducts(listCreateAddOnStoreProducts);
        }
        List<? extends SubscriptionOption> listCreateAddOnSubscriptionOptions = CommonKt.createAddOnSubscriptionOptions(this.$addOnSubscriptionOptions, storeProducts);
        if (listCreateAddOnSubscriptionOptions != null && !listCreateAddOnSubscriptionOptions.isEmpty()) {
            list = listCreateAddOnSubscriptionOptions;
        }
        if (list != null) {
            builder.addOnSubscriptionOptions(list);
        }
        List<Map<String, Object>> list2 = this.$addOnPackages;
        if (list2 == null || list2.isEmpty()) {
            ListenerConversionsCommonKt.purchaseWith(Purchases.Companion.getSharedInstance(), builder.build(), CommonKt.getPurchaseErrorFunction(this.$onResult), CommonKt.getPurchaseCompletedFunction(this.$onResult));
        } else {
            ListenerConversionsCommonKt.getOfferingsWith(Purchases.Companion.getSharedInstance(), new AnonymousClass7(this.$onResult), new AnonymousClass8(this.$presentedOfferingContext, this.$onResult, this.$addOnPackages, builder));
        }
    }
}
