package Xb;

import Wb.InterfaceC1025e;
import Yb.J;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.O;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {
    public static final Object b(Ab.g gVar, Object obj, Object obj2, Function2 function2, Ab.d dVar) {
        Object objC = J.c(gVar, obj2);
        try {
            Object objInvoke = ((Function2) O.e(function2, 2)).invoke(obj, new u(dVar, gVar));
            J.a(gVar, objC);
            if (objInvoke == Bb.b.e()) {
                kotlin.coroutines.jvm.internal.h.c(dVar);
            }
            return objInvoke;
        } catch (Throwable th) {
            J.a(gVar, objC);
            throw th;
        }
    }

    public static /* synthetic */ Object c(Ab.g gVar, Object obj, Object obj2, Function2 function2, Ab.d dVar, int i10, Object obj3) {
        if ((i10 & 4) != 0) {
            obj2 = J.b(gVar);
        }
        return b(gVar, obj, obj2, function2, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1025e d(InterfaceC1025e interfaceC1025e, Ab.g gVar) {
        return interfaceC1025e instanceof t ? true : interfaceC1025e instanceof o ? interfaceC1025e : new w(interfaceC1025e, gVar);
    }
}
