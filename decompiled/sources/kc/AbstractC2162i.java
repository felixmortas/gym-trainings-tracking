package kc;

/* JADX INFO: renamed from: kc.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2162i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f30969a;

    static {
        Object objB;
        try {
            vb.r.a aVar = p293vb.r.f36884b;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            kotlin.jvm.internal.q.f(property, "getProperty(...)");
            objB = p293vb.r.b(Rb.m.l(property));
        } catch (Throwable th) {
            vb.r.a aVar2 = p293vb.r.f36884b;
            objB = p293vb.r.b(p293vb.s.a(th));
        }
        if (p293vb.r.g(objB)) {
            objB = null;
        }
        Integer num = (Integer) objB;
        f30969a = num != null ? num.intValue() : 2097152;
    }
}
