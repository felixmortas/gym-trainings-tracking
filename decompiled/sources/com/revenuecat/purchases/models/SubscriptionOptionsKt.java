package com.revenuecat.purchases.models;

import java.util.Map;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class SubscriptionOptionsKt {
    private static final int DAYS_IN_DAY = 1;
    private static final int DAYS_IN_WEEK = 7;
    private static final int DAYS_IN_MONTH = 30;
    private static final int DAYS_IN_YEAR = 365;
    private static final Map<Period.Unit, Integer> DAYS_IN_UNIT = L.k(w.a(Period.Unit.DAY, 1), w.a(Period.Unit.WEEK, 7), w.a(Period.Unit.MONTH, Integer.valueOf(DAYS_IN_MONTH)), w.a(Period.Unit.YEAR, Integer.valueOf(DAYS_IN_YEAR)));
}
