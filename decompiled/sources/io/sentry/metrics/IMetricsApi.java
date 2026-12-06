package io.sentry.metrics;

/* JADX INFO: loaded from: classes3.dex */
public interface IMetricsApi {
    void count(String str);

    void count(String str, Double d10);

    void count(String str, Double d10, String str2);

    void count(String str, Double d10, String str2, SentryMetricsParameters sentryMetricsParameters);

    void count(String str, String str2);

    void distribution(String str, Double d10);

    void distribution(String str, Double d10, String str2);

    void distribution(String str, Double d10, String str2, SentryMetricsParameters sentryMetricsParameters);

    void gauge(String str, Double d10);

    void gauge(String str, Double d10, String str2);

    void gauge(String str, Double d10, String str2, SentryMetricsParameters sentryMetricsParameters);
}
