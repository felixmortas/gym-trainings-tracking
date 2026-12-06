package io.sentry.android.replay;

import io.sentry.SentryOptions;
import io.sentry.android.replay.util.ReplayExecutorService;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
final class ReplayIntegration$replayExecutor$2 extends r implements Function0 {
    final /* synthetic */ ReplayIntegration this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReplayIntegration$replayExecutor$2(ReplayIntegration replayIntegration) {
        super(0);
        this.this$0 = replayIntegration;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ReplayExecutorService invoke() {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ReplayIntegration.ReplayExecutorServiceThreadFactory());
        q.d(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
        SentryOptions sentryOptions = this.this$0.options;
        if (sentryOptions == null) {
            q.v(RRWebOptionsEvent.EVENT_TAG);
            sentryOptions = null;
        }
        return new ReplayExecutorService(scheduledExecutorServiceNewSingleThreadScheduledExecutor, sentryOptions);
    }
}
