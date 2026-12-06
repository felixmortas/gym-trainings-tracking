package Tb;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: Tb.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC0956u0 extends Ab.g.b {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final b f7773N = b.f7774a;

    /* JADX INFO: renamed from: Tb.u0$a */
    public static final class a {
        public static /* synthetic */ void a(InterfaceC0956u0 interfaceC0956u0, CancellationException cancellationException, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                cancellationException = null;
            }
            interfaceC0956u0.a(cancellationException);
        }

        public static Object b(InterfaceC0956u0 interfaceC0956u0, Object obj, Function2 function2) {
            return Ab.g.b.a.a(interfaceC0956u0, obj, function2);
        }

        public static Ab.g.b c(InterfaceC0956u0 interfaceC0956u0, Ab.g.c cVar) {
            return Ab.g.b.a.b(interfaceC0956u0, cVar);
        }

        public static /* synthetic */ InterfaceC0917a0 d(InterfaceC0956u0 interfaceC0956u0, boolean z10, boolean z11, Function1 function1, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            if ((i10 & 2) != 0) {
                z11 = true;
            }
            return interfaceC0956u0.k(z10, z11, function1);
        }

        public static Ab.g e(InterfaceC0956u0 interfaceC0956u0, Ab.g.c cVar) {
            return Ab.g.b.a.c(interfaceC0956u0, cVar);
        }

        public static Ab.g f(InterfaceC0956u0 interfaceC0956u0, Ab.g gVar) {
            return Ab.g.b.a.d(interfaceC0956u0, gVar);
        }
    }

    /* JADX INFO: renamed from: Tb.u0$b */
    public static final class b implements Ab.g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f7774a = new b();

        private b() {
        }
    }

    InterfaceC0917a0 M(Function1 function1);

    InterfaceC0951s W0(InterfaceC0955u interfaceC0955u);

    void a(CancellationException cancellationException);

    boolean b();

    Object d0(Ab.d dVar);

    InterfaceC0956u0 getParent();

    boolean isCompleted();

    InterfaceC0917a0 k(boolean z10, boolean z11, Function1 function1);

    CancellationException o();

    boolean start();
}
