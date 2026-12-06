package Cc;

/* JADX INFO: renamed from: Cc.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0723n implements X {
    private final X delegate;

    public AbstractC0723n(X delegate) {
        kotlin.jvm.internal.q.g(delegate, "delegate");
        this.delegate = delegate;
    }

    /* JADX INFO: renamed from: -deprecated_delegate, reason: not valid java name */
    public final X m0deprecated_delegate() {
        return this.delegate;
    }

    @Override // Cc.X, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    public final X delegate() {
        return this.delegate;
    }

    @Override // Cc.X
    public long read(C0714e sink, long j10) {
        kotlin.jvm.internal.q.g(sink, "sink");
        return this.delegate.read(sink, j10);
    }

    @Override // Cc.X
    public Y timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }
}
