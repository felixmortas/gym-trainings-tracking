package Cc;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
class r implements X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f1493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Y f1494b;

    public r(InputStream input, Y timeout) {
        kotlin.jvm.internal.q.g(input, "input");
        kotlin.jvm.internal.q.g(timeout, "timeout");
        this.f1493a = input;
        this.f1494b = timeout;
    }

    @Override // Cc.X, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f1493a.close();
    }

    @Override // Cc.X
    public long read(C0714e sink, long j10) throws IOException {
        kotlin.jvm.internal.q.g(sink, "sink");
        if (j10 == 0) {
            return 0L;
        }
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        try {
            this.f1494b.f();
            S sO1 = sink.o1(1);
            int i10 = this.f1493a.read(sO1.f1398a, sO1.f1400c, (int) Math.min(j10, 8192 - sO1.f1400c));
            if (i10 != -1) {
                sO1.f1400c += i10;
                long j11 = i10;
                sink.R0(sink.W0() + j11);
                return j11;
            }
            if (sO1.f1399b != sO1.f1400c) {
                return -1L;
            }
            sink.f1441a = sO1.b();
            T.b(sO1);
            return -1L;
        } catch (AssertionError e10) {
            if (H.e(e10)) {
                throw new IOException(e10);
            }
            throw e10;
        }
    }

    @Override // Cc.X
    public Y timeout() {
        return this.f1494b;
    }

    public String toString() {
        return "source(" + this.f1493a + ')';
    }
}
