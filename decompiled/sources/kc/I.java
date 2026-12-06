package kc;

/* JADX INFO: loaded from: classes3.dex */
final class I extends AbstractC2156c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final jc.i f30882f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(jc.b json, jc.i value) {
        super(json, value, null);
        kotlin.jvm.internal.q.g(json, "json");
        kotlin.jvm.internal.q.g(value, "value");
        this.f30882f = value;
        X("primitive");
    }

    @Override // kc.AbstractC2156c
    protected jc.i e0(String tag) {
        kotlin.jvm.internal.q.g(tag, "tag");
        if (tag == "primitive") {
            return s0();
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag");
    }

    @Override // p111hc.c
    public int q(p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return 0;
    }

    @Override // kc.AbstractC2156c
    public jc.i s0() {
        return this.f30882f;
    }
}
