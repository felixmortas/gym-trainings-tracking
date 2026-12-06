package Cc;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: Cc.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0726q implements X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0716g f1489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Inflater f1490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1492d;

    public C0726q(InterfaceC0716g source, Inflater inflater) {
        kotlin.jvm.internal.q.g(source, "source");
        kotlin.jvm.internal.q.g(inflater, "inflater");
        this.f1489a = source;
        this.f1490b = inflater;
    }

    private final void d() {
        int i10 = this.f1491c;
        if (i10 == 0) {
            return;
        }
        int remaining = i10 - this.f1490b.getRemaining();
        this.f1491c -= remaining;
        this.f1489a.skip(remaining);
    }

    public final long a(C0714e sink, long j10) throws IOException {
        kotlin.jvm.internal.q.g(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.f1492d) {
            throw new IllegalStateException("closed");
        }
        if (j10 == 0) {
            return 0L;
        }
        try {
            S sO1 = sink.o1(1);
            int iMin = (int) Math.min(j10, 8192 - sO1.f1400c);
            b();
            int iInflate = this.f1490b.inflate(sO1.f1398a, sO1.f1400c, iMin);
            d();
            if (iInflate > 0) {
                sO1.f1400c += iInflate;
                long j11 = iInflate;
                sink.R0(sink.W0() + j11);
                return j11;
            }
            if (sO1.f1399b == sO1.f1400c) {
                sink.f1441a = sO1.b();
                T.b(sO1);
            }
            return 0L;
        } catch (DataFormatException e10) {
            throw new IOException(e10);
        }
    }

    public final boolean b() {
        if (!this.f1490b.needsInput()) {
            return false;
        }
        if (this.f1489a.F0()) {
            return true;
        }
        S s10 = this.f1489a.g().f1441a;
        kotlin.jvm.internal.q.d(s10);
        int i10 = s10.f1400c;
        int i11 = s10.f1399b;
        int i12 = i10 - i11;
        this.f1491c = i12;
        this.f1490b.setInput(s10.f1398a, i11, i12);
        return false;
    }

    @Override // Cc.X, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f1492d) {
            return;
        }
        this.f1490b.end();
        this.f1492d = true;
        this.f1489a.close();
    }

    @Override // Cc.X
    public long read(C0714e sink, long j10) throws IOException {
        kotlin.jvm.internal.q.g(sink, "sink");
        do {
            long jA = a(sink, j10);
            if (jA > 0) {
                return jA;
            }
            if (this.f1490b.finished() || this.f1490b.needsDictionary()) {
                return -1L;
            }
        } while (!this.f1489a.F0());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // Cc.X
    public Y timeout() {
        return this.f1489a.timeout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0726q(X source, Inflater inflater) {
        this(H.d(source), inflater);
        kotlin.jvm.internal.q.g(source, "source");
        kotlin.jvm.internal.q.g(inflater, "inflater");
    }
}
