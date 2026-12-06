package Ab;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.c f567a;

    public a(g.c key) {
        q.g(key, "key");
        this.f567a = key;
    }

    @Override // Ab.g
    public g N0(g.c cVar) {
        return g.b.a.c(this, cVar);
    }

    @Override // Ab.g.b, Ab.g
    public g.b d(g.c cVar) {
        return g.b.a.b(this, cVar);
    }

    @Override // Ab.g
    public Object g1(Object obj, Function2 function2) {
        return g.b.a.a(this, obj, function2);
    }

    @Override // Ab.g.b
    public g.c getKey() {
        return this.f567a;
    }

    @Override // Ab.g
    public g i0(g gVar) {
        return g.b.a.d(this, gVar);
    }
}
