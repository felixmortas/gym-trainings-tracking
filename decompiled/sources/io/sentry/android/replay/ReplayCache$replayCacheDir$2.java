package io.sentry.android.replay;

import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
final class ReplayCache$replayCacheDir$2 extends r implements Function0 {
    final /* synthetic */ ReplayCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReplayCache$replayCacheDir$2(ReplayCache replayCache) {
        super(0);
        this.this$0 = replayCache;
    }

    @Override // kotlin.jvm.functions.Function0
    public final File invoke() {
        return ReplayCache.Companion.makeReplayCacheDir(this.this$0.options, this.this$0.replayId);
    }
}
