package kc;

import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: kc.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2177y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f30982a = AbstractC2176x.a(16);

    /* JADX INFO: renamed from: kc.y$a */
    public static final class a {
    }

    public final Object a(p097gc.e descriptor, a key) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        kotlin.jvm.internal.q.g(key, "key");
        Map map = (Map) this.f30982a.get(descriptor);
        Object obj = map != null ? map.get(key) : null;
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public final Object b(p097gc.e descriptor, a key, Function0 defaultValue) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        kotlin.jvm.internal.q.g(key, "key");
        kotlin.jvm.internal.q.g(defaultValue, "defaultValue");
        Object objA = a(descriptor, key);
        if (objA != null) {
            return objA;
        }
        Object objInvoke = defaultValue.invoke();
        c(descriptor, key, objInvoke);
        return objInvoke;
    }

    public final void c(p097gc.e descriptor, a key, Object value) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        kotlin.jvm.internal.q.g(key, "key");
        kotlin.jvm.internal.q.g(value, "value");
        Map map = this.f30982a;
        Object objA = map.get(descriptor);
        if (objA == null) {
            objA = AbstractC2176x.a(2);
            map.put(descriptor, objA);
        }
        ((Map) objA).put(key, value);
    }
}
