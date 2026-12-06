package ic;

/* JADX INFO: renamed from: ic.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2049k implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2049k f29731a = new C2049k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.e f29732b = new h0("kotlin.Byte", gc.d.b.f28805a);

    private C2049k() {
    }

    @Override // p069ec.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Byte deserialize(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        return Byte.valueOf(decoder.E());
    }

    public void b(p111hc.f encoder, byte b10) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        encoder.h(b10);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return f29732b;
    }

    @Override // p069ec.h
    public /* bridge */ /* synthetic */ void serialize(p111hc.f fVar, Object obj) {
        b(fVar, ((Number) obj).byteValue());
    }
}
