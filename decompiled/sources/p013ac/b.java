package p013ac;

import Ab.g;
import Ab.h;
import Ob.k;
import Tb.AbstractC0937k0;
import Tb.G;
import Yb.I;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends AbstractC0937k0 implements Executor {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f10443d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final G f10444e = m.f10464c.r1(I.e("kotlinx.coroutines.io.parallelism", k.d(64, Yb.G.a()), 0, 0, 12, null));

    private b() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        o1(h.f580a, runnable);
    }

    @Override // Tb.G
    public void o1(g gVar, Runnable runnable) {
        f10444e.o1(gVar, runnable);
    }

    @Override // Tb.G
    public void p1(g gVar, Runnable runnable) {
        f10444e.p1(gVar, runnable);
    }

    @Override // Tb.G
    public G r1(int i10) {
        return m.f10464c.r1(i10);
    }

    @Override // Tb.G
    public String toString() {
        return "Dispatchers.IO";
    }
}
