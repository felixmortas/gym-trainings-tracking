package com.revenuecat.purchases.common.events;

import com.revenuecat.purchases.paywalls.events.PaywallStoredEvent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC2192n;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
/* synthetic */ class EventsManager$Companion$paywalls$1 extends AbstractC2192n implements Function1 {
    public static final EventsManager$Companion$paywalls$1 INSTANCE = new EventsManager$Companion$paywalls$1();

    EventsManager$Companion$paywalls$1() {
        super(1, PaywallStoredEvent.class, "toString", "toString()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(PaywallStoredEvent p10) {
        q.g(p10, "p0");
        return p10.toString();
    }
}
