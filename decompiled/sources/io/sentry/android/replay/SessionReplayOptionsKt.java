package io.sentry.android.replay;

import io.sentry.SentryReplayOptions;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class SessionReplayOptionsKt {
    public static final boolean getMaskAllImages(SentryReplayOptions sentryReplayOptions) {
        q.g(sentryReplayOptions, "<this>");
        throw new IllegalStateException("Getter not supported");
    }

    public static final boolean getMaskAllText(SentryReplayOptions sentryReplayOptions) {
        q.g(sentryReplayOptions, "<this>");
        throw new IllegalStateException("Getter not supported");
    }

    public static final void setMaskAllImages(SentryReplayOptions sentryReplayOptions, boolean z10) {
        q.g(sentryReplayOptions, "<this>");
        sentryReplayOptions.setMaskAllImages(z10);
    }

    public static final void setMaskAllText(SentryReplayOptions sentryReplayOptions, boolean z10) {
        q.g(sentryReplayOptions, "<this>");
        sentryReplayOptions.setMaskAllText(z10);
    }
}
