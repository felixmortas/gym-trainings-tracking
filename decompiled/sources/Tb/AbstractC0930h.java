package Tb;

import kotlin.jvm.functions.Function2;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: Tb.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC0930h {
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    public static final Object a(Ab.g gVar, Function2 function2) {
        AbstractC0925e0 abstractC0925e0A;
        Ab.g gVarE;
        Thread threadCurrentThread = Thread.currentThread();
        Ab.e eVar = (Ab.e) gVar.d(Ab.e.f577J);
        if (eVar == null) {
            abstractC0925e0A = T0.f7707a.b();
            gVarE = F.e(C0943n0.f7762a, gVar.i0(abstractC0925e0A));
        } else {
            AbstractC0925e0 abstractC0925e0 = eVar instanceof AbstractC0925e0 ? (AbstractC0925e0) eVar : null;
            if (abstractC0925e0 == null) {
                abstractC0925e0A = T0.f7707a.a();
            } else {
                AbstractC0925e0 abstractC0925e1 = abstractC0925e0.D1() ? abstractC0925e0 : null;
                if (abstractC0925e1 == null) {
                    abstractC0925e0A = T0.f7707a.a();
                } else {
                    abstractC0925e0A = abstractC0925e1;
                }
            }
            gVarE = F.e(C0943n0.f7762a, gVar);
        }
        C0924e c0924e = new C0924e(gVarE, threadCurrentThread, abstractC0925e0A);
        c0924e.K0(L.DEFAULT, c0924e, function2);
        return c0924e.L0();
    }

    public static /* synthetic */ Object b(Ab.g gVar, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gVar = Ab.h.f580a;
        }
        return AbstractC0928g.e(gVar, function2);
    }
}
