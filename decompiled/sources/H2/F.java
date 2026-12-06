package H2;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class F extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile byte[] f3371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final B2.b f3376f;

    static class a extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        a(String str) {
            super(str);
        }
    }

    public F(InputStream inputStream, B2.b bVar) {
        this(inputStream, bVar, 65536);
    }

    private int a(InputStream inputStream, byte[] bArr) throws IOException {
        int i10 = this.f3374d;
        if (i10 != -1) {
            int i11 = this.f3375e - i10;
            int i12 = this.f3373c;
            if (i11 < i12) {
                if (i10 == 0 && i12 > bArr.length && this.f3372b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i12) {
                        i12 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f3376f.d(i12, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f3371a = bArr2;
                    this.f3376f.c(bArr);
                    bArr = bArr2;
                } else if (i10 > 0) {
                    System.arraycopy(bArr, i10, bArr, 0, bArr.length - i10);
                }
                int i13 = this.f3375e - this.f3374d;
                this.f3375e = i13;
                this.f3374d = 0;
                this.f3372b = 0;
                int i14 = inputStream.read(bArr, i13, bArr.length - i13);
                int i15 = this.f3375e;
                if (i14 > 0) {
                    i15 += i14;
                }
                this.f3372b = i15;
                return i14;
            }
        }
        int i16 = inputStream.read(bArr);
        if (i16 > 0) {
            this.f3374d = -1;
            this.f3375e = 0;
            this.f3372b = i16;
        }
        return i16;
    }

    private static IOException i() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f3371a == null || inputStream == null) {
            throw i();
        }
        return (this.f3372b - this.f3375e) + inputStream.available();
    }

    public synchronized void b() {
        this.f3373c = this.f3371a.length;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f3371a != null) {
            this.f3376f.c(this.f3371a);
            this.f3371a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public synchronized void d() {
        if (this.f3371a != null) {
            this.f3376f.c(this.f3371a);
            this.f3371a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i10) {
        this.f3373c = Math.max(this.f3373c, i10);
        this.f3374d = this.f3375e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        byte[] bArr = this.f3371a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw i();
        }
        if (this.f3375e >= this.f3372b && a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f3371a && (bArr = this.f3371a) == null) {
            throw i();
        }
        int i10 = this.f3372b;
        int i11 = this.f3375e;
        if (i10 - i11 <= 0) {
            return -1;
        }
        this.f3375e = i11 + 1;
        return bArr[i11] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        if (this.f3371a == null) {
            throw new IOException("Stream is closed");
        }
        int i10 = this.f3374d;
        if (-1 == i10) {
            throw new a("Mark has been invalidated, pos: " + this.f3375e + " markLimit: " + this.f3373c);
        }
        this.f3375e = i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j10) {
        if (j10 < 1) {
            return 0L;
        }
        byte[] bArr = this.f3371a;
        if (bArr == null) {
            throw i();
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw i();
        }
        int i10 = this.f3372b;
        int i11 = this.f3375e;
        if (i10 - i11 >= j10) {
            this.f3375e = (int) (((long) i11) + j10);
            return j10;
        }
        long j11 = ((long) i10) - ((long) i11);
        this.f3375e = i10;
        if (this.f3374d == -1 || j10 > this.f3373c) {
            long jSkip = inputStream.skip(j10 - j11);
            if (jSkip > 0) {
                this.f3374d = -1;
            }
            return j11 + jSkip;
        }
        if (a(inputStream, bArr) == -1) {
            return j11;
        }
        int i12 = this.f3372b;
        int i13 = this.f3375e;
        if (i12 - i13 >= j10 - j11) {
            this.f3375e = (int) ((((long) i13) + j10) - j11);
            return j10;
        }
        long j12 = (j11 + ((long) i12)) - ((long) i13);
        this.f3375e = i12;
        return j12;
    }

    F(InputStream inputStream, B2.b bVar, int i10) {
        super(inputStream);
        this.f3374d = -1;
        this.f3376f = bVar;
        this.f3371a = (byte[]) bVar.d(i10, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i10, int i11) {
        int i12;
        int i13;
        byte[] bArr2 = this.f3371a;
        if (bArr2 == null) {
            throw i();
        }
        if (i11 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i14 = this.f3375e;
            int i15 = this.f3372b;
            if (i14 < i15) {
                int i16 = i15 - i14 >= i11 ? i11 : i15 - i14;
                System.arraycopy(bArr2, i14, bArr, i10, i16);
                this.f3375e += i16;
                if (i16 == i11 || inputStream.available() == 0) {
                    return i16;
                }
                i10 += i16;
                i12 = i11 - i16;
            } else {
                i12 = i11;
            }
            while (true) {
                if (this.f3374d == -1 && i12 >= bArr2.length) {
                    i13 = inputStream.read(bArr, i10, i12);
                    if (i13 == -1) {
                        return i12 != i11 ? i11 - i12 : -1;
                    }
                } else {
                    if (a(inputStream, bArr2) == -1) {
                        return i12 != i11 ? i11 - i12 : -1;
                    }
                    if (bArr2 != this.f3371a && (bArr2 = this.f3371a) == null) {
                        throw i();
                    }
                    int i17 = this.f3372b;
                    int i18 = this.f3375e;
                    i13 = i17 - i18 >= i12 ? i12 : i17 - i18;
                    System.arraycopy(bArr2, i18, bArr, i10, i13);
                    this.f3375e += i13;
                }
                i12 -= i13;
                if (i12 == 0) {
                    return i11;
                }
                if (inputStream.available() == 0) {
                    return i11 - i12;
                }
                i10 += i13;
            }
        } else {
            throw i();
        }
    }
}
