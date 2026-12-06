package kc;

/* JADX INFO: loaded from: classes3.dex */
final class O extends AbstractC2156c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final jc.c f30892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f30893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f30894h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(jc.b json, jc.c value) {
        super(json, value, null);
        kotlin.jvm.internal.q.g(json, "json");
        kotlin.jvm.internal.q.g(value, "value");
        this.f30892f = value;
        this.f30893g = s0().size();
        this.f30894h = -1;
    }

    @Override // ic.S
    protected String a0(p097gc.e descriptor, int i10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return String.valueOf(i10);
    }

    @Override // kc.AbstractC2156c
    protected jc.i e0(String tag) {
        kotlin.jvm.internal.q.g(tag, "tag");
        return s0().get(Integer.parseInt(tag));
    }

    @Override // p111hc.c
    public int q(p097gc.e descriptor) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        int i10 = this.f30894h;
        if (i10 >= this.f30893g - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.f30894h = i11;
        return i11;
    }

    @Override // kc.AbstractC2156c
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public jc.c s0() {
        return this.f30892f;
    }
}
