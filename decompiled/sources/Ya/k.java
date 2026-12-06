package Ya;

import java.time.Clock;
import java.time.Instant;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class k implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k f9889a = new k();

    private k() {
    }

    static b c() {
        return f9889a;
    }

    @Override // Ya.b
    public long b() {
        return System.nanoTime();
    }

    public long d(boolean z10) {
        if (!z10) {
            return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        }
        Instant instant = Clock.systemUTC().instant();
        return TimeUnit.SECONDS.toNanos(instant.getEpochSecond()) + ((long) instant.getNano());
    }

    @Override // Ya.b
    public long now() {
        return d(true);
    }

    public String toString() {
        return "SystemClock{}";
    }
}
