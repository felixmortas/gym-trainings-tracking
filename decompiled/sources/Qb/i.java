package Qb;

import java.util.Iterator;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i {
    public abstract Object d(Object obj, Ab.d dVar);

    public final Object e(g gVar, Ab.d dVar) {
        Object objG = g(gVar.iterator(), dVar);
        return objG == Bb.b.e() ? objG : H.f36859a;
    }

    public abstract Object g(Iterator it, Ab.d dVar);
}
