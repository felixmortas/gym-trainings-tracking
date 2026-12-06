package jc;

import kc.B;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f30622a = new u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.e f30623b = p097gc.h.d("kotlinx.serialization.json.JsonNull", gc.i.b.f28835a, new p097gc.e[0], null, 8, null);

    private u() {
    }

    @Override // p069ec.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public t deserialize(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        l.g(decoder);
        if (decoder.B()) {
            throw new B("Expected 'null' literal");
        }
        decoder.k();
        return t.INSTANCE;
    }

    @Override // p069ec.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(p111hc.f encoder, t value) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        kotlin.jvm.internal.q.g(value, "value");
        l.h(encoder);
        encoder.t();
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return f30623b;
    }
}
