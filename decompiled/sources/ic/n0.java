package ic;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n0 f29739a = new n0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.e f29740b = new h0("kotlin.Short", gc.d.h.f28811a);

    private n0() {
    }

    @Override // p069ec.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Short deserialize(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        return Short.valueOf(decoder.s());
    }

    public void b(p111hc.f encoder, short s10) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        encoder.u(s10);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return f29740b;
    }

    @Override // p069ec.h
    public /* bridge */ /* synthetic */ void serialize(p111hc.f fVar, Object obj) {
        b(fVar, ((Number) obj).shortValue());
    }
}
