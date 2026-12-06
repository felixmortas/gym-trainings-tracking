package kc;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b0 {
    public static final Object a(jc.b json, jc.i element, p069ec.a deserializer) {
        p111hc.e i10;
        kotlin.jvm.internal.q.g(json, "json");
        kotlin.jvm.internal.q.g(element, "element");
        kotlin.jvm.internal.q.g(deserializer, "deserializer");
        if (element instanceof jc.v) {
            i10 = new M(json, (jc.v) element, null, null, 12, null);
        } else if (element instanceof jc.c) {
            i10 = new O(json, (jc.c) element);
        } else {
            if (!(element instanceof jc.p ? true : kotlin.jvm.internal.q.b(element, jc.t.INSTANCE))) {
                throw new p293vb.o();
            }
            i10 = new I(json, (jc.y) element);
        }
        return i10.G(deserializer);
    }

    public static final Object b(jc.b bVar, String discriminator, jc.v element, p069ec.a deserializer) {
        kotlin.jvm.internal.q.g(bVar, "<this>");
        kotlin.jvm.internal.q.g(discriminator, "discriminator");
        kotlin.jvm.internal.q.g(element, "element");
        kotlin.jvm.internal.q.g(deserializer, "deserializer");
        return new M(bVar, element, discriminator, deserializer.getDescriptor()).G(deserializer);
    }
}
