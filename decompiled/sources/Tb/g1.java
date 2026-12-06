package Tb;

import Yb.AbstractC1044k;
import Yb.C1043j;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g1 {
    public static final Object a(Ab.d dVar) {
        Object objE;
        Ab.g context = dVar.getContext();
        AbstractC0964y0.g(context);
        Ab.d dVarC = Bb.b.c(dVar);
        C1043j c1043j = dVarC instanceof C1043j ? (C1043j) dVarC : null;
        if (c1043j == null) {
            objE = p293vb.H.f36859a;
        } else {
            if (c1043j.f9921d.q1(context)) {
                c1043j.o(context, p293vb.H.f36859a);
            } else {
                f1 f1Var = new f1();
                Ab.g gVarI0 = context.i0(f1Var);
                p293vb.H h10 = p293vb.H.f36859a;
                c1043j.o(gVarI0, h10);
                objE = (!f1Var.f7750b || AbstractC1044k.d(c1043j)) ? Bb.b.e() : h10;
            }
            objE = Bb.b.e();
        }
        if (objE == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objE == Bb.b.e() ? objE : p293vb.H.f36859a;
    }
}
