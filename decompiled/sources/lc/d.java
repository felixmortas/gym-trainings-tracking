package lc;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
final class d extends IllegalArgumentException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String msg) {
        super(msg);
        q.g(msg, "msg");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(Pb.c baseClass, Pb.c concreteClass) {
        this("Serializer for " + concreteClass + " already registered in the scope of " + baseClass);
        q.g(baseClass, "baseClass");
        q.g(concreteClass, "concreteClass");
    }
}
