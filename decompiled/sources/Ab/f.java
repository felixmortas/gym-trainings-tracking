package Ab;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.r;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {
    public static final void a(Function2 function2, Object obj, d completion) {
        q.g(function2, "<this>");
        q.g(completion, "completion");
        d dVarC = Bb.b.c(Bb.b.a(function2, obj, completion));
        r.a aVar = r.f36884b;
        dVarC.resumeWith(r.b(H.f36859a));
    }
}
