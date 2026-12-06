package p191o0;

import K6.d;
import com.google.common.primitives.b;
import com.google.common.primitives.i;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char[] f33086d = {'\r', '\n'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char[] f33087e = {'\n'};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.common.collect.B f33088f = com.google.common.collect.B.z(d.f4282a, d.f4284c, d.f4287f, d.f4285d, d.f4286e);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f33089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f33090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f33091c;

    public B() {
        this.f33089a = N.f33114f;
    }

    private void W(Charset charset) {
        if (m(charset, f33086d) == '\r') {
            m(charset, f33087e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0092  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3 A[SYNTHETIC] */
    private int d(Charset charset) {
        int i10;
        byte[] bArr;
        if (charset.equals(d.f4284c) || charset.equals(d.f4282a)) {
            i10 = 1;
        } else {
            if (!charset.equals(d.f4287f) && !charset.equals(d.f4286e) && !charset.equals(d.f4285d)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i10 = 2;
        }
        int i11 = this.f33090b;
        while (true) {
            int i12 = this.f33091c;
            if (i11 >= i12 - (i10 - 1)) {
                return i12;
            }
            if ((!charset.equals(d.f4284c) && !charset.equals(d.f4282a)) || !N.O0(this.f33089a[i11])) {
                if (charset.equals(d.f4287f) || charset.equals(d.f4285d)) {
                    byte[] bArr2 = this.f33089a;
                    if (bArr2[i11] != 0 || !N.O0(bArr2[i11 + 1])) {
                        if (charset.equals(d.f4286e)) {
                            bArr = this.f33089a;
                            if (bArr[i11 + 1] != 0 || !N.O0(bArr[i11])) {
                            }
                        }
                        i11 += i10;
                    }
                } else {
                    if (charset.equals(d.f4286e)) {
                        bArr = this.f33089a;
                        if (bArr[i11 + 1] != 0) {
                            continue;
                        }
                    }
                    i11 += i10;
                }
            }
            return i11;
        }
    }

    private int i(Charset charset) {
        byte bA;
        char c10;
        int i10 = 1;
        if ((charset.equals(d.f4284c) || charset.equals(d.f4282a)) && a() >= 1) {
            bA = (byte) b.a(i.b(this.f33089a[this.f33090b]));
        } else {
            if ((charset.equals(d.f4287f) || charset.equals(d.f4285d)) && a() >= 2) {
                byte[] bArr = this.f33089a;
                int i11 = this.f33090b;
                c10 = b.c(bArr[i11], bArr[i11 + 1]);
            } else {
                if (!charset.equals(d.f4286e) || a() < 2) {
                    return 0;
                }
                byte[] bArr2 = this.f33089a;
                int i12 = this.f33090b;
                c10 = b.c(bArr2[i12 + 1], bArr2[i12]);
            }
            bA = (byte) c10;
            i10 = 2;
        }
        return (b.a(bA) << 16) + i10;
    }

    private char m(Charset charset, char[] cArr) {
        int i10 = i(charset);
        if (i10 == 0) {
            return (char) 0;
        }
        char c10 = (char) (i10 >> 16);
        if (!b.b(cArr, c10)) {
            return (char) 0;
        }
        this.f33090b += i10 & 65535;
        return c10;
    }

    public long A() {
        byte[] bArr = this.f33089a;
        int i10 = this.f33090b;
        int i11 = i10 + 1;
        this.f33090b = i11;
        long j10 = (((long) bArr[i10]) & 255) << 56;
        int i12 = i10 + 2;
        this.f33090b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 48);
        int i13 = i10 + 3;
        this.f33090b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 40);
        int i14 = i10 + 4;
        this.f33090b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 32);
        int i15 = i10 + 5;
        this.f33090b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 24);
        int i16 = i10 + 6;
        this.f33090b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 16);
        int i17 = i10 + 7;
        this.f33090b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 8);
        this.f33090b = i10 + 8;
        return (((long) bArr[i17]) & 255) | j16;
    }

    public String B() {
        return n((char) 0);
    }

    public String C(int i10) {
        if (i10 == 0) {
            return "";
        }
        int i11 = this.f33090b;
        int i12 = (i11 + i10) - 1;
        String strJ = N.J(this.f33089a, i11, (i12 >= this.f33091c || this.f33089a[i12] != 0) ? i10 : i10 - 1);
        this.f33090b += i10;
        return strJ;
    }

    public short D() {
        byte[] bArr = this.f33089a;
        int i10 = this.f33090b;
        int i11 = i10 + 1;
        this.f33090b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f33090b = i10 + 2;
        return (short) ((bArr[i11] & 255) | i12);
    }

    public String E(int i10) {
        return F(i10, d.f4284c);
    }

    public String F(int i10, Charset charset) {
        String str = new String(this.f33089a, this.f33090b, i10, charset);
        this.f33090b += i10;
        return str;
    }

    public int G() {
        return (H() << 21) | (H() << 14) | (H() << 7) | H();
    }

    public int H() {
        byte[] bArr = this.f33089a;
        int i10 = this.f33090b;
        this.f33090b = i10 + 1;
        return bArr[i10] & 255;
    }

    public int I() {
        byte[] bArr = this.f33089a;
        int i10 = this.f33090b;
        int i11 = i10 + 1;
        this.f33090b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f33090b = i10 + 2;
        int i13 = (bArr[i11] & 255) | i12;
        this.f33090b = i10 + 4;
        return i13;
    }

    public long J() {
        byte[] bArr = this.f33089a;
        int i10 = this.f33090b;
        int i11 = i10 + 1;
        this.f33090b = i11;
        long j10 = (((long) bArr[i10]) & 255) << 24;
        int i12 = i10 + 2;
        this.f33090b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 16);
        int i13 = i10 + 3;
        this.f33090b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 8);
        this.f33090b = i10 + 4;
        return (((long) bArr[i13]) & 255) | j12;
    }

    public int K() {
        byte[] bArr = this.f33089a;
        int i10 = this.f33090b;
        int i11 = i10 + 1;
        this.f33090b = i11;
        int i12 = (bArr[i10] & 255) << 16;
        int i13 = i10 + 2;
        this.f33090b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f33090b = i10 + 3;
        return (bArr[i13] & 255) | i14;
    }

    public int L() {
        int iQ = q();
        if (iQ >= 0) {
            return iQ;
        }
        throw new IllegalStateException("Top bit not zero: " + iQ);
    }

    public long M() {
        long jA = A();
        if (jA >= 0) {
            return jA;
        }
        throw new IllegalStateException("Top bit not zero: " + jA);
    }

    public int N() {
        byte[] bArr = this.f33089a;
        int i10 = this.f33090b;
        int i11 = i10 + 1;
        this.f33090b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f33090b = i10 + 2;
        return (bArr[i11] & 255) | i12;
    }

    public long O() {
        int i10;
        int i11;
        long j10 = this.f33089a[this.f33090b];
        int i12 = 7;
        while (true) {
            if (i12 >= 0) {
                int i13 = 1 << i12;
                if ((((long) i13) & j10) == 0) {
                    if (i12 < 6) {
                        j10 &= (long) (i13 - 1);
                        i11 = 7 - i12;
                        break;
                    }
                    if (i12 == 7) {
                        i11 = 1;
                        break;
                    }
                } else {
                    i12--;
                }
            }
            i11 = 0;
            break;
        }
        if (i11 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j10);
        }
        for (i10 = 1; i10 < i11; i10++) {
            byte b10 = this.f33089a[this.f33090b + i10];
            if ((b10 & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j10);
            }
            j10 = (j10 << 6) | ((long) (b10 & 63));
        }
        this.f33090b += i11;
        return j10;
    }

    public Charset P() {
        if (a() >= 3) {
            byte[] bArr = this.f33089a;
            int i10 = this.f33090b;
            if (bArr[i10] == -17 && bArr[i10 + 1] == -69 && bArr[i10 + 2] == -65) {
                this.f33090b = i10 + 3;
                return d.f4284c;
            }
        }
        if (a() < 2) {
            return null;
        }
        byte[] bArr2 = this.f33089a;
        int i11 = this.f33090b;
        byte b10 = bArr2[i11];
        if (b10 == -2 && bArr2[i11 + 1] == -1) {
            this.f33090b = i11 + 2;
            return d.f4285d;
        }
        if (b10 != -1 || bArr2[i11 + 1] != -2) {
            return null;
        }
        this.f33090b = i11 + 2;
        return d.f4286e;
    }

    public void Q(int i10) {
        S(b() < i10 ? new byte[i10] : this.f33089a, i10);
    }

    public void R(byte[] bArr) {
        S(bArr, bArr.length);
    }

    public void S(byte[] bArr, int i10) {
        this.f33089a = bArr;
        this.f33091c = i10;
        this.f33090b = 0;
    }

    public void T(int i10) {
        AbstractC2240a.a(i10 >= 0 && i10 <= this.f33089a.length);
        this.f33091c = i10;
    }

    public void U(int i10) {
        AbstractC2240a.a(i10 >= 0 && i10 <= this.f33091c);
        this.f33090b = i10;
    }

    public void V(int i10) {
        U(this.f33090b + i10);
    }

    public int a() {
        return this.f33091c - this.f33090b;
    }

    public int b() {
        return this.f33089a.length;
    }

    public void c(int i10) {
        if (i10 > b()) {
            this.f33089a = Arrays.copyOf(this.f33089a, i10);
        }
    }

    public byte[] e() {
        return this.f33089a;
    }

    public int f() {
        return this.f33090b;
    }

    public int g() {
        return this.f33091c;
    }

    public char h(Charset charset) {
        AbstractC2240a.b(f33088f.contains(charset), "Unsupported charset: " + charset);
        return (char) (i(charset) >> 16);
    }

    public int j() {
        return this.f33089a[this.f33090b] & 255;
    }

    public void k(A a10, int i10) {
        l(a10.f33082a, 0, i10);
        a10.p(0);
    }

    public void l(byte[] bArr, int i10, int i11) {
        System.arraycopy(this.f33089a, this.f33090b, bArr, i10, i11);
        this.f33090b += i11;
    }

    public String n(char c10) {
        if (a() == 0) {
            return null;
        }
        int i10 = this.f33090b;
        while (i10 < this.f33091c && this.f33089a[i10] != c10) {
            i10++;
        }
        byte[] bArr = this.f33089a;
        int i11 = this.f33090b;
        String strJ = N.J(bArr, i11, i10 - i11);
        this.f33090b = i10;
        if (i10 < this.f33091c) {
            this.f33090b = i10 + 1;
        }
        return strJ;
    }

    public double o() {
        return Double.longBitsToDouble(A());
    }

    public float p() {
        return Float.intBitsToFloat(q());
    }

    public int q() {
        byte[] bArr = this.f33089a;
        int i10 = this.f33090b;
        int i11 = i10 + 1;
        this.f33090b = i11;
        int i12 = (bArr[i10] & 255) << 24;
        int i13 = i10 + 2;
        this.f33090b = i13;
        int i14 = ((bArr[i11] & 255) << 16) | i12;
        int i15 = i10 + 3;
        this.f33090b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 8);
        this.f33090b = i10 + 4;
        return (bArr[i15] & 255) | i16;
    }

    public int r() {
        byte[] bArr = this.f33089a;
        int i10 = this.f33090b;
        int i11 = i10 + 1;
        this.f33090b = i11;
        int i12 = ((bArr[i10] & 255) << 24) >> 8;
        int i13 = i10 + 2;
        this.f33090b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        this.f33090b = i10 + 3;
        return (bArr[i13] & 255) | i14;
    }

    public String s() {
        return t(d.f4284c);
    }

    public String t(Charset charset) {
        AbstractC2240a.b(f33088f.contains(charset), "Unsupported charset: " + charset);
        if (a() == 0) {
            return null;
        }
        if (!charset.equals(d.f4282a)) {
            P();
        }
        String strF = F(d(charset) - this.f33090b, charset);
        if (this.f33090b == this.f33091c) {
            return strF;
        }
        W(charset);
        return strF;
    }

    public int u() {
        byte[] bArr = this.f33089a;
        int i10 = this.f33090b;
        int i11 = i10 + 1;
        this.f33090b = i11;
        int i12 = bArr[i10] & 255;
        int i13 = i10 + 2;
        this.f33090b = i13;
        int i14 = ((bArr[i11] & 255) << 8) | i12;
        int i15 = i10 + 3;
        this.f33090b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 16);
        this.f33090b = i10 + 4;
        return ((bArr[i15] & 255) << 24) | i16;
    }

    public long v() {
        byte[] bArr = this.f33089a;
        int i10 = this.f33090b;
        int i11 = i10 + 1;
        this.f33090b = i11;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        this.f33090b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        this.f33090b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        int i14 = i10 + 4;
        this.f33090b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 24);
        int i15 = i10 + 5;
        this.f33090b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 32);
        int i16 = i10 + 6;
        this.f33090b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 40);
        int i17 = i10 + 7;
        this.f33090b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 48);
        this.f33090b = i10 + 8;
        return ((((long) bArr[i17]) & 255) << 56) | j16;
    }

    public short w() {
        byte[] bArr = this.f33089a;
        int i10 = this.f33090b;
        int i11 = i10 + 1;
        this.f33090b = i11;
        int i12 = bArr[i10] & 255;
        this.f33090b = i10 + 2;
        return (short) (((bArr[i11] & 255) << 8) | i12);
    }

    public long x() {
        byte[] bArr = this.f33089a;
        int i10 = this.f33090b;
        int i11 = i10 + 1;
        this.f33090b = i11;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        this.f33090b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        this.f33090b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        this.f33090b = i10 + 4;
        return ((((long) bArr[i13]) & 255) << 24) | j12;
    }

    public int y() {
        int iU = u();
        if (iU >= 0) {
            return iU;
        }
        throw new IllegalStateException("Top bit not zero: " + iU);
    }

    public int z() {
        byte[] bArr = this.f33089a;
        int i10 = this.f33090b;
        int i11 = i10 + 1;
        this.f33090b = i11;
        int i12 = bArr[i10] & 255;
        this.f33090b = i10 + 2;
        return ((bArr[i11] & 255) << 8) | i12;
    }

    public B(int i10) {
        this.f33089a = new byte[i10];
        this.f33091c = i10;
    }

    public B(byte[] bArr) {
        this.f33089a = bArr;
        this.f33091c = bArr.length;
    }

    public B(byte[] bArr, int i10) {
        this.f33089a = bArr;
        this.f33091c = i10;
    }
}
