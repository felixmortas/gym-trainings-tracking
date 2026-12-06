package com.revenuecat.purchases.common.events;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
final class EventsManager$Companion$backendEvents$2 extends r implements Function1 {
    public static final EventsManager$Companion$backendEvents$2 INSTANCE = new EventsManager$Companion$backendEvents$2();

    EventsManager$Companion$backendEvents$2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final BackendStoredEvent invoke(String jsonString) {
        q.g(jsonString, "jsonString");
        return (BackendStoredEvent) EventsManager.json.d(BackendStoredEvent.Companion.serializer(), jsonString);
    }
}
