package Cc;

/* JADX INFO: renamed from: Cc.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0722m implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V f1482a;

    public AbstractC0722m(V delegate) {
        kotlin.jvm.internal.q.g(delegate, "delegate");
        this.f1482a = delegate;
    }

    @Override // Cc.V
    public void J0(C0714e source, long j10) {
        kotlin.jvm.internal.q.g(source, "source");
        this.f1482a.J0(source, j10);
    }

    @Override // Cc.V, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f1482a.close();
    }

    @Override // Cc.V, java.io.Flushable
    public void flush() {
        this.f1482a.flush();
    }

    @Override // Cc.V
    public Y timeout() {
        return this.f1482a.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f1482a + ')';
    }
}
