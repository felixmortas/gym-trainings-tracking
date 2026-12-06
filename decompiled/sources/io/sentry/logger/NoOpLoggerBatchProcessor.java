package io.sentry.logger;

import io.sentry.SentryLogEvent;

/* JADX INFO: loaded from: classes3.dex */
public final class NoOpLoggerBatchProcessor implements ILoggerBatchProcessor {
    private static final NoOpLoggerBatchProcessor instance = new NoOpLoggerBatchProcessor();

    private NoOpLoggerBatchProcessor() {
    }

    public static NoOpLoggerBatchProcessor getInstance() {
        return instance;
    }

    @Override // io.sentry.logger.ILoggerBatchProcessor
    public void add(SentryLogEvent sentryLogEvent) {
    }

    @Override // io.sentry.logger.ILoggerBatchProcessor
    public void close(boolean z10) {
    }

    @Override // io.sentry.logger.ILoggerBatchProcessor
    public void flush(long j10) {
    }
}
