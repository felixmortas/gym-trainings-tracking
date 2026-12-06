package io.sentry.react;

import io.sentry.Sentry;
import io.sentry.SentryOptions;
import io.sentry.android.core.SentryAndroidOptions;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v implements Sentry.OptionsConfiguration {
    @Override // io.sentry.Sentry.OptionsConfiguration
    public final void configure(SentryOptions sentryOptions) {
        RNSentryStart.updateWithReactFinals((SentryAndroidOptions) sentryOptions);
    }
}
