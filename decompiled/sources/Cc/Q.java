package Cc;

import Rb.AbstractC0864a;
import com.facebook.react.uimanager.ViewDefaults;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public final class Q implements InterfaceC0716g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X f1393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0714e f1394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1395c;

    public Q(X source) {
        kotlin.jvm.internal.q.g(source, "source");
        this.f1393a = source;
        this.f1394b = new C0714e();
    }

    @Override // Cc.InterfaceC0716g
    public byte[] D0() {
        this.f1394b.z0(this.f1393a);
        return this.f1394b.D0();
    }

    @Override // Cc.InterfaceC0716g
    public boolean F0() {
        if (this.f1395c) {
            throw new IllegalStateException("closed");
        }
        return this.f1394b.F0() && this.f1393a.read(this.f1394b, 8192L) == -1;
    }

    @Override // Cc.InterfaceC0716g
    public String G(long j10) throws EOFException {
        if (j10 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j10).toString());
        }
        long j11 = j10 == Long.MAX_VALUE ? Long.MAX_VALUE : j10 + 1;
        long jB = b((byte) 10, 0L, j11);
        if (jB != -1) {
            return Dc.a.d(this.f1394b, jB);
        }
        if (j11 < Long.MAX_VALUE && T(j11) && this.f1394b.X(j11 - 1) == 13 && T(j11 + 1) && this.f1394b.X(j11) == 10) {
            return Dc.a.d(this.f1394b, j11);
        }
        C0714e c0714e = new C0714e();
        C0714e c0714e2 = this.f1394b;
        c0714e2.o(c0714e, 0L, Math.min(32, c0714e2.W0()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f1394b.W0(), j10) + " content=" + c0714e.U0().p() + (char) 8230);
    }

    @Override // Cc.InterfaceC0716g
    public long I0() throws EOFException {
        l0(1L);
        long j10 = 0;
        while (true) {
            long j11 = j10 + 1;
            if (!T(j11)) {
                break;
            }
            byte bX = this.f1394b.X(j10);
            if ((bX < 48 || bX > 57) && !(j10 == 0 && bX == 45)) {
                if (j10 != 0) {
                    break;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Expected a digit or '-' but was 0x");
                String string = Integer.toString(bX, AbstractC0864a.a(16));
                kotlin.jvm.internal.q.f(string, "toString(...)");
                sb2.append(string);
                throw new NumberFormatException(sb2.toString());
            }
            j10 = j11;
        }
        return this.f1394b.I0();
    }

    @Override // Cc.InterfaceC0716g
    public String Q0(Charset charset) {
        kotlin.jvm.internal.q.g(charset, "charset");
        this.f1394b.z0(this.f1393a);
        return this.f1394b.Q0(charset);
    }

    @Override // Cc.InterfaceC0716g
    public boolean T(long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.f1395c) {
            throw new IllegalStateException("closed");
        }
        while (this.f1394b.W0() < j10) {
            if (this.f1393a.read(this.f1394b, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // Cc.InterfaceC0716g
    public long U(C0717h bytes) {
        kotlin.jvm.internal.q.g(bytes, "bytes");
        return d(bytes, 0L);
    }

    @Override // Cc.InterfaceC0716g
    public C0717h U0() {
        this.f1394b.z0(this.f1393a);
        return this.f1394b.U0();
    }

    @Override // Cc.InterfaceC0716g
    public long W(V sink) {
        kotlin.jvm.internal.q.g(sink, "sink");
        long j10 = 0;
        while (this.f1393a.read(this.f1394b, 8192L) != -1) {
            long j11 = this.f1394b.j();
            if (j11 > 0) {
                j10 += j11;
                sink.J0(this.f1394b, j11);
            }
        }
        if (this.f1394b.W0() <= 0) {
            return j10;
        }
        long jW0 = j10 + this.f1394b.W0();
        C0714e c0714e = this.f1394b;
        sink.J0(c0714e, c0714e.W0());
        return jW0;
    }

    @Override // Cc.InterfaceC0716g
    public String Z() {
        return G(Long.MAX_VALUE);
    }

    public long a(byte b10) {
        return b(b10, 0L, Long.MAX_VALUE);
    }

    @Override // Cc.InterfaceC0716g
    public int a1() throws EOFException {
        l0(4L);
        return this.f1394b.a1();
    }

    public long b(byte b10, long j10, long j11) {
        if (this.f1395c) {
            throw new IllegalStateException("closed");
        }
        if (0 > j10 || j10 > j11) {
            throw new IllegalArgumentException(("fromIndex=" + j10 + " toIndex=" + j11).toString());
        }
        long jMax = j10;
        while (jMax < j11) {
            byte b11 = b10;
            long j12 = j11;
            long jB0 = this.f1394b.b0(b11, jMax, j12);
            if (jB0 != -1) {
                return jB0;
            }
            long jW0 = this.f1394b.W0();
            if (jW0 >= j12 || this.f1393a.read(this.f1394b, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, jW0);
            b10 = b11;
            j11 = j12;
        }
        return -1L;
    }

    @Override // Cc.InterfaceC0716g
    public byte[] c0(long j10) throws EOFException {
        l0(j10);
        return this.f1394b.c0(j10);
    }

    @Override // Cc.InterfaceC0716g
    public String c1() {
        this.f1394b.z0(this.f1393a);
        return this.f1394b.c1();
    }

    @Override // Cc.X, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws EOFException {
        if (this.f1395c) {
            return;
        }
        this.f1395c = true;
        this.f1393a.close();
        this.f1394b.a();
    }

    public long d(C0717h bytes, long j10) {
        kotlin.jvm.internal.q.g(bytes, "bytes");
        if (this.f1395c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jD0 = this.f1394b.d0(bytes, j10);
            if (jD0 != -1) {
                return jD0;
            }
            long jW0 = this.f1394b.W0();
            if (this.f1393a.read(this.f1394b, 8192L) == -1) {
                return -1L;
            }
            j10 = Math.max(j10, (jW0 - ((long) bytes.H())) + 1);
        }
    }

    @Override // Cc.InterfaceC0716g
    public long d1(C0717h targetBytes) {
        kotlin.jvm.internal.q.g(targetBytes, "targetBytes");
        return i(targetBytes, 0L);
    }

    @Override // Cc.InterfaceC0716g
    public C0714e g() {
        return this.f1394b;
    }

    @Override // Cc.InterfaceC0716g
    public short g0() throws EOFException {
        l0(2L);
        return this.f1394b.g0();
    }

    @Override // Cc.InterfaceC0716g
    public long h0() throws EOFException {
        l0(8L);
        return this.f1394b.h0();
    }

    public long i(C0717h targetBytes, long j10) {
        kotlin.jvm.internal.q.g(targetBytes, "targetBytes");
        if (this.f1395c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jI0 = this.f1394b.i0(targetBytes, j10);
            if (jI0 != -1) {
                return jI0;
            }
            long jW0 = this.f1394b.W0();
            if (this.f1393a.read(this.f1394b, 8192L) == -1) {
                return -1L;
            }
            j10 = Math.max(j10, jW0);
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f1395c;
    }

    @Override // Cc.InterfaceC0716g
    public void l0(long j10) throws EOFException {
        if (!T(j10)) {
            throw new EOFException();
        }
    }

    @Override // Cc.InterfaceC0716g
    public long l1() throws EOFException {
        l0(1L);
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (!T(i11)) {
                break;
            }
            byte bX = this.f1394b.X(i10);
            if ((bX < 48 || bX > 57) && ((bX < 97 || bX > 102) && (bX < 65 || bX > 70))) {
                if (i10 != 0) {
                    break;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Expected leading [0-9a-fA-F] character but was 0x");
                String string = Integer.toString(bX, AbstractC0864a.a(16));
                kotlin.jvm.internal.q.f(string, "toString(...)");
                sb2.append(string);
                throw new NumberFormatException(sb2.toString());
            }
            i10 = i11;
        }
        return this.f1394b.l1();
    }

    @Override // Cc.InterfaceC0716g
    public InputStream m1() {
        return new a();
    }

    @Override // Cc.InterfaceC0716g
    public int o0(K options) throws EOFException {
        kotlin.jvm.internal.q.g(options, "options");
        if (this.f1395c) {
            throw new IllegalStateException("closed");
        }
        do {
            int iE = Dc.a.e(this.f1394b, options, true);
            if (iE != -2) {
                if (iE == -1) {
                    return -1;
                }
                this.f1394b.skip(options.f()[iE].H());
                return iE;
            }
        } while (this.f1393a.read(this.f1394b, 8192L) != -1);
        return -1;
    }

    @Override // Cc.InterfaceC0716g
    public InterfaceC0716g peek() {
        return H.d(new O(this));
    }

    @Override // Cc.X
    public long read(C0714e sink, long j10) {
        kotlin.jvm.internal.q.g(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.f1395c) {
            throw new IllegalStateException("closed");
        }
        if (this.f1394b.W0() == 0) {
            if (j10 == 0) {
                return 0L;
            }
            if (this.f1393a.read(this.f1394b, 8192L) == -1) {
                return -1L;
            }
        }
        return this.f1394b.read(sink, Math.min(j10, this.f1394b.W0()));
    }

    @Override // Cc.InterfaceC0716g
    public byte readByte() throws EOFException {
        l0(1L);
        return this.f1394b.readByte();
    }

    @Override // Cc.InterfaceC0716g
    public void readFully(byte[] sink) throws EOFException {
        kotlin.jvm.internal.q.g(sink, "sink");
        try {
            l0(sink.length);
            this.f1394b.readFully(sink);
        } catch (EOFException e10) {
            int i10 = 0;
            while (this.f1394b.W0() > 0) {
                C0714e c0714e = this.f1394b;
                int i11 = c0714e.read(sink, i10, (int) c0714e.W0());
                if (i11 == -1) {
                    throw new AssertionError();
                }
                i10 += i11;
            }
            throw e10;
        }
    }

    @Override // Cc.InterfaceC0716g
    public int readInt() throws EOFException {
        l0(4L);
        return this.f1394b.readInt();
    }

    @Override // Cc.InterfaceC0716g
    public long readLong() throws EOFException {
        l0(8L);
        return this.f1394b.readLong();
    }

    @Override // Cc.InterfaceC0716g
    public short readShort() throws EOFException {
        l0(2L);
        return this.f1394b.readShort();
    }

    @Override // Cc.InterfaceC0716g
    public String s0(long j10) throws EOFException {
        l0(j10);
        return this.f1394b.s0(j10);
    }

    @Override // Cc.InterfaceC0716g
    public void skip(long j10) throws EOFException {
        if (this.f1395c) {
            throw new IllegalStateException("closed");
        }
        while (j10 > 0) {
            if (this.f1394b.W0() == 0 && this.f1393a.read(this.f1394b, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j10, this.f1394b.W0());
            this.f1394b.skip(jMin);
            j10 -= jMin;
        }
    }

    @Override // Cc.InterfaceC0716g
    public C0714e t() {
        return this.f1394b;
    }

    @Override // Cc.InterfaceC0716g
    public void t0(C0714e sink, long j10) throws EOFException {
        kotlin.jvm.internal.q.g(sink, "sink");
        try {
            l0(j10);
            this.f1394b.t0(sink, j10);
        } catch (EOFException e10) {
            sink.z0(this.f1394b);
            throw e10;
        }
    }

    @Override // Cc.X
    public Y timeout() {
        return this.f1393a.timeout();
    }

    public String toString() {
        return "buffer(" + this.f1393a + ')';
    }

    @Override // Cc.InterfaceC0716g
    public C0717h v0(long j10) throws EOFException {
        l0(j10);
        return this.f1394b.v0(j10);
    }

    public static final class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            Q q10 = Q.this;
            if (q10.f1395c) {
                throw new IOException("closed");
            }
            return (int) Math.min(q10.f1394b.W0(), ViewDefaults.NUMBER_OF_LINES);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws EOFException {
            Q.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            Q q10 = Q.this;
            if (q10.f1395c) {
                throw new IOException("closed");
            }
            if (q10.f1394b.W0() == 0) {
                Q q11 = Q.this;
                if (q11.f1393a.read(q11.f1394b, 8192L) == -1) {
                    return -1;
                }
            }
            return Q.this.f1394b.readByte() & 255;
        }

        public String toString() {
            return Q.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] data, int i10, int i11) throws IOException {
            kotlin.jvm.internal.q.g(data, "data");
            if (!Q.this.f1395c) {
                AbstractC0711b.b(data.length, i10, i11);
                if (Q.this.f1394b.W0() == 0) {
                    Q q10 = Q.this;
                    if (q10.f1393a.read(q10.f1394b, 8192L) == -1) {
                        return -1;
                    }
                }
                return Q.this.f1394b.read(data, i10, i11);
            }
            throw new IOException("closed");
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        kotlin.jvm.internal.q.g(sink, "sink");
        if (this.f1394b.W0() == 0 && this.f1393a.read(this.f1394b, 8192L) == -1) {
            return -1;
        }
        return this.f1394b.read(sink);
    }
}
