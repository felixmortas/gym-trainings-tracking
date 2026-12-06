package Cc;

import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public interface X extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    long read(C0714e c0714e, long j10);

    Y timeout();
}
