package com.revenuecat.purchases.hybridcommon;

import Rb.m;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import app.notifee.core.event.LogEvent;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import com.revenuecat.purchases.AmazonLWAConsentStatus;
import com.revenuecat.purchases.CustomerInfo;
import com.revenuecat.purchases.DangerousSettings;
import com.revenuecat.purchases.DebugEvent;
import com.revenuecat.purchases.DebugEventListener;
import com.revenuecat.purchases.EntitlementVerificationMode;
import com.revenuecat.purchases.ListenerConversionsCommonKt;
import com.revenuecat.purchases.ListenerConversionsKt;
import com.revenuecat.purchases.LogLevel;
import com.revenuecat.purchases.Offering;
import com.revenuecat.purchases.Offerings;
import com.revenuecat.purchases.Package;
import com.revenuecat.purchases.PresentedOfferingContext;
import com.revenuecat.purchases.ProductType;
import com.revenuecat.purchases.PurchaseParams;
import com.revenuecat.purchases.Purchases;
import com.revenuecat.purchases.PurchasesAreCompletedBy;
import com.revenuecat.purchases.PurchasesConfiguration;
import com.revenuecat.purchases.PurchasesError;
import com.revenuecat.purchases.PurchasesErrorCode;
import com.revenuecat.purchases.PurchasesException;
import com.revenuecat.purchases.Store;
import com.revenuecat.purchases.TrackedEventListener;
import com.revenuecat.purchases.WebPurchaseRedemption;
import com.revenuecat.purchases.ads.events.types.AdDisplayedData;
import com.revenuecat.purchases.ads.events.types.AdFailedToLoadData;
import com.revenuecat.purchases.ads.events.types.AdFormat;
import com.revenuecat.purchases.ads.events.types.AdLoadedData;
import com.revenuecat.purchases.ads.events.types.AdMediatorName;
import com.revenuecat.purchases.ads.events.types.AdOpenedData;
import com.revenuecat.purchases.ads.events.types.AdRevenueData;
import com.revenuecat.purchases.ads.events.types.AdRevenuePrecision;
import com.revenuecat.purchases.common.Constants;
import com.revenuecat.purchases.common.PlatformInfo;
import com.revenuecat.purchases.common.events.FeatureEvent;
import com.revenuecat.purchases.hybridcommon.mappers.CustomerInfoMapperKt;
import com.revenuecat.purchases.hybridcommon.mappers.DebugEventMapperKt;
import com.revenuecat.purchases.hybridcommon.mappers.FeatureEventMapperKt;
import com.revenuecat.purchases.hybridcommon.mappers.LogHandlerWithMapping;
import com.revenuecat.purchases.hybridcommon.mappers.MappedProductCategory;
import com.revenuecat.purchases.hybridcommon.mappers.OfferingsMapperKt;
import com.revenuecat.purchases.hybridcommon.mappers.PurchasesErrorKt;
import com.revenuecat.purchases.hybridcommon.mappers.VirtualCurrenciesMapperKt;
import com.revenuecat.purchases.interfaces.Callback;
import com.revenuecat.purchases.interfaces.RedeemWebPurchaseListener;
import com.revenuecat.purchases.interfaces.SyncAttributesAndOfferingsCallback;
import com.revenuecat.purchases.models.BillingFeature;
import com.revenuecat.purchases.models.GoogleReplacementMode;
import com.revenuecat.purchases.models.GoogleStoreProduct;
import com.revenuecat.purchases.models.GoogleStoreProductKt;
import com.revenuecat.purchases.models.InAppMessageType;
import com.revenuecat.purchases.models.StoreProduct;
import com.revenuecat.purchases.models.StoreTransaction;
import com.revenuecat.purchases.models.SubscriptionOption;
import com.revenuecat.purchases.models.SubscriptionOptions;
import com.revenuecat.purchases.paywalls.events.CustomPaywallImpressionParams;
import com.revenuecat.purchases.virtualcurrencies.VirtualCurrencies;
import io.sentry.protocol.FeatureFlag;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.o;
import p293vb.s;
import p293vb.w;
import p306wb.AbstractC2399p;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class CommonKt {

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$fetchAddOnStoreProductsAndSubscriptionOptions$1, reason: invalid class name */
    static final class AnonymousClass1 extends r implements Function1 {
        final /* synthetic */ Function1 $onError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Function1 function1) {
            super(1);
            this.$onError = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((PurchasesError) obj);
            return H.f36859a;
        }

        public final void invoke(PurchasesError it) {
            q.g(it, "it");
            this.$onError.invoke(it);
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$fetchAddOnStoreProductsAndSubscriptionOptions$2, reason: invalid class name */
    static final class AnonymousClass2 extends r implements Function1 {
        final /* synthetic */ List<Map<String, Object>> $addOnStoreProducts;
        final /* synthetic */ List<Map<String, Object>> $addOnSubscriptionOptions;
        final /* synthetic */ Function2 $onResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(List<? extends Map<String, ? extends Object>> list, List<? extends Map<String, ? extends Object>> list2, Function2 function2) {
            super(1);
            this.$addOnStoreProducts = list;
            this.$addOnSubscriptionOptions = list2;
            this.$onResult = function2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((List<? extends StoreProduct>) obj);
            return H.f36859a;
        }

        public final void invoke(List<? extends StoreProduct> storeProducts) {
            q.g(storeProducts, "storeProducts");
            this.$onResult.invoke(CommonKt.createAddOnStoreProducts(this.$addOnStoreProducts, storeProducts), CommonKt.createAddOnSubscriptionOptions(this.$addOnSubscriptionOptions, storeProducts));
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$getAmazonLWAConsentStatus$1, reason: invalid class name and case insensitive filesystem */
    static final class C19021 extends r implements Function1 {
        final /* synthetic */ OnResultAny<Boolean> $onResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19021(OnResultAny<Boolean> onResultAny) {
            super(1);
            this.$onResult = onResultAny;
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

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$getAmazonLWAConsentStatus$2, reason: invalid class name and case insensitive filesystem */
    static final class C19032 extends r implements Function1 {
        final /* synthetic */ OnResultAny<Boolean> $onResult;

        /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$getAmazonLWAConsentStatus$2$WhenMappings */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AmazonLWAConsentStatus.values().length];
                try {
                    iArr[AmazonLWAConsentStatus.CONSENTED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AmazonLWAConsentStatus.UNAVAILABLE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19032(OnResultAny<Boolean> onResultAny) {
            super(1);
            this.$onResult = onResultAny;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AmazonLWAConsentStatus) obj);
            return H.f36859a;
        }

        public final void invoke(AmazonLWAConsentStatus it) {
            q.g(it, "it");
            OnResultAny<Boolean> onResultAny = this.$onResult;
            int i10 = WhenMappings.$EnumSwitchMapping$0[it.ordinal()];
            boolean z10 = true;
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new o();
                }
                z10 = false;
            }
            onResultAny.onReceived(Boolean.valueOf(z10));
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$getCurrentOfferingForPlacement$1, reason: invalid class name and case insensitive filesystem */
    static final class C19041 extends r implements Function1 {
        final /* synthetic */ OnNullableResult $onResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19041(OnNullableResult onNullableResult) {
            super(1);
            this.$onResult = onNullableResult;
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

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$getCurrentOfferingForPlacement$2, reason: invalid class name and case insensitive filesystem */
    static final class C19052 extends r implements Function1 {
        final /* synthetic */ OnNullableResult $onResult;
        final /* synthetic */ String $placementIdentifier;

        /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$getCurrentOfferingForPlacement$2$1, reason: invalid class name */
        static final class AnonymousClass1 extends r implements Function1 {
            final /* synthetic */ OnNullableResult $onResult;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(OnNullableResult onNullableResult) {
                super(1);
                this.$onResult = onNullableResult;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, ? extends Object>) obj);
                return H.f36859a;
            }

            public final void invoke(Map<String, ? extends Object> map) {
                q.g(map, "map");
                this.$onResult.onReceived(map);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19052(String str, OnNullableResult onNullableResult) {
            super(1);
            this.$placementIdentifier = str;
            this.$onResult = onNullableResult;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Offerings) obj);
            return H.f36859a;
        }

        public final void invoke(Offerings it) {
            q.g(it, "it");
            Offering currentOfferingForPlacement = it.getCurrentOfferingForPlacement(this.$placementIdentifier);
            if (currentOfferingForPlacement != null) {
                OfferingsMapperKt.mapAsync(currentOfferingForPlacement, new AnonymousClass1(this.$onResult));
            } else {
                this.$onResult.onReceived(null);
            }
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$getCustomerInfo$1, reason: invalid class name and case insensitive filesystem */
    static final class C19061 extends r implements Function1 {
        final /* synthetic */ OnResult $onResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19061(OnResult onResult) {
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

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$getCustomerInfo$2, reason: invalid class name and case insensitive filesystem */
    static final class C19072 extends r implements Function1 {
        final /* synthetic */ OnResult $onResult;

        /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$getCustomerInfo$2$1, reason: invalid class name */
        static final class AnonymousClass1 extends r implements Function1 {
            final /* synthetic */ OnResult $onResult;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(OnResult onResult) {
                super(1);
                this.$onResult = onResult;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, ? extends Object>) obj);
                return H.f36859a;
            }

            public final void invoke(Map<String, ? extends Object> map) {
                q.g(map, "map");
                this.$onResult.onReceived(map);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19072(OnResult onResult) {
            super(1);
            this.$onResult = onResult;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CustomerInfo) obj);
            return H.f36859a;
        }

        public final void invoke(CustomerInfo customerInfo) {
            q.g(customerInfo, "customerInfo");
            CustomerInfoMapperKt.mapAsync(customerInfo, new AnonymousClass1(this.$onResult));
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$getOfferings$1, reason: invalid class name and case insensitive filesystem */
    static final class C19081 extends r implements Function1 {
        final /* synthetic */ OnResult $onResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19081(OnResult onResult) {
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

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$getOfferings$2, reason: invalid class name and case insensitive filesystem */
    static final class C19092 extends r implements Function1 {
        final /* synthetic */ OnResult $onResult;

        /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$getOfferings$2$1, reason: invalid class name */
        static final class AnonymousClass1 extends r implements Function1 {
            final /* synthetic */ OnResult $onResult;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(OnResult onResult) {
                super(1);
                this.$onResult = onResult;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, ? extends Object>) obj);
                return H.f36859a;
            }

            public final void invoke(Map<String, ? extends Object> map) {
                q.g(map, "map");
                this.$onResult.onReceived(map);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19092(OnResult onResult) {
            super(1);
            this.$onResult = onResult;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Offerings) obj);
            return H.f36859a;
        }

        public final void invoke(Offerings offerings) {
            q.g(offerings, "offerings");
            OfferingsMapperKt.mapAsync(offerings, new AnonymousClass1(this.$onResult));
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$getPurchaseCompletedFunction$1, reason: invalid class name and case insensitive filesystem */
    static final class C19101 extends r implements Function2 {
        final /* synthetic */ OnResult $onResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19101(OnResult onResult) {
            super(2);
            this.$onResult = onResult;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((StoreTransaction) obj, (CustomerInfo) obj2);
            return H.f36859a;
        }

        public final void invoke(StoreTransaction storeTransaction, CustomerInfo customerInfo) {
            H h10;
            q.g(customerInfo, "customerInfo");
            if (storeTransaction != null) {
                CustomerInfoMapperKt.mapAsync(customerInfo, new CommonKt$getPurchaseCompletedFunction$1$1$1(this.$onResult, storeTransaction));
                h10 = H.f36859a;
            } else {
                h10 = null;
            }
            if (h10 == null) {
                this.$onResult.onError(new ErrorContainer(PurchasesErrorCode.UnsupportedError.getCode(), "Error purchasing. Null transaction returned from a successful non-upgrade purchase.", L.h()));
            }
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$getPurchaseErrorFunction$1, reason: invalid class name and case insensitive filesystem */
    static final class C19111 extends r implements Function2 {
        final /* synthetic */ OnResult $onResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19111(OnResult onResult) {
            super(2);
            this.$onResult = onResult;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((PurchasesError) obj, ((Boolean) obj2).booleanValue());
            return H.f36859a;
        }

        public final void invoke(PurchasesError error, boolean z10) {
            q.g(error, "error");
            this.$onResult.onError(PurchasesErrorKt.map(error, L.f(w.a("userCancelled", Boolean.valueOf(z10)))));
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$getStorefront$1, reason: invalid class name and case insensitive filesystem */
    static final class C19121 extends r implements Function1 {
        final /* synthetic */ Function1 $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19121(Function1 function1) {
            super(1);
            this.$callback = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((PurchasesError) obj);
            return H.f36859a;
        }

        public final void invoke(PurchasesError it) {
            q.g(it, "it");
            this.$callback.invoke(null);
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$getStorefront$2, reason: invalid class name and case insensitive filesystem */
    static final class C19132 extends r implements Function1 {
        final /* synthetic */ Function1 $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19132(Function1 function1) {
            super(1);
            this.$callback = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return H.f36859a;
        }

        public final void invoke(String it) {
            q.g(it, "it");
            this.$callback.invoke(L.f(w.a("countryCode", it)));
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$getVirtualCurrencies$1, reason: invalid class name and case insensitive filesystem */
    static final class C19141 extends r implements Function1 {
        final /* synthetic */ OnResult $onResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19141(OnResult onResult) {
            super(1);
            this.$onResult = onResult;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((PurchasesError) obj);
            return H.f36859a;
        }

        public final void invoke(PurchasesError error) {
            q.g(error, "error");
            this.$onResult.onError(PurchasesErrorKt.map$default(error, null, 1, null));
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$getVirtualCurrencies$2, reason: invalid class name and case insensitive filesystem */
    static final class C19152 extends r implements Function1 {
        final /* synthetic */ OnResult $onResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19152(OnResult onResult) {
            super(1);
            this.$onResult = onResult;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((VirtualCurrencies) obj);
            return H.f36859a;
        }

        public final void invoke(VirtualCurrencies virtualCurrencies) {
            q.g(virtualCurrencies, "virtualCurrencies");
            this.$onResult.onReceived(VirtualCurrenciesMapperKt.map(virtualCurrencies));
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$logIn$1, reason: invalid class name and case insensitive filesystem */
    static final class C19161 extends r implements Function1 {
        final /* synthetic */ OnResult $onResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19161(OnResult onResult) {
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

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$logIn$2, reason: invalid class name and case insensitive filesystem */
    static final class C19172 extends r implements Function2 {
        final /* synthetic */ OnResult $onResult;

        /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$logIn$2$1, reason: invalid class name */
        static final class AnonymousClass1 extends r implements Function1 {
            final /* synthetic */ boolean $created;
            final /* synthetic */ OnResult $onResult;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(boolean z10, OnResult onResult) {
                super(1);
                this.$created = z10;
                this.$onResult = onResult;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, ? extends Object>) obj);
                return H.f36859a;
            }

            public final void invoke(Map<String, ? extends Object> map) {
                q.g(map, "map");
                this.$onResult.onReceived(L.k(w.a("customerInfo", map), w.a("created", Boolean.valueOf(this.$created))));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19172(OnResult onResult) {
            super(2);
            this.$onResult = onResult;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((CustomerInfo) obj, ((Boolean) obj2).booleanValue());
            return H.f36859a;
        }

        public final void invoke(CustomerInfo customerInfo, boolean z10) {
            q.g(customerInfo, "customerInfo");
            CustomerInfoMapperKt.mapAsync(customerInfo, new AnonymousClass1(z10, this.$onResult));
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$logOut$1, reason: invalid class name and case insensitive filesystem */
    static final class C19181 extends r implements Function1 {
        final /* synthetic */ OnResult $onResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19181(OnResult onResult) {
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

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$logOut$2, reason: invalid class name and case insensitive filesystem */
    static final class C19192 extends r implements Function1 {
        final /* synthetic */ OnResult $onResult;

        /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$logOut$2$1, reason: invalid class name */
        static final class AnonymousClass1 extends r implements Function1 {
            final /* synthetic */ OnResult $onResult;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(OnResult onResult) {
                super(1);
                this.$onResult = onResult;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, ? extends Object>) obj);
                return H.f36859a;
            }

            public final void invoke(Map<String, ? extends Object> map) {
                q.g(map, "map");
                this.$onResult.onReceived(map);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19192(OnResult onResult) {
            super(1);
            this.$onResult = onResult;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CustomerInfo) obj);
            return H.f36859a;
        }

        public final void invoke(CustomerInfo customerInfo) {
            q.g(customerInfo, "customerInfo");
            CustomerInfoMapperKt.mapAsync(customerInfo, new AnonymousClass1(this.$onResult));
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$purchasePackage$1, reason: invalid class name and case insensitive filesystem */
    static final class C19201 extends r implements Function1 {
        final /* synthetic */ OnResult $onResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19201(OnResult onResult) {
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

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$purchasePackage$2, reason: invalid class name and case insensitive filesystem */
    static final class C19212 extends r implements Function1 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ List<Map<String, Object>> $addOnPackages;
        final /* synthetic */ List<Map<String, Object>> $addOnStoreProducts;
        final /* synthetic */ List<Map<String, Object>> $addOnSubscriptionOptions;
        final /* synthetic */ Boolean $googleIsPersonalizedPrice;
        final /* synthetic */ String $googleOldProductId;
        final /* synthetic */ GoogleReplacementMode $googleReplacementMode;
        final /* synthetic */ OnResult $onResult;
        final /* synthetic */ String $packageIdentifier;
        final /* synthetic */ Map<String, Object> $presentedOfferingContext;

        /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$purchasePackage$2$2, reason: invalid class name and collision with other inner class name */
        static final class C05042 extends r implements Function1 {
            final /* synthetic */ OnResult $onResult;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C05042(OnResult onResult) {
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

        /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$purchasePackage$2$3, reason: invalid class name */
        static final class AnonymousClass3 extends r implements Function2 {
            final /* synthetic */ List<Map<String, Object>> $addOnPackages;
            final /* synthetic */ Offerings $offerings;
            final /* synthetic */ OnResult $onResult;
            final /* synthetic */ PurchaseParams.Builder $purchaseParams;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass3(List<? extends Map<String, ? extends Object>> list, Offerings offerings, OnResult onResult, PurchaseParams.Builder builder) {
                super(2);
                this.$addOnPackages = list;
                this.$offerings = offerings;
                this.$onResult = onResult;
                this.$purchaseParams = builder;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((List<? extends StoreProduct>) obj, (List<? extends SubscriptionOption>) obj2);
                return H.f36859a;
            }

            public final void invoke(List<? extends StoreProduct> list, List<? extends SubscriptionOption> list2) {
                if (list == null || list.isEmpty()) {
                    list = null;
                }
                if (list != null) {
                    this.$purchaseParams.addOnStoreProducts(list);
                }
                if (list2 == null || list2.isEmpty()) {
                    list2 = null;
                }
                if (list2 != null) {
                    this.$purchaseParams.addOnSubscriptionOptions(list2);
                }
                try {
                    List<Package> listCreateAddOnPackages = CommonKt.createAddOnPackages(this.$addOnPackages, this.$offerings);
                    if (listCreateAddOnPackages == null || listCreateAddOnPackages.isEmpty()) {
                        listCreateAddOnPackages = null;
                    }
                    if (listCreateAddOnPackages != null) {
                        this.$purchaseParams.addOnPackages(listCreateAddOnPackages);
                    }
                    ListenerConversionsCommonKt.purchaseWith(Purchases.Companion.getSharedInstance(), this.$purchaseParams.build(), CommonKt.getPurchaseErrorFunction(this.$onResult), CommonKt.getPurchaseCompletedFunction(this.$onResult));
                } catch (IllegalArgumentException e10) {
                    this.$onResult.onError(PurchasesErrorKt.map$default(new PurchasesError(PurchasesErrorCode.PurchaseInvalidError, e10.getMessage()), null, 1, null));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C19212(Map<String, ? extends Object> map, OnResult onResult, Activity activity, String str, GoogleReplacementMode googleReplacementMode, Boolean bool, List<? extends Map<String, ? extends Object>> list, List<? extends Map<String, ? extends Object>> list2, List<? extends Map<String, ? extends Object>> list3, String str2) {
            super(1);
            this.$presentedOfferingContext = map;
            this.$onResult = onResult;
            this.$activity = activity;
            this.$googleOldProductId = str;
            this.$googleReplacementMode = googleReplacementMode;
            this.$googleIsPersonalizedPrice = bool;
            this.$addOnStoreProducts = list;
            this.$addOnSubscriptionOptions = list2;
            this.$addOnPackages = list3;
            this.$packageIdentifier = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Offerings) obj);
            return H.f36859a;
        }

        public final void invoke(Offerings offerings) {
            Package r10;
            List<Map<String, Object>> list;
            List<Map<String, Object>> list2;
            List<Package> availablePackages;
            Object next;
            q.g(offerings, "offerings");
            PresentedOfferingContext presentedOfferingContext = CommonKt.toPresentedOfferingContext(this.$presentedOfferingContext);
            if (presentedOfferingContext == null) {
                this.$onResult.onError(PurchasesErrorKt.map$default(new PurchasesError(PurchasesErrorCode.PurchaseInvalidError, "There is no or invalid presented offering context data provided to make this purchase"), null, 1, null));
                return;
            }
            Offering offering = offerings.get(presentedOfferingContext.getOfferingIdentifier());
            if (offering == null || (availablePackages = offering.getAvailablePackages()) == null) {
                r10 = null;
            } else {
                String str = this.$packageIdentifier;
                Iterator<T> it = availablePackages.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!m.x(((Package) next).getIdentifier(), str, true));
                r10 = (Package) next;
            }
            if (r10 == null) {
                this.$onResult.onError(PurchasesErrorKt.map$default(new PurchasesError(PurchasesErrorCode.ProductNotAvailableForPurchaseError, "Couldn't find product for package " + this.$packageIdentifier), null, 1, null));
                return;
            }
            PurchaseParams.Builder builder = new PurchaseParams.Builder(this.$activity, r10);
            builder.presentedOfferingContext(presentedOfferingContext);
            String str2 = this.$googleOldProductId;
            if (str2 != null && !m.b0(str2)) {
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
            List<Map<String, Object>> list3 = this.$addOnStoreProducts;
            if ((list3 == null || list3.isEmpty()) && (((list = this.$addOnSubscriptionOptions) == null || list.isEmpty()) && ((list2 = this.$addOnPackages) == null || list2.isEmpty()))) {
                ListenerConversionsCommonKt.purchaseWith(Purchases.Companion.getSharedInstance(), builder.build(), CommonKt.getPurchaseErrorFunction(this.$onResult), CommonKt.getPurchaseCompletedFunction(this.$onResult));
            } else {
                CommonKt.fetchAddOnStoreProductsAndSubscriptionOptions(this.$addOnStoreProducts, this.$addOnSubscriptionOptions, new C05042(this.$onResult), new AnonymousClass3(this.$addOnPackages, offerings, this.$onResult, builder));
            }
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$purchaseProduct$1, reason: invalid class name and case insensitive filesystem */
    static final class C19221 extends r implements Function1 {
        final /* synthetic */ OnResult $onResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19221(OnResult onResult) {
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

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$purchaseProduct$2, reason: invalid class name and case insensitive filesystem */
    static final class C19232 extends r implements Function1 {
        final /* synthetic */ OnResult $onResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19232(OnResult onResult) {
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

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$purchaseSubscriptionOption$1, reason: invalid class name and case insensitive filesystem */
    static final class C19241 extends r implements Function1 {
        final /* synthetic */ OnResult $onResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19241(OnResult onResult) {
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

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$restorePurchases$1, reason: invalid class name and case insensitive filesystem */
    static final class C19251 extends r implements Function1 {
        final /* synthetic */ OnResult $onResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19251(OnResult onResult) {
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

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$restorePurchases$2, reason: invalid class name and case insensitive filesystem */
    static final class C19262 extends r implements Function1 {
        final /* synthetic */ OnResult $onResult;

        /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$restorePurchases$2$1, reason: invalid class name */
        static final class AnonymousClass1 extends r implements Function1 {
            final /* synthetic */ OnResult $onResult;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(OnResult onResult) {
                super(1);
                this.$onResult = onResult;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, ? extends Object>) obj);
                return H.f36859a;
            }

            public final void invoke(Map<String, ? extends Object> map) {
                q.g(map, "map");
                this.$onResult.onReceived(map);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19262(OnResult onResult) {
            super(1);
            this.$onResult = onResult;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CustomerInfo) obj);
            return H.f36859a;
        }

        public final void invoke(CustomerInfo customerInfo) {
            q.g(customerInfo, "customerInfo");
            CustomerInfoMapperKt.mapAsync(customerInfo, new AnonymousClass1(this.$onResult));
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$setLogHandlerWithOnResult$1, reason: invalid class name and case insensitive filesystem */
    static final class C19281 extends r implements Function1 {
        final /* synthetic */ OnResult $onResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19281(OnResult onResult) {
            super(1);
            this.$onResult = onResult;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Map<String, String>) obj);
            return H.f36859a;
        }

        public final void invoke(Map<String, String> logDetails) {
            q.g(logDetails, "logDetails");
            this.$onResult.onReceived(logDetails);
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$syncAttributesAndOfferingsIfNeeded$1, reason: invalid class name and case insensitive filesystem */
    static final class C19291 extends r implements Function1 {
        final /* synthetic */ OnResult $onResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19291(OnResult onResult) {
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

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$syncAttributesAndOfferingsIfNeeded$2, reason: invalid class name and case insensitive filesystem */
    static final class C19302 extends r implements Function1 {
        final /* synthetic */ OnResult $onResult;

        /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$syncAttributesAndOfferingsIfNeeded$2$1, reason: invalid class name */
        static final class AnonymousClass1 extends r implements Function1 {
            final /* synthetic */ OnResult $onResult;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(OnResult onResult) {
                super(1);
                this.$onResult = onResult;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, ? extends Object>) obj);
                return H.f36859a;
            }

            public final void invoke(Map<String, ? extends Object> map) {
                q.g(map, "map");
                this.$onResult.onReceived(map);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19302(OnResult onResult) {
            super(1);
            this.$onResult = onResult;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Offerings) obj);
            return H.f36859a;
        }

        public final void invoke(Offerings it) {
            q.g(it, "it");
            OfferingsMapperKt.mapAsync(it, new AnonymousClass1(this.$onResult));
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$syncPurchases$1, reason: invalid class name and case insensitive filesystem */
    static final class C19311 extends r implements Function1 {
        final /* synthetic */ OnResult $onResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19311(OnResult onResult) {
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

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$syncPurchases$2, reason: invalid class name and case insensitive filesystem */
    static final class C19322 extends r implements Function1 {
        final /* synthetic */ OnResult $onResult;

        /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.CommonKt$syncPurchases$2$1, reason: invalid class name */
        static final class AnonymousClass1 extends r implements Function1 {
            final /* synthetic */ OnResult $onResult;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(OnResult onResult) {
                super(1);
                this.$onResult = onResult;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, ? extends Object>) obj);
                return H.f36859a;
            }

            public final void invoke(Map<String, ? extends Object> map) {
                q.g(map, "map");
                this.$onResult.onReceived(map);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19322(OnResult onResult) {
            super(1);
            this.$onResult = onResult;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CustomerInfo) obj);
            return H.f36859a;
        }

        public final void invoke(CustomerInfo customerInfo) {
            q.g(customerInfo, "customerInfo");
            CustomerInfoMapperKt.mapAsync(customerInfo, new AnonymousClass1(this.$onResult));
        }
    }

    private static final List<String> addOnProductIdsToFetch(List<? extends Map<String, ? extends Object>> list, List<? extends Map<String, ? extends Object>> list2) {
        List listK;
        List listK2 = null;
        if (list != null) {
            listK = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Object obj = ((Map) it.next()).get("productIdentifier");
                String str = obj instanceof String ? (String) obj : null;
                String str2 = str == null ? null : (String) AbstractC2399p.c0(m.z0(str, new String[]{Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR}, false, 0, 6, null));
                if (str2 != null) {
                    listK.add(str2);
                }
            }
        } else {
            listK = null;
        }
        if (listK == null) {
            listK = AbstractC2399p.k();
        }
        if (list2 != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                Object obj2 = ((Map) it2.next()).get("productIdentifier");
                String str3 = obj2 instanceof String ? (String) obj2 : null;
                String str4 = str3 == null ? null : (String) AbstractC2399p.c0(m.z0(str3, new String[]{Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR}, false, 0, 6, null));
                if (str4 != null) {
                    arrayList.add(str4);
                }
            }
            listK2 = arrayList;
        }
        if (listK2 == null) {
            listK2 = AbstractC2399p.k();
        }
        return AbstractC2399p.q0(listK, listK2);
    }

    public static final void canMakePayments(Context context, List<Integer> features, final OnResultAny<Boolean> onResult) {
        q.g(context, "context");
        q.g(features, "features");
        q.g(onResult, "onResult");
        ArrayList arrayList = new ArrayList();
        try {
            BillingFeature[] billingFeatureArrValues = BillingFeature.values();
            ArrayList arrayList2 = new ArrayList(AbstractC2399p.u(features, 10));
            Iterator<T> it = features.iterator();
            while (it.hasNext()) {
                arrayList2.add(billingFeatureArrValues[((Number) it.next()).intValue()]);
            }
            arrayList.addAll(arrayList2);
            Purchases.Companion.canMakePayments(context, arrayList, new Callback() { // from class: com.revenuecat.purchases.hybridcommon.d
                @Override // com.revenuecat.purchases.interfaces.Callback
                public final void onReceived(Object obj) {
                    CommonKt.canMakePayments$lambda$5(onResult, (Boolean) obj);
                }
            });
        } catch (IndexOutOfBoundsException unused) {
            onResult.onError(PurchasesErrorKt.map$default(new PurchasesError(PurchasesErrorCode.UnknownError, "Invalid feature type passed to canMakePayments."), null, 1, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void canMakePayments$lambda$5(OnResultAny onResultAny, Boolean it) {
        q.f(it, "it");
        onResultAny.onReceived(it);
    }

    private static final List<Map<String, Object>> castWildcardListToListOfStringToAnyMaps(List<?> list) {
        LinkedHashMap linkedHashMap;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Map map = obj instanceof Map ? (Map) obj : null;
            if (map == null) {
                linkedHashMap = null;
            } else {
                Set setKeySet = map.keySet();
                if (setKeySet == null || !setKeySet.isEmpty()) {
                    Iterator it = setKeySet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!(it.next() instanceof String)) {
                                linkedHashMap = null;
                            }
                        }
                    }
                }
                linkedHashMap = new LinkedHashMap(L.e(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    q.e(key, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put((String) key, entry.getValue());
                }
            }
            if (linkedHashMap != null) {
                arrayList.add(linkedHashMap);
            }
        }
        return arrayList;
    }

    private static final Map<String, Object> castWildcardMapToStringToOptionalAnyMap(Map<?, ?> map) {
        LinkedHashMap linkedHashMap = null;
        if (map != null) {
            Set<?> setKeySet = map.keySet();
            if (setKeySet == null || !setKeySet.isEmpty()) {
                Iterator<T> it = setKeySet.iterator();
                while (it.hasNext()) {
                    if (!(it.next() instanceof String)) {
                        return null;
                    }
                }
            }
            linkedHashMap = new LinkedHashMap(L.e(map.size()));
            Iterator<T> it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                Object key = entry.getKey();
                q.e(key, "null cannot be cast to non-null type kotlin.String");
                linkedHashMap.put((String) key, entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public static final Map<String, Map<String, Object>> checkTrialOrIntroductoryPriceEligibility(List<String> productIdentifiers) {
        q.g(productIdentifiers, "productIdentifiers");
        ArrayList arrayList = new ArrayList(AbstractC2399p.u(productIdentifiers, 10));
        Iterator<T> it = productIdentifiers.iterator();
        while (it.hasNext()) {
            arrayList.add(w.a((String) it.next(), L.k(w.a("status", 0), w.a("description", "Status indeterminate."))));
        }
        return L.v(arrayList);
    }

    public static final void configure(Context context, String apiKey, String str, PlatformInfo platformInfo) {
        q.g(context, "context");
        q.g(apiKey, "apiKey");
        q.g(platformInfo, "platformInfo");
        configure$default(context, apiKey, str, null, platformInfo, null, null, null, null, null, null, null, null, 8168, null);
    }

    public static /* synthetic */ void configure$default(Context context, String str, String str2, String str3, PlatformInfo platformInfo, Store store, DangerousSettings dangerousSettings, Boolean bool, String str4, Boolean bool2, Boolean bool3, Boolean bool4, String str5, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        if ((i10 & 32) != 0) {
            store = Store.PLAY_STORE;
        }
        if ((i10 & 64) != 0) {
            dangerousSettings = new DangerousSettings(true);
        }
        if ((i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0) {
            bool = null;
        }
        if ((i10 & 256) != 0) {
            str4 = null;
        }
        if ((i10 & 512) != 0) {
            bool2 = null;
        }
        if ((i10 & 1024) != 0) {
            bool3 = null;
        }
        if ((i10 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) != 0) {
            bool4 = null;
        }
        if ((i10 & 4096) != 0) {
            str5 = null;
        }
        configure(context, str, str2, str3, platformInfo, store, dangerousSettings, bool, str4, bool2, bool3, bool4, str5);
    }

    public static final Integer convertToInt(Object obj) {
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Double) {
            return Integer.valueOf((int) ((Number) obj).doubleValue());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Package> createAddOnPackages(List<? extends Map<String, ? extends Object>> list, Offerings offerings) {
        Package r10;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            Object obj = map.get("packageIdentifier");
            String str = obj instanceof String ? (String) obj : null;
            if (str != null) {
                Object obj2 = map.get("presentedOfferingContext");
                Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
                if (map2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Map.Entry entry : map2.entrySet()) {
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        String str2 = key instanceof String ? (String) key : null;
                        p293vb.q qVarA = str2 != null ? w.a(str2, value) : null;
                        if (qVarA != null) {
                            arrayList2.add(qVarA);
                        }
                    }
                    Map mapV = L.v(arrayList2);
                    if (mapV != null) {
                        Object obj3 = mapV.get("offeringIdentifier");
                        String str3 = obj3 instanceof String ? (String) obj3 : null;
                        if (str3 == null) {
                            throw new IllegalArgumentException("Missing offeringIdentifier for add-on package " + str);
                        }
                        Offering offering = offerings.get(str3);
                        if (offering == null) {
                            throw new IllegalArgumentException("Could not find offering with identifier " + str3 + " for add-on package " + str);
                        }
                        try {
                            r10 = offering.getPackage(str);
                        } catch (NoSuchElementException unused) {
                            throw new IllegalArgumentException("Could not find package with identifier " + str + " in offering with identifier " + str3);
                        }
                    }
                }
                throw new IllegalArgumentException("Missing presentedOfferingContext for add-on package " + str);
            }
            r10 = null;
            if (r10 != null) {
                arrayList.add(r10);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    public static final List<StoreProduct> createAddOnStoreProducts(List<? extends Map<String, ? extends Object>> list, List<? extends StoreProduct> list2) {
        StoreProduct storeProductStoreProductForProductId;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            Object obj = map.get("productIdentifier");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                storeProductStoreProductForProductId = null;
            } else {
                Object obj2 = map.get("type");
                String str2 = obj2 instanceof String ? (String) obj2 : null;
                if (str2 == null) {
                    storeProductStoreProductForProductId = null;
                } else {
                    storeProductStoreProductForProductId = storeProductForProductId(str, mapStringToProductType(str2), null, list2);
                }
            }
            if (storeProductStoreProductForProductId != null) {
                arrayList.add(storeProductStoreProductForProductId);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    public static final List<SubscriptionOption> createAddOnSubscriptionOptions(List<? extends Map<String, ? extends Object>> list, List<? extends StoreProduct> list2) {
        SubscriptionOption subscriptionOptionSubscriptionOptionForIdentifiers;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            Object obj = map.get("productIdentifier");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                subscriptionOptionSubscriptionOptionForIdentifiers = null;
            } else {
                Object obj2 = map.get("optionIdentifier");
                String str2 = obj2 instanceof String ? (String) obj2 : null;
                if (str2 == null) {
                    subscriptionOptionSubscriptionOptionForIdentifiers = null;
                } else {
                    subscriptionOptionSubscriptionOptionForIdentifiers = subscriptionOptionForIdentifiers(str, str2, list2);
                }
            }
            if (subscriptionOptionSubscriptionOptionForIdentifiers != null) {
                arrayList.add(subscriptionOptionSubscriptionOptionForIdentifiers);
            }
        }
        return arrayList;
    }

    public static final void errorLog(String message) {
        q.g(message, "message");
        if (Purchases.Companion.getLogLevel().compareTo(LogLevel.ERROR) <= 0) {
            Log.e("PurchasesHybridCommon", message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchAddOnStoreProductsAndSubscriptionOptions(List<? extends Map<String, ? extends Object>> list, List<? extends Map<String, ? extends Object>> list2, Function1 function1, Function2 function2) {
        List<String> listAddOnProductIdsToFetch = addOnProductIdsToFetch(list, list2);
        if (listAddOnProductIdsToFetch.isEmpty()) {
            function2.invoke(null, null);
        } else {
            ListenerConversionsCommonKt.getProductsWith(Purchases.Companion.getSharedInstance(), listAddOnProductIdsToFetch, ProductType.SUBS, new AnonymousClass1(function1), new AnonymousClass2(list, list2, function2));
        }
    }

    public static final void getAmazonLWAConsentStatus(OnResultAny<Boolean> onResult) {
        q.g(onResult, "onResult");
        ListenerConversionsKt.getAmazonLWAConsentStatusWith(Purchases.Companion.getSharedInstance(), new C19021(onResult), new C19032(onResult));
    }

    public static final String getAppUserID() {
        return Purchases.Companion.getSharedInstance().getAppUserID();
    }

    public static final Map<String, Object> getCachedVirtualCurrencies() {
        VirtualCurrencies cachedVirtualCurrencies = Purchases.Companion.getSharedInstance().getCachedVirtualCurrencies();
        if (cachedVirtualCurrencies != null) {
            return VirtualCurrenciesMapperKt.map(cachedVirtualCurrencies);
        }
        return null;
    }

    public static final void getCurrentOfferingForPlacement(String placementIdentifier, OnNullableResult onResult) {
        q.g(placementIdentifier, "placementIdentifier");
        q.g(onResult, "onResult");
        ListenerConversionsCommonKt.getOfferingsWith(Purchases.Companion.getSharedInstance(), new C19041(onResult), new C19052(placementIdentifier, onResult));
    }

    public static final void getCustomerInfo(OnResult onResult) {
        q.g(onResult, "onResult");
        ListenerConversionsKt.getCustomerInfoWith(Purchases.Companion.getSharedInstance(), new C19061(onResult), new C19072(onResult));
    }

    public static final GoogleReplacementMode getGoogleReplacementMode(Integer num) throws InvalidReplacementModeException {
        GoogleReplacementMode googleReplacementMode = null;
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        for (GoogleReplacementMode googleReplacementMode2 : GoogleReplacementMode.values()) {
            if (googleReplacementMode2.getPlayBillingClientMode() == iIntValue) {
                googleReplacementMode = googleReplacementMode2;
                break;
            }
        }
        if (googleReplacementMode != null) {
            return googleReplacementMode;
        }
        throw new InvalidReplacementModeException();
    }

    public static final void getOfferings(OnResult onResult) {
        q.g(onResult, "onResult");
        ListenerConversionsCommonKt.getOfferingsWith(Purchases.Companion.getSharedInstance(), new C19081(onResult), new C19092(onResult));
    }

    public static final void getProductInfo(List<String> productIDs, String type, OnResultList onResult) {
        q.g(productIDs, "productIDs");
        q.g(type, "type");
        q.g(onResult, "onResult");
        CommonKt$getProductInfo$onError$1 commonKt$getProductInfo$onError$1 = new CommonKt$getProductInfo$onError$1(onResult);
        CommonKt$getProductInfo$onReceived$1 commonKt$getProductInfo$onReceived$1 = new CommonKt$getProductInfo$onReceived$1(onResult);
        ProductType productTypeMapStringToProductType = mapStringToProductType(type);
        ProductType productType = ProductType.SUBS;
        if (productTypeMapStringToProductType == productType) {
            ListenerConversionsCommonKt.getProductsWith(Purchases.Companion.getSharedInstance(), productIDs, productType, commonKt$getProductInfo$onError$1, commonKt$getProductInfo$onReceived$1);
        } else {
            ListenerConversionsCommonKt.getProductsWith(Purchases.Companion.getSharedInstance(), productIDs, ProductType.INAPP, commonKt$getProductInfo$onError$1, commonKt$getProductInfo$onReceived$1);
        }
    }

    public static final ErrorContainer getPromotionalOffer() {
        return new ErrorContainer(PurchasesErrorCode.UnsupportedError.getCode(), "Android platform doesn't support promotional offers", L.h());
    }

    public static final String getProxyURLString() {
        return String.valueOf(Purchases.Companion.getProxyURL());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function2 getPurchaseCompletedFunction(OnResult onResult) {
        return new C19101(onResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function2 getPurchaseErrorFunction(OnResult onResult) {
        return new C19111(onResult);
    }

    public static final void getStorefront(Function1 callback) {
        q.g(callback, "callback");
        ListenerConversionsCommonKt.getStorefrontCountryCodeWith(Purchases.Companion.getSharedInstance(), new C19121(callback), new C19132(callback));
    }

    public static final void getVirtualCurrencies(OnResult onResult) {
        q.g(onResult, "onResult");
        ListenerConversionsKt.getVirtualCurrenciesWith(Purchases.Companion.getSharedInstance(), new C19141(onResult), new C19152(onResult));
    }

    public static final void invalidateCustomerInfoCache() {
        Purchases.Companion.getSharedInstance().invalidateCustomerInfoCache();
    }

    public static final void invalidateVirtualCurrenciesCache() {
        Purchases.Companion.getSharedInstance().invalidateVirtualCurrenciesCache();
    }

    public static final boolean isAnonymous() {
        return Purchases.Companion.getSharedInstance().isAnonymous();
    }

    public static final boolean isWebPurchaseRedemptionURL(String urlString) {
        q.g(urlString, "urlString");
        return toWebPurchaseRedemption(urlString) != null;
    }

    public static final void logIn(String appUserID, OnResult onResult) {
        q.g(appUserID, "appUserID");
        q.g(onResult, "onResult");
        ListenerConversionsKt.logInWith(Purchases.Companion.getSharedInstance(), appUserID, new C19161(onResult), new C19172(onResult));
    }

    public static final void logOut(OnResult onResult) {
        q.g(onResult, "onResult");
        ListenerConversionsKt.logOutWith(Purchases.Companion.getSharedInstance(), new C19181(onResult), new C19192(onResult));
    }

    public static final ProductType mapStringToProductType(String type) {
        MappedProductCategory mappedProductCategory;
        q.g(type, "type");
        MappedProductCategory[] mappedProductCategoryArrValues = MappedProductCategory.values();
        int length = mappedProductCategoryArrValues.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                mappedProductCategory = null;
                break;
            }
            mappedProductCategory = mappedProductCategoryArrValues[i10];
            if (m.x(mappedProductCategory.getValue(), type, true)) {
                break;
            }
            i10++;
        }
        if (mappedProductCategory != null) {
            return mappedProductCategory.getToProductType();
        }
        String lowerCase = type.toLowerCase(Locale.ROOT);
        q.f(lowerCase, "toLowerCase(...)");
        if (q.b(lowerCase, "subs")) {
            return ProductType.SUBS;
        }
        if (q.b(lowerCase, "inapp")) {
            return ProductType.INAPP;
        }
        warnLog("Unrecognized product type: " + type + "... Defaulting to INAPP");
        return ProductType.INAPP;
    }

    public static final void overridePreferredLocale(String str) {
        Purchases.Companion.getSharedInstance().overridePreferredUILocale(str);
    }

    public static final void purchase(Activity activity, Map<String, ? extends Object> options, OnResult onResult) {
        q.g(options, "options");
        q.g(onResult, "onResult");
        Object objValidatePurchaseParams = validatePurchaseParams(options);
        Throwable thE = p293vb.r.e(objValidatePurchaseParams);
        if (thE != null) {
            q.e(thE, "null cannot be cast to non-null type com.revenuecat.purchases.PurchasesException");
            onResult.onError(PurchasesErrorKt.map$default(((PurchasesException) thE).getError(), null, 1, null));
        }
        if (p293vb.r.g(objValidatePurchaseParams)) {
            objValidatePurchaseParams = null;
        }
        CommonPurchaseParams commonPurchaseParams = (CommonPurchaseParams) objValidatePurchaseParams;
        if (commonPurchaseParams == null) {
            return;
        }
        PurchasableItem purchasableItem = commonPurchaseParams.getPurchasableItem();
        if (purchasableItem instanceof PurchasableItem.Product) {
            PurchasableItem.Product product = (PurchasableItem.Product) purchasableItem;
            purchaseProduct(activity, product.getProductIdentifier(), product.getType(), product.getGoogleBasePlanId(), commonPurchaseParams.getGoogleOldProductId(), commonPurchaseParams.getGoogleReplacementMode(), commonPurchaseParams.getGoogleIsPersonalizedPrice(), commonPurchaseParams.getPresentedOfferingContext(), onResult, commonPurchaseParams.getAddOnStoreProducts(), commonPurchaseParams.getAddOnSubscriptionOptions(), commonPurchaseParams.getAddOnPackages());
            return;
        }
        if (!(purchasableItem instanceof PurchasableItem.Package)) {
            if (purchasableItem instanceof PurchasableItem.SubscriptionOption) {
                PurchasableItem.SubscriptionOption subscriptionOption = (PurchasableItem.SubscriptionOption) purchasableItem;
                purchaseSubscriptionOption(activity, subscriptionOption.getProductIdentifier(), subscriptionOption.getOptionIdentifier(), commonPurchaseParams.getGoogleOldProductId(), commonPurchaseParams.getGoogleReplacementMode(), commonPurchaseParams.getGoogleIsPersonalizedPrice(), commonPurchaseParams.getPresentedOfferingContext(), onResult, commonPurchaseParams.getAddOnStoreProducts(), commonPurchaseParams.getAddOnSubscriptionOptions(), commonPurchaseParams.getAddOnPackages());
                return;
            }
            return;
        }
        String packageIdentifier = ((PurchasableItem.Package) purchasableItem).getPackageIdentifier();
        Map<String, Object> presentedOfferingContext = commonPurchaseParams.getPresentedOfferingContext();
        if (presentedOfferingContext == null) {
            presentedOfferingContext = L.h();
        }
        purchasePackage(activity, packageIdentifier, presentedOfferingContext, commonPurchaseParams.getGoogleOldProductId(), commonPurchaseParams.getGoogleReplacementMode(), commonPurchaseParams.getGoogleIsPersonalizedPrice(), onResult, commonPurchaseParams.getAddOnStoreProducts(), commonPurchaseParams.getAddOnSubscriptionOptions(), commonPurchaseParams.getAddOnPackages());
    }

    public static final void purchasePackage(Activity activity, String packageIdentifier, Map<String, ? extends Object> presentedOfferingContext, String str, Integer num, Boolean bool, OnResult onResult) {
        q.g(packageIdentifier, "packageIdentifier");
        q.g(presentedOfferingContext, "presentedOfferingContext");
        q.g(onResult, "onResult");
        purchasePackage$default(activity, packageIdentifier, presentedOfferingContext, str, num, bool, onResult, null, null, null, 896, null);
    }

    public static /* synthetic */ void purchasePackage$default(Activity activity, String str, Map map, String str2, Integer num, Boolean bool, OnResult onResult, List list, List list2, List list3, int i10, Object obj) {
        if ((i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0) {
            list = null;
        }
        if ((i10 & 256) != 0) {
            list2 = null;
        }
        if ((i10 & 512) != 0) {
            list3 = null;
        }
        purchasePackage(activity, str, map, str2, num, bool, onResult, list, list2, list3);
    }

    public static final void purchaseProduct(Activity activity, String productIdentifier, String type, String str, String str2, Integer num, Boolean bool, Map<String, ? extends Object> map, OnResult onResult) {
        q.g(productIdentifier, "productIdentifier");
        q.g(type, "type");
        q.g(onResult, "onResult");
        purchaseProduct$default(activity, productIdentifier, type, str, str2, num, bool, map, onResult, null, null, null, 3584, null);
    }

    public static /* synthetic */ void purchaseProduct$default(Activity activity, String str, String str2, String str3, String str4, Integer num, Boolean bool, Map map, OnResult onResult, List list, List list2, List list3, int i10, Object obj) {
        if ((i10 & 512) != 0) {
            list = null;
        }
        if ((i10 & 1024) != 0) {
            list2 = null;
        }
        if ((i10 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) != 0) {
            list3 = null;
        }
        purchaseProduct(activity, str, str2, str3, str4, num, bool, map, onResult, list, list2, list3);
    }

    public static final void purchaseSubscriptionOption(Activity activity, String productIdentifier, String optionIdentifier, String str, Integer num, Boolean bool, Map<String, ? extends Object> map, OnResult onResult) {
        q.g(productIdentifier, "productIdentifier");
        q.g(optionIdentifier, "optionIdentifier");
        q.g(onResult, "onResult");
        purchaseSubscriptionOption$default(activity, productIdentifier, optionIdentifier, str, num, bool, map, onResult, null, null, null, 1792, null);
    }

    public static /* synthetic */ void purchaseSubscriptionOption$default(Activity activity, String str, String str2, String str3, Integer num, Boolean bool, Map map, OnResult onResult, List list, List list2, List list3, int i10, Object obj) {
        if ((i10 & 256) != 0) {
            list = null;
        }
        if ((i10 & 512) != 0) {
            list2 = null;
        }
        if ((i10 & 1024) != 0) {
            list3 = null;
        }
        purchaseSubscriptionOption(activity, str, str2, str3, num, bool, map, onResult, list, list2, list3);
    }

    public static final void redeemWebPurchase(String urlString, final OnResult onResult) {
        q.g(urlString, "urlString");
        q.g(onResult, "onResult");
        WebPurchaseRedemption webPurchaseRedemption = toWebPurchaseRedemption(urlString);
        if (webPurchaseRedemption == null) {
            onResult.onError(new ErrorContainer(PurchasesErrorCode.UnsupportedError.getCode(), "Invalid URL for web purchase redemption", L.h()));
        } else {
            Purchases.Companion.getSharedInstance().redeemWebPurchase(webPurchaseRedemption, new RedeemWebPurchaseListener() { // from class: com.revenuecat.purchases.hybridcommon.c
                @Override // com.revenuecat.purchases.interfaces.RedeemWebPurchaseListener
                public final void handleResult(RedeemWebPurchaseListener.Result result) {
                    CommonKt.redeemWebPurchase$lambda$17(onResult, result);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void redeemWebPurchase$lambda$17(OnResult onResult, RedeemWebPurchaseListener.Result result) {
        q.g(result, "result");
        if (result instanceof RedeemWebPurchaseListener.Result.Success) {
            CustomerInfoMapperKt.mapAsync(((RedeemWebPurchaseListener.Result.Success) result).getCustomerInfo(), new CommonKt$redeemWebPurchase$1$1(onResult, result));
            return;
        }
        if (result instanceof RedeemWebPurchaseListener.Result.Error) {
            onResult.onReceived(L.m(w.a(FeatureFlag.JsonKeys.RESULT, toResultName(result)), w.a(LogEvent.LEVEL_ERROR, PurchasesErrorKt.map$default(((RedeemWebPurchaseListener.Result.Error) result).getError(), null, 1, null))));
        } else {
            if (result instanceof RedeemWebPurchaseListener.Result.Expired) {
                onResult.onReceived(L.m(w.a(FeatureFlag.JsonKeys.RESULT, toResultName(result)), w.a("obfuscatedEmail", ((RedeemWebPurchaseListener.Result.Expired) result).getObfuscatedEmail())));
                return;
            }
            if (q.b(result, RedeemWebPurchaseListener.Result.PurchaseBelongsToOtherUser.INSTANCE) ? true : q.b(result, RedeemWebPurchaseListener.Result.InvalidToken.INSTANCE)) {
                onResult.onReceived(L.m(w.a(FeatureFlag.JsonKeys.RESULT, toResultName(result))));
            }
        }
    }

    public static final void restorePurchases(OnResult onResult) {
        q.g(onResult, "onResult");
        ListenerConversionsCommonKt.restorePurchasesWith(Purchases.Companion.getSharedInstance(), new C19251(onResult), new C19262(onResult));
    }

    public static final void setAllowSharingAppStoreAccount(boolean z10) {
        Purchases.Companion.getSharedInstance().setAllowSharingPlayStoreAccount(z10);
    }

    public static final void setAppstackAttributionParams(Map<String, ? extends Object> data, final OnResult onResult) {
        q.g(data, "data");
        q.g(onResult, "onResult");
        LinkedHashMap linkedHashMap = new LinkedHashMap(L.e(data.size()));
        Iterator<T> it = data.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), entry.getValue().toString());
        }
        Purchases.Companion.getSharedInstance().setAppstackAttributionParams(linkedHashMap, new SyncAttributesAndOfferingsCallback() { // from class: com.revenuecat.purchases.hybridcommon.CommonKt.setAppstackAttributionParams.1
            @Override // com.revenuecat.purchases.interfaces.SyncAttributesAndOfferingsCallback
            public void onError(PurchasesError error) {
                q.g(error, "error");
                onResult.onError(PurchasesErrorKt.map$default(error, null, 1, null));
            }

            @Override // com.revenuecat.purchases.interfaces.SyncAttributesAndOfferingsCallback
            public void onSuccess(Offerings offerings) {
                q.g(offerings, "offerings");
                OfferingsMapperKt.mapAsync(offerings, new CommonKt$setAppstackAttributionParams$1$onSuccess$1(onResult));
            }
        });
    }

    public static final void setDebugEventListener(final Function1 callback) {
        q.g(callback, "callback");
        Purchases.Companion.getSharedInstance().setDebugEventListener(new DebugEventListener() { // from class: com.revenuecat.purchases.hybridcommon.a
            @Override // com.revenuecat.purchases.DebugEventListener
            public final void onDebugEventReceived(DebugEvent debugEvent) {
                CommonKt.setDebugEventListener$lambda$16(callback, debugEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setDebugEventListener$lambda$16(Function1 function1, DebugEvent event) {
        q.g(event, "event");
        function1.invoke(DebugEventMapperKt.toMap(event));
    }

    public static final void setDebugLogsEnabled(boolean z10) {
        Purchases.Companion.setDebugLogsEnabled(z10);
    }

    public static final void setLogHandler(Function1 callback) {
        q.g(callback, "callback");
        Purchases.Companion.setLogHandler(new LogHandlerWithMapping(callback));
    }

    public static final void setLogHandlerWithOnResult(OnResult onResult) {
        q.g(onResult, "onResult");
        setLogHandler(new C19281(onResult));
    }

    public static final void setLogLevel(String level) {
        q.g(level, "level");
        try {
            Purchases.Companion.setLogLevel(LogLevel.valueOf(level));
        } catch (IllegalArgumentException unused) {
            warnLog("Unrecognized log level: " + level);
        }
    }

    public static final void setProxyURLString(String str) {
        Purchases.Companion.setProxyURL(str != null ? new URL(str) : null);
    }

    public static final void setPurchasesAreCompletedBy(String purchasesAreCompletedBy) {
        q.g(purchasesAreCompletedBy, "purchasesAreCompletedBy");
        PurchasesAreCompletedBy purchasesAreCompletedBy2 = toPurchasesAreCompletedBy(purchasesAreCompletedBy);
        if (purchasesAreCompletedBy2 != null) {
            Purchases.Companion.getSharedInstance().setPurchasesAreCompletedBy(purchasesAreCompletedBy2);
        }
    }

    public static final void setTrackedEventListener(final Function1 callback) {
        q.g(callback, "callback");
        Purchases.Companion.getSharedInstance().setTrackedEventListener(new TrackedEventListener() { // from class: com.revenuecat.purchases.hybridcommon.b
            @Override // com.revenuecat.purchases.TrackedEventListener
            public final void onEventTracked(FeatureEvent featureEvent) {
                CommonKt.setTrackedEventListener$lambda$15(callback, featureEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTrackedEventListener$lambda$15(Function1 function1, FeatureEvent event) {
        q.g(event, "event");
        function1.invoke(FeatureEventMapperKt.toMap(event));
    }

    public static final void showInAppMessagesIfNeeded(Activity activity) {
        showInAppMessagesIfNeeded$default(activity, null, 2, null);
    }

    public static /* synthetic */ void showInAppMessagesIfNeeded$default(Activity activity, List list, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = null;
        }
        showInAppMessagesIfNeeded(activity, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StoreProduct storeProductForProductId(String str, ProductType productType, String str2, List<? extends StoreProduct> list) {
        Object obj;
        Object next;
        boolean z10;
        Iterator<T> it = list.iterator();
        do {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                StoreProduct storeProduct = (StoreProduct) next;
                z10 = false;
                boolean z11 = q.b(storeProduct.getId(), str) && storeProduct.getType() == productType;
                if (q.b(storeProduct.getPurchasingData().getProductId(), str)) {
                    GoogleStoreProduct googleProduct = GoogleStoreProductKt.getGoogleProduct(storeProduct);
                    if (q.b(googleProduct != null ? googleProduct.getBasePlanId() : null, str2) && storeProduct.getType() == productType) {
                        z10 = true;
                    }
                }
                if (z11) {
                    break;
                }
            }
            return (StoreProduct) obj;
        } while (!z10);
        obj = next;
        return (StoreProduct) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SubscriptionOption subscriptionOptionForIdentifiers(String str, String str2, List<? extends StoreProduct> list) {
        SubscriptionOption subscriptionOption;
        Iterator<T> it = list.iterator();
        do {
            subscriptionOption = null;
            if (!it.hasNext()) {
                break;
            }
            StoreProduct storeProduct = (StoreProduct) it.next();
            SubscriptionOptions subscriptionOptions = storeProduct.getSubscriptionOptions();
            if (subscriptionOptions != null) {
                for (SubscriptionOption subscriptionOption2 : subscriptionOptions) {
                    SubscriptionOption subscriptionOption3 = subscriptionOption2;
                    if (q.b(storeProduct.getPurchasingData().getProductId(), str) && q.b(subscriptionOption3.getId(), str2)) {
                        subscriptionOption = subscriptionOption2;
                        break;
                    }
                }
                subscriptionOption = subscriptionOption;
            }
        } while (subscriptionOption == null);
        return subscriptionOption;
    }

    public static final void syncAttributesAndOfferingsIfNeeded(OnResult onResult) {
        q.g(onResult, "onResult");
        ListenerConversionsKt.syncAttributesAndOfferingsIfNeededWith(Purchases.Companion.getSharedInstance(), new C19291(onResult), new C19302(onResult));
    }

    public static final void syncPurchases() {
        Purchases.syncPurchases$default(Purchases.Companion.getSharedInstance(), null, 1, null);
    }

    public static final PresentedOfferingContext toPresentedOfferingContext(Map<String, ? extends Object> map) {
        q.g(map, "<this>");
        Object obj = map.get("offeringIdentifier");
        PresentedOfferingContext.TargetingContext targetingContext = null;
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            return null;
        }
        Object obj2 = map.get("placementIdentifier");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = map.get("targetingContext");
        Map map2 = obj3 instanceof Map ? (Map) obj3 : null;
        if (map2 != null) {
            Integer numConvertToInt = convertToInt(map2.get("revision"));
            Object obj4 = map2.get("ruleId");
            String str3 = obj4 instanceof String ? (String) obj4 : null;
            if (numConvertToInt != null && str3 != null) {
                targetingContext = new PresentedOfferingContext.TargetingContext(numConvertToInt.intValue(), str3);
            }
        }
        return new PresentedOfferingContext(str, str2, targetingContext);
    }

    private static final PurchasesAreCompletedBy toPurchasesAreCompletedBy(String str) {
        try {
            return PurchasesAreCompletedBy.valueOf(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String toResultName(RedeemWebPurchaseListener.Result result) {
        if (result instanceof RedeemWebPurchaseListener.Result.Success) {
            return "SUCCESS";
        }
        if (result instanceof RedeemWebPurchaseListener.Result.Error) {
            return "ERROR";
        }
        if (q.b(result, RedeemWebPurchaseListener.Result.PurchaseBelongsToOtherUser.INSTANCE)) {
            return "PURCHASE_BELONGS_TO_OTHER_USER";
        }
        if (q.b(result, RedeemWebPurchaseListener.Result.InvalidToken.INSTANCE)) {
            return "INVALID_TOKEN";
        }
        if (result instanceof RedeemWebPurchaseListener.Result.Expired) {
            return "EXPIRED";
        }
        throw new o();
    }

    private static final WebPurchaseRedemption toWebPurchaseRedemption(String str) {
        try {
            return Purchases.Companion.parseAsWebPurchaseRedemption(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Throwable th) {
            errorLog("Error parsing WebPurchaseRedemption from URL: " + str + ". Error: " + th);
            return null;
        }
    }

    public static final void trackAdDisplayed(Map<String, ? extends Object> adData) {
        q.g(adData, "adData");
        Object obj = adData.get("networkName");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = adData.get("mediatorName");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = adData.get("adFormat");
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = adData.get("adUnitId");
        String str4 = obj4 instanceof String ? (String) obj4 : null;
        Object obj5 = adData.get("impressionId");
        String str5 = obj5 instanceof String ? (String) obj5 : null;
        if (str2 == null || str3 == null || str4 == null || str5 == null) {
            errorLog("trackAdDisplayed: Missing required parameters - mediatorName, adFormat, adUnitId, or impressionId");
            return;
        }
        Object obj6 = adData.get("placement");
        Purchases.Companion.getSharedInstance().getAdTracker().trackAdDisplayed(new AdDisplayedData(str, AdMediatorName.Companion.m136fromStringCJOXPJU(str2), AdFormat.Companion.m119fromStringXxFlno4(str3), obj6 instanceof String ? (String) obj6 : null, str4, str5, null));
    }

    public static final void trackAdFailedToLoad(Map<String, ? extends Object> adData) {
        q.g(adData, "adData");
        Object obj = adData.get("mediatorName");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = adData.get("adFormat");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = adData.get("adUnitId");
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        if (str == null || str2 == null || str3 == null) {
            errorLog("trackAdFailedToLoad: Missing required parameters - mediatorName, adFormat, or adUnitId");
            return;
        }
        Object obj4 = adData.get("placement");
        String str4 = obj4 instanceof String ? (String) obj4 : null;
        Object obj5 = adData.get("mediatorErrorCode");
        Number number = obj5 instanceof Number ? (Number) obj5 : null;
        Purchases.Companion.getSharedInstance().getAdTracker().trackAdFailedToLoad(new AdFailedToLoadData(AdMediatorName.Companion.m136fromStringCJOXPJU(str), AdFormat.Companion.m119fromStringXxFlno4(str2), str4, str3, number != null ? Integer.valueOf(number.intValue()) : null, null));
    }

    public static final void trackAdLoaded(Map<String, ? extends Object> adData) {
        q.g(adData, "adData");
        Object obj = adData.get("networkName");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = adData.get("mediatorName");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = adData.get("adFormat");
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = adData.get("adUnitId");
        String str4 = obj4 instanceof String ? (String) obj4 : null;
        Object obj5 = adData.get("impressionId");
        String str5 = obj5 instanceof String ? (String) obj5 : null;
        if (str2 == null || str3 == null || str4 == null || str5 == null) {
            errorLog("trackAdLoaded: Missing required parameters - mediatorName, adFormat, adUnitId, or impressionId");
            return;
        }
        Object obj6 = adData.get("placement");
        Purchases.Companion.getSharedInstance().getAdTracker().trackAdLoaded(new AdLoadedData(str, AdMediatorName.Companion.m136fromStringCJOXPJU(str2), AdFormat.Companion.m119fromStringXxFlno4(str3), obj6 instanceof String ? (String) obj6 : null, str4, str5, null));
    }

    public static final void trackAdOpened(Map<String, ? extends Object> adData) {
        q.g(adData, "adData");
        Object obj = adData.get("networkName");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = adData.get("mediatorName");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = adData.get("adFormat");
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = adData.get("adUnitId");
        String str4 = obj4 instanceof String ? (String) obj4 : null;
        Object obj5 = adData.get("impressionId");
        String str5 = obj5 instanceof String ? (String) obj5 : null;
        if (str2 == null || str3 == null || str4 == null || str5 == null) {
            errorLog("trackAdOpened: Missing required parameters - mediatorName, adFormat, adUnitId, or impressionId");
            return;
        }
        Object obj6 = adData.get("placement");
        Purchases.Companion.getSharedInstance().getAdTracker().trackAdOpened(new AdOpenedData(str, AdMediatorName.Companion.m136fromStringCJOXPJU(str2), AdFormat.Companion.m119fromStringXxFlno4(str3), obj6 instanceof String ? (String) obj6 : null, str4, str5, null));
    }

    public static final void trackAdRevenue(Map<String, ? extends Object> adData) {
        q.g(adData, "adData");
        Object obj = adData.get("networkName");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = adData.get("mediatorName");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = adData.get("adFormat");
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = adData.get("adUnitId");
        String str4 = obj4 instanceof String ? (String) obj4 : null;
        Object obj5 = adData.get("impressionId");
        String str5 = obj5 instanceof String ? (String) obj5 : null;
        Object obj6 = adData.get("revenueMicros");
        Number number = obj6 instanceof Number ? (Number) obj6 : null;
        Long lValueOf = number != null ? Long.valueOf(number.longValue()) : null;
        Object obj7 = adData.get(com.amazon.a.a.o.b.f17850a);
        String str6 = obj7 instanceof String ? (String) obj7 : null;
        Object obj8 = adData.get("precision");
        String str7 = obj8 instanceof String ? (String) obj8 : null;
        if (str2 == null || str3 == null || str4 == null || str5 == null || lValueOf == null || str6 == null || str7 == null) {
            errorLog("trackAdRevenue: Missing required parameters - mediatorName, adFormat, adUnitId, impressionId, revenueMicros, currency, or precision");
            return;
        }
        Object obj9 = adData.get("placement");
        Purchases.Companion.getSharedInstance().getAdTracker().trackAdRevenue(new AdRevenueData(str, AdMediatorName.Companion.m136fromStringCJOXPJU(str2), AdFormat.Companion.m119fromStringXxFlno4(str3), obj9 instanceof String ? (String) obj9 : null, str4, str5, lValueOf.longValue(), str6, AdRevenuePrecision.Companion.m151fromStringQAIqrgA(str7), null));
    }

    public static final void trackCustomPaywallImpression(Map<String, ? extends Object> data) {
        q.g(data, "data");
        Object obj = data.get("paywallId");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = data.get("offeringId");
        Purchases.Companion.getSharedInstance().trackCustomPaywallImpression(new CustomPaywallImpressionParams(str, obj2 instanceof String ? (String) obj2 : null));
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00da  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e6  */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x00e6, please report this as an issue */
    private static final Object validatePurchaseParams(Map<String, ? extends Object> map) {
        PurchasableItem product;
        Object obj = map.get("packageIdentifier");
        PurchasableItem subscriptionOption = null;
        subscriptionOption = null;
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("productIdentifier");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = map.get("optionIdentifier");
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = map.get("googleOldProductId");
        String str4 = obj4 instanceof String ? (String) obj4 : null;
        Object obj5 = map.get("googleReplacementMode");
        Integer num = obj5 instanceof Integer ? (Integer) obj5 : null;
        Object obj6 = map.get("googleIsPersonalizedPrice");
        Boolean bool = obj6 instanceof Boolean ? (Boolean) obj6 : null;
        Object obj7 = map.get("presentedOfferingContext");
        Map<String, Object> mapCastWildcardMapToStringToOptionalAnyMap = castWildcardMapToStringToOptionalAnyMap(obj7 instanceof Map ? (Map) obj7 : null);
        Object obj8 = map.get("type");
        String str5 = obj8 instanceof String ? (String) obj8 : null;
        Object obj9 = map.get("addOnStoreProducts");
        List<Map<String, Object>> listCastWildcardListToListOfStringToAnyMaps = castWildcardListToListOfStringToAnyMaps(obj9 instanceof List ? (List) obj9 : null);
        Object obj10 = map.get("addOnSubscriptionOptions");
        List<Map<String, Object>> listCastWildcardListToListOfStringToAnyMaps2 = castWildcardListToListOfStringToAnyMaps(obj10 instanceof List ? (List) obj10 : null);
        Object obj11 = map.get("addOnPackages");
        List<Map<String, Object>> listCastWildcardListToListOfStringToAnyMaps3 = castWildcardListToListOfStringToAnyMaps(obj11 instanceof List ? (List) obj11 : null);
        if (str != null) {
            subscriptionOption = new PurchasableItem.Package(str);
        } else {
            if (str3 == null || str2 == null) {
                if (str2 != null && str5 != null) {
                    Object obj12 = map.get("googleBasePlanId");
                    product = new PurchasableItem.Product(str2, str5, obj12 instanceof String ? (String) obj12 : null);
                }
                if (product != null) {
                    vb.r.a aVar = p293vb.r.f36884b;
                    return p293vb.r.b(new CommonPurchaseParams(product, str4, num, bool, mapCastWildcardMapToStringToOptionalAnyMap, listCastWildcardListToListOfStringToAnyMaps, listCastWildcardListToListOfStringToAnyMaps2, listCastWildcardListToListOfStringToAnyMaps3));
                }
                vb.r.a aVar2 = p293vb.r.f36884b;
                return p293vb.r.b(s.a(new PurchasesException(new PurchasesError(PurchasesErrorCode.PurchaseInvalidError, "Invalid purchase parameters provided: " + map))));
            }
            subscriptionOption = new PurchasableItem.SubscriptionOption(str2, str3);
        }
        product = subscriptionOption;
        if (product != null) {
            vb.r.a aVar3 = p293vb.r.f36884b;
            return p293vb.r.b(new CommonPurchaseParams(product, str4, num, bool, mapCastWildcardMapToStringToOptionalAnyMap, listCastWildcardListToListOfStringToAnyMaps, listCastWildcardListToListOfStringToAnyMaps2, listCastWildcardListToListOfStringToAnyMaps3));
        }
        vb.r.a aVar4 = p293vb.r.f36884b;
        return p293vb.r.b(s.a(new PurchasesException(new PurchasesError(PurchasesErrorCode.PurchaseInvalidError, "Invalid purchase parameters provided: " + map))));
    }

    public static final void warnLog(String message) {
        q.g(message, "message");
        if (Purchases.Companion.getLogLevel().compareTo(LogLevel.WARN) <= 0) {
            Log.w("PurchasesHybridCommon", message);
        }
    }

    public static final void configure(Context context, String apiKey, String str, String str2, PlatformInfo platformInfo) {
        q.g(context, "context");
        q.g(apiKey, "apiKey");
        q.g(platformInfo, "platformInfo");
        configure$default(context, apiKey, str, str2, platformInfo, null, null, null, null, null, null, null, null, 8160, null);
    }

    public static final void purchasePackage(Activity activity, String packageIdentifier, Map<String, ? extends Object> presentedOfferingContext, String str, Integer num, Boolean bool, OnResult onResult, List<? extends Map<String, ? extends Object>> list) {
        q.g(packageIdentifier, "packageIdentifier");
        q.g(presentedOfferingContext, "presentedOfferingContext");
        q.g(onResult, "onResult");
        purchasePackage$default(activity, packageIdentifier, presentedOfferingContext, str, num, bool, onResult, list, null, null, 768, null);
    }

    public static final void purchaseProduct(Activity activity, String productIdentifier, String type, String str, String str2, Integer num, Boolean bool, Map<String, ? extends Object> map, OnResult onResult, List<? extends Map<String, ? extends Object>> list) {
        q.g(productIdentifier, "productIdentifier");
        q.g(type, "type");
        q.g(onResult, "onResult");
        purchaseProduct$default(activity, productIdentifier, type, str, str2, num, bool, map, onResult, list, null, null, 3072, null);
    }

    public static final void purchaseSubscriptionOption(Activity activity, String productIdentifier, String optionIdentifier, String str, Integer num, Boolean bool, Map<String, ? extends Object> map, OnResult onResult, List<? extends Map<String, ? extends Object>> list) {
        q.g(productIdentifier, "productIdentifier");
        q.g(optionIdentifier, "optionIdentifier");
        q.g(onResult, "onResult");
        purchaseSubscriptionOption$default(activity, productIdentifier, optionIdentifier, str, num, bool, map, onResult, list, null, null, 1536, null);
    }

    public static final void showInAppMessagesIfNeeded(Activity activity, List<? extends InAppMessageType> list) {
        if (activity == null) {
            errorLog("showInAppMessages called with null activity");
        } else if (list == null) {
            Purchases.showInAppMessagesIfNeeded$default(Purchases.Companion.getSharedInstance(), activity, null, 2, null);
        } else {
            Purchases.Companion.getSharedInstance().showInAppMessagesIfNeeded(activity, list);
        }
    }

    public static final void syncPurchases(OnResult onResult) {
        q.g(onResult, "onResult");
        ListenerConversionsKt.syncPurchasesWith(Purchases.Companion.getSharedInstance(), new C19311(onResult), new C19322(onResult));
    }

    public static final void configure(Context context, String apiKey, String str, String str2, PlatformInfo platformInfo, Store store) {
        q.g(context, "context");
        q.g(apiKey, "apiKey");
        q.g(platformInfo, "platformInfo");
        q.g(store, "store");
        configure$default(context, apiKey, str, str2, platformInfo, store, null, null, null, null, null, null, null, 8128, null);
    }

    public static final void purchasePackage(Activity activity, String packageIdentifier, Map<String, ? extends Object> presentedOfferingContext, String str, Integer num, Boolean bool, OnResult onResult, List<? extends Map<String, ? extends Object>> list, List<? extends Map<String, ? extends Object>> list2) {
        q.g(packageIdentifier, "packageIdentifier");
        q.g(presentedOfferingContext, "presentedOfferingContext");
        q.g(onResult, "onResult");
        purchasePackage$default(activity, packageIdentifier, presentedOfferingContext, str, num, bool, onResult, list, list2, null, 512, null);
    }

    public static final void purchaseProduct(Activity activity, String productIdentifier, String type, String str, String str2, Integer num, Boolean bool, Map<String, ? extends Object> map, OnResult onResult, List<? extends Map<String, ? extends Object>> list, List<? extends Map<String, ? extends Object>> list2) {
        q.g(productIdentifier, "productIdentifier");
        q.g(type, "type");
        q.g(onResult, "onResult");
        purchaseProduct$default(activity, productIdentifier, type, str, str2, num, bool, map, onResult, list, list2, null, CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE, null);
    }

    public static final void purchaseSubscriptionOption(Activity activity, String productIdentifier, String optionIdentifier, String str, Integer num, Boolean bool, Map<String, ? extends Object> map, OnResult onResult, List<? extends Map<String, ? extends Object>> list, List<? extends Map<String, ? extends Object>> list2) {
        q.g(productIdentifier, "productIdentifier");
        q.g(optionIdentifier, "optionIdentifier");
        q.g(onResult, "onResult");
        purchaseSubscriptionOption$default(activity, productIdentifier, optionIdentifier, str, num, bool, map, onResult, list, list2, null, 1024, null);
    }

    public static final void configure(Context context, String apiKey, String str, String str2, PlatformInfo platformInfo, Store store, DangerousSettings dangerousSettings) {
        q.g(context, "context");
        q.g(apiKey, "apiKey");
        q.g(platformInfo, "platformInfo");
        q.g(store, "store");
        q.g(dangerousSettings, "dangerousSettings");
        configure$default(context, apiKey, str, str2, platformInfo, store, dangerousSettings, null, null, null, null, null, null, 8064, null);
    }

    public static final void purchasePackage(Activity activity, String packageIdentifier, Map<String, ? extends Object> presentedOfferingContext, String str, Integer num, Boolean bool, OnResult onResult, List<? extends Map<String, ? extends Object>> list, List<? extends Map<String, ? extends Object>> list2, List<? extends Map<String, ? extends Object>> list3) {
        q.g(packageIdentifier, "packageIdentifier");
        q.g(presentedOfferingContext, "presentedOfferingContext");
        q.g(onResult, "onResult");
        try {
            GoogleReplacementMode googleReplacementMode = getGoogleReplacementMode(num);
            if (activity != null) {
                ListenerConversionsCommonKt.getOfferingsWith(Purchases.Companion.getSharedInstance(), new C19201(onResult), new C19212(presentedOfferingContext, onResult, activity, str, googleReplacementMode, bool, list, list2, list3, packageIdentifier));
            } else {
                onResult.onError(PurchasesErrorKt.map$default(new PurchasesError(PurchasesErrorCode.PurchaseInvalidError, "There is no current Activity"), null, 1, null));
            }
        } catch (InvalidReplacementModeException unused) {
            onResult.onError(PurchasesErrorKt.map$default(new PurchasesError(PurchasesErrorCode.UnknownError, "Invalid google replacement mode passed to purchasePackage."), null, 1, null));
        }
    }

    public static final void purchaseProduct(Activity activity, String productIdentifier, String type, String str, String str2, Integer num, Boolean bool, Map<String, ? extends Object> map, OnResult onResult, List<? extends Map<String, ? extends Object>> list, List<? extends Map<String, ? extends Object>> list2, List<? extends Map<String, ? extends Object>> list3) {
        q.g(productIdentifier, "productIdentifier");
        q.g(type, "type");
        q.g(onResult, "onResult");
        try {
            GoogleReplacementMode googleReplacementMode = getGoogleReplacementMode(num);
            ProductType productTypeMapStringToProductType = mapStringToProductType(type);
            if (activity != null) {
                CommonKt$purchaseProduct$onReceiveStoreProducts$1 commonKt$purchaseProduct$onReceiveStoreProducts$1 = new CommonKt$purchaseProduct$onReceiveStoreProducts$1(productIdentifier, productTypeMapStringToProductType, str, activity, map, str2, googleReplacementMode, bool, list, list2, list3, onResult);
                ProductType productType = ProductType.SUBS;
                if (productTypeMapStringToProductType == productType) {
                    String str3 = (String) AbstractC2399p.c0(m.z0(productIdentifier, new String[]{Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR}, false, 0, 6, null));
                    ListenerConversionsCommonKt.getProductsWith(Purchases.Companion.getSharedInstance(), AbstractC2399p.q0(AbstractC2399p.e(str3), addOnProductIdsToFetch(list, list2)), productType, new C19221(onResult), commonKt$purchaseProduct$onReceiveStoreProducts$1);
                    return;
                }
                ListenerConversionsCommonKt.getProductsWith(Purchases.Companion.getSharedInstance(), AbstractC2399p.e(productIdentifier), ProductType.INAPP, new C19232(onResult), commonKt$purchaseProduct$onReceiveStoreProducts$1);
                return;
            }
            onResult.onError(PurchasesErrorKt.map$default(new PurchasesError(PurchasesErrorCode.PurchaseInvalidError, "There is no current Activity"), null, 1, null));
        } catch (InvalidReplacementModeException unused) {
            onResult.onError(PurchasesErrorKt.map$default(new PurchasesError(PurchasesErrorCode.UnknownError, "Invalid google replacement mode passed to purchaseProduct."), null, 1, null));
        }
    }

    public static final void purchaseSubscriptionOption(Activity activity, String productIdentifier, String optionIdentifier, String str, Integer num, Boolean bool, Map<String, ? extends Object> map, OnResult onResult, List<? extends Map<String, ? extends Object>> list, List<? extends Map<String, ? extends Object>> list2, List<? extends Map<String, ? extends Object>> list3) {
        q.g(productIdentifier, "productIdentifier");
        q.g(optionIdentifier, "optionIdentifier");
        q.g(onResult, "onResult");
        Purchases.Companion companion = Purchases.Companion;
        if (companion.getSharedInstance().getStore() != Store.PLAY_STORE) {
            onResult.onError(PurchasesErrorKt.map$default(new PurchasesError(PurchasesErrorCode.UnknownError, "purchaseSubscriptionOption() is only supported on the Play Store."), null, 1, null));
            return;
        }
        try {
            GoogleReplacementMode googleReplacementMode = getGoogleReplacementMode(num);
            if (activity != null) {
                CommonKt$purchaseSubscriptionOption$onReceiveStoreProducts$1 commonKt$purchaseSubscriptionOption$onReceiveStoreProducts$1 = new CommonKt$purchaseSubscriptionOption$onReceiveStoreProducts$1(productIdentifier, optionIdentifier, activity, map, str, bool, list, list2, list3, onResult, googleReplacementMode);
                ListenerConversionsCommonKt.getProductsWith(companion.getSharedInstance(), AbstractC2399p.q0(AbstractC2399p.e(productIdentifier), addOnProductIdsToFetch(list, list2)), ProductType.SUBS, new C19241(onResult), commonKt$purchaseSubscriptionOption$onReceiveStoreProducts$1);
                return;
            }
            onResult.onError(PurchasesErrorKt.map$default(new PurchasesError(PurchasesErrorCode.PurchaseInvalidError, "There is no current Activity"), null, 1, null));
        } catch (InvalidReplacementModeException unused) {
            onResult.onError(PurchasesErrorKt.map$default(new PurchasesError(PurchasesErrorCode.UnknownError, "Invalid google replacement mode passed to purchaseSubscriptionOption."), null, 1, null));
        }
    }

    public static final void configure(Context context, String apiKey, String str, String str2, PlatformInfo platformInfo, Store store, DangerousSettings dangerousSettings, Boolean bool) {
        q.g(context, "context");
        q.g(apiKey, "apiKey");
        q.g(platformInfo, "platformInfo");
        q.g(store, "store");
        q.g(dangerousSettings, "dangerousSettings");
        configure$default(context, apiKey, str, str2, platformInfo, store, dangerousSettings, bool, null, null, null, null, null, 7936, null);
    }

    public static final void configure(Context context, String apiKey, String str, String str2, PlatformInfo platformInfo, Store store, DangerousSettings dangerousSettings, Boolean bool, String str3) {
        q.g(context, "context");
        q.g(apiKey, "apiKey");
        q.g(platformInfo, "platformInfo");
        q.g(store, "store");
        q.g(dangerousSettings, "dangerousSettings");
        configure$default(context, apiKey, str, str2, platformInfo, store, dangerousSettings, bool, str3, null, null, null, null, 7680, null);
    }

    public static final void configure(Context context, String apiKey, String str, String str2, PlatformInfo platformInfo, Store store, DangerousSettings dangerousSettings, Boolean bool, String str3, Boolean bool2) {
        q.g(context, "context");
        q.g(apiKey, "apiKey");
        q.g(platformInfo, "platformInfo");
        q.g(store, "store");
        q.g(dangerousSettings, "dangerousSettings");
        configure$default(context, apiKey, str, str2, platformInfo, store, dangerousSettings, bool, str3, bool2, null, null, null, 7168, null);
    }

    public static final void configure(Context context, String apiKey, String str, String str2, PlatformInfo platformInfo, Store store, DangerousSettings dangerousSettings, Boolean bool, String str3, Boolean bool2, Boolean bool3) {
        q.g(context, "context");
        q.g(apiKey, "apiKey");
        q.g(platformInfo, "platformInfo");
        q.g(store, "store");
        q.g(dangerousSettings, "dangerousSettings");
        configure$default(context, apiKey, str, str2, platformInfo, store, dangerousSettings, bool, str3, bool2, bool3, null, null, 6144, null);
    }

    public static final void configure(Context context, String apiKey, String str, String str2, PlatformInfo platformInfo, Store store, DangerousSettings dangerousSettings, Boolean bool, String str3, Boolean bool2, Boolean bool3, Boolean bool4) {
        q.g(context, "context");
        q.g(apiKey, "apiKey");
        q.g(platformInfo, "platformInfo");
        q.g(store, "store");
        q.g(dangerousSettings, "dangerousSettings");
        configure$default(context, apiKey, str, str2, platformInfo, store, dangerousSettings, bool, str3, bool2, bool3, bool4, null, 4096, null);
    }

    public static final void configure(Context context, String apiKey, String str, String str2, PlatformInfo platformInfo, Store store, DangerousSettings dangerousSettings, Boolean bool, String str3, Boolean bool2, Boolean bool3, Boolean bool4, String str4) {
        PurchasesAreCompletedBy purchasesAreCompletedBy;
        q.g(context, "context");
        q.g(apiKey, "apiKey");
        q.g(platformInfo, "platformInfo");
        q.g(store, "store");
        q.g(dangerousSettings, "dangerousSettings");
        Purchases.Companion.setPlatformInfo(platformInfo);
        PurchasesConfiguration.Builder builderDangerousSettings = new PurchasesConfiguration.Builder(context, apiKey).appUserID(str).store(store).dangerousSettings(dangerousSettings);
        if (str2 != null && (purchasesAreCompletedBy = toPurchasesAreCompletedBy(str2)) != null) {
            builderDangerousSettings.purchasesAreCompletedBy(purchasesAreCompletedBy);
        }
        if (bool != null) {
            builderDangerousSettings.showInAppMessagesAutomatically(bool.booleanValue());
        }
        if (str3 != null) {
            try {
                builderDangerousSettings.entitlementVerificationMode(EntitlementVerificationMode.valueOf(str3));
            } catch (IllegalArgumentException unused) {
                warnLog("Attempted to configure with unknown verification mode: " + str3 + com.amazon.a.a.o.c.a.b.f17916a);
                H h10 = H.f36859a;
            }
        }
        if (bool2 != null) {
            builderDangerousSettings.pendingTransactionsForPrepaidPlansEnabled(bool2.booleanValue());
        }
        if (bool3 != null) {
            builderDangerousSettings.diagnosticsEnabled(bool3.booleanValue());
        }
        if (bool4 != null) {
            builderDangerousSettings.automaticDeviceIdentifierCollectionEnabled(bool4.booleanValue());
        }
        if (str4 != null) {
            builderDangerousSettings.preferredUILocaleOverride(str4);
        }
        Purchases.Companion.configure(builderDangerousSettings.build());
    }
}
