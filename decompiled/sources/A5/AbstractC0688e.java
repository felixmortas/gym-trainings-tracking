package A5;

import io.sentry.SentryReplayEvent;
import io.sentry.metrics.MetricsBatchProcessor;

/* JADX INFO: renamed from: A5.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC0688e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final AbstractC0688e f538a = a().f(SentryReplayEvent.REPLAY_VIDEO_MAX_SIZE).d(200).b(MetricsBatchProcessor.MAX_QUEUE_SIZE).c(604800000).e(81920).a();

    /* JADX INFO: renamed from: A5.e$a */
    static abstract class a {
        a() {
        }

        abstract AbstractC0688e a();

        abstract a b(int i10);

        abstract a c(long j10);

        abstract a d(int i10);

        abstract a e(int i10);

        abstract a f(long j10);
    }

    AbstractC0688e() {
    }

    static a a() {
        return new C0684a.b();
    }

    abstract int b();

    abstract long c();

    abstract int d();

    abstract int e();

    abstract long f();
}
