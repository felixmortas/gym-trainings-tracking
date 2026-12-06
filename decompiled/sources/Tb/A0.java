package Tb;

import java.util.concurrent.CancellationException;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class A0 {
    public static final InterfaceC0963y a(InterfaceC0956u0 interfaceC0956u0) {
        return new C0962x0(interfaceC0956u0);
    }

    public static /* synthetic */ InterfaceC0963y b(InterfaceC0956u0 interfaceC0956u0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC0956u0 = null;
        }
        return AbstractC0964y0.a(interfaceC0956u0);
    }

    public static final void c(Ab.g gVar, CancellationException cancellationException) {
        InterfaceC0956u0 interfaceC0956u0 = (InterfaceC0956u0) gVar.d(InterfaceC0956u0.f7773N);
        if (interfaceC0956u0 != null) {
            interfaceC0956u0.a(cancellationException);
        }
    }

    public static /* synthetic */ void d(Ab.g gVar, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        AbstractC0964y0.c(gVar, cancellationException);
    }

    public static final InterfaceC0917a0 e(InterfaceC0956u0 interfaceC0956u0, InterfaceC0917a0 interfaceC0917a0) {
        return interfaceC0956u0.M(new C0921c0(interfaceC0917a0));
    }

    public static final void f(Ab.g gVar) {
        InterfaceC0956u0 interfaceC0956u0 = (InterfaceC0956u0) gVar.d(InterfaceC0956u0.f7773N);
        if (interfaceC0956u0 != null) {
            AbstractC0964y0.h(interfaceC0956u0);
        }
    }

    public static final void g(InterfaceC0956u0 interfaceC0956u0) {
        if (!interfaceC0956u0.b()) {
            throw interfaceC0956u0.o();
        }
    }

    public static final boolean h(Ab.g gVar) {
        InterfaceC0956u0 interfaceC0956u0 = (InterfaceC0956u0) gVar.d(InterfaceC0956u0.f7773N);
        if (interfaceC0956u0 != null) {
            return interfaceC0956u0.b();
        }
        return true;
    }
}
