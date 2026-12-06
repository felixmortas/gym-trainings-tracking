package io.sentry.metrics;

import io.sentry.SentryMetricsEvent;

/* JADX INFO: loaded from: classes3.dex */
public final class NoOpMetricsBatchProcessor implements IMetricsBatchProcessor {
    private static final NoOpMetricsBatchProcessor instance = new NoOpMetricsBatchProcessor();

    private NoOpMetricsBatchProcessor() {
    }

    public static NoOpMetricsBatchProcessor getInstance() {
        return instance;
    }

    @Override // io.sentry.metrics.IMetricsBatchProcessor
    public void add(SentryMetricsEvent sentryMetricsEvent) {
    }

    @Override // io.sentry.metrics.IMetricsBatchProcessor
    public void close(boolean z10) {
    }

    @Override // io.sentry.metrics.IMetricsBatchProcessor
    public void flush(long j10) {
    }
}
