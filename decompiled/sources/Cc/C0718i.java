package Cc;

import java.io.IOException;
import java.util.zip.Deflater;

/* JADX INFO: renamed from: Cc.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0718i implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0715f f1457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Deflater f1458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1459c;

    public C0718i(InterfaceC0715f sink, Deflater deflater) {
        kotlin.jvm.internal.q.g(sink, "sink");
        kotlin.jvm.internal.q.g(deflater, "deflater");
        this.f1457a = sink;
        this.f1458b = deflater;
    }

    private final void a(boolean z10) throws IOException {
        S sO1;
        int iDeflate;
        C0714e c0714eG = this.f1457a.g();
        while (true) {
            sO1 = c0714eG.o1(1);
            if (z10) {
                try {
                    Deflater deflater = this.f1458b;
                    byte[] bArr = sO1.f1398a;
                    int i10 = sO1.f1400c;
                    iDeflate = deflater.deflate(bArr, i10, 8192 - i10, 2);
                } catch (NullPointerException e10) {
                    throw new IOException("Deflater already closed", e10);
                }
            } else {
                Deflater deflater2 = this.f1458b;
                byte[] bArr2 = sO1.f1398a;
                int i11 = sO1.f1400c;
                iDeflate = deflater2.deflate(bArr2, i11, 8192 - i11);
            }
            if (iDeflate > 0) {
                sO1.f1400c += iDeflate;
                c0714eG.R0(c0714eG.W0() + ((long) iDeflate));
                this.f1457a.F();
            } else if (this.f1458b.needsInput()) {
                break;
            }
        }
        if (sO1.f1399b == sO1.f1400c) {
            c0714eG.f1441a = sO1.b();
            T.b(sO1);
        }
    }

    @Override // Cc.V
    public void J0(C0714e source, long j10) throws IOException {
        kotlin.jvm.internal.q.g(source, "source");
        AbstractC0711b.b(source.W0(), 0L, j10);
        while (j10 > 0) {
            S s10 = source.f1441a;
            kotlin.jvm.internal.q.d(s10);
            int iMin = (int) Math.min(j10, s10.f1400c - s10.f1399b);
            this.f1458b.setInput(s10.f1398a, s10.f1399b, iMin);
            a(false);
            long j11 = iMin;
            source.R0(source.W0() - j11);
            int i10 = s10.f1399b + iMin;
            s10.f1399b = i10;
            if (i10 == s10.f1400c) {
                source.f1441a = s10.b();
                T.b(s10);
            }
            j10 -= j11;
        }
    }

    public final void b() throws IOException {
        this.f1458b.finish();
        a(false);
    }

    @Override // Cc.V, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f1459c) {
            return;
        }
        b();
        th = null;
        try {
            this.f1458b.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            this.f1457a.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f1459c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // Cc.V, java.io.Flushable
    public void flush() throws IOException {
        a(true);
        this.f1457a.flush();
    }

    @Override // Cc.V
    public Y timeout() {
        return this.f1457a.timeout();
    }

    public String toString() {
        return "DeflaterSink(" + this.f1457a + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0718i(V sink, Deflater deflater) {
        this(H.c(sink), deflater);
        kotlin.jvm.internal.q.g(sink, "sink");
        kotlin.jvm.internal.q.g(deflater, "deflater");
    }
}
