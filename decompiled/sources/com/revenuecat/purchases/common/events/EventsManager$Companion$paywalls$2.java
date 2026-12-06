package com.revenuecat.purchases.common.events;

import com.revenuecat.purchases.paywalls.events.PaywallStoredEvent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC2192n;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
/* synthetic */ class EventsManager$Companion$paywalls$2 extends AbstractC2192n implements Function1 {
    EventsManager$Companion$paywalls$2(Object obj) {
        super(1, obj, PaywallStoredEvent.Companion.class, "fromString", "fromString(Ljava/lang/String;)Lcom/revenuecat/purchases/paywalls/events/PaywallStoredEvent;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final PaywallStoredEvent invoke(String p10) {
        q.g(p10, "p0");
        return ((PaywallStoredEvent.Companion) this.receiver).fromString(p10);
    }
}
