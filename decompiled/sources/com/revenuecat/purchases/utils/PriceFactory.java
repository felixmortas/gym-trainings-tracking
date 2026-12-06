package com.revenuecat.purchases.utils;

import Ob.k;
import com.revenuecat.purchases.models.Price;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class PriceFactory {
    public static final PriceFactory INSTANCE = new PriceFactory();

    private PriceFactory() {
    }

    public final /* synthetic */ Price createPrice$purchases_defaultsBc8Release(long j10, String currencyCode, Locale locale) {
        q.g(currencyCode, "currencyCode");
        q.g(locale, "locale");
        Currency currency = Currency.getInstance(currencyCode);
        int iD = k.d(currency.getDefaultFractionDigits(), 0);
        double dRoundToDecimalPlaces = DoubleExtensionsKt.roundToDecimalPlaces(j10 / 1000000.0d, iD);
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(locale);
        currencyInstance.setCurrency(currency);
        currencyInstance.setMaximumFractionDigits(iD);
        currencyInstance.setMinimumFractionDigits(iD);
        String formatted = currencyInstance.format(dRoundToDecimalPlaces);
        q.f(formatted, "formatted");
        return new Price(formatted, j10, currencyCode);
    }
}
