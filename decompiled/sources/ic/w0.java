package ic;

/* JADX INFO: loaded from: classes3.dex */
public final class w0 implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w0 f29781a = new w0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.e f29782b = E.a("kotlin.UInt", p083fc.a.w(kotlin.jvm.internal.p.f31015a));

    private w0() {
    }

    public int a(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        return p293vb.z.b(decoder.r(getDescriptor()).h());
    }

    public void b(p111hc.f encoder, int i10) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        encoder.n(getDescriptor()).D(i10);
    }

    @Override // p069ec.a
    public /* bridge */ /* synthetic */ Object deserialize(p111hc.e eVar) {
        return p293vb.z.a(a(eVar));
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return f29782b;
    }

    @Override // p069ec.h
    public /* bridge */ /* synthetic */ void serialize(p111hc.f fVar, Object obj) {
        b(fVar, ((p293vb.z) obj).g());
    }
}
