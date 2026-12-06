package Ma;

import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: Ma.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0816d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f4896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f4897b;

    /* JADX INFO: renamed from: Ma.d$b */
    private static abstract class b extends AbstractC0816d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final byte[] f4898c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f4899d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f4900e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f4901f;

        b(int i10) {
            super();
            byte[] bArr = new byte[i10];
            this.f4898c = bArr;
            this.f4899d = bArr.length;
        }

        final void D(byte b10) {
            byte[] bArr = this.f4898c;
            int i10 = this.f4900e;
            this.f4900e = i10 + 1;
            bArr[i10] = b10;
            this.f4901f++;
        }

        final void E(int i10) {
            byte[] bArr = this.f4898c;
            int i11 = this.f4900e;
            int i12 = i11 + 1;
            this.f4900e = i12;
            bArr[i11] = (byte) (i10 & SetSpanOperation.SPAN_MAX_PRIORITY);
            int i13 = i11 + 2;
            this.f4900e = i13;
            bArr[i12] = (byte) ((i10 >> 8) & SetSpanOperation.SPAN_MAX_PRIORITY);
            int i14 = i11 + 3;
            this.f4900e = i14;
            bArr[i13] = (byte) ((i10 >> 16) & SetSpanOperation.SPAN_MAX_PRIORITY);
            this.f4900e = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & SetSpanOperation.SPAN_MAX_PRIORITY);
            this.f4901f += 4;
        }

        final void F(long j10) {
            byte[] bArr = this.f4898c;
            int i10 = this.f4900e;
            int i11 = i10 + 1;
            this.f4900e = i11;
            bArr[i10] = (byte) (j10 & 255);
            int i12 = i10 + 2;
            this.f4900e = i12;
            bArr[i11] = (byte) ((j10 >> 8) & 255);
            int i13 = i10 + 3;
            this.f4900e = i13;
            bArr[i12] = (byte) ((j10 >> 16) & 255);
            int i14 = i10 + 4;
            this.f4900e = i14;
            bArr[i13] = (byte) (255 & (j10 >> 24));
            int i15 = i10 + 5;
            this.f4900e = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & SetSpanOperation.SPAN_MAX_PRIORITY);
            int i16 = i10 + 6;
            this.f4900e = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & SetSpanOperation.SPAN_MAX_PRIORITY);
            int i17 = i10 + 7;
            this.f4900e = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & SetSpanOperation.SPAN_MAX_PRIORITY);
            this.f4900e = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & SetSpanOperation.SPAN_MAX_PRIORITY);
            this.f4901f += 8;
        }

        final void G(int i10) {
            while ((i10 & (-128)) != 0) {
                byte[] bArr = this.f4898c;
                int i11 = this.f4900e;
                this.f4900e = i11 + 1;
                bArr[i11] = (byte) ((i10 & 127) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                this.f4901f++;
                i10 >>>= 7;
            }
            byte[] bArr2 = this.f4898c;
            int i12 = this.f4900e;
            this.f4900e = i12 + 1;
            bArr2[i12] = (byte) i10;
            this.f4901f++;
        }

        final void H(long j10) {
            while (((-128) & j10) != 0) {
                byte[] bArr = this.f4898c;
                int i10 = this.f4900e;
                this.f4900e = i10 + 1;
                bArr[i10] = (byte) ((((int) j10) & 127) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                this.f4901f++;
                j10 >>>= 7;
            }
            byte[] bArr2 = this.f4898c;
            int i11 = this.f4900e;
            this.f4900e = i11 + 1;
            bArr2[i11] = (byte) j10;
            this.f4901f++;
        }
    }

    /* JADX INFO: renamed from: Ma.d$c */
    private static final class c extends b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private OutputStream f4902g;

        c(OutputStream outputStream) {
            super(AbstractC0816d.f4896a);
            this.f4902g = outputStream;
        }

        private void I() throws IOException {
            this.f4902g.write(this.f4898c, 0, this.f4900e);
            this.f4900e = 0;
        }

        private void J(int i10) throws IOException {
            if (this.f4899d - this.f4900e < i10) {
                I();
            }
        }

        @Override // Ma.AbstractC0816d
        void B(int i10) throws IOException {
            J(5);
            G(i10);
        }

        @Override // Ma.AbstractC0816d
        void C(long j10) throws IOException {
            J(10);
            H(j10);
        }

        void K(OutputStream outputStream) {
            this.f4902g = outputStream;
            this.f4900e = 0;
            this.f4901f = 0;
        }

        @Override // Ma.AbstractC0816d
        void n() throws IOException {
            if (this.f4900e > 0) {
                I();
            }
        }

        @Override // Ma.AbstractC0816d
        void p(byte b10) throws IOException {
            if (this.f4900e == this.f4899d) {
                I();
            }
            D(b10);
        }

        @Override // Ma.AbstractC0816d
        void q(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f4899d;
            int i13 = this.f4900e;
            if (i12 - i13 >= i11) {
                System.arraycopy(bArr, i10, this.f4898c, i13, i11);
                this.f4900e += i11;
                this.f4901f += i11;
                return;
            }
            int i14 = i12 - i13;
            System.arraycopy(bArr, i10, this.f4898c, i13, i14);
            int i15 = i10 + i14;
            int i16 = i11 - i14;
            this.f4900e = this.f4899d;
            this.f4901f += i14;
            I();
            if (i16 <= this.f4899d) {
                System.arraycopy(bArr, i15, this.f4898c, 0, i16);
                this.f4900e = i16;
            } else {
                this.f4902g.write(bArr, i15, i16);
            }
            this.f4901f += i16;
        }

        @Override // Ma.AbstractC0816d
        void t(byte[] bArr, int i10, int i11) throws IOException {
            B(i11);
            q(bArr, i10, i11);
        }

        @Override // Ma.AbstractC0816d
        void w(int i10) throws IOException {
            J(4);
            E(i10);
        }

        @Override // Ma.AbstractC0816d
        void x(long j10) throws IOException {
            J(8);
            F(j10);
        }

        @Override // Ma.AbstractC0816d
        void y(int i10) throws IOException {
            if (i10 >= 0) {
                B(i10);
            } else {
                C(i10);
            }
        }
    }

    static {
        int i10 = 51200;
        try {
            String strD = p053da.g.d("otel.experimental.otlp.buffer-size", "");
            if (!strD.isEmpty()) {
                i10 = Integer.parseInt(strD);
            }
        } catch (Throwable unused) {
        }
        f4896a = i10;
        f4897b = new ThreadLocal();
    }

    public static int b(boolean z10) {
        return 1;
    }

    public static int c(byte[] bArr) {
        return j(bArr.length);
    }

    public static int d(double d10) {
        return 8;
    }

    static int e(int i10) {
        return h(i10);
    }

    static int f(int i10) {
        return 4;
    }

    static int g(long j10) {
        return 8;
    }

    static int h(int i10) {
        if (i10 >= 0) {
            return l(i10);
        }
        return 10;
    }

    public static int i(long j10) {
        return m(j10);
    }

    static int j(int i10) {
        return l(i10) + i10;
    }

    static int k(int i10) {
        return l(F.c(i10, 0));
    }

    public static int l(int i10) {
        if ((i10 & (-128)) == 0) {
            return 1;
        }
        if ((i10 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i10) == 0) {
            return 3;
        }
        return (i10 & (-268435456)) == 0 ? 4 : 5;
    }

    static int m(long j10) {
        int i10;
        if (((-128) & j10) == 0) {
            return 1;
        }
        if (j10 < 0) {
            return 10;
        }
        if (((-34359738368L) & j10) != 0) {
            j10 >>>= 28;
            i10 = 6;
        } else {
            i10 = 2;
        }
        if (((-2097152) & j10) != 0) {
            i10 += 2;
            j10 >>>= 14;
        }
        return (j10 & (-16384)) != 0 ? i10 + 1 : i10;
    }

    static AbstractC0816d o(OutputStream outputStream) {
        ThreadLocal threadLocal = f4897b;
        c cVar = (c) threadLocal.get();
        if (cVar != null) {
            cVar.K(outputStream);
            return cVar;
        }
        c cVar2 = new c(outputStream);
        threadLocal.set(cVar2);
        return cVar2;
    }

    final void A(byte[] bArr) {
        q(bArr, 0, bArr.length);
    }

    abstract void B(int i10);

    abstract void C(long j10);

    abstract void n();

    abstract void p(byte b10);

    abstract void q(byte[] bArr, int i10, int i11);

    final void r(boolean z10) {
        p(z10 ? (byte) 1 : (byte) 0);
    }

    final void s(byte[] bArr) {
        t(bArr, 0, bArr.length);
    }

    abstract void t(byte[] bArr, int i10, int i11);

    final void u(double d10) {
        x(Double.doubleToRawLongBits(d10));
    }

    final void v(int i10) {
        y(i10);
    }

    abstract void w(int i10);

    abstract void x(long j10);

    abstract void y(int i10);

    final void z(long j10) {
        C(j10);
    }

    private AbstractC0816d() {
    }
}
