package Tb;

/* JADX INFO: renamed from: Tb.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0933i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Yb.F f7751a = new Yb.F("REMOVED_TASK");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Yb.F f7752b = new Yb.F("CLOSED_EMPTY");

    public static final long c(long j10) {
        if (j10 <= 0) {
            return 0L;
        }
        if (j10 >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return j10 * 1000000;
    }
}
