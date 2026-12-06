package ic;

/* JADX INFO: renamed from: ic.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2058u implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2058u f29765a = new C2058u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.e f29766b = new h0("kotlin.time.Duration", gc.d.i.f28812a);

    private C2058u() {
    }

    public long a(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        return Sb.a.f7295b.c(decoder.y());
    }

    public void b(p111hc.f encoder, long j10) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        encoder.F(Sb.a.H(j10));
    }

    @Override // p069ec.a
    public /* bridge */ /* synthetic */ Object deserialize(p111hc.e eVar) {
        return Sb.a.f(a(eVar));
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return f29766b;
    }

    @Override // p069ec.h
    public /* bridge */ /* synthetic */ void serialize(p111hc.f fVar, Object obj) {
        b(fVar, ((Sb.a) obj).L());
    }
}
