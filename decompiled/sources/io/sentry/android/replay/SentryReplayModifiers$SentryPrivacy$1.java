package io.sentry.android.replay;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
final class SentryReplayModifiers$SentryPrivacy$1 extends r implements Function2 {
    public static final SentryReplayModifiers$SentryPrivacy$1 INSTANCE = new SentryReplayModifiers$SentryPrivacy$1();

    SentryReplayModifiers$SentryPrivacy$1() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final String invoke(String str, String str2) {
        q.g(str2, "<anonymous parameter 1>");
        return str;
    }
}
