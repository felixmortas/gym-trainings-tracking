package com.revenuecat.purchases;

import android.content.Context;
import com.revenuecat.purchases.interfaces.Callback;
import java.util.List;
import p293vb.r;
import p293vb.s;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class CoroutinesExtensionsCommonKt {

    /* JADX INFO: renamed from: com.revenuecat.purchases.CoroutinesExtensionsCommonKt$awaitGetProductsResult$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.f(c = "com.revenuecat.purchases.CoroutinesExtensionsCommonKt", f = "CoroutinesExtensionsCommon.kt", l = {171}, m = "awaitGetProductsResult")
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.d {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.result = obj;
            this.label |= androidx.customview.widget.a.INVALID_ID;
            Object objAwaitGetProductsResult = CoroutinesExtensionsCommonKt.awaitGetProductsResult(null, null, null, this);
            return objAwaitGetProductsResult == Bb.b.e() ? objAwaitGetProductsResult : r.a(objAwaitGetProductsResult);
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.CoroutinesExtensionsCommonKt$awaitOfferingsResult$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.f(c = "com.revenuecat.purchases.CoroutinesExtensionsCommonKt", f = "CoroutinesExtensionsCommon.kt", l = {50}, m = "awaitOfferingsResult")
    static final class C18081 extends kotlin.coroutines.jvm.internal.d {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C18081(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.result = obj;
            this.label |= androidx.customview.widget.a.INVALID_ID;
            Object objAwaitOfferingsResult = CoroutinesExtensionsCommonKt.awaitOfferingsResult(null, this);
            return objAwaitOfferingsResult == Bb.b.e() ? objAwaitOfferingsResult : r.a(objAwaitOfferingsResult);
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.CoroutinesExtensionsCommonKt$awaitPurchaseResult$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.f(c = "com.revenuecat.purchases.CoroutinesExtensionsCommonKt", f = "CoroutinesExtensionsCommon.kt", l = {109}, m = "awaitPurchaseResult")
    static final class C18091 extends kotlin.coroutines.jvm.internal.d {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C18091(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.result = obj;
            this.label |= androidx.customview.widget.a.INVALID_ID;
            Object objAwaitPurchaseResult = CoroutinesExtensionsCommonKt.awaitPurchaseResult(null, null, this);
            return objAwaitPurchaseResult == Bb.b.e() ? objAwaitPurchaseResult : r.a(objAwaitPurchaseResult);
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.CoroutinesExtensionsCommonKt$awaitRestoreResult$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.f(c = "com.revenuecat.purchases.CoroutinesExtensionsCommonKt", f = "CoroutinesExtensionsCommon.kt", l = {230}, m = "awaitRestoreResult")
    static final class C18101 extends kotlin.coroutines.jvm.internal.d {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C18101(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.result = obj;
            this.label |= androidx.customview.widget.a.INVALID_ID;
            Object objAwaitRestoreResult = CoroutinesExtensionsCommonKt.awaitRestoreResult(null, this);
            return objAwaitRestoreResult == Bb.b.e() ? objAwaitRestoreResult : r.a(objAwaitRestoreResult);
        }
    }

    public static final /* synthetic */ Object awaitCanMakePayments(Purchases.Companion companion, Context context, List list, Ab.d dVar) throws Throwable {
        final Ab.i iVar = new Ab.i(Bb.b.c(dVar));
        companion.canMakePayments(context, list, new Callback() { // from class: com.revenuecat.purchases.CoroutinesExtensionsCommonKt$awaitCanMakePayments$2$1
            @Override // com.revenuecat.purchases.interfaces.Callback
            public final void onReceived(Boolean bool) {
                iVar.resumeWith(r.b(bool));
            }
        });
        Object objA = iVar.a();
        if (objA == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objA;
    }

    public static /* synthetic */ Object awaitCanMakePayments$default(Purchases.Companion companion, Context context, List list, Ab.d dVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = AbstractC2399p.k();
        }
        return awaitCanMakePayments(companion, context, list, dVar);
    }

    public static final /* synthetic */ Object awaitGetProducts(Purchases purchases, List list, ProductType productType, Ab.d dVar) throws Throwable {
        Ab.i iVar = new Ab.i(Bb.b.c(dVar));
        ListenerConversionsCommonKt.getProductsWith(purchases, list, productType, new CoroutinesExtensionsCommonKt$awaitGetProducts$2$2(iVar), new CoroutinesExtensionsCommonKt$awaitGetProducts$2$1(iVar));
        Object objA = iVar.a();
        if (objA == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objA;
    }

    public static /* synthetic */ Object awaitGetProducts$default(Purchases purchases, List list, ProductType productType, Ab.d dVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            productType = null;
        }
        return awaitGetProducts(purchases, list, productType, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final /* synthetic */ Object awaitGetProductsResult(Purchases purchases, List list, ProductType productType, Ab.d dVar) throws Throwable {
        AnonymousClass1 anonymousClass1;
        if (dVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) dVar;
            int i10 = anonymousClass1.label;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                anonymousClass1.label = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                anonymousClass1 = new AnonymousClass1(dVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(dVar);
        }
        Object objA = anonymousClass1.result;
        Object objE = Bb.b.e();
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            s.b(objA);
            anonymousClass1.L$0 = purchases;
            anonymousClass1.L$1 = list;
            anonymousClass1.L$2 = productType;
            anonymousClass1.label = 1;
            Ab.i iVar = new Ab.i(Bb.b.c(anonymousClass1));
            ListenerConversionsCommonKt.getProductsWith(purchases, list, productType, new CoroutinesExtensionsCommonKt$awaitGetProductsResult$2$1(iVar), new CoroutinesExtensionsCommonKt$awaitGetProductsResult$2$2(iVar));
            objA = iVar.a();
            if (objA == Bb.b.e()) {
                kotlin.coroutines.jvm.internal.h.c(anonymousClass1);
            }
            if (objA == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(objA);
        }
        return ((r) objA).j();
    }

    public static /* synthetic */ Object awaitGetProductsResult$default(Purchases purchases, List list, ProductType productType, Ab.d dVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            productType = null;
        }
        return awaitGetProductsResult(purchases, list, productType, dVar);
    }

    public static final /* synthetic */ Object awaitOfferings(Purchases purchases, Ab.d dVar) throws Throwable {
        Ab.i iVar = new Ab.i(Bb.b.c(dVar));
        ListenerConversionsCommonKt.getOfferingsWith(purchases, new CoroutinesExtensionsCommonKt$awaitOfferings$2$2(iVar), new CoroutinesExtensionsCommonKt$awaitOfferings$2$1(iVar));
        Object objA = iVar.a();
        if (objA == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final /* synthetic */ Object awaitOfferingsResult(Purchases purchases, Ab.d dVar) throws Throwable {
        C18081 c18081;
        if (dVar instanceof C18081) {
            c18081 = (C18081) dVar;
            int i10 = c18081.label;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c18081.label = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c18081 = new C18081(dVar);
            }
        } else {
            c18081 = new C18081(dVar);
        }
        Object objA = c18081.result;
        Object objE = Bb.b.e();
        int i11 = c18081.label;
        if (i11 == 0) {
            s.b(objA);
            c18081.L$0 = purchases;
            c18081.label = 1;
            Ab.i iVar = new Ab.i(Bb.b.c(c18081));
            ListenerConversionsCommonKt.getOfferingsWith(purchases, new CoroutinesExtensionsCommonKt$awaitOfferingsResult$2$1(iVar), new CoroutinesExtensionsCommonKt$awaitOfferingsResult$2$2(iVar));
            objA = iVar.a();
            if (objA == Bb.b.e()) {
                kotlin.coroutines.jvm.internal.h.c(c18081);
            }
            if (objA == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(objA);
        }
        return ((r) objA).j();
    }

    public static final /* synthetic */ Object awaitPurchase(Purchases purchases, PurchaseParams purchaseParams, Ab.d dVar) throws Throwable {
        Ab.i iVar = new Ab.i(Bb.b.c(dVar));
        purchases.purchase(purchaseParams, ListenerConversionsCommonKt.purchaseCompletedCallback(new CoroutinesExtensionsCommonKt$awaitPurchase$2$1(iVar), new CoroutinesExtensionsCommonKt$awaitPurchase$2$2(iVar)));
        Object objA = iVar.a();
        if (objA == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final /* synthetic */ Object awaitPurchaseResult(Purchases purchases, PurchaseParams purchaseParams, Ab.d dVar) throws Throwable {
        C18091 c18091;
        if (dVar instanceof C18091) {
            c18091 = (C18091) dVar;
            int i10 = c18091.label;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c18091.label = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c18091 = new C18091(dVar);
            }
        } else {
            c18091 = new C18091(dVar);
        }
        Object objA = c18091.result;
        Object objE = Bb.b.e();
        int i11 = c18091.label;
        if (i11 == 0) {
            s.b(objA);
            c18091.L$0 = purchases;
            c18091.L$1 = purchaseParams;
            c18091.label = 1;
            Ab.i iVar = new Ab.i(Bb.b.c(c18091));
            purchases.purchase(purchaseParams, ListenerConversionsCommonKt.purchaseCompletedCallback(new CoroutinesExtensionsCommonKt$awaitPurchaseResult$2$1(iVar), new CoroutinesExtensionsCommonKt$awaitPurchaseResult$2$2(iVar)));
            objA = iVar.a();
            if (objA == Bb.b.e()) {
                kotlin.coroutines.jvm.internal.h.c(c18091);
            }
            if (objA == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(objA);
        }
        return ((r) objA).j();
    }

    public static final /* synthetic */ Object awaitRestore(Purchases purchases, Ab.d dVar) throws Throwable {
        Ab.i iVar = new Ab.i(Bb.b.c(dVar));
        ListenerConversionsCommonKt.restorePurchasesWith(purchases, new CoroutinesExtensionsCommonKt$awaitRestore$2$1(iVar), new CoroutinesExtensionsCommonKt$awaitRestore$2$2(iVar));
        Object objA = iVar.a();
        if (objA == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final /* synthetic */ Object awaitRestoreResult(Purchases purchases, Ab.d dVar) throws Throwable {
        C18101 c18101;
        if (dVar instanceof C18101) {
            c18101 = (C18101) dVar;
            int i10 = c18101.label;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c18101.label = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c18101 = new C18101(dVar);
            }
        } else {
            c18101 = new C18101(dVar);
        }
        Object objA = c18101.result;
        Object objE = Bb.b.e();
        int i11 = c18101.label;
        if (i11 == 0) {
            s.b(objA);
            c18101.L$0 = purchases;
            c18101.label = 1;
            Ab.i iVar = new Ab.i(Bb.b.c(c18101));
            ListenerConversionsCommonKt.restorePurchasesWith(purchases, new CoroutinesExtensionsCommonKt$awaitRestoreResult$2$1(iVar), new CoroutinesExtensionsCommonKt$awaitRestoreResult$2$2(iVar));
            objA = iVar.a();
            if (objA == Bb.b.e()) {
                kotlin.coroutines.jvm.internal.h.c(c18101);
            }
            if (objA == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(objA);
        }
        return ((r) objA).j();
    }

    public static final Object awaitStorefrontCountryCode(Purchases purchases, Ab.d dVar) throws Throwable {
        Ab.i iVar = new Ab.i(Bb.b.c(dVar));
        ListenerConversionsCommonKt.getStorefrontCountryCodeWith(purchases, new CoroutinesExtensionsCommonKt$awaitStorefrontCountryCode$2$2(iVar), new CoroutinesExtensionsCommonKt$awaitStorefrontCountryCode$2$1(iVar));
        Object objA = iVar.a();
        if (objA == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objA;
    }
}
