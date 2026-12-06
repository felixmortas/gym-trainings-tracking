package io.sentry.internal.eventprocessor;

import io.sentry.EventProcessor;

/* JADX INFO: loaded from: classes3.dex */
public final class EventProcessorAndOrder implements Comparable<EventProcessorAndOrder> {
    private final EventProcessor eventProcessor;
    private final Long order;

    public EventProcessorAndOrder(EventProcessor eventProcessor, Long l10) {
        this.eventProcessor = eventProcessor;
        if (l10 == null) {
            this.order = Long.valueOf(System.nanoTime());
        } else {
            this.order = l10;
        }
    }

    public EventProcessor getEventProcessor() {
        return this.eventProcessor;
    }

    public Long getOrder() {
        return this.order;
    }

    @Override // java.lang.Comparable
    public int compareTo(EventProcessorAndOrder eventProcessorAndOrder) {
        return this.order.compareTo(eventProcessorAndOrder.order);
    }
}
