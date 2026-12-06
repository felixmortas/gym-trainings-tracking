package Cc;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: Cc.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0725p implements X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f1484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Q f1485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Inflater f1486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0726q f1487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CRC32 f1488e;

    public C0725p(X source) {
        kotlin.jvm.internal.q.g(source, "source");
        Q q10 = new Q(source);
        this.f1485b = q10;
        Inflater inflater = new Inflater(true);
        this.f1486c = inflater;
        this.f1487d = new C0726q((InterfaceC0716g) q10, inflater);
        this.f1488e = new CRC32();
    }

    private final void a(String str, int i10, int i11) throws IOException {
        if (i11 == i10) {
            return;
        }
        throw new IOException(str + ": actual 0x" + Rb.m.k0(AbstractC0711b.l(i11), 8, '0') + " != expected 0x" + Rb.m.k0(AbstractC0711b.l(i10), 8, '0'));
    }

    private final void b() throws IOException {
        this.f1485b.l0(10L);
        byte bX = this.f1485b.f1394b.X(3L);
        boolean z10 = ((bX >> 1) & 1) == 1;
        if (z10) {
            i(this.f1485b.f1394b, 0L, 10L);
        }
        a("ID1ID2", 8075, this.f1485b.readShort());
        this.f1485b.skip(8L);
        if (((bX >> 2) & 1) == 1) {
            this.f1485b.l0(2L);
            if (z10) {
                i(this.f1485b.f1394b, 0L, 2L);
            }
            long jG0 = this.f1485b.f1394b.g0() & 65535;
            this.f1485b.l0(jG0);
            if (z10) {
                i(this.f1485b.f1394b, 0L, jG0);
            }
            this.f1485b.skip(jG0);
        }
        if (((bX >> 3) & 1) == 1) {
            long jA = this.f1485b.a((byte) 0);
            if (jA == -1) {
                throw new EOFException();
            }
            if (z10) {
                i(this.f1485b.f1394b, 0L, jA + 1);
            }
            this.f1485b.skip(jA + 1);
        }
        if (((bX >> 4) & 1) == 1) {
            long jA2 = this.f1485b.a((byte) 0);
            if (jA2 == -1) {
                throw new EOFException();
            }
            if (z10) {
                i(this.f1485b.f1394b, 0L, jA2 + 1);
            }
            this.f1485b.skip(jA2 + 1);
        }
        if (z10) {
            a("FHCRC", this.f1485b.g0(), (short) this.f1488e.getValue());
            this.f1488e.reset();
        }
    }

    private final void d() throws IOException {
        a("CRC", this.f1485b.a1(), (int) this.f1488e.getValue());
        a("ISIZE", this.f1485b.a1(), (int) this.f1486c.getBytesWritten());
    }

    private final void i(C0714e c0714e, long j10, long j11) {
        S s10 = c0714e.f1441a;
        kotlin.jvm.internal.q.d(s10);
        while (true) {
            int i10 = s10.f1400c;
            int i11 = s10.f1399b;
            if (j10 < i10 - i11) {
                break;
            }
            j10 -= (long) (i10 - i11);
            s10 = s10.f1403f;
            kotlin.jvm.internal.q.d(s10);
        }
        while (j11 > 0) {
            int i12 = (int) (((long) s10.f1399b) + j10);
            int iMin = (int) Math.min(s10.f1400c - i12, j11);
            this.f1488e.update(s10.f1398a, i12, iMin);
            j11 -= (long) iMin;
            s10 = s10.f1403f;
            kotlin.jvm.internal.q.d(s10);
            j10 = 0;
        }
    }

    @Override // Cc.X, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f1487d.close();
    }

    @Override // Cc.X
    public long read(C0714e sink, long j10) throws IOException {
        C0725p c0725p;
        kotlin.jvm.internal.q.g(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (j10 == 0) {
            return 0L;
        }
        if (this.f1484a == 0) {
            b();
            this.f1484a = (byte) 1;
        }
        if (this.f1484a == 1) {
            long jW0 = sink.W0();
            long j11 = this.f1487d.read(sink, j10);
            if (j11 != -1) {
                i(sink, jW0, j11);
                return j11;
            }
            c0725p = this;
            c0725p.f1484a = (byte) 2;
        } else {
            c0725p = this;
        }
        if (c0725p.f1484a == 2) {
            d();
            c0725p.f1484a = (byte) 3;
            if (!c0725p.f1485b.F0()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // Cc.X
    public Y timeout() {
        return this.f1485b.timeout();
    }
}
