package io.sentry.react;

import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class RNSentryFrameDelayCollector implements SentryFrameMetricsCollector.FrameMetricsCollectorListener {
    private static final long MAX_FRAME_AGE_NANOS = 300000000000L;
    private SentryFrameMetricsCollector collector;
    private final List<FrameRecord> frames = new CopyOnWriteArrayList();
    private String listenerId;

    private static class FrameRecord {
        final long delayNanos;
        final long endNanos;
        final long startNanos;

        FrameRecord(long j10, long j11, long j12) {
            this.startNanos = j10;
            this.endNanos = j11;
            this.delayNanos = j12;
        }
    }

    private void pruneOldFrames(long j10) {
        long j11 = j10 - MAX_FRAME_AGE_NANOS;
        while (!this.frames.isEmpty() && this.frames.get(0).endNanos < j11) {
            this.frames.remove(0);
        }
    }

    public double getFramesDelay(long j10, long j11) {
        if (j10 >= j11) {
            return -1.0d;
        }
        long j12 = 0;
        for (FrameRecord frameRecord : this.frames) {
            long j13 = frameRecord.endNanos;
            if (j13 > j10) {
                if (frameRecord.startNanos >= j11) {
                    break;
                }
                long jMax = Math.max(j13 - frameRecord.delayNanos, j10);
                long jMin = Math.min(j13, j11);
                if (jMin > jMax) {
                    j12 += jMin - jMax;
                }
            }
        }
        return j12 / 1.0E9d;
    }

    @Override // io.sentry.android.core.internal.util.SentryFrameMetricsCollector.FrameMetricsCollectorListener
    public void onFrameMetricCollected(long j10, long j11, long j12, long j13, boolean z10, boolean z11, float f10) {
        if (j13 <= 0) {
            return;
        }
        this.frames.add(new FrameRecord(j10, j11, j13));
        pruneOldFrames(j11);
    }

    public boolean start(SentryFrameMetricsCollector sentryFrameMetricsCollector) {
        if (sentryFrameMetricsCollector == null) {
            return false;
        }
        stop();
        this.collector = sentryFrameMetricsCollector;
        String strStartCollection = sentryFrameMetricsCollector.startCollection(this);
        this.listenerId = strStartCollection;
        return strStartCollection != null;
    }

    public void stop() {
        String str;
        SentryFrameMetricsCollector sentryFrameMetricsCollector = this.collector;
        if (sentryFrameMetricsCollector != null && (str = this.listenerId) != null) {
            sentryFrameMetricsCollector.stopCollection(str);
            this.listenerId = null;
            this.collector = null;
        }
        this.frames.clear();
    }
}
