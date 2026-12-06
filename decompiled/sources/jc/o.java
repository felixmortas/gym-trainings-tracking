package jc;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o {
    public static final b a(b from, Function1 builderAction) {
        kotlin.jvm.internal.q.g(from, "from");
        kotlin.jvm.internal.q.g(builderAction, "builderAction");
        e eVar = new e(from);
        builderAction.invoke(eVar);
        return new n(eVar.a(), eVar.b());
    }

    public static /* synthetic */ b b(b bVar, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bVar = b.f30563d;
        }
        return a(bVar, function1);
    }
}
