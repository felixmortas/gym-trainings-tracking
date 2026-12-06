package io.sentry.cache;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;

/* JADX INFO: loaded from: classes3.dex */
public interface IEnvelopeCache extends Iterable<SentryEnvelope> {
    void discard(SentryEnvelope sentryEnvelope);

    @Deprecated
    default void store(SentryEnvelope sentryEnvelope) {
        storeEnvelope(sentryEnvelope, new Hint());
    }

    @Deprecated
    void store(SentryEnvelope sentryEnvelope, Hint hint);

    default boolean storeEnvelope(SentryEnvelope sentryEnvelope, Hint hint) {
        store(sentryEnvelope, hint);
        return true;
    }
}
