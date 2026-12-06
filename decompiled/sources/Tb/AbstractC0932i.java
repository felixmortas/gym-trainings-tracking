package Tb;

import kotlin.jvm.functions.Function2;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: Tb.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC0932i {
    public static final Q a(J j10, Ab.g gVar, L l10, Function2 function2) {
        Ab.g gVarE = F.e(j10, gVar);
        S e10 = l10.c() ? new E0(gVarE, function2) : new S(gVarE, true);
        e10.K0(l10, e10, function2);
        return e10;
    }

    public static /* synthetic */ Q b(J j10, Ab.g gVar, L l10, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gVar = Ab.h.f580a;
        }
        if ((i10 & 2) != 0) {
            l10 = L.DEFAULT;
        }
        return AbstractC0928g.a(j10, gVar, l10, function2);
    }

    public static final InterfaceC0956u0 c(J j10, Ab.g gVar, L l10, Function2 function2) {
        Ab.g gVarE = F.e(j10, gVar);
        P0 f10 = l10.c() ? new F0(gVarE, function2) : new P0(gVarE, true);
        f10.K0(l10, f10, function2);
        return f10;
    }

    public static /* synthetic */ InterfaceC0956u0 d(J j10, Ab.g gVar, L l10, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gVar = Ab.h.f580a;
        }
        if ((i10 & 2) != 0) {
            l10 = L.DEFAULT;
        }
        return AbstractC0928g.c(j10, gVar, l10, function2);
    }

    public static final Object e(Ab.g gVar, Function2 function2, Ab.d dVar) throws Throwable {
        Object objL0;
        Ab.g context = dVar.getContext();
        Ab.g gVarD = F.d(context, gVar);
        AbstractC0964y0.g(gVarD);
        if (gVarD == context) {
            Yb.B b10 = new Yb.B(gVarD, dVar);
            objL0 = Zb.b.b(b10, b10, function2);
        } else {
            Ab.e.b bVar = Ab.e.f577J;
            if (kotlin.jvm.internal.q.b(gVarD.d(bVar), context.d(bVar))) {
                c1 c1Var = new c1(gVarD, dVar);
                Ab.g context2 = c1Var.getContext();
                Object objC = Yb.J.c(context2, null);
                try {
                    Object objB = Zb.b.b(c1Var, c1Var, function2);
                    Yb.J.a(context2, objC);
                    objL0 = objB;
                } catch (Throwable th) {
                    Yb.J.a(context2, objC);
                    throw th;
                }
            } else {
                V v10 = new V(gVarD, dVar);
                Zb.a.d(function2, v10, v10, null, 4, null);
                objL0 = v10.L0();
            }
        }
        if (objL0 == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objL0;
    }
}
