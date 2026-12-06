package com.revenuecat.purchases.google;

import com.android.billingclient.api.C1336i;
import com.revenuecat.purchases.LogHandler;
import com.revenuecat.purchases.common.LogWrapperKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.q;
import p167m2.n;
import p167m2.o;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class BillingClientParamBuildersKt {
    public static final C1336i buildQueryProductDetailsParams(String str, Set<String> productIds) throws QueryProductDetailsParamsBuilderException {
        q.g(str, "<this>");
        q.g(productIds, "productIds");
        ArrayList arrayList = new ArrayList(AbstractC2399p.u(productIds, 10));
        Iterator<T> it = productIds.iterator();
        while (it.hasNext()) {
            arrayList.add(C1336i.b.a().b((String) it.next()).c(str).a());
        }
        try {
            C1336i c1336iA = C1336i.a().b(arrayList).a();
            q.f(c1336iA, "{\n        QueryProductDe…roductList).build()\n    }");
            return c1336iA;
        } catch (ExceptionInInitializerError e10) {
            LogHandler currentLogHandler = LogWrapperKt.getCurrentLogHandler();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Error while building QueryProductDetailsParams in Billing client");
            sb2.append(": ");
            sb2.append(e10.getMessage());
            sb2.append(". Caused by: ");
            Throwable cause = e10.getCause();
            sb2.append(cause != null ? cause.getMessage() : null);
            currentLogHandler.e("[Purchases] - ERROR", sb2.toString(), e10);
            throw new QueryProductDetailsParamsBuilderException("Error while building QueryProductDetailsParams in Billing client", e10.getCause());
        }
    }

    public static final n buildQueryPurchaseHistoryParams(String str) {
        q.g(str, "<this>");
        if (q.b(str, "inapp") ? true : q.b(str, "subs")) {
            return n.a().b(str).a();
        }
        return null;
    }

    public static final o buildQueryPurchasesParams(String str) {
        q.g(str, "<this>");
        if (q.b(str, "inapp") ? true : q.b(str, "subs")) {
            return o.a().b(str).a();
        }
        return null;
    }
}
