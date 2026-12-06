package jc;

import kc.F;
import kotlin.jvm.internal.K;

/* JADX INFO: loaded from: classes3.dex */
public final class z implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f30632a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.e f30633b = p097gc.h.d("kotlinx.serialization.json.JsonPrimitive", gc.d.i.f28812a, new p097gc.e[0], null, 8, null);

    private z() {
    }

    @Override // p069ec.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public y deserialize(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        i iVarG = l.d(decoder).g();
        if (iVarG instanceof y) {
            return (y) iVarG;
        }
        throw F.f(-1, "Unexpected JSON element, expected JsonPrimitive, had " + K.b(iVarG.getClass()), iVarG.toString());
    }

    @Override // p069ec.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(p111hc.f encoder, y value) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        kotlin.jvm.internal.q.g(value, "value");
        l.h(encoder);
        if (value instanceof t) {
            encoder.r(u.f30622a, t.INSTANCE);
        } else {
            encoder.r(q.f30617a, (p) value);
        }
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return f30633b;
    }
}
