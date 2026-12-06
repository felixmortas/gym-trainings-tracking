package p101h2;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.o;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final Function1 b(final d dVar) {
        q.g(dVar, "<this>");
        return new Function1() { // from class: h2.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return f.c(dVar, (g) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H c(d dVar, g result) {
        q.g(result, "result");
        if (result instanceof g.c) {
            g.c cVar = (g.c) result;
            dVar.a(cVar.a(), cVar.b(), cVar.c(), cVar.d());
        } else if (result instanceof g.b) {
            dVar.c(((g.b) result).a());
        } else {
            if (!(result instanceof g.a)) {
                throw new o();
            }
            dVar.b();
        }
        return H.f36859a;
    }
}
