package Cc;

import Rb.C0867d;
import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import p306wb.AbstractC2392i;

/* JADX INFO: renamed from: Cc.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0714e implements InterfaceC0716g, InterfaceC0715f, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public S f1441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f1442b;

    /* JADX INFO: renamed from: Cc.e$a */
    public static final class a implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public C0714e f1443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1444b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private S f1445c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f1447e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f1446d = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1448f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f1449g = -1;

        public final long a(int i10) {
            if (i10 <= 0) {
                throw new IllegalArgumentException(("minByteCount <= 0: " + i10).toString());
            }
            if (i10 > 8192) {
                throw new IllegalArgumentException(("minByteCount > Segment.SIZE: " + i10).toString());
            }
            C0714e c0714e = this.f1443a;
            if (c0714e == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.f1444b) {
                throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
            }
            long jW0 = c0714e.W0();
            S sO1 = c0714e.o1(i10);
            int i11 = 8192 - sO1.f1400c;
            sO1.f1400c = 8192;
            long j10 = i11;
            c0714e.R0(jW0 + j10);
            k(sO1);
            this.f1446d = jW0;
            this.f1447e = sO1.f1398a;
            this.f1448f = 8192 - i11;
            this.f1449g = 8192;
            return j10;
        }

        public final S b() {
            return this.f1445c;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f1443a == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.f1443a = null;
            k(null);
            this.f1446d = -1L;
            this.f1447e = null;
            this.f1448f = -1;
            this.f1449g = -1;
        }

        public final int d() {
            long j10 = this.f1446d;
            C0714e c0714e = this.f1443a;
            kotlin.jvm.internal.q.d(c0714e);
            if (j10 == c0714e.W0()) {
                throw new IllegalStateException("no more bytes");
            }
            long j11 = this.f1446d;
            return j(j11 == -1 ? 0L : j11 + ((long) (this.f1449g - this.f1448f)));
        }

        public final long i(long j10) {
            C0714e c0714e = this.f1443a;
            if (c0714e == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.f1444b) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long jW0 = c0714e.W0();
            if (j10 <= jW0) {
                if (j10 < 0) {
                    throw new IllegalArgumentException(("newSize < 0: " + j10).toString());
                }
                long j11 = jW0 - j10;
                while (j11 > 0) {
                    S s10 = c0714e.f1441a;
                    kotlin.jvm.internal.q.d(s10);
                    S s11 = s10.f1404g;
                    kotlin.jvm.internal.q.d(s11);
                    int i10 = s11.f1400c;
                    long j12 = i10 - s11.f1399b;
                    if (j12 > j11) {
                        s11.f1400c = i10 - ((int) j11);
                        break;
                    }
                    c0714e.f1441a = s11.b();
                    T.b(s11);
                    j11 -= j12;
                }
                k(null);
                this.f1446d = j10;
                this.f1447e = null;
                this.f1448f = -1;
                this.f1449g = -1;
            } else if (j10 > jW0) {
                long j13 = j10 - jW0;
                boolean z10 = true;
                while (j13 > 0) {
                    S sO1 = c0714e.o1(1);
                    int iMin = (int) Math.min(j13, 8192 - sO1.f1400c);
                    sO1.f1400c += iMin;
                    j13 -= (long) iMin;
                    if (z10) {
                        k(sO1);
                        this.f1446d = jW0;
                        this.f1447e = sO1.f1398a;
                        int i11 = sO1.f1400c;
                        this.f1448f = i11 - iMin;
                        this.f1449g = i11;
                        z10 = false;
                    }
                }
            }
            c0714e.R0(j10);
            return jW0;
        }

        public final int j(long j10) {
            S sC;
            C0714e c0714e = this.f1443a;
            if (c0714e == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (j10 < -1 || j10 > c0714e.W0()) {
                throw new ArrayIndexOutOfBoundsException("offset=" + j10 + " > size=" + c0714e.W0());
            }
            if (j10 == -1 || j10 == c0714e.W0()) {
                k(null);
                this.f1446d = j10;
                this.f1447e = null;
                this.f1448f = -1;
                this.f1449g = -1;
                return -1;
            }
            long jW0 = c0714e.W0();
            S sB = c0714e.f1441a;
            long j11 = 0;
            if (b() != null) {
                long j12 = this.f1446d;
                int i10 = this.f1448f;
                S sB2 = b();
                kotlin.jvm.internal.q.d(sB2);
                long j13 = j12 - ((long) (i10 - sB2.f1399b));
                if (j13 > j10) {
                    sC = sB;
                    sB = b();
                    jW0 = j13;
                } else {
                    sC = b();
                    j11 = j13;
                }
            } else {
                sC = sB;
            }
            if (jW0 - j10 > j10 - j11) {
                while (true) {
                    kotlin.jvm.internal.q.d(sC);
                    int i11 = sC.f1400c;
                    int i12 = sC.f1399b;
                    if (j10 < ((long) (i11 - i12)) + j11) {
                        break;
                    }
                    j11 += (long) (i11 - i12);
                    sC = sC.f1403f;
                }
            } else {
                while (jW0 > j10) {
                    kotlin.jvm.internal.q.d(sB);
                    sB = sB.f1404g;
                    kotlin.jvm.internal.q.d(sB);
                    jW0 -= (long) (sB.f1400c - sB.f1399b);
                }
                j11 = jW0;
                sC = sB;
            }
            if (this.f1444b) {
                kotlin.jvm.internal.q.d(sC);
                if (sC.f1401d) {
                    S sF = sC.f();
                    if (c0714e.f1441a == sC) {
                        c0714e.f1441a = sF;
                    }
                    sC = sC.c(sF);
                    S s10 = sC.f1404g;
                    kotlin.jvm.internal.q.d(s10);
                    s10.b();
                }
            }
            k(sC);
            this.f1446d = j10;
            kotlin.jvm.internal.q.d(sC);
            this.f1447e = sC.f1398a;
            int i13 = sC.f1399b + ((int) (j10 - j11));
            this.f1448f = i13;
            int i14 = sC.f1400c;
            this.f1449g = i14;
            return i14 - i13;
        }

        public final void k(S s10) {
            this.f1445c = s10;
        }
    }

    /* JADX INFO: renamed from: Cc.e$c */
    public static final class c extends OutputStream {
        c() {
        }

        public String toString() {
            return C0714e.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i10) {
            C0714e.this.G0(i10);
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int i10, int i11) {
            kotlin.jvm.internal.q.g(data, "data");
            C0714e.this.n(data, i10, i11);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }
    }

    public static /* synthetic */ a N0(C0714e c0714e, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = AbstractC0711b.d();
        }
        return c0714e.B0(aVar);
    }

    public C0714e A1(String string, int i10, int i11, Charset charset) {
        kotlin.jvm.internal.q.g(string, "string");
        kotlin.jvm.internal.q.g(charset, "charset");
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
        }
        if (i11 > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + string.length()).toString());
        }
        if (kotlin.jvm.internal.q.b(charset, C0867d.f6524b)) {
            return S(string, i10, i11);
        }
        String strSubstring = string.substring(i10, i11);
        kotlin.jvm.internal.q.f(strSubstring, "substring(...)");
        byte[] bytes = strSubstring.getBytes(charset);
        kotlin.jvm.internal.q.f(bytes, "getBytes(...)");
        return n(bytes, 0, bytes.length);
    }

    public final a B0(a unsafeCursor) {
        kotlin.jvm.internal.q.g(unsafeCursor, "unsafeCursor");
        return Dc.a.a(this, unsafeCursor);
    }

    public C0714e B1(String string, Charset charset) {
        kotlin.jvm.internal.q.g(string, "string");
        kotlin.jvm.internal.q.g(charset, "charset");
        return A1(string, 0, string.length(), charset);
    }

    @Override // Cc.InterfaceC0715f
    /* JADX INFO: renamed from: C1, reason: merged with bridge method [inline-methods] */
    public C0714e N(String string) {
        kotlin.jvm.internal.q.g(string, "string");
        return S(string, 0, string.length());
    }

    @Override // Cc.InterfaceC0716g
    public byte[] D0() {
        return c0(W0());
    }

    @Override // Cc.InterfaceC0715f
    /* JADX INFO: renamed from: D1, reason: merged with bridge method [inline-methods] */
    public C0714e S(String string, int i10, int i11) {
        char cCharAt;
        kotlin.jvm.internal.q.g(string, "string");
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
        }
        if (i11 > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + string.length()).toString());
        }
        while (i10 < i11) {
            char cCharAt2 = string.charAt(i10);
            if (cCharAt2 < 128) {
                S sO1 = o1(1);
                byte[] bArr = sO1.f1398a;
                int i12 = sO1.f1400c - i10;
                int iMin = Math.min(i11, 8192 - i12);
                int i13 = i10 + 1;
                bArr[i10 + i12] = (byte) cCharAt2;
                while (true) {
                    i10 = i13;
                    if (i10 >= iMin || (cCharAt = string.charAt(i10)) >= 128) {
                        break;
                    }
                    i13 = i10 + 1;
                    bArr[i10 + i12] = (byte) cCharAt;
                }
                int i14 = sO1.f1400c;
                int i15 = (i12 + i10) - i14;
                sO1.f1400c = i14 + i15;
                R0(W0() + ((long) i15));
            } else {
                if (cCharAt2 < 2048) {
                    S sO2 = o1(2);
                    byte[] bArr2 = sO2.f1398a;
                    int i16 = sO2.f1400c;
                    bArr2[i16] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i16 + 1] = (byte) ((cCharAt2 & '?') | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                    sO2.f1400c = i16 + 2;
                    R0(W0() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    S sO3 = o1(3);
                    byte[] bArr3 = sO3.f1398a;
                    int i17 = sO3.f1400c;
                    bArr3[i17] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i17 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                    bArr3[i17 + 2] = (byte) ((cCharAt2 & '?') | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                    sO3.f1400c = i17 + 3;
                    R0(W0() + 3);
                } else {
                    int i18 = i10 + 1;
                    char cCharAt3 = i18 < i11 ? string.charAt(i18) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        G0(63);
                        i10 = i18;
                    } else {
                        int i19 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        S sO4 = o1(4);
                        byte[] bArr4 = sO4.f1398a;
                        int i20 = sO4.f1400c;
                        bArr4[i20] = (byte) ((i19 >> 18) | 240);
                        bArr4[i20 + 1] = (byte) (((i19 >> 12) & 63) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                        bArr4[i20 + 2] = (byte) (((i19 >> 6) & 63) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                        bArr4[i20 + 3] = (byte) ((i19 & 63) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                        sO4.f1400c = i20 + 4;
                        R0(W0() + 4);
                        i10 += 2;
                    }
                }
                i10++;
            }
        }
        return this;
    }

    public C0714e E1(int i10) {
        if (i10 < 128) {
            G0(i10);
            return this;
        }
        if (i10 < 2048) {
            S sO1 = o1(2);
            byte[] bArr = sO1.f1398a;
            int i11 = sO1.f1400c;
            bArr[i11] = (byte) ((i10 >> 6) | 192);
            bArr[i11 + 1] = (byte) ((i10 & 63) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            sO1.f1400c = i11 + 2;
            R0(W0() + 2);
            return this;
        }
        if (55296 <= i10 && i10 < 57344) {
            G0(63);
            return this;
        }
        if (i10 < 65536) {
            S sO2 = o1(3);
            byte[] bArr2 = sO2.f1398a;
            int i12 = sO2.f1400c;
            bArr2[i12] = (byte) ((i10 >> 12) | 224);
            bArr2[i12 + 1] = (byte) (((i10 >> 6) & 63) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            bArr2[i12 + 2] = (byte) ((i10 & 63) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            sO2.f1400c = i12 + 3;
            R0(W0() + 3);
            return this;
        }
        if (i10 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + AbstractC0711b.l(i10));
        }
        S sO3 = o1(4);
        byte[] bArr3 = sO3.f1398a;
        int i13 = sO3.f1400c;
        bArr3[i13] = (byte) ((i10 >> 18) | 240);
        bArr3[i13 + 1] = (byte) (((i10 >> 12) & 63) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
        bArr3[i13 + 2] = (byte) (((i10 >> 6) & 63) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
        bArr3[i13 + 3] = (byte) ((i10 & 63) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
        sO3.f1400c = i13 + 4;
        R0(W0() + 4);
        return this;
    }

    @Override // Cc.InterfaceC0716g
    public boolean F0() {
        return this.f1442b == 0;
    }

    @Override // Cc.InterfaceC0716g
    public String G(long j10) throws EOFException {
        if (j10 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j10).toString());
        }
        long j11 = j10 != Long.MAX_VALUE ? j10 + 1 : Long.MAX_VALUE;
        long jB0 = b0((byte) 10, 0L, j11);
        if (jB0 != -1) {
            return Dc.a.d(this, jB0);
        }
        if (j11 < W0() && X(j11 - 1) == 13 && X(j11) == 10) {
            return Dc.a.d(this, j11);
        }
        C0714e c0714e = new C0714e();
        o(c0714e, 0L, Math.min(32, W0()));
        throw new EOFException("\\n not found: limit=" + Math.min(W0(), j10) + " content=" + c0714e.U0().p() + (char) 8230);
    }

    @Override // Cc.InterfaceC0716g
    public long I0() throws EOFException {
        long j10;
        byte b10;
        long j11 = 0;
        if (W0() == 0) {
            throw new EOFException();
        }
        int i10 = 0;
        boolean z10 = false;
        long j12 = 0;
        long j13 = -7;
        boolean z11 = false;
        loop0: while (true) {
            S s10 = this.f1441a;
            kotlin.jvm.internal.q.d(s10);
            byte[] bArr = s10.f1398a;
            int i11 = s10.f1399b;
            int i12 = s10.f1400c;
            while (true) {
                if (i11 >= i12) {
                    j10 = j11;
                    break;
                }
                b10 = bArr[i11];
                if (b10 >= 48 && b10 <= 57) {
                    int i13 = 48 - b10;
                    if (j12 < -922337203685477580L) {
                        break loop0;
                    }
                    j10 = j11;
                    if (j12 == -922337203685477580L && i13 < j13) {
                        break loop0;
                    }
                    j12 = (j12 * 10) + ((long) i13);
                } else {
                    j10 = j11;
                    if (b10 != 45 || i10 != 0) {
                        z11 = true;
                        break;
                    }
                    j13--;
                    z10 = true;
                }
                i11++;
                i10++;
                j11 = j10;
            }
            if (i11 == i12) {
                this.f1441a = s10.b();
                T.b(s10);
            } else {
                s10.f1399b = i11;
            }
            if (z11 || this.f1441a == null) {
                R0(W0() - ((long) i10));
                if (i10 >= (z10 ? 2 : 1)) {
                    return z10 ? j12 : -j12;
                }
                if (W0() == j10) {
                    throw new EOFException();
                }
                throw new NumberFormatException((z10 ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + AbstractC0711b.k(X(j10)));
            }
            j11 = j10;
        }
        C0714e c0714eG0 = new C0714e().m0(j12).G0(b10);
        if (!z10) {
            c0714eG0.readByte();
        }
        throw new NumberFormatException("Number too large: " + c0714eG0.c1());
    }

    @Override // Cc.V
    public void J0(C0714e source, long j10) {
        S s10;
        kotlin.jvm.internal.q.g(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        AbstractC0711b.b(source.W0(), 0L, j10);
        while (j10 > 0) {
            S s11 = source.f1441a;
            kotlin.jvm.internal.q.d(s11);
            int i10 = s11.f1400c;
            S s12 = source.f1441a;
            kotlin.jvm.internal.q.d(s12);
            if (j10 < i10 - s12.f1399b) {
                S s13 = this.f1441a;
                if (s13 != null) {
                    kotlin.jvm.internal.q.d(s13);
                    s10 = s13.f1404g;
                } else {
                    s10 = null;
                }
                if (s10 != null && s10.f1402e) {
                    if ((((long) s10.f1400c) + j10) - ((long) (s10.f1401d ? 0 : s10.f1399b)) <= 8192) {
                        S s14 = source.f1441a;
                        kotlin.jvm.internal.q.d(s14);
                        s14.g(s10, (int) j10);
                        source.R0(source.W0() - j10);
                        R0(W0() + j10);
                        return;
                    }
                }
                S s15 = source.f1441a;
                kotlin.jvm.internal.q.d(s15);
                source.f1441a = s15.e((int) j10);
            }
            S s16 = source.f1441a;
            kotlin.jvm.internal.q.d(s16);
            long j11 = s16.f1400c - s16.f1399b;
            source.f1441a = s16.b();
            S s17 = this.f1441a;
            if (s17 == null) {
                this.f1441a = s16;
                s16.f1404g = s16;
                s16.f1403f = s16;
            } else {
                kotlin.jvm.internal.q.d(s17);
                S s18 = s17.f1404g;
                kotlin.jvm.internal.q.d(s18);
                s18.c(s16).a();
            }
            source.R0(source.W0() - j11);
            R0(W0() + j11);
            j10 -= j11;
        }
    }

    public String O0(long j10, Charset charset) throws EOFException {
        kotlin.jvm.internal.q.g(charset, "charset");
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (this.f1442b < j10) {
            throw new EOFException();
        }
        if (j10 == 0) {
            return "";
        }
        S s10 = this.f1441a;
        kotlin.jvm.internal.q.d(s10);
        int i10 = s10.f1399b;
        if (((long) i10) + j10 > s10.f1400c) {
            return new String(c0(j10), charset);
        }
        int i11 = (int) j10;
        String str = new String(s10.f1398a, i10, i11, charset);
        int i12 = s10.f1399b + i11;
        s10.f1399b = i12;
        this.f1442b -= j10;
        if (i12 == s10.f1400c) {
            this.f1441a = s10.b();
            T.b(s10);
        }
        return str;
    }

    @Override // Cc.InterfaceC0716g
    public String Q0(Charset charset) {
        kotlin.jvm.internal.q.g(charset, "charset");
        return O0(this.f1442b, charset);
    }

    public final void R0(long j10) {
        this.f1442b = j10;
    }

    @Override // Cc.InterfaceC0716g
    public boolean T(long j10) {
        return this.f1442b >= j10;
    }

    @Override // Cc.InterfaceC0716g
    public long U(C0717h bytes) {
        kotlin.jvm.internal.q.g(bytes, "bytes");
        return d0(bytes, 0L);
    }

    @Override // Cc.InterfaceC0716g
    public C0717h U0() {
        return v0(W0());
    }

    @Override // Cc.InterfaceC0716g
    public long W(V sink) {
        kotlin.jvm.internal.q.g(sink, "sink");
        long jW0 = W0();
        if (jW0 > 0) {
            sink.J0(this, jW0);
        }
        return jW0;
    }

    public final long W0() {
        return this.f1442b;
    }

    public final byte X(long j10) {
        AbstractC0711b.b(W0(), j10, 1L);
        S s10 = this.f1441a;
        if (s10 == null) {
            kotlin.jvm.internal.q.d(null);
            throw null;
        }
        if (W0() - j10 < j10) {
            long jW0 = W0();
            while (jW0 > j10) {
                s10 = s10.f1404g;
                kotlin.jvm.internal.q.d(s10);
                jW0 -= (long) (s10.f1400c - s10.f1399b);
            }
            kotlin.jvm.internal.q.d(s10);
            return s10.f1398a[(int) ((((long) s10.f1399b) + j10) - jW0)];
        }
        long j11 = 0;
        while (true) {
            long j12 = ((long) (s10.f1400c - s10.f1399b)) + j11;
            if (j12 > j10) {
                kotlin.jvm.internal.q.d(s10);
                return s10.f1398a[(int) ((((long) s10.f1399b) + j10) - j11)];
            }
            s10 = s10.f1403f;
            kotlin.jvm.internal.q.d(s10);
            j11 = j12;
        }
    }

    @Override // Cc.InterfaceC0716g
    public String Z() {
        return G(Long.MAX_VALUE);
    }

    public final void a() throws EOFException {
        skip(W0());
    }

    @Override // Cc.InterfaceC0716g
    public int a1() {
        return AbstractC0711b.h(readInt());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0714e clone() {
        return k();
    }

    public long b0(byte b10, long j10, long j11) {
        S s10;
        int i10;
        long jW0 = 0;
        if (0 > j10 || j10 > j11) {
            throw new IllegalArgumentException(("size=" + W0() + " fromIndex=" + j10 + " toIndex=" + j11).toString());
        }
        if (j11 > W0()) {
            j11 = W0();
        }
        if (j10 == j11 || (s10 = this.f1441a) == null) {
            return -1L;
        }
        if (W0() - j10 < j10) {
            jW0 = W0();
            while (jW0 > j10) {
                s10 = s10.f1404g;
                kotlin.jvm.internal.q.d(s10);
                jW0 -= (long) (s10.f1400c - s10.f1399b);
            }
            while (jW0 < j11) {
                byte[] bArr = s10.f1398a;
                int iMin = (int) Math.min(s10.f1400c, (((long) s10.f1399b) + j11) - jW0);
                i10 = (int) ((((long) s10.f1399b) + j10) - jW0);
                while (i10 < iMin) {
                    if (bArr[i10] != b10) {
                        i10++;
                    }
                }
                jW0 += (long) (s10.f1400c - s10.f1399b);
                s10 = s10.f1403f;
                kotlin.jvm.internal.q.d(s10);
                j10 = jW0;
            }
            return -1L;
        }
        while (true) {
            long j12 = ((long) (s10.f1400c - s10.f1399b)) + jW0;
            if (j12 > j10) {
                break;
            }
            s10 = s10.f1403f;
            kotlin.jvm.internal.q.d(s10);
            jW0 = j12;
        }
        while (jW0 < j11) {
            byte[] bArr2 = s10.f1398a;
            int iMin2 = (int) Math.min(s10.f1400c, (((long) s10.f1399b) + j11) - jW0);
            i10 = (int) ((((long) s10.f1399b) + j10) - jW0);
            while (i10 < iMin2) {
                if (bArr2[i10] != b10) {
                    i10++;
                }
            }
            jW0 += (long) (s10.f1400c - s10.f1399b);
            s10 = s10.f1403f;
            kotlin.jvm.internal.q.d(s10);
            j10 = jW0;
        }
        return -1L;
        return ((long) (i10 - s10.f1399b)) + jW0;
    }

    @Override // Cc.InterfaceC0716g
    public byte[] c0(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (W0() < j10) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j10];
        readFully(bArr);
        return bArr;
    }

    @Override // Cc.InterfaceC0716g
    public String c1() {
        return O0(this.f1442b, C0867d.f6524b);
    }

    public long d0(C0717h bytes, long j10) {
        int i10;
        long j11 = j10;
        kotlin.jvm.internal.q.g(bytes, "bytes");
        if (bytes.H() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long jW0 = 0;
        if (j11 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j11).toString());
        }
        S s10 = this.f1441a;
        if (s10 == null) {
            return -1L;
        }
        if (W0() - j11 >= j11) {
            while (true) {
                long j12 = ((long) (s10.f1400c - s10.f1399b)) + jW0;
                if (j12 > j11) {
                    break;
                }
                s10 = s10.f1403f;
                kotlin.jvm.internal.q.d(s10);
                jW0 = j12;
            }
            byte[] bArrT = bytes.t();
            byte b10 = bArrT[0];
            int iH = bytes.H();
            long jW1 = (W0() - ((long) iH)) + 1;
            while (jW0 < jW1) {
                byte[] bArr = s10.f1398a;
                int iMin = (int) Math.min(s10.f1400c, (((long) s10.f1399b) + jW1) - jW0);
                i10 = (int) ((((long) s10.f1399b) + j11) - jW0);
                while (i10 < iMin) {
                    if (bArr[i10] == b10 && Dc.a.c(s10, i10 + 1, bArrT, 1, iH)) {
                    }
                    i10++;
                }
                jW0 += (long) (s10.f1400c - s10.f1399b);
                s10 = s10.f1403f;
                kotlin.jvm.internal.q.d(s10);
                j11 = jW0;
            }
            return -1L;
        }
        jW0 = W0();
        while (jW0 > j11) {
            s10 = s10.f1404g;
            kotlin.jvm.internal.q.d(s10);
            jW0 -= (long) (s10.f1400c - s10.f1399b);
        }
        byte[] bArrT2 = bytes.t();
        byte b11 = bArrT2[0];
        int iH2 = bytes.H();
        long jW2 = (W0() - ((long) iH2)) + 1;
        while (jW0 < jW2) {
            byte[] bArr2 = s10.f1398a;
            long j13 = jW2;
            int iMin2 = (int) Math.min(s10.f1400c, (((long) s10.f1399b) + jW2) - jW0);
            i10 = (int) ((((long) s10.f1399b) + j11) - jW0);
            while (i10 < iMin2) {
                if (bArr2[i10] != b11 || !Dc.a.c(s10, i10 + 1, bArrT2, 1, iH2)) {
                    i10++;
                }
            }
            jW0 += (long) (s10.f1400c - s10.f1399b);
            s10 = s10.f1403f;
            kotlin.jvm.internal.q.d(s10);
            j11 = jW0;
            jW2 = j13;
        }
        return -1L;
        return ((long) (i10 - s10.f1399b)) + jW0;
    }

    @Override // Cc.InterfaceC0716g
    public long d1(C0717h targetBytes) {
        kotlin.jvm.internal.q.g(targetBytes, "targetBytes");
        return i0(targetBytes, 0L);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0714e)) {
            return false;
        }
        C0714e c0714e = (C0714e) obj;
        if (W0() != c0714e.W0()) {
            return false;
        }
        if (W0() == 0) {
            return true;
        }
        S s10 = this.f1441a;
        kotlin.jvm.internal.q.d(s10);
        S s11 = c0714e.f1441a;
        kotlin.jvm.internal.q.d(s11);
        int i10 = s10.f1399b;
        int i11 = s11.f1399b;
        long j10 = 0;
        while (j10 < W0()) {
            long jMin = Math.min(s10.f1400c - i10, s11.f1400c - i11);
            long j11 = 0;
            while (j11 < jMin) {
                int i12 = i10 + 1;
                int i13 = i11 + 1;
                if (s10.f1398a[i10] != s11.f1398a[i11]) {
                    return false;
                }
                j11++;
                i10 = i12;
                i11 = i13;
            }
            if (i10 == s10.f1400c) {
                s10 = s10.f1403f;
                kotlin.jvm.internal.q.d(s10);
                i10 = s10.f1399b;
            }
            if (i11 == s11.f1400c) {
                s11 = s11.f1403f;
                kotlin.jvm.internal.q.d(s11);
                i11 = s11.f1399b;
            }
            j10 += jMin;
        }
        return true;
    }

    @Override // Cc.InterfaceC0716g
    public short g0() {
        return AbstractC0711b.j(readShort());
    }

    public final C0717h g1() {
        if (W0() <= 2147483647L) {
            return i1((int) W0());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + W0()).toString());
    }

    @Override // Cc.InterfaceC0716g
    public long h0() {
        return AbstractC0711b.i(readLong());
    }

    public int hashCode() {
        S s10 = this.f1441a;
        if (s10 == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = s10.f1400c;
            for (int i12 = s10.f1399b; i12 < i11; i12++) {
                i10 = (i10 * 31) + s10.f1398a[i12];
            }
            s10 = s10.f1403f;
            kotlin.jvm.internal.q.d(s10);
        } while (s10 != this.f1441a);
        return i10;
    }

    public long i0(C0717h targetBytes, long j10) {
        int i10;
        int i11;
        kotlin.jvm.internal.q.g(targetBytes, "targetBytes");
        long jW0 = 0;
        if (j10 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j10).toString());
        }
        S s10 = this.f1441a;
        if (s10 == null) {
            return -1L;
        }
        if (W0() - j10 < j10) {
            jW0 = W0();
            while (jW0 > j10) {
                s10 = s10.f1404g;
                kotlin.jvm.internal.q.d(s10);
                jW0 -= (long) (s10.f1400c - s10.f1399b);
            }
            if (targetBytes.H() == 2) {
                byte bI = targetBytes.i(0);
                byte bI2 = targetBytes.i(1);
                while (jW0 < W0()) {
                    byte[] bArr = s10.f1398a;
                    i10 = (int) ((((long) s10.f1399b) + j10) - jW0);
                    int i12 = s10.f1400c;
                    while (true) {
                        if (i10 >= i12) {
                            jW0 += (long) (s10.f1400c - s10.f1399b);
                            s10 = s10.f1403f;
                            kotlin.jvm.internal.q.d(s10);
                            j10 = jW0;
                        } else {
                            byte b10 = bArr[i10];
                            if (b10 == bI || b10 == bI2) {
                                i11 = s10.f1399b;
                            } else {
                                i10++;
                            }
                        }
                    }
                }
            } else {
                byte[] bArrT = targetBytes.t();
                while (jW0 < W0()) {
                    byte[] bArr2 = s10.f1398a;
                    i10 = (int) ((((long) s10.f1399b) + j10) - jW0);
                    int i13 = s10.f1400c;
                    while (true) {
                        if (i10 < i13) {
                            byte b11 = bArr2[i10];
                            int length = bArrT.length;
                            int i14 = 0;
                            while (true) {
                                if (i14 >= length) {
                                    i10++;
                                } else if (b11 == bArrT[i14]) {
                                    i11 = s10.f1399b;
                                } else {
                                    i14++;
                                }
                            }
                        } else {
                            jW0 += (long) (s10.f1400c - s10.f1399b);
                            s10 = s10.f1403f;
                            kotlin.jvm.internal.q.d(s10);
                            j10 = jW0;
                        }
                    }
                }
            }
            return -1L;
        }
        while (true) {
            long j11 = ((long) (s10.f1400c - s10.f1399b)) + jW0;
            if (j11 > j10) {
                break;
            }
            s10 = s10.f1403f;
            kotlin.jvm.internal.q.d(s10);
            jW0 = j11;
        }
        if (targetBytes.H() == 2) {
            byte bI3 = targetBytes.i(0);
            byte bI4 = targetBytes.i(1);
            while (jW0 < W0()) {
                byte[] bArr3 = s10.f1398a;
                i10 = (int) ((((long) s10.f1399b) + j10) - jW0);
                int i15 = s10.f1400c;
                while (true) {
                    if (i10 >= i15) {
                        jW0 += (long) (s10.f1400c - s10.f1399b);
                        s10 = s10.f1403f;
                        kotlin.jvm.internal.q.d(s10);
                        j10 = jW0;
                    } else {
                        byte b12 = bArr3[i10];
                        if (b12 == bI3 || b12 == bI4) {
                            i11 = s10.f1399b;
                        } else {
                            i10++;
                        }
                    }
                }
            }
        } else {
            byte[] bArrT2 = targetBytes.t();
            while (jW0 < W0()) {
                byte[] bArr4 = s10.f1398a;
                i10 = (int) ((((long) s10.f1399b) + j10) - jW0);
                int i16 = s10.f1400c;
                while (true) {
                    if (i10 < i16) {
                        byte b13 = bArr4[i10];
                        int length2 = bArrT2.length;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= length2) {
                                i10++;
                            } else if (b13 == bArrT2[i17]) {
                                i11 = s10.f1399b;
                            } else {
                                i17++;
                            }
                        }
                    } else {
                        jW0 += (long) (s10.f1400c - s10.f1399b);
                        s10 = s10.f1403f;
                        kotlin.jvm.internal.q.d(s10);
                        j10 = jW0;
                    }
                }
            }
        }
        return -1L;
        return ((long) (i10 - i11)) + jW0;
    }

    public final C0717h i1(int i10) {
        if (i10 == 0) {
            return C0717h.f1453e;
        }
        AbstractC0711b.b(W0(), 0L, i10);
        S s10 = this.f1441a;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            kotlin.jvm.internal.q.d(s10);
            int i14 = s10.f1400c;
            int i15 = s10.f1399b;
            if (i14 == i15) {
                throw new AssertionError("s.limit == s.pos");
            }
            i12 += i14 - i15;
            i13++;
            s10 = s10.f1403f;
        }
        byte[][] bArr = new byte[i13][];
        int[] iArr = new int[i13 * 2];
        S s11 = this.f1441a;
        int i16 = 0;
        while (i11 < i10) {
            kotlin.jvm.internal.q.d(s11);
            bArr[i16] = s11.f1398a;
            i11 += s11.f1400c - s11.f1399b;
            iArr[i16] = Math.min(i11, i10);
            iArr[i16 + i13] = s11.f1399b;
            s11.f1401d = true;
            i16++;
            s11 = s11.f1403f;
        }
        return new U(bArr, iArr);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final long j() {
        long jW0 = W0();
        if (jW0 == 0) {
            return 0L;
        }
        S s10 = this.f1441a;
        kotlin.jvm.internal.q.d(s10);
        S s11 = s10.f1404g;
        kotlin.jvm.internal.q.d(s11);
        int i10 = s11.f1400c;
        return (i10 >= 8192 || !s11.f1402e) ? jW0 : jW0 - ((long) (i10 - s11.f1399b));
    }

    public boolean j0(long j10, C0717h bytes) {
        kotlin.jvm.internal.q.g(bytes, "bytes");
        return q0(j10, bytes, 0, bytes.H());
    }

    public final C0714e k() {
        C0714e c0714e = new C0714e();
        if (W0() == 0) {
            return c0714e;
        }
        S s10 = this.f1441a;
        kotlin.jvm.internal.q.d(s10);
        S sD = s10.d();
        c0714e.f1441a = sD;
        sD.f1404g = sD;
        sD.f1403f = sD;
        for (S s11 = s10.f1403f; s11 != s10; s11 = s11.f1403f) {
            S s12 = sD.f1404g;
            kotlin.jvm.internal.q.d(s12);
            kotlin.jvm.internal.q.d(s11);
            s12.c(s11.d());
        }
        c0714e.R0(W0());
        return c0714e;
    }

    @Override // Cc.InterfaceC0715f
    public OutputStream k1() {
        return new c();
    }

    @Override // Cc.InterfaceC0716g
    public void l0(long j10) throws EOFException {
        if (this.f1442b < j10) {
            throw new EOFException();
        }
    }

    @Override // Cc.InterfaceC0716g
    public long l1() throws EOFException {
        int i10;
        if (W0() == 0) {
            throw new EOFException();
        }
        int i11 = 0;
        boolean z10 = false;
        long j10 = 0;
        do {
            S s10 = this.f1441a;
            kotlin.jvm.internal.q.d(s10);
            byte[] bArr = s10.f1398a;
            int i12 = s10.f1399b;
            int i13 = s10.f1400c;
            while (i12 < i13) {
                byte b10 = bArr[i12];
                if (b10 >= 48 && b10 <= 57) {
                    i10 = b10 - 48;
                } else if (b10 >= 97 && b10 <= 102) {
                    i10 = b10 - 87;
                } else {
                    if (b10 < 65 || b10 > 70) {
                        if (i11 != 0) {
                            z10 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + AbstractC0711b.k(b10));
                    }
                    i10 = b10 - 55;
                }
                if (((-1152921504606846976L) & j10) != 0) {
                    throw new NumberFormatException("Number too large: " + new C0714e().T0(j10).G0(b10).c1());
                }
                j10 = (j10 << 4) | ((long) i10);
                i12++;
                i11++;
            }
            if (i12 == i13) {
                this.f1441a = s10.b();
                T.b(s10);
            } else {
                s10.f1399b = i12;
            }
            if (z10) {
                break;
            }
        } while (this.f1441a != null);
        R0(W0() - ((long) i11));
        return j10;
    }

    @Override // Cc.InterfaceC0716g
    public InputStream m1() {
        return new b();
    }

    public final C0714e o(C0714e out, long j10, long j11) {
        kotlin.jvm.internal.q.g(out, "out");
        long j12 = j10;
        AbstractC0711b.b(W0(), j12, j11);
        if (j11 != 0) {
            out.R0(out.W0() + j11);
            S s10 = this.f1441a;
            while (true) {
                kotlin.jvm.internal.q.d(s10);
                int i10 = s10.f1400c;
                int i11 = s10.f1399b;
                if (j12 < i10 - i11) {
                    break;
                }
                j12 -= (long) (i10 - i11);
                s10 = s10.f1403f;
            }
            S s11 = s10;
            long j13 = j11;
            while (j13 > 0) {
                kotlin.jvm.internal.q.d(s11);
                S sD = s11.d();
                int i12 = sD.f1399b + ((int) j12);
                sD.f1399b = i12;
                sD.f1400c = Math.min(i12 + ((int) j13), sD.f1400c);
                S s12 = out.f1441a;
                if (s12 == null) {
                    sD.f1404g = sD;
                    sD.f1403f = sD;
                    out.f1441a = sD;
                } else {
                    kotlin.jvm.internal.q.d(s12);
                    S s13 = s12.f1404g;
                    kotlin.jvm.internal.q.d(s13);
                    s13.c(sD);
                }
                j13 -= (long) (sD.f1400c - sD.f1399b);
                s11 = s11.f1403f;
                j12 = 0;
            }
        }
        return this;
    }

    @Override // Cc.InterfaceC0716g
    public int o0(K options) throws EOFException {
        kotlin.jvm.internal.q.g(options, "options");
        int iF = Dc.a.f(this, options, false, 2, null);
        if (iF == -1) {
            return -1;
        }
        skip(options.f()[iF].H());
        return iF;
    }

    public final S o1(int i10) {
        if (i10 < 1 || i10 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        S s10 = this.f1441a;
        if (s10 != null) {
            kotlin.jvm.internal.q.d(s10);
            S s11 = s10.f1404g;
            kotlin.jvm.internal.q.d(s11);
            return (s11.f1400c + i10 > 8192 || !s11.f1402e) ? s11.c(T.c()) : s11;
        }
        S sC = T.c();
        this.f1441a = sC;
        sC.f1404g = sC;
        sC.f1403f = sC;
        return sC;
    }

    @Override // Cc.InterfaceC0715f
    /* JADX INFO: renamed from: p1, reason: merged with bridge method [inline-methods] */
    public C0714e H(C0717h byteString) {
        kotlin.jvm.internal.q.g(byteString, "byteString");
        byteString.O(this, 0, byteString.H());
        return this;
    }

    @Override // Cc.InterfaceC0716g
    public InterfaceC0716g peek() {
        return H.d(new O(this));
    }

    public boolean q0(long j10, C0717h bytes, int i10, int i11) {
        kotlin.jvm.internal.q.g(bytes, "bytes");
        if (j10 < 0 || i10 < 0 || i11 < 0 || W0() - j10 < i11 || bytes.H() - i10 < i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (X(((long) i12) + j10) != bytes.i(i10 + i12)) {
                return false;
            }
        }
        return true;
    }

    @Override // Cc.InterfaceC0715f
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] */
    public C0714e e0(byte[] source) {
        kotlin.jvm.internal.q.g(source, "source");
        return n(source, 0, source.length);
    }

    @Override // Cc.InterfaceC0715f
    /* JADX INFO: renamed from: r1, reason: merged with bridge method [inline-methods] */
    public C0714e n(byte[] source, int i10, int i11) {
        kotlin.jvm.internal.q.g(source, "source");
        long j10 = i11;
        AbstractC0711b.b(source.length, i10, j10);
        int i12 = i11 + i10;
        while (i10 < i12) {
            S sO1 = o1(1);
            int iMin = Math.min(i12 - i10, 8192 - sO1.f1400c);
            int i13 = i10 + iMin;
            AbstractC2392i.e(source, sO1.f1398a, sO1.f1400c, i10, i13);
            sO1.f1400c += iMin;
            i10 = i13;
        }
        R0(W0() + j10);
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        kotlin.jvm.internal.q.g(sink, "sink");
        S s10 = this.f1441a;
        if (s10 == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), s10.f1400c - s10.f1399b);
        sink.put(s10.f1398a, s10.f1399b, iMin);
        int i10 = s10.f1399b + iMin;
        s10.f1399b = i10;
        this.f1442b -= (long) iMin;
        if (i10 == s10.f1400c) {
            this.f1441a = s10.b();
            T.b(s10);
        }
        return iMin;
    }

    @Override // Cc.InterfaceC0716g
    public byte readByte() throws EOFException {
        if (W0() == 0) {
            throw new EOFException();
        }
        S s10 = this.f1441a;
        kotlin.jvm.internal.q.d(s10);
        int i10 = s10.f1399b;
        int i11 = s10.f1400c;
        int i12 = i10 + 1;
        byte b10 = s10.f1398a[i10];
        R0(W0() - 1);
        if (i12 != i11) {
            s10.f1399b = i12;
            return b10;
        }
        this.f1441a = s10.b();
        T.b(s10);
        return b10;
    }

    @Override // Cc.InterfaceC0716g
    public void readFully(byte[] sink) throws EOFException {
        kotlin.jvm.internal.q.g(sink, "sink");
        int i10 = 0;
        while (i10 < sink.length) {
            int i11 = read(sink, i10, sink.length - i10);
            if (i11 == -1) {
                throw new EOFException();
            }
            i10 += i11;
        }
    }

    @Override // Cc.InterfaceC0716g
    public int readInt() throws EOFException {
        if (W0() < 4) {
            throw new EOFException();
        }
        S s10 = this.f1441a;
        kotlin.jvm.internal.q.d(s10);
        int i10 = s10.f1399b;
        int i11 = s10.f1400c;
        if (i11 - i10 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = s10.f1398a;
        int i12 = i10 + 3;
        int i13 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 2] & 255) << 8);
        int i14 = i10 + 4;
        int i15 = (bArr[i12] & 255) | i13;
        R0(W0() - 4);
        if (i14 != i11) {
            s10.f1399b = i14;
            return i15;
        }
        this.f1441a = s10.b();
        T.b(s10);
        return i15;
    }

    @Override // Cc.InterfaceC0716g
    public long readLong() throws EOFException {
        if (W0() < 8) {
            throw new EOFException();
        }
        S s10 = this.f1441a;
        kotlin.jvm.internal.q.d(s10);
        int i10 = s10.f1399b;
        int i11 = s10.f1400c;
        if (i11 - i10 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = s10.f1398a;
        int i12 = i10 + 7;
        long j10 = ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
        int i13 = i10 + 8;
        long j11 = j10 | (((long) bArr[i12]) & 255);
        R0(W0() - 8);
        if (i13 != i11) {
            s10.f1399b = i13;
            return j11;
        }
        this.f1441a = s10.b();
        T.b(s10);
        return j11;
    }

    @Override // Cc.InterfaceC0716g
    public short readShort() throws EOFException {
        if (W0() < 2) {
            throw new EOFException();
        }
        S s10 = this.f1441a;
        kotlin.jvm.internal.q.d(s10);
        int i10 = s10.f1399b;
        int i11 = s10.f1400c;
        if (i11 - i10 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = s10.f1398a;
        int i12 = i10 + 1;
        int i13 = (bArr[i10] & 255) << 8;
        int i14 = i10 + 2;
        int i15 = (bArr[i12] & 255) | i13;
        R0(W0() - 2);
        if (i14 == i11) {
            this.f1441a = s10.b();
            T.b(s10);
        } else {
            s10.f1399b = i14;
        }
        return (short) i15;
    }

    @Override // Cc.InterfaceC0716g
    public String s0(long j10) throws EOFException {
        return O0(j10, C0867d.f6524b);
    }

    @Override // Cc.InterfaceC0715f
    /* JADX INFO: renamed from: s1, reason: merged with bridge method [inline-methods] */
    public C0714e G0(int i10) {
        S sO1 = o1(1);
        byte[] bArr = sO1.f1398a;
        int i11 = sO1.f1400c;
        sO1.f1400c = i11 + 1;
        bArr[i11] = (byte) i10;
        R0(W0() + 1);
        return this;
    }

    @Override // Cc.InterfaceC0716g
    public void skip(long j10) throws EOFException {
        while (j10 > 0) {
            S s10 = this.f1441a;
            if (s10 == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j10, s10.f1400c - s10.f1399b);
            long j11 = iMin;
            R0(W0() - j11);
            j10 -= j11;
            int i10 = s10.f1399b + iMin;
            s10.f1399b = i10;
            if (i10 == s10.f1400c) {
                this.f1441a = s10.b();
                T.b(s10);
            }
        }
    }

    @Override // Cc.InterfaceC0716g
    public void t0(C0714e sink, long j10) throws EOFException {
        kotlin.jvm.internal.q.g(sink, "sink");
        if (W0() >= j10) {
            sink.J0(this, j10);
        } else {
            sink.J0(this, W0());
            throw new EOFException();
        }
    }

    @Override // Cc.InterfaceC0715f
    /* JADX INFO: renamed from: t1, reason: merged with bridge method [inline-methods] */
    public C0714e m0(long j10) {
        boolean z10;
        if (j10 == 0) {
            return G0(48);
        }
        int i10 = 1;
        if (j10 < 0) {
            j10 = -j10;
            if (j10 < 0) {
                return N("-9223372036854775808");
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (j10 < 100000000) {
            if (j10 < 10000) {
                if (j10 >= 100) {
                    i10 = j10 < 1000 ? 3 : 4;
                } else if (j10 >= 10) {
                    i10 = 2;
                }
            } else if (j10 < 1000000) {
                i10 = j10 < 100000 ? 5 : 6;
            } else {
                i10 = j10 < 10000000 ? 7 : 8;
            }
        } else if (j10 < 1000000000000L) {
            if (j10 < 10000000000L) {
                i10 = j10 < 1000000000 ? 9 : 10;
            } else {
                i10 = j10 < 100000000000L ? 11 : 12;
            }
        } else if (j10 < 1000000000000000L) {
            if (j10 < 10000000000000L) {
                i10 = 13;
            } else {
                i10 = j10 < 100000000000000L ? 14 : 15;
            }
        } else if (j10 < 100000000000000000L) {
            i10 = j10 < 10000000000000000L ? 16 : 17;
        } else {
            i10 = j10 < 1000000000000000000L ? 18 : 19;
        }
        if (z10) {
            i10++;
        }
        S sO1 = o1(i10);
        byte[] bArr = sO1.f1398a;
        int i11 = sO1.f1400c + i10;
        while (j10 != 0) {
            long j11 = 10;
            i11--;
            bArr[i11] = Dc.a.b()[(int) (j10 % j11)];
            j10 /= j11;
        }
        if (z10) {
            bArr[i11 - 1] = 45;
        }
        sO1.f1400c += i10;
        R0(W0() + ((long) i10));
        return this;
    }

    @Override // Cc.X
    public Y timeout() {
        return Y.f1414e;
    }

    public String toString() {
        return g1().toString();
    }

    @Override // Cc.InterfaceC0715f
    /* JADX INFO: renamed from: u1, reason: merged with bridge method [inline-methods] */
    public C0714e T0(long j10) {
        if (j10 == 0) {
            return G0(48);
        }
        long j11 = (j10 >>> 1) | j10;
        long j12 = j11 | (j11 >>> 2);
        long j13 = j12 | (j12 >>> 4);
        long j14 = j13 | (j13 >>> 8);
        long j15 = j14 | (j14 >>> 16);
        long j16 = j15 | (j15 >>> 32);
        long j17 = j16 - ((j16 >>> 1) & 6148914691236517205L);
        long j18 = ((j17 >>> 2) & 3689348814741910323L) + (j17 & 3689348814741910323L);
        long j19 = ((j18 >>> 4) + j18) & 1085102592571150095L;
        long j20 = j19 + (j19 >>> 8);
        long j21 = j20 + (j20 >>> 16);
        int i10 = (int) ((((j21 & 63) + ((j21 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        S sO1 = o1(i10);
        byte[] bArr = sO1.f1398a;
        int i11 = sO1.f1400c;
        for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
            bArr[i12] = Dc.a.b()[(int) (15 & j10)];
            j10 >>>= 4;
        }
        sO1.f1400c += i10;
        R0(W0() + ((long) i10));
        return this;
    }

    @Override // Cc.InterfaceC0716g
    public C0717h v0(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (W0() < j10) {
            throw new EOFException();
        }
        if (j10 < 4096) {
            return new C0717h(c0(j10));
        }
        C0717h c0717hI1 = i1((int) j10);
        skip(j10);
        return c0717hI1;
    }

    @Override // Cc.InterfaceC0715f
    /* JADX INFO: renamed from: v1, reason: merged with bridge method [inline-methods] */
    public C0714e z(int i10) {
        S sO1 = o1(4);
        byte[] bArr = sO1.f1398a;
        int i11 = sO1.f1400c;
        bArr[i11] = (byte) ((i10 >>> 24) & SetSpanOperation.SPAN_MAX_PRIORITY);
        bArr[i11 + 1] = (byte) ((i10 >>> 16) & SetSpanOperation.SPAN_MAX_PRIORITY);
        bArr[i11 + 2] = (byte) ((i10 >>> 8) & SetSpanOperation.SPAN_MAX_PRIORITY);
        bArr[i11 + 3] = (byte) (i10 & SetSpanOperation.SPAN_MAX_PRIORITY);
        sO1.f1400c = i11 + 4;
        R0(W0() + 4);
        return this;
    }

    @Override // Cc.InterfaceC0715f
    /* JADX INFO: renamed from: w1, reason: merged with bridge method [inline-methods] */
    public C0714e E0(int i10) {
        return z(AbstractC0711b.h(i10));
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        kotlin.jvm.internal.q.g(source, "source");
        int iRemaining = source.remaining();
        int i10 = iRemaining;
        while (i10 > 0) {
            S sO1 = o1(1);
            int iMin = Math.min(i10, 8192 - sO1.f1400c);
            source.get(sO1.f1398a, sO1.f1400c, iMin);
            i10 -= iMin;
            sO1.f1400c += iMin;
        }
        this.f1442b += (long) iRemaining;
        return iRemaining;
    }

    public C0714e x1(long j10) {
        S sO1 = o1(8);
        byte[] bArr = sO1.f1398a;
        int i10 = sO1.f1400c;
        bArr[i10] = (byte) ((j10 >>> 56) & 255);
        bArr[i10 + 1] = (byte) ((j10 >>> 48) & 255);
        bArr[i10 + 2] = (byte) ((j10 >>> 40) & 255);
        bArr[i10 + 3] = (byte) ((j10 >>> 32) & 255);
        bArr[i10 + 4] = (byte) ((j10 >>> 24) & 255);
        bArr[i10 + 5] = (byte) ((j10 >>> 16) & 255);
        bArr[i10 + 6] = (byte) ((j10 >>> 8) & 255);
        bArr[i10 + 7] = (byte) (j10 & 255);
        sO1.f1400c = i10 + 8;
        R0(W0() + 8);
        return this;
    }

    @Override // Cc.InterfaceC0715f
    /* JADX INFO: renamed from: y1, reason: merged with bridge method [inline-methods] */
    public C0714e B(long j10) {
        return x1(AbstractC0711b.i(j10));
    }

    @Override // Cc.InterfaceC0715f
    public long z0(X source) {
        kotlin.jvm.internal.q.g(source, "source");
        long j10 = 0;
        while (true) {
            long j11 = source.read(this, 8192L);
            if (j11 == -1) {
                return j10;
            }
            j10 += j11;
        }
    }

    @Override // Cc.InterfaceC0715f
    /* JADX INFO: renamed from: z1, reason: merged with bridge method [inline-methods] */
    public C0714e x0(int i10) {
        S sO1 = o1(2);
        byte[] bArr = sO1.f1398a;
        int i11 = sO1.f1400c;
        bArr[i11] = (byte) ((i10 >>> 8) & SetSpanOperation.SPAN_MAX_PRIORITY);
        bArr[i11 + 1] = (byte) (i10 & SetSpanOperation.SPAN_MAX_PRIORITY);
        sO1.f1400c = i11 + 2;
        R0(W0() + 2);
        return this;
    }

    /* JADX INFO: renamed from: Cc.e$b */
    public static final class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(C0714e.this.W0(), ViewDefaults.NUMBER_OF_LINES);
        }

        @Override // java.io.InputStream
        public int read() {
            if (C0714e.this.W0() > 0) {
                return C0714e.this.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return C0714e.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] sink, int i10, int i11) {
            kotlin.jvm.internal.q.g(sink, "sink");
            return C0714e.this.read(sink, i10, i11);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    public int read(byte[] sink, int i10, int i11) {
        kotlin.jvm.internal.q.g(sink, "sink");
        AbstractC0711b.b(sink.length, i10, i11);
        S s10 = this.f1441a;
        if (s10 == null) {
            return -1;
        }
        int iMin = Math.min(i11, s10.f1400c - s10.f1399b);
        byte[] bArr = s10.f1398a;
        int i12 = s10.f1399b;
        AbstractC2392i.e(bArr, sink, i10, i12, i12 + iMin);
        s10.f1399b += iMin;
        R0(W0() - ((long) iMin));
        if (s10.f1399b == s10.f1400c) {
            this.f1441a = s10.b();
            T.b(s10);
        }
        return iMin;
    }

    @Override // Cc.X
    public long read(C0714e sink, long j10) {
        kotlin.jvm.internal.q.g(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (W0() == 0) {
            return -1L;
        }
        if (j10 > W0()) {
            j10 = W0();
        }
        sink.J0(this, j10);
        return j10;
    }

    @Override // Cc.InterfaceC0715f
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public C0714e F() {
        return this;
    }

    @Override // Cc.X, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // Cc.InterfaceC0715f, Cc.V, java.io.Flushable
    public void flush() {
    }

    @Override // Cc.InterfaceC0716g
    public C0714e g() {
        return this;
    }

    @Override // Cc.InterfaceC0716g
    public C0714e t() {
        return this;
    }

    @Override // Cc.InterfaceC0715f
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public C0714e f() {
        return this;
    }
}
