package kc;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
final class P extends AbstractC2157d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayList f30895f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(jc.b json, Function1 nodeConsumer) {
        super(json, nodeConsumer, null);
        kotlin.jvm.internal.q.g(json, "json");
        kotlin.jvm.internal.q.g(nodeConsumer, "nodeConsumer");
        this.f30895f = new ArrayList();
    }

    @Override // kc.AbstractC2157d, ic.T
    protected String a0(p097gc.e descriptor, int i10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return String.valueOf(i10);
    }

    @Override // kc.AbstractC2157d
    public jc.i q0() {
        return new jc.c(this.f30895f);
    }

    @Override // kc.AbstractC2157d
    public void u0(String key, jc.i element) {
        kotlin.jvm.internal.q.g(key, "key");
        kotlin.jvm.internal.q.g(element, "element");
        this.f30895f.add(Integer.parseInt(key), element);
    }
}
