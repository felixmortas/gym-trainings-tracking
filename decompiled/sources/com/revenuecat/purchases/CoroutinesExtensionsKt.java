package com.revenuecat.purchases;

import com.revenuecat.purchases.customercenter.CustomerCenterConfigData;
import com.revenuecat.purchases.interfaces.GetCustomerCenterConfigCallback;
import java.util.Map;
import kotlin.jvm.internal.q;
import p293vb.r;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class CoroutinesExtensionsKt {
    @InternalRevenueCatAPI
    public static final /* synthetic */ Object awaitCreateSupportTicket(Purchases purchases, String str, String str2, Ab.d dVar) throws Throwable {
        Ab.i iVar = new Ab.i(Bb.b.c(dVar));
        purchases.createSupportTicket(str, str2, new CoroutinesExtensionsKt$awaitCreateSupportTicket$2$1(iVar), new CoroutinesExtensionsKt$awaitCreateSupportTicket$2$2(iVar));
        Object objA = iVar.a();
        if (objA == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objA;
    }

    @InternalRevenueCatAPI
    public static final /* synthetic */ Object awaitCustomerCenterConfigData(Purchases purchases, Ab.d dVar) throws Throwable {
        final Ab.i iVar = new Ab.i(Bb.b.c(dVar));
        purchases.getCustomerCenterConfigData$purchases_defaultsBc8Release(new GetCustomerCenterConfigCallback() { // from class: com.revenuecat.purchases.CoroutinesExtensionsKt$awaitCustomerCenterConfigData$2$1
            @Override // com.revenuecat.purchases.interfaces.GetCustomerCenterConfigCallback
            public void onError(PurchasesError error) {
                q.g(error, "error");
                Ab.d dVar2 = iVar;
                r.a aVar = r.f36884b;
                dVar2.resumeWith(r.b(s.a(new PurchasesException(error))));
            }

            @Override // com.revenuecat.purchases.interfaces.GetCustomerCenterConfigCallback
            public void onSuccess(CustomerCenterConfigData customerCenterConfig) {
                q.g(customerCenterConfig, "customerCenterConfig");
                iVar.resumeWith(r.b(customerCenterConfig));
            }
        });
        Object objA = iVar.a();
        if (objA == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objA;
    }

    public static final /* synthetic */ Object awaitCustomerInfo(Purchases purchases, CacheFetchPolicy cacheFetchPolicy, Ab.d dVar) throws Throwable {
        Ab.i iVar = new Ab.i(Bb.b.c(dVar));
        ListenerConversionsKt.getCustomerInfoWith(purchases, cacheFetchPolicy, new CoroutinesExtensionsKt$awaitCustomerInfo$2$2(iVar), new CoroutinesExtensionsKt$awaitCustomerInfo$2$1(iVar));
        Object objA = iVar.a();
        if (objA == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objA;
    }

    public static /* synthetic */ Object awaitCustomerInfo$default(Purchases purchases, CacheFetchPolicy cacheFetchPolicy, Ab.d dVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cacheFetchPolicy = CacheFetchPolicy.Companion.m49default();
        }
        return awaitCustomerInfo(purchases, cacheFetchPolicy, dVar);
    }

    public static final /* synthetic */ Object awaitGetVirtualCurrencies(Purchases purchases, Ab.d dVar) throws Throwable {
        Ab.i iVar = new Ab.i(Bb.b.c(dVar));
        ListenerConversionsKt.getVirtualCurrenciesWith(purchases, new CoroutinesExtensionsKt$awaitGetVirtualCurrencies$2$1(iVar), new CoroutinesExtensionsKt$awaitGetVirtualCurrencies$2$2(iVar));
        Object objA = iVar.a();
        if (objA == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objA;
    }

    public static final /* synthetic */ Object awaitLogIn(Purchases purchases, String str, Ab.d dVar) throws Throwable {
        Ab.i iVar = new Ab.i(Bb.b.c(dVar));
        ListenerConversionsKt.logInWith(purchases, str, new CoroutinesExtensionsKt$awaitLogIn$2$1(iVar), new CoroutinesExtensionsKt$awaitLogIn$2$2(iVar));
        Object objA = iVar.a();
        if (objA == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objA;
    }

    public static final /* synthetic */ Object awaitLogOut(Purchases purchases, Ab.d dVar) throws Throwable {
        Ab.i iVar = new Ab.i(Bb.b.c(dVar));
        ListenerConversionsKt.logOutWith(purchases, new CoroutinesExtensionsKt$awaitLogOut$2$1(iVar), new CoroutinesExtensionsKt$awaitLogOut$2$2(iVar));
        Object objA = iVar.a();
        if (objA == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objA;
    }

    public static final /* synthetic */ Object awaitSetAppstackAttributionParams(Purchases purchases, Map map, Ab.d dVar) throws Throwable {
        Ab.i iVar = new Ab.i(Bb.b.c(dVar));
        purchases.setAppstackAttributionParams(map, ListenerConversionsKt.syncAttributesAndOfferingsListener(new CoroutinesExtensionsKt$awaitSetAppstackAttributionParams$2$1(iVar), new CoroutinesExtensionsKt$awaitSetAppstackAttributionParams$2$2(iVar)));
        Object objA = iVar.a();
        if (objA == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objA;
    }

    @ExperimentalPreviewRevenueCatPurchasesAPI
    public static final Object awaitStorefrontLocale(Purchases purchases, Ab.d dVar) throws Throwable {
        Ab.i iVar = new Ab.i(Bb.b.c(dVar));
        ListenerConversionsKt.getStorefrontLocaleWith(purchases, new CoroutinesExtensionsKt$awaitStorefrontLocale$2$2(iVar), new CoroutinesExtensionsKt$awaitStorefrontLocale$2$1(iVar));
        Object objA = iVar.a();
        if (objA == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objA;
    }

    public static final /* synthetic */ Object awaitSyncAttributesAndOfferingsIfNeeded(Purchases purchases, Ab.d dVar) throws Throwable {
        Ab.i iVar = new Ab.i(Bb.b.c(dVar));
        ListenerConversionsKt.syncAttributesAndOfferingsIfNeededWith(purchases, new CoroutinesExtensionsKt$awaitSyncAttributesAndOfferingsIfNeeded$2$2(iVar), new CoroutinesExtensionsKt$awaitSyncAttributesAndOfferingsIfNeeded$2$1(iVar));
        Object objA = iVar.a();
        if (objA == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objA;
    }

    public static final /* synthetic */ Object awaitSyncPurchases(Purchases purchases, Ab.d dVar) throws Throwable {
        Ab.i iVar = new Ab.i(Bb.b.c(dVar));
        ListenerConversionsKt.syncPurchasesWith(purchases, new CoroutinesExtensionsKt$awaitSyncPurchases$2$2(iVar), new CoroutinesExtensionsKt$awaitSyncPurchases$2$1(iVar));
        Object objA = iVar.a();
        if (objA == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objA;
    }

    public static final /* synthetic */ Object getAmazonLWAConsentStatus(Purchases purchases, Ab.d dVar) throws Throwable {
        Ab.i iVar = new Ab.i(Bb.b.c(dVar));
        ListenerConversionsKt.getAmazonLWAConsentStatusWith(purchases, new CoroutinesExtensionsKt$getAmazonLWAConsentStatus$2$2(iVar), new CoroutinesExtensionsKt$getAmazonLWAConsentStatus$2$1(iVar));
        Object objA = iVar.a();
        if (objA == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objA;
    }
}
