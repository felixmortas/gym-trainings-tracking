package Cc;

import java.io.Closeable;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: Cc.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0719j implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f1460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReentrantLock f1463d = b0.b();

    /* JADX INFO: renamed from: Cc.j$a */
    private static final class a implements V {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractC0719j f1464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f1465b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f1466c;

        public a(AbstractC0719j fileHandle, long j10) {
            kotlin.jvm.internal.q.g(fileHandle, "fileHandle");
            this.f1464a = fileHandle;
            this.f1465b = j10;
        }

        @Override // Cc.V
        public void J0(C0714e source, long j10) {
            kotlin.jvm.internal.q.g(source, "source");
            if (this.f1466c) {
                throw new IllegalStateException("closed");
            }
            this.f1464a.i0(this.f1465b, source, j10);
            this.f1465b += j10;
        }

        @Override // Cc.V, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f1466c) {
                return;
            }
            this.f1466c = true;
            ReentrantLock reentrantLockK = this.f1464a.k();
            reentrantLockK.lock();
            try {
                this.f1464a.f1462c--;
                if (this.f1464a.f1462c == 0 && this.f1464a.f1461b) {
                    p293vb.H h10 = p293vb.H.f36859a;
                    reentrantLockK.unlock();
                    this.f1464a.o();
                    return;
                }
                reentrantLockK.unlock();
            } catch (Throwable th) {
                reentrantLockK.unlock();
                throw th;
            }
        }

        @Override // Cc.V, java.io.Flushable
        public void flush() {
            if (this.f1466c) {
                throw new IllegalStateException("closed");
            }
            this.f1464a.v();
        }

        @Override // Cc.V
        public Y timeout() {
            return Y.f1414e;
        }
    }

    /* JADX INFO: renamed from: Cc.j$b */
    private static final class b implements X {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractC0719j f1467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f1468b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f1469c;

        public b(AbstractC0719j fileHandle, long j10) {
            kotlin.jvm.internal.q.g(fileHandle, "fileHandle");
            this.f1467a = fileHandle;
            this.f1468b = j10;
        }

        @Override // Cc.X, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f1469c) {
                return;
            }
            this.f1469c = true;
            ReentrantLock reentrantLockK = this.f1467a.k();
            reentrantLockK.lock();
            try {
                this.f1467a.f1462c--;
                if (this.f1467a.f1462c == 0 && this.f1467a.f1461b) {
                    p293vb.H h10 = p293vb.H.f36859a;
                    reentrantLockK.unlock();
                    this.f1467a.o();
                    return;
                }
                reentrantLockK.unlock();
            } catch (Throwable th) {
                reentrantLockK.unlock();
                throw th;
            }
        }

        @Override // Cc.X
        public long read(C0714e sink, long j10) {
            kotlin.jvm.internal.q.g(sink, "sink");
            if (this.f1469c) {
                throw new IllegalStateException("closed");
            }
            long jY = this.f1467a.Y(this.f1468b, sink, j10);
            if (jY != -1) {
                this.f1468b += jY;
            }
            return jY;
        }

        @Override // Cc.X
        public Y timeout() {
            return Y.f1414e;
        }
    }

    public AbstractC0719j(boolean z10) {
        this.f1460a = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long Y(long j10, C0714e c0714e, long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        long j12 = j11 + j10;
        long j13 = j10;
        while (j13 < j12) {
            S sO1 = c0714e.o1(1);
            byte[] bArr = sO1.f1398a;
            int i10 = sO1.f1400c;
            int iM = M(j13, bArr, i10, (int) Math.min(j12 - j13, 8192 - i10));
            if (iM == -1) {
                if (sO1.f1399b == sO1.f1400c) {
                    c0714e.f1441a = sO1.b();
                    T.b(sO1);
                }
                if (j10 != j13) {
                    break;
                }
                return -1L;
            }
            sO1.f1400c += iM;
            long j14 = iM;
            j13 += j14;
            c0714e.R0(c0714e.W0() + j14);
        }
        return j13 - j10;
    }

    public static /* synthetic */ V b0(AbstractC0719j abstractC0719j, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
        }
        if ((i10 & 1) != 0) {
            j10 = 0;
        }
        return abstractC0719j.a0(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0(long j10, C0714e c0714e, long j11) {
        AbstractC0711b.b(c0714e.W0(), 0L, j11);
        long j12 = j10 + j11;
        long j13 = j10;
        while (j13 < j12) {
            S s10 = c0714e.f1441a;
            kotlin.jvm.internal.q.d(s10);
            int iMin = (int) Math.min(j12 - j13, s10.f1400c - s10.f1399b);
            X(j13, s10.f1398a, s10.f1399b, iMin);
            s10.f1399b += iMin;
            long j14 = iMin;
            j13 += j14;
            c0714e.R0(c0714e.W0() - j14);
            if (s10.f1399b == s10.f1400c) {
                c0714e.f1441a = s10.b();
                T.b(s10);
            }
        }
    }

    protected abstract int M(long j10, byte[] bArr, int i10, int i11);

    protected abstract long V();

    protected abstract void X(long j10, byte[] bArr, int i10, int i11);

    public final V a0(long j10) {
        if (!this.f1460a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f1463d;
        reentrantLock.lock();
        try {
            if (this.f1461b) {
                throw new IllegalStateException("closed");
            }
            this.f1462c++;
            reentrantLock.unlock();
            return new a(this, j10);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f1463d;
        reentrantLock.lock();
        try {
            if (this.f1461b) {
                reentrantLock.unlock();
                return;
            }
            this.f1461b = true;
            if (this.f1462c != 0) {
                reentrantLock.unlock();
                return;
            }
            p293vb.H h10 = p293vb.H.f36859a;
            reentrantLock.unlock();
            o();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long d0() {
        ReentrantLock reentrantLock = this.f1463d;
        reentrantLock.lock();
        try {
            if (this.f1461b) {
                throw new IllegalStateException("closed");
            }
            p293vb.H h10 = p293vb.H.f36859a;
            reentrantLock.unlock();
            return V();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final X f0(long j10) {
        ReentrantLock reentrantLock = this.f1463d;
        reentrantLock.lock();
        try {
            if (this.f1461b) {
                throw new IllegalStateException("closed");
            }
            this.f1462c++;
            reentrantLock.unlock();
            return new b(this, j10);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void flush() {
        if (!this.f1460a) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f1463d;
        reentrantLock.lock();
        try {
            if (this.f1461b) {
                throw new IllegalStateException("closed");
            }
            p293vb.H h10 = p293vb.H.f36859a;
            reentrantLock.unlock();
            v();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final ReentrantLock k() {
        return this.f1463d;
    }

    protected abstract void o();

    protected abstract void v();
}
