package io.sentry.android.replay;

import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes3.dex */
public enum ReplayState {
    INITIAL,
    STARTED,
    RESUMED,
    PAUSED,
    STOPPED,
    CLOSED;

    private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(values());

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
