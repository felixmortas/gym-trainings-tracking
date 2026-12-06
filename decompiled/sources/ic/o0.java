package ic;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o0 f29743a = new o0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.e f29744b = new h0("kotlin.String", gc.d.i.f28812a);

    private o0() {
    }

    @Override // p069ec.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String deserialize(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        return decoder.y();
    }

    @Override // p069ec.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(p111hc.f encoder, String value) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        kotlin.jvm.internal.q.g(value, "value");
        encoder.F(value);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return f29744b;
    }
}
