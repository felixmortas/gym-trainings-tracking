package ic;

/* JADX INFO: renamed from: ic.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2057t implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2057t f29761a = new C2057t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.e f29762b = new h0("kotlin.Double", p097gc.d.C0548d.f28807a);

    private C2057t() {
    }

    @Override // p069ec.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Double deserialize(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        return Double.valueOf(decoder.u());
    }

    public void b(p111hc.f encoder, double d10) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        encoder.g(d10);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return f29762b;
    }

    @Override // p069ec.h
    public /* bridge */ /* synthetic */ void serialize(p111hc.f fVar, Object obj) {
        b(fVar, ((Number) obj).doubleValue());
    }
}
