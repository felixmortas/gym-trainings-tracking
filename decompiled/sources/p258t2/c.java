package p258t2;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
class c implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f35908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Charset f35909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f35910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f35911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f35912e;

    class a extends ByteArrayOutputStream {
        a(int i10) {
            super(i10);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i10 = ((ByteArrayOutputStream) this).count;
            if (i10 > 0 && ((ByteArrayOutputStream) this).buf[i10 - 1] == 13) {
                i10--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i10, c.this.f35909b.name());
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    public c(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    private void b() throws IOException {
        InputStream inputStream = this.f35908a;
        byte[] bArr = this.f35910c;
        int i10 = inputStream.read(bArr, 0, bArr.length);
        if (i10 == -1) {
            throw new EOFException();
        }
        this.f35911d = 0;
        this.f35912e = i10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f35908a) {
            try {
                if (this.f35910c != null) {
                    this.f35910c = null;
                    this.f35908a.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean d() {
        return this.f35912e == -1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    public String i() {
        int i10;
        byte[] bArr;
        int i11;
        synchronized (this.f35908a) {
            try {
                if (this.f35910c == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f35911d >= this.f35912e) {
                    b();
                }
                for (int i12 = this.f35911d; i12 != this.f35912e; i12++) {
                    byte[] bArr2 = this.f35910c;
                    if (bArr2[i12] == 10) {
                        int i13 = this.f35911d;
                        if (i12 != i13) {
                            i11 = i12 - 1;
                            if (bArr2[i11] != 13) {
                                i11 = i12;
                            }
                        } else {
                            i11 = i12;
                        }
                        String str = new String(bArr2, i13, i11 - i13, this.f35909b.name());
                        this.f35911d = i12 + 1;
                        return str;
                    }
                }
                a aVar = new a((this.f35912e - this.f35911d) + 80);
                loop1: while (true) {
                    byte[] bArr3 = this.f35910c;
                    int i14 = this.f35911d;
                    aVar.write(bArr3, i14, this.f35912e - i14);
                    this.f35912e = -1;
                    b();
                    i10 = this.f35911d;
                    while (i10 != this.f35912e) {
                        bArr = this.f35910c;
                        if (bArr[i10] == 10) {
                            break loop1;
                        }
                        i10++;
                    }
                }
                int i15 = this.f35911d;
                if (i10 != i15) {
                    aVar.write(bArr, i15, i10 - i15);
                }
                this.f35911d = i10 + 1;
                return aVar.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public c(InputStream inputStream, int i10, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(d.f35914a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f35908a = inputStream;
        this.f35909b = charset;
        this.f35910c = new byte[i10];
    }
}
