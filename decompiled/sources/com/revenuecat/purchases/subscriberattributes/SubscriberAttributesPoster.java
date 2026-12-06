package com.revenuecat.purchases.subscriberattributes;

import Jb.n;
import com.revenuecat.purchases.PurchasesError;
import com.revenuecat.purchases.PurchasesErrorCode;
import com.revenuecat.purchases.common.BackendHelper;
import com.revenuecat.purchases.common.Delay;
import com.revenuecat.purchases.common.SubscriberAttributeError;
import com.revenuecat.purchases.common.networking.Endpoint;
import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.H;
import p293vb.w;
import p306wb.AbstractC2399p;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class SubscriberAttributesPoster {
    private final BackendHelper backendHelper;

    /* JADX INFO: renamed from: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesPoster$postSubscriberAttributes$1, reason: invalid class name */
    static final class AnonymousClass1 extends r implements Function1 {
        final /* synthetic */ n $onErrorHandler;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(n nVar) {
            super(1);
            this.$onErrorHandler = nVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((PurchasesError) obj);
            return H.f36859a;
        }

        public final void invoke(PurchasesError error) {
            q.g(error, "error");
            this.$onErrorHandler.invoke(error, Boolean.FALSE, AbstractC2399p.k());
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesPoster$postSubscriberAttributes$2, reason: invalid class name */
    static final class AnonymousClass2 extends r implements n {
        final /* synthetic */ n $onErrorHandler;
        final /* synthetic */ Function0 $onSuccessHandler;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Function0 function0, n nVar) {
            super(3);
            this.$onSuccessHandler = function0;
            this.$onErrorHandler = nVar;
        }

        @Override // Jb.n
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
            invoke((PurchasesError) obj, ((Number) obj2).intValue(), (JSONObject) obj3);
            return H.f36859a;
        }

        public final void invoke(PurchasesError purchasesError, int i10, JSONObject body) throws JSONException {
            H h10;
            q.g(body, "body");
            if (purchasesError != null) {
                n nVar = this.$onErrorHandler;
                boolean zIsServerError = RCHTTPStatusCodes.INSTANCE.isServerError(i10);
                boolean z10 = false;
                boolean z11 = i10 == 404;
                if (!zIsServerError && !z11) {
                    z10 = true;
                }
                List<SubscriberAttributeError> listK = AbstractC2399p.k();
                if (purchasesError.getCode() == PurchasesErrorCode.InvalidSubscriberAttributesError) {
                    listK = BackendHelpersKt.getAttributeErrors(body);
                }
                nVar.invoke(purchasesError, Boolean.valueOf(z10), listK);
                h10 = H.f36859a;
            } else {
                h10 = null;
            }
            if (h10 == null) {
                this.$onSuccessHandler.invoke();
            }
        }
    }

    public SubscriberAttributesPoster(BackendHelper backendHelper) {
        q.g(backendHelper, "backendHelper");
        this.backendHelper = backendHelper;
    }

    public final void postSubscriberAttributes(Map<String, ? extends Map<String, ? extends Object>> attributes, String appUserID, Function0 onSuccessHandler, n onErrorHandler) {
        q.g(attributes, "attributes");
        q.g(appUserID, "appUserID");
        q.g(onSuccessHandler, "onSuccessHandler");
        q.g(onErrorHandler, "onErrorHandler");
        this.backendHelper.performRequest(new Endpoint.PostAttributes(appUserID), L.f(w.a("attributes", attributes)), null, Delay.DEFAULT, new AnonymousClass1(onErrorHandler), new AnonymousClass2(onSuccessHandler, onErrorHandler));
    }
}
