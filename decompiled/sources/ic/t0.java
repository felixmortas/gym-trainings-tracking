package ic;

import kotlin.jvm.internal.C2182d;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0 f29763a = new t0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.e f29764b = E.a("kotlin.UByte", p083fc.a.s(C2182d.f31002a));

    private t0() {
    }

    public byte a(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        return p293vb.x.b(decoder.r(getDescriptor()).E());
    }

    public void b(p111hc.f encoder, byte b10) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        encoder.n(getDescriptor()).h(b10);
    }

    @Override // p069ec.a
    public /* bridge */ /* synthetic */ Object deserialize(p111hc.e eVar) {
        return p293vb.x.a(a(eVar));
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return f29764b;
    }

    @Override // p069ec.h
    public /* bridge */ /* synthetic */ void serialize(p111hc.f fVar, Object obj) {
        b(fVar, ((p293vb.x) obj).g());
    }
}
