package io.sentry.metrics;

import io.sentry.SentryMetricsEvent;

/* JADX INFO: loaded from: classes3.dex */
public interface IMetricsBatchProcessor {
    void add(SentryMetricsEvent sentryMetricsEvent);

    void close(boolean z10);

    void flush(long j10);
}
