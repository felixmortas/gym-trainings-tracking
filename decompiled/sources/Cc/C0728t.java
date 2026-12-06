package Cc;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: Cc.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0728t extends AbstractC0721l {
    private final void m(N n10) throws IOException {
        if (g(n10)) {
            throw new IOException(n10 + " already exists.");
        }
    }

    private final void n(N n10) throws IOException {
        if (g(n10)) {
            return;
        }
        throw new IOException(n10 + " doesn't exist.");
    }

    @Override // Cc.AbstractC0721l
    public void a(N source, N target) throws IOException {
        kotlin.jvm.internal.q.g(source, "source");
        kotlin.jvm.internal.q.g(target, "target");
        if (source.q().renameTo(target.q())) {
            return;
        }
        throw new IOException("failed to move " + source + " to " + target);
    }

    @Override // Cc.AbstractC0721l
    public void d(N dir, boolean z10) throws IOException {
        kotlin.jvm.internal.q.g(dir, "dir");
        if (dir.q().mkdir()) {
            return;
        }
        C0720k c0720kH = h(dir);
        if (c0720kH == null || !c0720kH.a()) {
            throw new IOException("failed to create directory: " + dir);
        }
        if (z10) {
            throw new IOException(dir + " already exists.");
        }
    }

    @Override // Cc.AbstractC0721l
    public void f(N path, boolean z10) throws IOException {
        kotlin.jvm.internal.q.g(path, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File fileQ = path.q();
        if (fileQ.delete()) {
            return;
        }
        if (fileQ.exists()) {
            throw new IOException("failed to delete " + path);
        }
        if (z10) {
            throw new FileNotFoundException("no such file: " + path);
        }
    }

    @Override // Cc.AbstractC0721l
    public C0720k h(N path) {
        kotlin.jvm.internal.q.g(path, "path");
        File fileQ = path.q();
        boolean zIsFile = fileQ.isFile();
        boolean zIsDirectory = fileQ.isDirectory();
        long jLastModified = fileQ.lastModified();
        long length = fileQ.length();
        if (zIsFile || zIsDirectory || jLastModified != 0 || length != 0 || fileQ.exists()) {
            return new C0720k(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null, null, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH, null);
        }
        return null;
    }

    @Override // Cc.AbstractC0721l
    public AbstractC0719j i(N file) {
        kotlin.jvm.internal.q.g(file, "file");
        return new C0727s(false, new RandomAccessFile(file.q(), "r"));
    }

    @Override // Cc.AbstractC0721l
    public AbstractC0719j k(N file, boolean z10, boolean z11) throws IOException {
        kotlin.jvm.internal.q.g(file, "file");
        if (z10 && z11) {
            throw new IllegalArgumentException("Cannot require mustCreate and mustExist at the same time.");
        }
        if (z10) {
            m(file);
        }
        if (z11) {
            n(file);
        }
        return new C0727s(true, new RandomAccessFile(file.q(), "rw"));
    }

    @Override // Cc.AbstractC0721l
    public X l(N file) {
        kotlin.jvm.internal.q.g(file, "file");
        return H.k(file.q());
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
