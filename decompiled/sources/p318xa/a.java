package p318xa;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes2.dex */
public class a extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RandomAccessFile f38264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FileChannel f38265b;

    private a(RandomAccessFile randomAccessFile, FileChannel fileChannel) {
        this.f38264a = randomAccessFile;
        this.f38265b = fileChannel;
    }

    public static a a(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rwd");
        FileChannel channel = randomAccessFile.getChannel();
        channel.force(false);
        return new a(randomAccessFile, channel);
    }

    public long b() {
        return this.f38265b.size();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f38265b.close();
        this.f38264a.close();
    }

    public void d() throws IOException {
        long filePointer = this.f38264a.getFilePointer();
        if (filePointer == 0) {
            return;
        }
        long jB = b() - filePointer;
        if (jB <= 0) {
            this.f38265b.truncate(0L);
            return;
        }
        byte[] bArr = new byte[(int) jB];
        this.f38264a.read(bArr);
        this.f38264a.seek(0L);
        this.f38265b.truncate(jB);
        this.f38264a.write(bArr);
        this.f38264a.seek(0L);
    }

    @Override // java.io.InputStream
    public int read() {
        return this.f38264a.read();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return this.f38264a.read(bArr);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        return this.f38264a.read(bArr, i10, i11);
    }
}
