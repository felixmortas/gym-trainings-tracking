package io.sentry.android.replay.util;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
public final class ReplayRunnable implements Runnable {
    public static final int $stable = 8;
    private final /* synthetic */ Runnable $$delegate_0;
    private final String taskName;

    public ReplayRunnable(String taskName, Runnable delegate) {
        q.g(taskName, "taskName");
        q.g(delegate, "delegate");
        this.taskName = taskName;
        this.$$delegate_0 = delegate;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.$$delegate_0.run();
    }
}
