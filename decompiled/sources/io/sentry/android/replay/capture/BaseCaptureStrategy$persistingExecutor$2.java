package io.sentry.android.replay.capture;

import io.sentry.android.replay.util.ReplayExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
final class BaseCaptureStrategy$persistingExecutor$2 extends r implements Function0 {
    final /* synthetic */ BaseCaptureStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BaseCaptureStrategy$persistingExecutor$2(BaseCaptureStrategy baseCaptureStrategy) {
        super(0);
        this.this$0 = baseCaptureStrategy;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ReplayExecutorService invoke() {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new BaseCaptureStrategy.ReplayPersistingExecutorServiceThreadFactory());
        q.d(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
        return new ReplayExecutorService(scheduledExecutorServiceNewSingleThreadScheduledExecutor, this.this$0.options);
    }
}
