package Dc;

import Cc.AbstractC0723n;
import Cc.C0714e;
import Cc.X;
import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends AbstractC0723n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f1636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f1637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f1638c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(X delegate, long j10, boolean z10) {
        super(delegate);
        q.g(delegate, "delegate");
        this.f1636a = j10;
        this.f1637b = z10;
    }

    private final void a(C0714e c0714e, long j10) throws EOFException {
        C0714e c0714e2 = new C0714e();
        c0714e2.z0(c0714e);
        c0714e.J0(c0714e2, j10);
        c0714e2.a();
    }

    @Override // Cc.AbstractC0723n, Cc.X
    public long read(C0714e sink, long j10) throws IOException {
        q.g(sink, "sink");
        long j11 = this.f1638c;
        long j12 = this.f1636a;
        if (j11 > j12) {
            j10 = 0;
        } else if (this.f1637b) {
            long j13 = j12 - j11;
            if (j13 == 0) {
                return -1L;
            }
            j10 = Math.min(j10, j13);
        }
        long j14 = super.read(sink, j10);
        if (j14 != -1) {
            this.f1638c += j14;
        }
        long j15 = this.f1638c;
        long j16 = this.f1636a;
        if ((j15 >= j16 || j14 != -1) && j15 <= j16) {
            return j14;
        }
        if (j14 > 0 && j15 > j16) {
            a(sink, sink.W0() - (this.f1638c - this.f1636a));
        }
        throw new IOException("expected " + this.f1636a + " bytes but got " + this.f1638c);
    }
}
