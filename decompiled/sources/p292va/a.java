package p292va;

import Ca.c;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import p305wa.b;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f36832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p318xa.a f36833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f36834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Ya.b f36835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f36836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f36837f;

    public a(File file, long j10, Ya.b bVar, c cVar) {
        this(file, j10, bVar, cVar, p305wa.a.C0650a.b());
    }

    public synchronized void a() {
        close();
        if (!this.f36832a.delete()) {
            throw new IOException("Could not delete file: " + this.f36832a);
        }
    }

    public File b() {
        return this.f36832a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f36837f.compareAndSet(false, true)) {
            this.f36834c.close();
        }
    }

    public synchronized boolean d() {
        return p344za.a.a(this.f36835d) >= this.f36836e;
    }

    public synchronized void i() {
        this.f36833b.d();
        if (this.f36833b.b() == 0) {
            a();
        }
    }

    public synchronized byte[] j1() {
        if (this.f36837f.get()) {
            return null;
        }
        if (d()) {
            close();
            return null;
        }
        byte[] bArrJ1 = this.f36834c.j1();
        if (bArrJ1 != null) {
            return bArrJ1;
        }
        a();
        return null;
    }

    public String toString() {
        return "ReadableFile{file=" + this.f36832a + '}';
    }

    public a(File file, long j10, Ya.b bVar, c cVar, b.a aVar) throws IOException {
        this.f36837f = new AtomicBoolean(false);
        this.f36832a = file;
        this.f36835d = bVar;
        this.f36836e = j10 + cVar.b();
        p318xa.a aVarA = p318xa.a.a(file);
        this.f36833b = aVarA;
        this.f36834c = aVar.a(aVarA);
    }
}
