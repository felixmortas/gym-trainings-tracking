package Tb;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class E {
    public static final Object a(Object obj, Ab.d dVar) {
        if (!(obj instanceof A)) {
            return p293vb.r.b(obj);
        }
        vb.r.a aVar = p293vb.r.f36884b;
        return p293vb.r.b(p293vb.s.a(((A) obj).f7657a));
    }

    public static final Object b(Object obj, InterfaceC0940m interfaceC0940m) {
        Throwable thE = p293vb.r.e(obj);
        return thE == null ? obj : new A(thE, false, 2, null);
    }

    public static final Object c(Object obj, Function1 function1) {
        Throwable thE = p293vb.r.e(obj);
        if (thE == null) {
            return function1 != null ? new B(obj, function1) : obj;
        }
        return new A(thE, false, 2, null);
    }

    public static /* synthetic */ Object d(Object obj, Function1 function1, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            function1 = null;
        }
        return c(obj, function1);
    }
}
