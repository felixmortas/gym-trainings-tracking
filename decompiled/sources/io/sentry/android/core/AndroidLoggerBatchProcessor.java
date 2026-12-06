package io.sentry.android.core;

import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import io.sentry.ISentryClient;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.logger.LoggerBatchProcessor;

/* JADX INFO: loaded from: classes3.dex */
public final class AndroidLoggerBatchProcessor extends LoggerBatchProcessor implements AppState.AppStateListener {
    public AndroidLoggerBatchProcessor(SentryOptions sentryOptions, ISentryClient iSentryClient) {
        super(sentryOptions, iSentryClient);
        AppState.getInstance().addAppStateListener(this);
    }

    @Override // io.sentry.logger.LoggerBatchProcessor, io.sentry.logger.ILoggerBatchProcessor
    public void close(boolean z10) {
        AppState.getInstance().removeAppStateListener(this);
        super.close(z10);
    }

    @Override // io.sentry.android.core.AppState.AppStateListener
    public void onBackground() {
        try {
            this.options.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.AndroidLoggerBatchProcessor.1
                @Override // java.lang.Runnable
                public void run() {
                    AndroidLoggerBatchProcessor.this.flush(HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS);
                }
            });
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, th, "Failed to submit log flush in onBackground()", new Object[0]);
        }
    }

    @Override // io.sentry.android.core.AppState.AppStateListener
    public void onForeground() {
    }
}
