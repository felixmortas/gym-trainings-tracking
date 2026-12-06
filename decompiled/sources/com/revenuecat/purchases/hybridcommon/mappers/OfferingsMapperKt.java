package com.revenuecat.purchases.hybridcommon.mappers;

import Ab.d;
import Bb.b;
import Tb.AbstractC0928g;
import Tb.AbstractC0932i;
import Tb.G;
import Tb.J;
import com.revenuecat.purchases.Offering;
import com.revenuecat.purchases.Offerings;
import com.revenuecat.purchases.Package;
import com.revenuecat.purchases.PresentedOfferingContext;
import com.revenuecat.purchases.hybridcommon.CommonKt;
import io.sentry.protocol.SentryThread;
import io.sentry.protocol.ViewHierarchyNode;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p293vb.H;
import p293vb.q;
import p293vb.s;
import p293vb.w;
import p306wb.AbstractC2399p;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class OfferingsMapperKt {

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.mappers.OfferingsMapperKt$mapAsync$1, reason: invalid class name */
    @f(c = "com.revenuecat.purchases.hybridcommon.mappers.OfferingsMapperKt$mapAsync$1", f = "OfferingsMapper.kt", l = {21}, m = "invokeSuspend")
    static final class AnonymousClass1 extends l implements Function2 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Offerings $this_mapAsync;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Function1 function1, Offerings offerings, d dVar) {
            super(2, dVar);
            this.$callback = function1;
            this.$this_mapAsync = offerings;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.$callback, this.$this_mapAsync, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, d dVar) {
            return ((AnonymousClass1) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = b.e();
            int i10 = this.label;
            if (i10 == 0) {
                s.b(obj);
                G mapperDispatcher = MappersHelpersKt.getMapperDispatcher();
                OfferingsMapperKt$mapAsync$1$map$1 offeringsMapperKt$mapAsync$1$map$1 = new OfferingsMapperKt$mapAsync$1$map$1(this.$this_mapAsync, null);
                this.label = 1;
                obj = AbstractC0928g.g(mapperDispatcher, offeringsMapperKt$mapAsync$1$map$1, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            this.$callback.invoke((Map) obj);
            return H.f36859a;
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.hybridcommon.mappers.OfferingsMapperKt$mapAsync$2, reason: invalid class name */
    @f(c = "com.revenuecat.purchases.hybridcommon.mappers.OfferingsMapperKt$mapAsync$2", f = "OfferingsMapper.kt", l = {50}, m = "invokeSuspend")
    static final class AnonymousClass2 extends l implements Function2 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Offering $this_mapAsync;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Function1 function1, Offering offering, d dVar) {
            super(2, dVar);
            this.$callback = function1;
            this.$this_mapAsync = offering;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(Object obj, d dVar) {
            return new AnonymousClass2(this.$callback, this.$this_mapAsync, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, d dVar) {
            return ((AnonymousClass2) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = b.e();
            int i10 = this.label;
            if (i10 == 0) {
                s.b(obj);
                G mapperDispatcher = MappersHelpersKt.getMapperDispatcher();
                OfferingsMapperKt$mapAsync$2$map$1 offeringsMapperKt$mapAsync$2$map$1 = new OfferingsMapperKt$mapAsync$2$map$1(this.$this_mapAsync, null);
                this.label = 1;
                obj = AbstractC0928g.g(mapperDispatcher, offeringsMapperKt$mapAsync$2$map$1, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            this.$callback.invoke((Map) obj);
            return H.f36859a;
        }
    }

    public static final PresentedOfferingContext createPresentedOfferingContextFromMap(Map<String, ? extends Object> map) {
        if (map != null) {
            return CommonKt.toPresentedOfferingContext(map);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, Object> map(Offerings offerings) {
        Map<String, Offering> all = offerings.getAll();
        LinkedHashMap linkedHashMap = new LinkedHashMap(L.e(all.size()));
        Iterator<T> it = all.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), map((Offering) entry.getValue()));
        }
        q qVarA = w.a("all", linkedHashMap);
        Offering current = offerings.getCurrent();
        return L.k(qVarA, w.a(SentryThread.JsonKeys.CURRENT, current != null ? map(current) : null));
    }

    public static final void mapAsync(Offerings offerings, Function1 callback) {
        kotlin.jvm.internal.q.g(offerings, "<this>");
        kotlin.jvm.internal.q.g(callback, "callback");
        AbstractC0932i.d(MappersHelpersKt.getMainScope(), null, null, new AnonymousClass1(callback, offerings, null), 3, null);
    }

    public static final void mapAsync(Offering offering, Function1 callback) {
        kotlin.jvm.internal.q.g(offering, "<this>");
        kotlin.jvm.internal.q.g(callback, "callback");
        AbstractC0932i.d(MappersHelpersKt.getMainScope(), null, null, new AnonymousClass2(callback, offering, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, Object> map(Offering offering) {
        q qVarA = w.a(ViewHierarchyNode.JsonKeys.IDENTIFIER, offering.getIdentifier());
        q qVarA2 = w.a("serverDescription", offering.getServerDescription());
        q qVarA3 = w.a("metadata", offering.getMetadata());
        List<Package> availablePackages = offering.getAvailablePackages();
        ArrayList arrayList = new ArrayList(AbstractC2399p.u(availablePackages, 10));
        Iterator<T> it = availablePackages.iterator();
        while (it.hasNext()) {
            arrayList.add(map((Package) it.next()));
        }
        q qVarA4 = w.a("availablePackages", arrayList);
        Package lifetime = offering.getLifetime();
        q qVarA5 = w.a("lifetime", lifetime != null ? map(lifetime) : null);
        Package annual = offering.getAnnual();
        q qVarA6 = w.a("annual", annual != null ? map(annual) : null);
        Package sixMonth = offering.getSixMonth();
        q qVarA7 = w.a("sixMonth", sixMonth != null ? map(sixMonth) : null);
        Package threeMonth = offering.getThreeMonth();
        q qVarA8 = w.a("threeMonth", threeMonth != null ? map(threeMonth) : null);
        Package twoMonth = offering.getTwoMonth();
        q qVarA9 = w.a("twoMonth", twoMonth != null ? map(twoMonth) : null);
        Package monthly = offering.getMonthly();
        q qVarA10 = w.a("monthly", monthly != null ? map(monthly) : null);
        Package weekly = offering.getWeekly();
        q qVarA11 = w.a("weekly", weekly != null ? map(weekly) : null);
        URL webCheckoutURL = offering.getWebCheckoutURL();
        return L.k(qVarA, qVarA2, qVarA3, qVarA4, qVarA5, qVarA6, qVarA7, qVarA8, qVarA9, qVarA10, qVarA11, w.a("webCheckoutUrl", webCheckoutURL != null ? webCheckoutURL.toString() : null));
    }

    public static final Map<String, Object> map(Package r10) {
        kotlin.jvm.internal.q.g(r10, "<this>");
        q qVarA = w.a(ViewHierarchyNode.JsonKeys.IDENTIFIER, r10.getIdentifier());
        q qVarA2 = w.a("packageType", r10.getPackageType().name());
        q qVarA3 = w.a("product", StoreProductMapperKt.map(r10.getProduct()));
        q qVarA4 = w.a("offeringIdentifier", r10.getPresentedOfferingContext().getOfferingIdentifier());
        q qVarA5 = w.a("presentedOfferingContext", map(r10.getPresentedOfferingContext()));
        URL webCheckoutURL = r10.getWebCheckoutURL();
        return L.k(qVarA, qVarA2, qVarA3, qVarA4, qVarA5, w.a("webCheckoutUrl", webCheckoutURL != null ? webCheckoutURL.toString() : null));
    }

    public static final Map<String, Object> map(PresentedOfferingContext presentedOfferingContext) {
        kotlin.jvm.internal.q.g(presentedOfferingContext, "<this>");
        q qVarA = w.a("offeringIdentifier", presentedOfferingContext.getOfferingIdentifier());
        q qVarA2 = w.a("placementIdentifier", presentedOfferingContext.getPlacementIdentifier());
        PresentedOfferingContext.TargetingContext targetingContext = presentedOfferingContext.getTargetingContext();
        return L.k(qVarA, qVarA2, w.a("targetingContext", targetingContext != null ? map(targetingContext) : null));
    }

    public static final Map<String, Object> map(PresentedOfferingContext.TargetingContext targetingContext) {
        kotlin.jvm.internal.q.g(targetingContext, "<this>");
        return L.k(w.a("revision", Integer.valueOf(targetingContext.getRevision())), w.a("ruleId", targetingContext.getRuleId()));
    }
}
