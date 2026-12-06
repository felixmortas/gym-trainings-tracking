package Ab;

import java.io.Serializable;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements g, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f580a = new h();
    private static final long serialVersionUID = 0;

    private h() {
    }

    private final Object readResolve() {
        return f580a;
    }

    @Override // Ab.g
    public g N0(g.c key) {
        q.g(key, "key");
        return this;
    }

    @Override // Ab.g
    public g.b d(g.c key) {
        q.g(key, "key");
        return null;
    }

    @Override // Ab.g
    public Object g1(Object obj, Function2 operation) {
        q.g(operation, "operation");
        return obj;
    }

    public int hashCode() {
        return 0;
    }

    @Override // Ab.g
    public g i0(g context) {
        q.g(context, "context");
        return context;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }
}
