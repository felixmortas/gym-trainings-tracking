package Zb;

import Ab.d;
import Ab.g;
import Tb.A;
import Tb.D0;
import Tb.Y0;
import Yb.B;
import Yb.J;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.O;
import p293vb.r;
import p293vb.s;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static final void a(Function2 function2, Object obj, d dVar) {
        d dVarA = h.a(dVar);
        try {
            g context = dVar.getContext();
            Object objC = J.c(context, null);
            try {
                Object objInvoke = ((Function2) O.e(function2, 2)).invoke(obj, dVarA);
                J.a(context, objC);
                if (objInvoke != Bb.b.e()) {
                    dVarA.resumeWith(r.b(objInvoke));
                }
            } catch (Throwable th) {
                J.a(context, objC);
                throw th;
            }
        } catch (Throwable th2) {
            r.a aVar = r.f36884b;
            dVarA.resumeWith(r.b(s.a(th2)));
        }
    }

    public static final Object b(B b10, Object obj, Function2 function2) {
        Object a10;
        try {
            a10 = ((Function2) O.e(function2, 2)).invoke(obj, b10);
        } catch (Throwable th) {
            a10 = new A(th, false, 2, null);
        }
        if (a10 == Bb.b.e()) {
            return Bb.b.e();
        }
        Object objH0 = b10.h0(a10);
        if (objH0 == D0.f7675b) {
            return Bb.b.e();
        }
        if (objH0 instanceof A) {
            throw ((A) objH0).f7657a;
        }
        return D0.h(objH0);
    }

    public static final Object c(B b10, Object obj, Function2 function2) throws Throwable {
        Object a10;
        try {
            a10 = ((Function2) O.e(function2, 2)).invoke(obj, b10);
        } catch (Throwable th) {
            a10 = new A(th, false, 2, null);
        }
        if (a10 == Bb.b.e()) {
            return Bb.b.e();
        }
        Object objH0 = b10.h0(a10);
        if (objH0 == D0.f7675b) {
            return Bb.b.e();
        }
        if (objH0 instanceof A) {
            Throwable th2 = ((A) objH0).f7657a;
            if (!(th2 instanceof Y0) || ((Y0) th2).f7718a != b10) {
                throw th2;
            }
            if (a10 instanceof A) {
                throw ((A) a10).f7657a;
            }
        } else {
            a10 = D0.h(objH0);
        }
        return a10;
    }
}
