package com.revenuecat.purchases.common.events;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
final class EventsManager$Companion$backendEvents$1 extends r implements Function1 {
    public static final EventsManager$Companion$backendEvents$1 INSTANCE = new EventsManager$Companion$backendEvents$1();

    EventsManager$Companion$backendEvents$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(BackendStoredEvent event) {
        q.g(event, "event");
        return EventsManager.json.b(BackendStoredEvent.Companion.serializer(), event);
    }
}
