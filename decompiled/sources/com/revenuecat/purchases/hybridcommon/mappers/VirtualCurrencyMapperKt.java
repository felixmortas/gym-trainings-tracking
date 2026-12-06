package com.revenuecat.purchases.hybridcommon.mappers;

import com.revenuecat.purchases.virtualcurrencies.VirtualCurrency;
import java.util.Map;
import kotlin.jvm.internal.q;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class VirtualCurrencyMapperKt {
    public static final Map<String, Object> map(VirtualCurrency virtualCurrency) {
        q.g(virtualCurrency, "<this>");
        return L.k(w.a("balance", Integer.valueOf(virtualCurrency.getBalance())), w.a("name", virtualCurrency.getName()), w.a("code", virtualCurrency.getCode()), w.a("serverDescription", virtualCurrency.getServerDescription()));
    }
}
