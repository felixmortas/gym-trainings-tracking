package ic;

/* JADX INFO: renamed from: ic.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2053o implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2053o f29741a = new C2053o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.e f29742b = new h0("kotlin.Char", gc.d.c.f28806a);

    private C2053o() {
    }

    @Override // p069ec.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Character deserialize(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        return Character.valueOf(decoder.w());
    }

    public void b(p111hc.f encoder, char c10) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        encoder.y(c10);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return f29742b;
    }

    @Override // p069ec.h
    public /* bridge */ /* synthetic */ void serialize(p111hc.f fVar, Object obj) {
        b(fVar, ((Character) obj).charValue());
    }
}
