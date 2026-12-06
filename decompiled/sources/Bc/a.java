package Bc;

import Cc.C0714e;
import Cc.C0717h;
import Cc.C0718i;
import Cc.V;
import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0714e f782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Deflater f783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0718i f784d;

    public a(boolean z10) {
        this.f781a = z10;
        C0714e c0714e = new C0714e();
        this.f782b = c0714e;
        Deflater deflater = new Deflater(-1, true);
        this.f783c = deflater;
        this.f784d = new C0718i((V) c0714e, deflater);
    }

    private final boolean b(C0714e c0714e, C0717h c0717h) {
        return c0714e.j0(c0714e.W0() - ((long) c0717h.H()), c0717h);
    }

    public final void a(C0714e buffer) throws IOException {
        q.g(buffer, "buffer");
        if (this.f782b.W0() != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.f781a) {
            this.f783c.reset();
        }
        this.f784d.J0(buffer, buffer.W0());
        this.f784d.flush();
        if (b(this.f782b, b.f785a)) {
            long jW0 = this.f782b.W0() - ((long) 4);
            C0714e.a aVarN0 = C0714e.N0(this.f782b, null, 1, null);
            try {
                aVarN0.i(jW0);
                Gb.c.a(aVarN0, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Gb.c.a(aVarN0, th);
                    throw th2;
                }
            }
        } else {
            this.f782b.G0(0);
        }
        C0714e c0714e = this.f782b;
        buffer.J0(c0714e, c0714e.W0());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.f784d.close();
    }
}
