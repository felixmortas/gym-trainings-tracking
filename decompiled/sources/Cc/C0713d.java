package Cc;

import java.io.EOFException;

/* JADX INFO: renamed from: Cc.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C0713d implements V {
    @Override // Cc.V
    public void J0(C0714e source, long j10) throws EOFException {
        kotlin.jvm.internal.q.g(source, "source");
        source.skip(j10);
    }

    @Override // Cc.V
    public Y timeout() {
        return Y.f1414e;
    }

    @Override // Cc.V, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // Cc.V, java.io.Flushable
    public void flush() {
    }
}
