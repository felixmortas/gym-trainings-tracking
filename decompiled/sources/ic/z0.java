package ic;

/* JADX INFO: loaded from: classes3.dex */
public final class z0 implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z0 f29793a = new z0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.e f29794b = E.a("kotlin.ULong", p083fc.a.x(kotlin.jvm.internal.s.f31016a));

    private z0() {
    }

    public long a(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        return p293vb.B.b(decoder.r(getDescriptor()).m());
    }

    public void b(p111hc.f encoder, long j10) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        encoder.n(getDescriptor()).p(j10);
    }

    @Override // p069ec.a
    public /* bridge */ /* synthetic */ Object deserialize(p111hc.e eVar) {
        return p293vb.B.a(a(eVar));
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return f29794b;
    }

    @Override // p069ec.h
    public /* bridge */ /* synthetic */ void serialize(p111hc.f fVar, Object obj) {
        b(fVar, ((p293vb.B) obj).g());
    }
}
