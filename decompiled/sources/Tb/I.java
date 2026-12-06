package Tb;

import Yb.AbstractC1041h;
import p293vb.AbstractC2327e;

/* JADX INFO: loaded from: classes3.dex */
public abstract class I {
    public static final void a(Ab.g gVar, Throwable th) {
        try {
            H h10 = (H) gVar.d(H.f7689M);
            if (h10 != null) {
                h10.V(gVar, th);
            } else {
                AbstractC1041h.a(gVar, th);
            }
        } catch (Throwable th2) {
            AbstractC1041h.a(gVar, b(th, th2));
        }
    }

    public static final Throwable b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        AbstractC2327e.a(runtimeException, th);
        return runtimeException;
    }
}
