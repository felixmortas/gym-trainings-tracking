package Cc;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
final class L implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f1378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Y f1379b;

    public L(OutputStream out, Y timeout) {
        kotlin.jvm.internal.q.g(out, "out");
        kotlin.jvm.internal.q.g(timeout, "timeout");
        this.f1378a = out;
        this.f1379b = timeout;
    }

    @Override // Cc.V
    public void J0(C0714e source, long j10) throws IOException {
        kotlin.jvm.internal.q.g(source, "source");
        AbstractC0711b.b(source.W0(), 0L, j10);
        while (j10 > 0) {
            this.f1379b.f();
            S s10 = source.f1441a;
            kotlin.jvm.internal.q.d(s10);
            int iMin = (int) Math.min(j10, s10.f1400c - s10.f1399b);
            this.f1378a.write(s10.f1398a, s10.f1399b, iMin);
            s10.f1399b += iMin;
            long j11 = iMin;
            j10 -= j11;
            source.R0(source.W0() - j11);
            if (s10.f1399b == s10.f1400c) {
                source.f1441a = s10.b();
                T.b(s10);
            }
        }
    }

    @Override // Cc.V, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f1378a.close();
    }

    @Override // Cc.V, java.io.Flushable
    public void flush() throws IOException {
        this.f1378a.flush();
    }

    @Override // Cc.V
    public Y timeout() {
        return this.f1379b;
    }

    public String toString() {
        return "sink(" + this.f1378a + ')';
    }
}
