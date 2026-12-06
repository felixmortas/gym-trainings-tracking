package Cc;

import io.sentry.ProfilingTraceData;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Cc.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0712c extends Y {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f1428i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ReentrantLock f1429j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Condition f1430k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f1431l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f1432m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static C0712c f1433n;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C0712c f1435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f1436h;

    /* JADX INFO: renamed from: Cc.c$a */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void f(C0712c c0712c, long j10, boolean z10) {
            if (C0712c.f1433n == null) {
                C0712c.f1433n = new C0712c();
                new b().start();
            }
            long jNanoTime = System.nanoTime();
            if (j10 != 0 && z10) {
                c0712c.f1436h = Math.min(j10, c0712c.c() - jNanoTime) + jNanoTime;
            } else if (j10 != 0) {
                c0712c.f1436h = j10 + jNanoTime;
            } else {
                if (!z10) {
                    throw new AssertionError();
                }
                c0712c.f1436h = c0712c.c();
            }
            long jY = c0712c.y(jNanoTime);
            C0712c c0712c2 = C0712c.f1433n;
            kotlin.jvm.internal.q.d(c0712c2);
            while (c0712c2.f1435g != null) {
                C0712c c0712c3 = c0712c2.f1435g;
                kotlin.jvm.internal.q.d(c0712c3);
                if (jY < c0712c3.y(jNanoTime)) {
                    break;
                }
                c0712c2 = c0712c2.f1435g;
                kotlin.jvm.internal.q.d(c0712c2);
            }
            c0712c.f1435g = c0712c2.f1435g;
            c0712c2.f1435g = c0712c;
            if (c0712c2 == C0712c.f1433n) {
                d().signal();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void g(C0712c c0712c) {
            for (C0712c c0712c2 = C0712c.f1433n; c0712c2 != null; c0712c2 = c0712c2.f1435g) {
                if (c0712c2.f1435g == c0712c) {
                    c0712c2.f1435g = c0712c.f1435g;
                    c0712c.f1435g = null;
                    return;
                }
            }
            throw new IllegalStateException("node was not found in the queue");
        }

        public final C0712c c() throws InterruptedException {
            C0712c c0712c = C0712c.f1433n;
            kotlin.jvm.internal.q.d(c0712c);
            C0712c c0712c2 = c0712c.f1435g;
            if (c0712c2 == null) {
                long jNanoTime = System.nanoTime();
                d().await(C0712c.f1431l, TimeUnit.MILLISECONDS);
                C0712c c0712c3 = C0712c.f1433n;
                kotlin.jvm.internal.q.d(c0712c3);
                if (c0712c3.f1435g != null || System.nanoTime() - jNanoTime < C0712c.f1432m) {
                    return null;
                }
                return C0712c.f1433n;
            }
            long jY = c0712c2.y(System.nanoTime());
            if (jY > 0) {
                d().await(jY, TimeUnit.NANOSECONDS);
                return null;
            }
            C0712c c0712c4 = C0712c.f1433n;
            kotlin.jvm.internal.q.d(c0712c4);
            c0712c4.f1435g = c0712c2.f1435g;
            c0712c2.f1435g = null;
            c0712c2.f1434f = 2;
            return c0712c2;
        }

        public final Condition d() {
            return C0712c.f1430k;
        }

        public final ReentrantLock e() {
            return C0712c.f1429j;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: Cc.c$b */
    private static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    ReentrantLock reentrantLockE = C0712c.f1428i.e();
                    reentrantLockE.lock();
                    try {
                        C0712c c0712cC = C0712c.f1428i.c();
                        if (c0712cC == C0712c.f1433n) {
                            a unused = C0712c.f1428i;
                            C0712c.f1433n = null;
                            reentrantLockE.unlock();
                            return;
                        } else {
                            p293vb.H h10 = p293vb.H.f36859a;
                            reentrantLockE.unlock();
                            if (c0712cC != null) {
                                c0712cC.B();
                            }
                        }
                    } catch (Throwable th) {
                        reentrantLockE.unlock();
                        throw th;
                    }
                } catch (InterruptedException unused2) {
                    continue;
                }
            }
        }
    }

    /* JADX INFO: renamed from: Cc.c$c, reason: collision with other inner class name */
    public static final class C0024c implements V {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ V f1438b;

        C0024c(V v10) {
            this.f1438b = v10;
        }

        @Override // Cc.V
        public void J0(C0714e source, long j10) throws IOException {
            kotlin.jvm.internal.q.g(source, "source");
            AbstractC0711b.b(source.W0(), 0L, j10);
            while (true) {
                long j11 = 0;
                if (j10 <= 0) {
                    return;
                }
                S s10 = source.f1441a;
                kotlin.jvm.internal.q.d(s10);
                while (j11 < 65536) {
                    j11 += (long) (s10.f1400c - s10.f1399b);
                    if (j11 >= j10) {
                        j11 = j10;
                        break;
                    } else {
                        s10 = s10.f1403f;
                        kotlin.jvm.internal.q.d(s10);
                    }
                }
                C0712c c0712c = C0712c.this;
                V v10 = this.f1438b;
                c0712c.v();
                try {
                    try {
                        v10.J0(source, j11);
                        p293vb.H h10 = p293vb.H.f36859a;
                        if (c0712c.w()) {
                            throw c0712c.p(null);
                        }
                        j10 -= j11;
                    } catch (IOException e10) {
                        if (!c0712c.w()) {
                            throw e10;
                        }
                        throw c0712c.p(e10);
                    }
                } catch (Throwable th) {
                    c0712c.w();
                    throw th;
                }
            }
        }

        @Override // Cc.V
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0712c timeout() {
            return C0712c.this;
        }

        @Override // Cc.V, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C0712c c0712c = C0712c.this;
            V v10 = this.f1438b;
            c0712c.v();
            try {
                try {
                    v10.close();
                    p293vb.H h10 = p293vb.H.f36859a;
                    if (c0712c.w()) {
                        throw c0712c.p(null);
                    }
                } catch (IOException e10) {
                    if (!c0712c.w()) {
                        throw e10;
                    }
                    throw c0712c.p(e10);
                }
            } catch (Throwable th) {
                c0712c.w();
                throw th;
            }
        }

        @Override // Cc.V, java.io.Flushable
        public void flush() throws IOException {
            C0712c c0712c = C0712c.this;
            V v10 = this.f1438b;
            c0712c.v();
            try {
                try {
                    v10.flush();
                    p293vb.H h10 = p293vb.H.f36859a;
                    if (c0712c.w()) {
                        throw c0712c.p(null);
                    }
                } catch (IOException e10) {
                    if (!c0712c.w()) {
                        throw e10;
                    }
                    throw c0712c.p(e10);
                }
            } catch (Throwable th) {
                c0712c.w();
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f1438b + ')';
        }
    }

    /* JADX INFO: renamed from: Cc.c$d */
    public static final class d implements X {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ X f1440b;

        d(X x10) {
            this.f1440b = x10;
        }

        @Override // Cc.X
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0712c timeout() {
            return C0712c.this;
        }

        @Override // Cc.X, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C0712c c0712c = C0712c.this;
            X x10 = this.f1440b;
            c0712c.v();
            try {
                try {
                    x10.close();
                    p293vb.H h10 = p293vb.H.f36859a;
                    if (c0712c.w()) {
                        throw c0712c.p(null);
                    }
                } catch (IOException e10) {
                    if (!c0712c.w()) {
                        throw e10;
                    }
                    throw c0712c.p(e10);
                }
            } catch (Throwable th) {
                c0712c.w();
                throw th;
            }
        }

        @Override // Cc.X
        public long read(C0714e sink, long j10) throws IOException {
            kotlin.jvm.internal.q.g(sink, "sink");
            C0712c c0712c = C0712c.this;
            X x10 = this.f1440b;
            c0712c.v();
            try {
                try {
                    long j11 = x10.read(sink, j10);
                    if (c0712c.w()) {
                        throw c0712c.p(null);
                    }
                    return j11;
                } catch (IOException e10) {
                    if (c0712c.w()) {
                        throw c0712c.p(e10);
                    }
                    throw e10;
                }
            } catch (Throwable th) {
                c0712c.w();
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f1440b + ')';
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f1429j = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        kotlin.jvm.internal.q.f(conditionNewCondition, "newCondition(...)");
        f1430k = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f1431l = millis;
        f1432m = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long y(long j10) {
        return this.f1436h - j10;
    }

    public final X A(X source) {
        kotlin.jvm.internal.q.g(source, "source");
        return new d(source);
    }

    public final IOException p(IOException iOException) {
        return x(iOException);
    }

    public final void v() {
        long jH = h();
        boolean zE = e();
        if (jH != 0 || zE) {
            ReentrantLock reentrantLock = f1429j;
            reentrantLock.lock();
            try {
                if (this.f1434f != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.f1434f = 1;
                f1428i.f(this, jH, zE);
                p293vb.H h10 = p293vb.H.f36859a;
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    public final boolean w() {
        ReentrantLock reentrantLock = f1429j;
        reentrantLock.lock();
        try {
            int i10 = this.f1434f;
            this.f1434f = 0;
            if (i10 != 1) {
                return i10 == 2;
            }
            f1428i.g(this);
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    protected IOException x(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException(ProfilingTraceData.TRUNCATION_REASON_TIMEOUT);
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final V z(V sink) {
        kotlin.jvm.internal.q.g(sink, "sink");
        return new C0024c(sink);
    }

    protected void B() {
    }
}
