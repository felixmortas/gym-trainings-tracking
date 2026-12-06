package Ab;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function1 f568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g.c f569b;

    public b(g.c baseKey, Function1 safeCast) {
        q.g(baseKey, "baseKey");
        q.g(safeCast, "safeCast");
        this.f568a = safeCast;
        this.f569b = baseKey instanceof b ? ((b) baseKey).f569b : baseKey;
    }

    public final boolean a(g.c key) {
        q.g(key, "key");
        return key == this || this.f569b == key;
    }

    public final g.b b(g.b element) {
        q.g(element, "element");
        return (g.b) this.f568a.invoke(element);
    }
}
