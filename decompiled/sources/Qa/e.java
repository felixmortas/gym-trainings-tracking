package Qa;

import La.n;
import io.sentry.ProfilingTraceData;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import p012ab.B;
import p053da.o;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Za.d f6220c = Za.d.REUSABLE_DATA;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f6221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Za.d f6222b;

    e(final n nVar, Za.d dVar) {
        this.f6221a = nVar;
        this.f6222b = dVar;
        Objects.requireNonNull(nVar);
        Ra.a.a(new BiConsumer() { // from class: Qa.d
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                nVar.g((String) obj, (String) obj2);
            }
        });
    }

    public e a(String str, String str2) {
        this.f6221a.g(str, str2);
        return this;
    }

    public b b() {
        n nVar = this.f6221a;
        return new b(nVar, nVar.h(), this.f6222b);
    }

    public e c(String str) {
        Objects.requireNonNull(str, "endpoint");
        this.f6221a.j(str);
        return this;
    }

    public e d(long j10, TimeUnit timeUnit) {
        Objects.requireNonNull(timeUnit, "unit");
        o.a(j10 >= 0, "timeout must be non-negative");
        this.f6221a.k(j10, timeUnit);
        return this;
    }

    public e e(Duration duration) {
        Objects.requireNonNull(duration, ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
        return d(duration.toNanos(), TimeUnit.NANOSECONDS);
    }

    e() {
        this(new n(B.a.f10338g, "http://localhost:4318/v1/logs"), f6220c);
    }
}
