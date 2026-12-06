package p324y3;

import java.io.IOException;
import java.io.InputStream;
import p285v3.k;
import p298w3.a;

/* JADX INFO: loaded from: classes.dex */
public class g extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f38866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f38867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p337z3.g f38868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f38869d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f38870e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f38871f = false;

    public g(InputStream inputStream, byte[] bArr, p337z3.g gVar) {
        this.f38866a = (InputStream) k.g(inputStream);
        this.f38867b = (byte[]) k.g(bArr);
        this.f38868c = (p337z3.g) k.g(gVar);
    }

    private boolean a() throws IOException {
        if (this.f38870e < this.f38869d) {
            return true;
        }
        int i10 = this.f38866a.read(this.f38867b);
        if (i10 <= 0) {
            return false;
        }
        this.f38869d = i10;
        this.f38870e = 0;
        return true;
    }

    private void b() throws IOException {
        if (this.f38871f) {
            throw new IOException("stream already closed");
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        k.i(this.f38870e <= this.f38869d);
        b();
        return (this.f38869d - this.f38870e) + this.f38866a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f38871f) {
            return;
        }
        this.f38871f = true;
        this.f38868c.release(this.f38867b);
        super.close();
    }

    protected void finalize() throws Throwable {
        if (!this.f38871f) {
            a.m("PooledByteInputStream", "Finalized without closing");
            close();
        }
        super.finalize();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        k.i(this.f38870e <= this.f38869d);
        b();
        if (!a()) {
            return -1;
        }
        byte[] bArr = this.f38867b;
        int i10 = this.f38870e;
        this.f38870e = i10 + 1;
        return bArr[i10] & 255;
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        k.i(this.f38870e <= this.f38869d);
        b();
        int i10 = this.f38869d;
        int i11 = this.f38870e;
        long j11 = i10 - i11;
        if (j11 >= j10) {
            this.f38870e = (int) (((long) i11) + j10);
            return j10;
        }
        this.f38870e = i10;
        return j11 + this.f38866a.skip(j10 - j11);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        k.i(this.f38870e <= this.f38869d);
        b();
        if (!a()) {
            return -1;
        }
        int iMin = Math.min(this.f38869d - this.f38870e, i11);
        System.arraycopy(this.f38867b, this.f38870e, bArr, i10, iMin);
        this.f38870e += iMin;
        return iMin;
    }
}
