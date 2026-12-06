package Cc;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: loaded from: classes3.dex */
public interface V extends Closeable, Flushable {
    void J0(C0714e c0714e, long j10);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();

    Y timeout();
}
