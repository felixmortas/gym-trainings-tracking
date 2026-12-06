package p141k2;

import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f30780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30782c;

    public a(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public static void a(int i10, int i11, int i12) throws IOException {
        if (i11 == i12) {
            return;
        }
        throw new IOException("Field " + i10 + ": expected " + o(i11) + " (wire type " + i11 + ") but got " + o(i12) + " (wire type " + i12 + ")");
    }

    public static a b(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return new a(byteArrayOutputStream.toByteArray());
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    public static int c(int i10) {
        return i10 >>> 3;
    }

    public static int d(int i10) {
        return i10 & 7;
    }

    private static String o(int i10) {
        if (i10 == 0) {
            return "varint";
        }
        if (i10 == 1) {
            return "fixed64";
        }
        if (i10 != 2) {
            return i10 != 5 ? "unknown" : "fixed32";
        }
        return "length-delimited";
    }

    public boolean e() {
        return this.f30781b < this.f30782c;
    }

    public boolean f() {
        return k() != 0;
    }

    public byte[] g() throws IOException {
        int iL = l();
        if (iL < 0) {
            throw new IOException("Negative length: " + iL);
        }
        if (m() < iL) {
            throw new EOFException("Not enough bytes for length-delimited field");
        }
        byte[] bArr = new byte[iL];
        System.arraycopy(this.f30780a, this.f30781b, bArr, 0, iL);
        this.f30781b += iL;
        return bArr;
    }

    public a h() {
        return new a(g());
    }

    public String i() {
        return new String(g(), StandardCharsets.UTF_8);
    }

    public int j() {
        if (e()) {
            return (int) k();
        }
        return 0;
    }

    public long k() throws IOException {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            if (!e()) {
                throw new EOFException("Truncated varint");
            }
            byte[] bArr = this.f30780a;
            int i11 = this.f30781b;
            this.f30781b = i11 + 1;
            byte b10 = bArr[i11];
            j10 |= ((long) (b10 & 127)) << i10;
            if ((b10 & 128) == 0) {
                return j10;
            }
        }
        throw new IOException("Malformed varint");
    }

    public int l() {
        return (int) k();
    }

    public int m() {
        return this.f30782c - this.f30781b;
    }

    public void n(int i10) throws IOException {
        if (i10 == 0) {
            k();
            return;
        }
        if (i10 == 1) {
            if (m() < 8) {
                throw new EOFException("Not enough bytes to skip fixed64");
            }
            this.f30781b += 8;
        } else {
            if (i10 == 2) {
                int iL = l();
                if (m() < iL) {
                    throw new EOFException("Not enough bytes to skip length-delimited");
                }
                this.f30781b += iL;
                return;
            }
            if (i10 == 5) {
                if (m() < 4) {
                    throw new EOFException("Not enough bytes to skip fixed32");
                }
                this.f30781b += 4;
            } else {
                throw new IOException("Unknown wire type: " + i10);
            }
        }
    }

    public a(byte[] bArr, int i10, int i11) {
        this.f30780a = bArr;
        this.f30781b = i10;
        this.f30782c = i10 + i11;
    }
}
