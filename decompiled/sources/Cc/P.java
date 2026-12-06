package Cc;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class P implements InterfaceC0715f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V f1389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0714e f1390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1391c;

    public P(V sink) {
        kotlin.jvm.internal.q.g(sink, "sink");
        this.f1389a = sink;
        this.f1390b = new C0714e();
    }

    @Override // Cc.InterfaceC0715f
    public InterfaceC0715f B(long j10) {
        if (this.f1391c) {
            throw new IllegalStateException("closed");
        }
        this.f1390b.B(j10);
        return F();
    }

    @Override // Cc.InterfaceC0715f
    public InterfaceC0715f E0(int i10) {
        if (this.f1391c) {
            throw new IllegalStateException("closed");
        }
        this.f1390b.E0(i10);
        return F();
    }

    @Override // Cc.InterfaceC0715f
    public InterfaceC0715f F() {
        if (this.f1391c) {
            throw new IllegalStateException("closed");
        }
        long j10 = this.f1390b.j();
        if (j10 > 0) {
            this.f1389a.J0(this.f1390b, j10);
        }
        return this;
    }

    @Override // Cc.InterfaceC0715f
    public InterfaceC0715f G0(int i10) {
        if (this.f1391c) {
            throw new IllegalStateException("closed");
        }
        this.f1390b.G0(i10);
        return F();
    }

    @Override // Cc.InterfaceC0715f
    public InterfaceC0715f H(C0717h byteString) {
        kotlin.jvm.internal.q.g(byteString, "byteString");
        if (this.f1391c) {
            throw new IllegalStateException("closed");
        }
        this.f1390b.H(byteString);
        return F();
    }

    @Override // Cc.V
    public void J0(C0714e source, long j10) {
        kotlin.jvm.internal.q.g(source, "source");
        if (this.f1391c) {
            throw new IllegalStateException("closed");
        }
        this.f1390b.J0(source, j10);
        F();
    }

    @Override // Cc.InterfaceC0715f
    public InterfaceC0715f N(String string) {
        kotlin.jvm.internal.q.g(string, "string");
        if (this.f1391c) {
            throw new IllegalStateException("closed");
        }
        this.f1390b.N(string);
        return F();
    }

    @Override // Cc.InterfaceC0715f
    public InterfaceC0715f S(String string, int i10, int i11) {
        kotlin.jvm.internal.q.g(string, "string");
        if (this.f1391c) {
            throw new IllegalStateException("closed");
        }
        this.f1390b.S(string, i10, i11);
        return F();
    }

    @Override // Cc.InterfaceC0715f
    public InterfaceC0715f T0(long j10) {
        if (this.f1391c) {
            throw new IllegalStateException("closed");
        }
        this.f1390b.T0(j10);
        return F();
    }

    @Override // Cc.V, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f1391c) {
            return;
        }
        if (this.f1390b.W0() > 0) {
            V v10 = this.f1389a;
            C0714e c0714e = this.f1390b;
            v10.J0(c0714e, c0714e.W0());
        }
        th = null;
        try {
            this.f1389a.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.f1391c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // Cc.InterfaceC0715f
    public InterfaceC0715f e0(byte[] source) {
        kotlin.jvm.internal.q.g(source, "source");
        if (this.f1391c) {
            throw new IllegalStateException("closed");
        }
        this.f1390b.e0(source);
        return F();
    }

    @Override // Cc.InterfaceC0715f
    public InterfaceC0715f f() {
        if (this.f1391c) {
            throw new IllegalStateException("closed");
        }
        long jW0 = this.f1390b.W0();
        if (jW0 > 0) {
            this.f1389a.J0(this.f1390b, jW0);
        }
        return this;
    }

    @Override // Cc.InterfaceC0715f, Cc.V, java.io.Flushable
    public void flush() {
        if (this.f1391c) {
            throw new IllegalStateException("closed");
        }
        if (this.f1390b.W0() > 0) {
            V v10 = this.f1389a;
            C0714e c0714e = this.f1390b;
            v10.J0(c0714e, c0714e.W0());
        }
        this.f1389a.flush();
    }

    @Override // Cc.InterfaceC0715f
    public C0714e g() {
        return this.f1390b;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f1391c;
    }

    @Override // Cc.InterfaceC0715f
    public OutputStream k1() {
        return new a();
    }

    @Override // Cc.InterfaceC0715f
    public InterfaceC0715f m0(long j10) {
        if (this.f1391c) {
            throw new IllegalStateException("closed");
        }
        this.f1390b.m0(j10);
        return F();
    }

    @Override // Cc.InterfaceC0715f
    public InterfaceC0715f n(byte[] source, int i10, int i11) {
        kotlin.jvm.internal.q.g(source, "source");
        if (this.f1391c) {
            throw new IllegalStateException("closed");
        }
        this.f1390b.n(source, i10, i11);
        return F();
    }

    @Override // Cc.V
    public Y timeout() {
        return this.f1389a.timeout();
    }

    public String toString() {
        return "buffer(" + this.f1389a + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        kotlin.jvm.internal.q.g(source, "source");
        if (this.f1391c) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f1390b.write(source);
        F();
        return iWrite;
    }

    @Override // Cc.InterfaceC0715f
    public InterfaceC0715f x0(int i10) {
        if (this.f1391c) {
            throw new IllegalStateException("closed");
        }
        this.f1390b.x0(i10);
        return F();
    }

    @Override // Cc.InterfaceC0715f
    public InterfaceC0715f z(int i10) {
        if (this.f1391c) {
            throw new IllegalStateException("closed");
        }
        this.f1390b.z(i10);
        return F();
    }

    @Override // Cc.InterfaceC0715f
    public long z0(X source) {
        kotlin.jvm.internal.q.g(source, "source");
        long j10 = 0;
        while (true) {
            long j11 = source.read(this.f1390b, 8192L);
            if (j11 == -1) {
                return j10;
            }
            j10 += j11;
            F();
        }
    }

    public static final class a extends OutputStream {
        a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws Throwable {
            P.this.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
            P p10 = P.this;
            if (p10.f1391c) {
                return;
            }
            p10.flush();
        }

        public String toString() {
            return P.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i10) throws IOException {
            P p10 = P.this;
            if (p10.f1391c) {
                throw new IOException("closed");
            }
            p10.f1390b.G0((byte) i10);
            P.this.F();
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int i10, int i11) throws IOException {
            kotlin.jvm.internal.q.g(data, "data");
            P p10 = P.this;
            if (!p10.f1391c) {
                p10.f1390b.n(data, i10, i11);
                P.this.F();
                return;
            }
            throw new IOException("closed");
        }
    }
}
