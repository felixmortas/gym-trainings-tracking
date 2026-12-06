package io.sentry.android.replay;

import java.io.File;
import java.io.IOException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
final class ReplayCache$ongoingSegmentFile$2 extends r implements Function0 {
    final /* synthetic */ ReplayCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReplayCache$ongoingSegmentFile$2(ReplayCache replayCache) {
        super(0);
        this.this$0 = replayCache;
    }

    @Override // kotlin.jvm.functions.Function0
    public final File invoke() throws IOException {
        if (this.this$0.getReplayCacheDir$sentry_android_replay_release() == null) {
            return null;
        }
        File file = new File(this.this$0.getReplayCacheDir$sentry_android_replay_release(), ReplayCache.ONGOING_SEGMENT);
        if (!file.exists()) {
            file.createNewFile();
        }
        return file;
    }
}
