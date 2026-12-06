package io.sentry.transport;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;
import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public interface ITransport extends Closeable {
    void close(boolean z10);

    void flush(long j10);

    RateLimiter getRateLimiter();

    default boolean isHealthy() {
        return true;
    }

    default void send(SentryEnvelope sentryEnvelope) {
        send(sentryEnvelope, new Hint());
    }

    void send(SentryEnvelope sentryEnvelope, Hint hint);
}
