package p191o0;

import android.os.SystemClock;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f33104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f33105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f33106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThreadLocal f33107d = new ThreadLocal();

    public H(long j10) {
        i(j10);
    }

    public static long h(long j10) {
        return (j10 * 1000000) / 90000;
    }

    public static long k(long j10) {
        return (j10 * 90000) / 1000000;
    }

    public static long l(long j10) {
        return k(j10) % 8589934592L;
    }

    public synchronized long a(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (!g()) {
                long jLongValue = this.f33104a;
                if (jLongValue == 9223372036854775806L) {
                    jLongValue = ((Long) AbstractC2240a.e((Long) this.f33107d.get())).longValue();
                }
                this.f33105b = jLongValue - j10;
                notifyAll();
            }
            this.f33106c = j10;
            return j10 + this.f33105b;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long b(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j11 = this.f33106c;
            if (j11 != -9223372036854775807L) {
                long jK = k(j11);
                long j12 = (4294967296L + jK) / 8589934592L;
                long j13 = ((j12 - 1) * 8589934592L) + j10;
                j10 += j12 * 8589934592L;
                if (Math.abs(j13 - jK) < Math.abs(j10 - jK)) {
                    j10 = j13;
                }
            }
            return a(h(j10));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long c(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j11 = this.f33106c;
            if (j11 != -9223372036854775807L) {
                long jK = k(j11);
                long j12 = jK / 8589934592L;
                long j13 = (j12 * 8589934592L) + j10;
                j10 += (j12 + 1) * 8589934592L;
                if (j13 >= jK) {
                    j10 = j13;
                }
            }
            return a(h(j10));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long d() {
        long j10;
        j10 = this.f33104a;
        if (j10 == Long.MAX_VALUE || j10 == 9223372036854775806L) {
            j10 = -9223372036854775807L;
        }
        return j10;
    }

    public synchronized long e() {
        long j10;
        try {
            j10 = this.f33106c;
        } catch (Throwable th) {
            throw th;
        }
        return j10 != -9223372036854775807L ? j10 + this.f33105b : d();
    }

    public synchronized long f() {
        return this.f33105b;
    }

    public synchronized boolean g() {
        return this.f33105b != -9223372036854775807L;
    }

    public synchronized void i(long j10) {
        this.f33104a = j10;
        this.f33105b = j10 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f33106c = -9223372036854775807L;
    }

    public synchronized void j(boolean z10, long j10, long j11) {
        try {
            AbstractC2240a.g(this.f33104a == 9223372036854775806L);
            if (g()) {
                return;
            }
            if (z10) {
                this.f33107d.set(Long.valueOf(j10));
            } else {
                long jElapsedRealtime = 0;
                long j12 = j11;
                while (!g()) {
                    if (j11 == 0) {
                        wait();
                    } else {
                        AbstractC2240a.g(j12 > 0);
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        wait(j12);
                        jElapsedRealtime += SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        if (jElapsedRealtime >= j11 && !g()) {
                            throw new TimeoutException("TimestampAdjuster failed to initialize in " + j11 + " milliseconds");
                        }
                        j12 = j11 - jElapsedRealtime;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
