package kc;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
final class J extends AbstractC2157d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private jc.i f30883f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(jc.b json, Function1 nodeConsumer) {
        super(json, nodeConsumer, null);
        kotlin.jvm.internal.q.g(json, "json");
        kotlin.jvm.internal.q.g(nodeConsumer, "nodeConsumer");
        Y("primitive");
    }

    @Override // kc.AbstractC2157d
    public jc.i q0() {
        jc.i iVar = this.f30883f;
        if (iVar != null) {
            return iVar;
        }
        throw new IllegalArgumentException("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?");
    }

    @Override // kc.AbstractC2157d
    public void u0(String key, jc.i element) {
        kotlin.jvm.internal.q.g(key, "key");
        kotlin.jvm.internal.q.g(element, "element");
        if (key != "primitive") {
            throw new IllegalArgumentException("This output can only consume primitives with 'primitive' tag");
        }
        if (this.f30883f != null) {
            throw new IllegalArgumentException("Primitive element was already recorded. Does call to .encodeXxx happen more than once?");
        }
        this.f30883f = element;
        r0().invoke(element);
    }
}
