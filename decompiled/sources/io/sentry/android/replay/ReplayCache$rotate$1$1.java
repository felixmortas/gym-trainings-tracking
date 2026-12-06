package io.sentry.android.replay;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
final class ReplayCache$rotate$1$1 extends r implements Function1 {
    final /* synthetic */ J $screen;
    final /* synthetic */ long $until;
    final /* synthetic */ ReplayCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReplayCache$rotate$1$1(long j10, ReplayCache replayCache, J j11) {
        super(1);
        this.$until = j10;
        this.this$0 = replayCache;
        this.$screen = j11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(ReplayFrame it) {
        q.g(it, "it");
        if (it.getTimestamp() < this.$until) {
            this.this$0.deleteFile(it.getScreenshot());
            return Boolean.TRUE;
        }
        J j10 = this.$screen;
        if (j10.f30994a == null) {
            j10.f30994a = it.getScreen();
        }
        return Boolean.FALSE;
    }
}
