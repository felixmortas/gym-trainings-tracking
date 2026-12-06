package S2;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public final class d extends InputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Queue f6893c = l.g(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f6894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOException f6895b;

    d() {
    }

    public static d b(InputStream inputStream) {
        d dVar;
        Queue queue = f6893c;
        synchronized (queue) {
            dVar = (d) queue.poll();
        }
        if (dVar == null) {
            dVar = new d();
        }
        dVar.i(inputStream);
        return dVar;
    }

    public IOException a() {
        return this.f6895b;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f6894a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f6894a.close();
    }

    public void d() {
        this.f6895b = null;
        this.f6894a = null;
        Queue queue = f6893c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    void i(InputStream inputStream) {
        this.f6894a = inputStream;
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        this.f6894a.mark(i10);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f6894a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.f6894a.read();
        } catch (IOException e10) {
            this.f6895b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f6894a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        try {
            return this.f6894a.skip(j10);
        } catch (IOException e10) {
            this.f6895b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.f6894a.read(bArr);
        } catch (IOException e10) {
            this.f6895b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        try {
            return this.f6894a.read(bArr, i10, i11);
        } catch (IOException e10) {
            this.f6895b = e10;
            throw e10;
        }
    }
}
