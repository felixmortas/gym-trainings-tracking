package ic;

/* JADX INFO: loaded from: classes3.dex */
public final class W implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final W f29686a = new W();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.e f29687b = V.f29683a;

    private W() {
    }

    @Override // p069ec.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void deserialize(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        throw new p069ec.g("'kotlin.Nothing' does not have instances");
    }

    @Override // p069ec.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(p111hc.f encoder, Void value) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        kotlin.jvm.internal.q.g(value, "value");
        throw new p069ec.g("'kotlin.Nothing' cannot be serialized");
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return f29687b;
    }
}
