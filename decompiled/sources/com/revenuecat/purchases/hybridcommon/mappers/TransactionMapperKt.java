package com.revenuecat.purchases.hybridcommon.mappers;

import com.amazon.a.a.o.b;
import com.revenuecat.purchases.models.Transaction;
import java.util.Map;
import kotlin.jvm.internal.q;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class TransactionMapperKt {
    public static final Map<String, Object> map(Transaction transaction) {
        q.g(transaction, "<this>");
        return L.k(w.a("transactionIdentifier", transaction.getTransactionIdentifier()), w.a("revenueCatId", transaction.getTransactionIdentifier()), w.a("productIdentifier", transaction.getProductIdentifier()), w.a("productId", transaction.getProductIdentifier()), w.a("purchaseDateMillis", Long.valueOf(MappersHelpersKt.toMillis(transaction.getPurchaseDate()))), w.a(b.f17840Q, MappersHelpersKt.toIso8601(transaction.getPurchaseDate())));
    }
}
