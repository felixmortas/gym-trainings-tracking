package p191o0;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: o0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2241b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f33126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f33127b;

    /* JADX INFO: renamed from: o0.b$a */
    private static final class a extends OutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FileOutputStream f33128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f33129b = false;

        public a(File file) {
            this.f33128a = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f33129b) {
                return;
            }
            this.f33129b = true;
            flush();
            try {
                this.f33128a.getFD().sync();
            } catch (IOException e10) {
                q.i("AtomicFile", "Failed to sync file descriptor:", e10);
            }
            this.f33128a.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f33128a.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i10) throws IOException {
            this.f33128a.write(i10);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f33128a.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            this.f33128a.write(bArr, i10, i11);
        }
    }

    public C2241b(File file) {
        this.f33126a = file;
        this.f33127b = new File(file.getPath() + ".bak");
    }

    private void e() {
        if (this.f33127b.exists()) {
            this.f33126a.delete();
            this.f33127b.renameTo(this.f33126a);
        }
    }

    public void a() {
        this.f33126a.delete();
        this.f33127b.delete();
    }

    public void b(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.f33127b.delete();
    }

    public boolean c() {
        return this.f33126a.exists() || this.f33127b.exists();
    }

    public InputStream d() {
        e();
        return new FileInputStream(this.f33126a);
    }

    public OutputStream f() throws IOException {
        if (this.f33126a.exists()) {
            if (this.f33127b.exists()) {
                this.f33126a.delete();
            } else if (!this.f33126a.renameTo(this.f33127b)) {
                q.h("AtomicFile", "Couldn't rename file " + this.f33126a + " to backup file " + this.f33127b);
            }
        }
        try {
            return new a(this.f33126a);
        } catch (FileNotFoundException e10) {
            File parentFile = this.f33126a.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException("Couldn't create " + this.f33126a, e10);
            }
            try {
                return new a(this.f33126a);
            } catch (FileNotFoundException e11) {
                throw new IOException("Couldn't create " + this.f33126a, e11);
            }
        }
    }
}
