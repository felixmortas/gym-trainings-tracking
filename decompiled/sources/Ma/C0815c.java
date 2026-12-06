package Ma;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: Ma.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0815c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f4892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4894c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4895d;

    private C0815c(byte[] bArr) {
        this.f4892a = bArr;
        this.f4893b = bArr.length;
    }

    private boolean a() {
        return this.f4894c == this.f4893b;
    }

    public static C0815c b(byte[] bArr) {
        return new C0815c(bArr);
    }

    private static IOException c() {
        return new IOException("CodedInputStream encountered a malformed varint.");
    }

    private static IOException d() {
        return new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    private static IOException e() {
        return new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    private byte f() throws IOException {
        int i10 = this.f4894c;
        if (i10 == this.f4893b) {
            throw e();
        }
        byte[] bArr = this.f4892a;
        this.f4894c = i10 + 1;
        return bArr[i10];
    }

    private long h() throws IOException {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            byte bF = f();
            j10 |= ((long) (bF & 127)) << i10;
            if ((bF & 128) == 0) {
                return j10;
            }
        }
        throw c();
    }

    private void l(int i10) throws IOException {
        if (i10 >= 0) {
            int i11 = this.f4893b;
            int i12 = this.f4894c;
            if (i10 <= i11 - i12) {
                this.f4894c = i12 + i10;
                return;
            }
        }
        if (i10 >= 0) {
            throw e();
        }
        throw d();
    }

    private void m() throws IOException {
        if (this.f4893b - this.f4894c >= 10) {
            n();
        } else {
            o();
        }
    }

    private void n() throws IOException {
        for (int i10 = 0; i10 < 10; i10++) {
            byte[] bArr = this.f4892a;
            int i11 = this.f4894c;
            this.f4894c = i11 + 1;
            if (bArr[i11] >= 0) {
                return;
            }
        }
        throw c();
    }

    private void o() throws IOException {
        for (int i10 = 0; i10 < 10; i10++) {
            if (f() >= 0) {
                return;
            }
        }
        throw c();
    }

    public int g() {
        int i10;
        int i11 = this.f4894c;
        int i12 = this.f4893b;
        if (i12 != i11) {
            byte[] bArr = this.f4892a;
            int i13 = i11 + 1;
            byte b10 = bArr[i11];
            if (b10 >= 0) {
                this.f4894c = i13;
                return b10;
            }
            if (i12 - i13 >= 9) {
                int i14 = i11 + 2;
                int i15 = (bArr[i13] << 7) ^ b10;
                if (i15 < 0) {
                    i10 = i15 ^ (-128);
                } else {
                    int i16 = i11 + 3;
                    int i17 = (bArr[i14] << 14) ^ i15;
                    if (i17 >= 0) {
                        i10 = i17 ^ 16256;
                    } else {
                        int i18 = i11 + 4;
                        int i19 = i17 ^ (bArr[i16] << 21);
                        if (i19 < 0) {
                            i10 = (-2080896) ^ i19;
                        } else {
                            i16 = i11 + 5;
                            byte b11 = bArr[i18];
                            int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
                            if (b11 < 0) {
                                i18 = i11 + 6;
                                if (bArr[i16] < 0) {
                                    i16 = i11 + 7;
                                    if (bArr[i18] < 0) {
                                        i18 = i11 + 8;
                                        if (bArr[i16] < 0) {
                                            i16 = i11 + 9;
                                            if (bArr[i18] < 0) {
                                                int i21 = i11 + 10;
                                                if (bArr[i16] >= 0) {
                                                    i14 = i21;
                                                    i10 = i20;
                                                }
                                            }
                                        }
                                    }
                                }
                                i10 = i20;
                            }
                            i10 = i20;
                        }
                        i14 = i18;
                    }
                    i14 = i16;
                }
                this.f4894c = i14;
                return i10;
            }
        }
        return (int) h();
    }

    public String i() throws IOException {
        int iG = g();
        if (iG > 0) {
            int i10 = this.f4893b;
            int i11 = this.f4894c;
            if (iG <= i10 - i11) {
                String str = new String(this.f4892a, i11, iG, StandardCharsets.UTF_8);
                this.f4894c += iG;
                return str;
            }
        }
        if (iG == 0) {
            return "";
        }
        if (iG <= 0) {
            throw d();
        }
        throw e();
    }

    public int j() throws IOException {
        if (a()) {
            this.f4895d = 0;
            return 0;
        }
        int iG = g();
        this.f4895d = iG;
        if (F.a(iG) != 0) {
            return this.f4895d;
        }
        throw new IOException("Invalid tag: " + this.f4895d);
    }

    public boolean k(int i10) throws IOException {
        int iB = F.b(i10);
        if (iB == 0) {
            m();
            return true;
        }
        if (iB == 1) {
            l(8);
            return true;
        }
        if (iB == 2) {
            l(g());
            return true;
        }
        if (iB == 5) {
            l(4);
            return true;
        }
        throw new IOException("Invalid wire type: " + i10);
    }
}
