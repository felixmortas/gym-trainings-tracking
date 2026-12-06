package Zb;

import Ab.d;
import Yb.AbstractC1044k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p293vb.H;
import p293vb.r;
import p293vb.s;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    private static final void a(d dVar, Throwable th) throws Throwable {
        r.a aVar = r.f36884b;
        dVar.resumeWith(r.b(s.a(th)));
        throw th;
    }

    public static final void b(d dVar, d dVar2) throws Throwable {
        try {
            d dVarC = Bb.b.c(dVar);
            r.a aVar = r.f36884b;
            AbstractC1044k.c(dVarC, r.b(H.f36859a), null, 2, null);
        } catch (Throwable th) {
            a(dVar2, th);
        }
    }

    public static final void c(Function2 function2, Object obj, d dVar, Function1 function1) throws Throwable {
        try {
            d dVarC = Bb.b.c(Bb.b.a(function2, obj, dVar));
            r.a aVar = r.f36884b;
            AbstractC1044k.b(dVarC, r.b(H.f36859a), function1);
        } catch (Throwable th) {
            a(dVar, th);
        }
    }

    public static /* synthetic */ void d(Function2 function2, Object obj, d dVar, Function1 function1, int i10, Object obj2) throws Throwable {
        if ((i10 & 4) != 0) {
            function1 = null;
        }
        c(function2, obj, dVar, function1);
    }
}
