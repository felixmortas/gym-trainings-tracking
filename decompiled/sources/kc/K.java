package kc;

/* JADX INFO: loaded from: classes3.dex */
public abstract class K {
    public static final void a(jc.b json, InterfaceC2178z writer, p069ec.h serializer, Object obj) {
        kotlin.jvm.internal.q.g(json, "json");
        kotlin.jvm.internal.q.g(writer, "writer");
        kotlin.jvm.internal.q.g(serializer, "serializer");
        new X(writer, json, d0.OBJ, new jc.m[d0.b().size()]).r(serializer, obj);
    }
}
