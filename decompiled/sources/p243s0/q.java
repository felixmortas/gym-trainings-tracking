package p243s0;

import java.io.BufferedOutputStream;
import java.io.OutputStream;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
final class q extends BufferedOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f35534a;

    public q(OutputStream outputStream) {
        super(outputStream);
    }

    public void a(OutputStream outputStream) {
        AbstractC2240a.g(this.f35534a);
        ((BufferedOutputStream) this).out = outputStream;
        ((BufferedOutputStream) this).count = 0;
        this.f35534a = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.f35534a = true;
        flush();
        th = null;
        try {
            ((BufferedOutputStream) this).out.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        if (th != null) {
            N.p1(th);
        }
    }

    public q(OutputStream outputStream, int i10) {
        super(outputStream, i10);
    }
}
