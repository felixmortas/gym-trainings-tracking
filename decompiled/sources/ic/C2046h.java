package ic;

/* JADX INFO: renamed from: ic.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2046h implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2046h f29720a = new C2046h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.e f29721b = new h0("kotlin.Boolean", gc.d.a.f28804a);

    private C2046h() {
    }

    @Override // p069ec.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean deserialize(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        return Boolean.valueOf(decoder.v());
    }

    public void b(p111hc.f encoder, boolean z10) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        encoder.v(z10);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return f29721b;
    }

    @Override // p069ec.h
    public /* bridge */ /* synthetic */ void serialize(p111hc.f fVar, Object obj) {
        b(fVar, ((Boolean) obj).booleanValue());
    }
}
