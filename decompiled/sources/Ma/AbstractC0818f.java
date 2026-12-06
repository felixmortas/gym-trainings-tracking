package Ma;

import java.io.OutputStream;

/* JADX INFO: renamed from: Ma.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0818f {
    public abstract int a();

    public final void b(OutputStream outputStream) {
        t tVar = new t(outputStream);
        try {
            d(tVar);
            tVar.close();
        } catch (Throwable th) {
            try {
                tVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void c(OutputStream outputStream) {
        C0817e c0817e = new C0817e(outputStream);
        try {
            c0817e.E1(this);
            c0817e.close();
        } catch (Throwable th) {
            try {
                c0817e.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    protected abstract void d(w wVar);
}
