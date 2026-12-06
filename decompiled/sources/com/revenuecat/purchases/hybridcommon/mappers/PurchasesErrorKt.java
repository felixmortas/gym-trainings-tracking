package com.revenuecat.purchases.hybridcommon.mappers;

import com.revenuecat.purchases.PurchasesError;
import com.revenuecat.purchases.hybridcommon.ErrorContainer;
import java.util.Map;
import kotlin.jvm.internal.q;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class PurchasesErrorKt {
    public static final ErrorContainer map(PurchasesError purchasesError, Map<String, ? extends Object> extra) {
        q.g(purchasesError, "<this>");
        q.g(extra, "extra");
        int code = purchasesError.getCode().getCode();
        String message = purchasesError.getMessage();
        p293vb.q qVarA = w.a("code", Integer.valueOf(purchasesError.getCode().getCode()));
        p293vb.q qVarA2 = w.a("message", purchasesError.getMessage());
        p293vb.q qVarA3 = w.a("readableErrorCode", purchasesError.getCode().name());
        p293vb.q qVarA4 = w.a("readable_error_code", purchasesError.getCode().name());
        String underlyingErrorMessage = purchasesError.getUnderlyingErrorMessage();
        if (underlyingErrorMessage == null) {
            underlyingErrorMessage = "";
        }
        return new ErrorContainer(code, message, L.o(L.k(qVarA, qVarA2, qVarA3, qVarA4, w.a("underlyingErrorMessage", underlyingErrorMessage)), extra));
    }

    public static /* synthetic */ ErrorContainer map$default(PurchasesError purchasesError, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = L.h();
        }
        return map(purchasesError, map);
    }
}
