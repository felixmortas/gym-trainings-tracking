package ic;

/* JADX INFO: loaded from: classes3.dex */
public final class D0 implements p069ec.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final D0 f29659b = new D0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Y f29660a = new Y("kotlin.Unit", p293vb.H.f36859a);

    private D0() {
    }

    public void a(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        this.f29660a.deserialize(decoder);
    }

    @Override // p069ec.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(p111hc.f encoder, p293vb.H value) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        kotlin.jvm.internal.q.g(value, "value");
        this.f29660a.serialize(encoder, value);
    }

    @Override // p069ec.a
    public /* bridge */ /* synthetic */ Object deserialize(p111hc.e eVar) {
        a(eVar);
        return p293vb.H.f36859a;
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return this.f29660a.getDescriptor();
    }
}
