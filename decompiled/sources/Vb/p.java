package Vb;

import Tb.F;
import Tb.J;
import Tb.L;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p {
    public static final s a(J j10, Ab.g gVar, int i10, a aVar, L l10, Function1 function1, Function2 function2) {
        q qVar = new q(F.e(j10, gVar), g.b(i10, aVar, null, 4, null));
        if (function1 != null) {
            qVar.M(function1);
        }
        qVar.K0(l10, qVar, function2);
        return qVar;
    }

    public static /* synthetic */ s b(J j10, Ab.g gVar, int i10, a aVar, L l10, Function1 function1, Function2 function2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gVar = Ab.h.f580a;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            aVar = a.SUSPEND;
        }
        if ((i11 & 8) != 0) {
            l10 = L.DEFAULT;
        }
        if ((i11 & 16) != 0) {
            function1 = null;
        }
        Function1 function3 = function1;
        return a(j10, gVar, i10, aVar, l10, function3, function2);
    }
}
