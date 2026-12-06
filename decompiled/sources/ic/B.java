package ic;

/* JADX INFO: loaded from: classes3.dex */
public final class B implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f29653a = new B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.e f29654b = new h0("kotlin.Float", gc.d.e.f28808a);

    private B() {
    }

    @Override // p069ec.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float deserialize(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        return Float.valueOf(decoder.t());
    }

    public void b(p111hc.f encoder, float f10) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        encoder.x(f10);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return f29654b;
    }

    @Override // p069ec.h
    public /* bridge */ /* synthetic */ void serialize(p111hc.f fVar, Object obj) {
        b(fVar, ((Number) obj).floatValue());
    }
}
