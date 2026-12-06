package kc;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
class N extends AbstractC2157d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f30891f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(jc.b json, Function1 nodeConsumer) {
        super(json, nodeConsumer, null);
        kotlin.jvm.internal.q.g(json, "json");
        kotlin.jvm.internal.q.g(nodeConsumer, "nodeConsumer");
        this.f30891f = new LinkedHashMap();
    }

    @Override // ic.q0, p111hc.d
    public void f(p097gc.e descriptor, int i10, p069ec.h serializer, Object obj) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        kotlin.jvm.internal.q.g(serializer, "serializer");
        if (obj != null || this.f30952d.i()) {
            super.f(descriptor, i10, serializer, obj);
        }
    }

    @Override // kc.AbstractC2157d
    public jc.i q0() {
        return new jc.v(this.f30891f);
    }

    @Override // kc.AbstractC2157d
    public void u0(String key, jc.i element) {
        kotlin.jvm.internal.q.g(key, "key");
        kotlin.jvm.internal.q.g(element, "element");
        this.f30891f.put(key, element);
    }

    protected final Map v0() {
        return this.f30891f;
    }
}
