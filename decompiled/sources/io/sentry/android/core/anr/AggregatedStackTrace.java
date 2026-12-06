package io.sentry.android.core.anr;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class AggregatedStackTrace {
    int count = 1;
    final int depth;
    private long endTimeMs;
    final float quality;
    private final StackTraceElement[] stack;
    private final int stackEndIdx;
    private final int stackStartIdx;
    private long startTimeMs;

    public AggregatedStackTrace(StackTraceElement[] stackTraceElementArr, int i10, int i11, long j10, float f10) {
        this.stack = stackTraceElementArr;
        this.stackStartIdx = i10;
        this.stackEndIdx = i11;
        this.depth = (i11 - i10) + 1;
        this.startTimeMs = j10;
        this.endTimeMs = j10;
        this.quality = f10;
    }

    public void addOccurrence(long j10) {
        this.startTimeMs = Math.min(this.startTimeMs, j10);
        this.endTimeMs = Math.max(this.endTimeMs, j10);
        this.count++;
    }

    public StackTraceElement[] getStack() {
        return (StackTraceElement[]) Arrays.copyOfRange(this.stack, this.stackStartIdx, this.stackEndIdx + 1);
    }
}
