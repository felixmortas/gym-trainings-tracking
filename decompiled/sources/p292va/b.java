package p292va;

import Ca.c;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import p344za.a;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f36838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f36839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Ya.b f36840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f36841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final OutputStream f36842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f36843f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f36844g;

    public b(File file, long j10, c cVar, Ya.b bVar) {
        this.f36838a = file;
        this.f36839b = cVar;
        this.f36840c = bVar;
        this.f36841d = j10 + cVar.c();
        this.f36844g = (int) file.length();
        this.f36842e = new FileOutputStream(file);
    }

    public synchronized p331ya.b a(p266ta.b bVar) {
        if (this.f36843f.get()) {
            return p331ya.b.FAILED;
        }
        if (d()) {
            close();
            return p331ya.b.FAILED;
        }
        int iC = this.f36844g + bVar.c();
        if (iC > this.f36839b.d()) {
            close();
            return p331ya.b.FAILED;
        }
        bVar.d(this.f36842e);
        this.f36844g = iC;
        return p331ya.b.SUCCEEDED;
    }

    public File b() {
        return this.f36838a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f36843f.compareAndSet(false, true)) {
            this.f36842e.close();
        }
    }

    public synchronized boolean d() {
        return a.a(this.f36840c) >= this.f36841d;
    }

    public String toString() {
        return "WritableFile{file=" + this.f36838a + '}';
    }
}
