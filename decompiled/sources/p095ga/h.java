package p095ga;

import p053da.a;
import p123ia.c;

/* JADX INFO: loaded from: classes2.dex */
public interface h {
    static h a() {
        return g.f28691b;
    }

    static h b(c cVar) {
        if (cVar == null) {
            a.a("context is null");
            return a();
        }
        h hVar = (h) cVar.d(j.f28693a);
        return hVar == null ? a() : hVar;
    }

    i getSpanContext();
}
