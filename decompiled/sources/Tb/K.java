package Tb;

import Yb.C1039f;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class K {
    public static final J a(Ab.g gVar) {
        if (gVar.d(InterfaceC0956u0.f7773N) == null) {
            gVar = gVar.i0(A0.b(null, 1, null));
        }
        return new C1039f(gVar);
    }

    public static final J b() {
        return new C1039f(R0.b(null, 1, null).i0(Y.c()));
    }

    public static final void c(J j10, String str, Throwable th) {
        d(j10, AbstractC0935j0.a(str, th));
    }

    public static final void d(J j10, CancellationException cancellationException) {
        InterfaceC0956u0 interfaceC0956u0 = (InterfaceC0956u0) j10.X().d(InterfaceC0956u0.f7773N);
        if (interfaceC0956u0 != null) {
            interfaceC0956u0.a(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + j10).toString());
    }

    public static /* synthetic */ void e(J j10, String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        c(j10, str, th);
    }

    public static final Object f(Function2 function2, Ab.d dVar) {
        Yb.B b10 = new Yb.B(dVar.getContext(), dVar);
        Object objB = Zb.b.b(b10, b10, function2);
        if (objB == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objB;
    }

    public static final void g(J j10) {
        AbstractC0964y0.g(j10.X());
    }

    public static final boolean h(J j10) {
        InterfaceC0956u0 interfaceC0956u0 = (InterfaceC0956u0) j10.X().d(InterfaceC0956u0.f7773N);
        if (interfaceC0956u0 != null) {
            return interfaceC0956u0.b();
        }
        return true;
    }
}
