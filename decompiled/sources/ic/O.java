package ic;

/* JADX INFO: loaded from: classes3.dex */
public final class O implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O f29673a = new O();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.e f29674b = new h0("kotlin.Long", gc.d.g.f28810a);

    private O() {
    }

    @Override // p069ec.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Long deserialize(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        return Long.valueOf(decoder.m());
    }

    public void b(p111hc.f encoder, long j10) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        encoder.p(j10);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return f29674b;
    }

    @Override // p069ec.h
    public /* bridge */ /* synthetic */ void serialize(p111hc.f fVar, Object obj) {
        b(fVar, ((Number) obj).longValue());
    }
}
