package p068eb;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import io.sentry.ProfilingTraceData;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import p053da.o;
import p081fa.t;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Logger f27735g = Logger.getLogger(e.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f27736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f27737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f27739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f27740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private t f27741f;

    e(f fVar) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f27737b = timeUnit.toNanos(1000L);
        this.f27738c = CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
        this.f27739d = 512;
        this.f27740e = timeUnit.toNanos(30000L);
        this.f27741f = t.a();
        Objects.requireNonNull(fVar, "logRecordExporter");
        this.f27736a = fVar;
    }

    public a a() {
        int i10 = this.f27739d;
        int i11 = this.f27738c;
        if (i10 > i11) {
            f27735g.log(Level.WARNING, "maxExportBatchSize should not exceed maxQueueSize. Setting maxExportBatchSize to {0} instead of {1}", new Object[]{Integer.valueOf(i11), Integer.valueOf(this.f27739d)});
            this.f27739d = this.f27738c;
        }
        return new a(this.f27736a, this.f27741f, this.f27737b, this.f27738c, this.f27739d, this.f27740e);
    }

    public e b(long j10, TimeUnit timeUnit) {
        Objects.requireNonNull(timeUnit, "unit");
        o.a(j10 >= 0, "timeout must be non-negative");
        this.f27740e = j10 == 0 ? Long.MAX_VALUE : timeUnit.toNanos(j10);
        return this;
    }

    public e c(Duration duration) {
        Objects.requireNonNull(duration, ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
        return b(duration.toNanos(), TimeUnit.NANOSECONDS);
    }

    public e d(int i10) {
        o.a(i10 > 0, "maxExportBatchSize must be positive.");
        this.f27739d = i10;
        return this;
    }

    public e e(int i10) {
        o.a(i10 > 0, "maxQueueSize must be positive.");
        this.f27738c = i10;
        return this;
    }

    public e f(long j10, TimeUnit timeUnit) {
        Objects.requireNonNull(timeUnit, "unit");
        o.a(j10 >= 0, "delay must be non-negative");
        this.f27737b = timeUnit.toNanos(j10);
        return this;
    }

    public e g(Duration duration) {
        Objects.requireNonNull(duration, "delay");
        return f(duration.toNanos(), TimeUnit.NANOSECONDS);
    }
}
