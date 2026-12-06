package ic;

/* JADX INFO: loaded from: classes3.dex */
public final class C0 implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0 f29656a = new C0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.e f29657b = E.a("kotlin.UShort", p083fc.a.y(kotlin.jvm.internal.M.f30997a));

    private C0() {
    }

    public short a(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        return p293vb.E.b(decoder.r(getDescriptor()).s());
    }

    public void b(p111hc.f encoder, short s10) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        encoder.n(getDescriptor()).u(s10);
    }

    @Override // p069ec.a
    public /* bridge */ /* synthetic */ Object deserialize(p111hc.e eVar) {
        return p293vb.E.a(a(eVar));
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return f29657b;
    }

    @Override // p069ec.h
    public /* bridge */ /* synthetic */ void serialize(p111hc.f fVar, Object obj) {
        b(fVar, ((p293vb.E) obj).g());
    }
}
