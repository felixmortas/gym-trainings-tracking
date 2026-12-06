package ic;

/* JADX INFO: loaded from: classes3.dex */
public final class H implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H f29665a = new H();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.e f29666b = new h0("kotlin.Int", gc.d.f.f28809a);

    private H() {
    }

    @Override // p069ec.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer deserialize(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        return Integer.valueOf(decoder.h());
    }

    public void b(p111hc.f encoder, int i10) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        encoder.D(i10);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return f29666b;
    }

    @Override // p069ec.h
    public /* bridge */ /* synthetic */ void serialize(p111hc.f fVar, Object obj) {
        b(fVar, ((Number) obj).intValue());
    }
}
