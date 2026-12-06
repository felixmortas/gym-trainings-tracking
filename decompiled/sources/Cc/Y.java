package Cc;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public class Y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f1413d = new b(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Y f1414e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f1415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f1416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f1417c;

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public Y a() {
        this.f1415a = false;
        return this;
    }

    public Y b() {
        this.f1417c = 0L;
        return this;
    }

    public long c() {
        if (this.f1415a) {
            return this.f1416b;
        }
        throw new IllegalStateException("No deadline");
    }

    public Y d(long j10) {
        this.f1415a = true;
        this.f1416b = j10;
        return this;
    }

    public boolean e() {
        return this.f1415a;
    }

    public void f() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f1415a && this.f1416b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public Y g(long j10, TimeUnit unit) {
        kotlin.jvm.internal.q.g(unit, "unit");
        if (j10 >= 0) {
            this.f1417c = unit.toNanos(j10);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j10).toString());
    }

    public long h() {
        return this.f1417c;
    }

    public static final class a extends Y {
        a() {
        }

        @Override // Cc.Y
        public Y g(long j10, TimeUnit unit) {
            kotlin.jvm.internal.q.g(unit, "unit");
            return this;
        }

        @Override // Cc.Y
        public void f() {
        }

        @Override // Cc.Y
        public Y d(long j10) {
            return this;
        }
    }
}
