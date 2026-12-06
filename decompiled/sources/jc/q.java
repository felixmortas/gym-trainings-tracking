package jc;

import Rb.D;
import kc.F;
import kotlin.jvm.internal.K;
import p293vb.B;

/* JADX INFO: loaded from: classes3.dex */
final class q implements p069ec.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f30617a = new q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p097gc.e f30618b = p097gc.h.a("kotlinx.serialization.json.JsonLiteral", gc.d.i.f28812a);

    private q() {
    }

    @Override // p069ec.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public p deserialize(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        i iVarG = l.d(decoder).g();
        if (iVarG instanceof p) {
            return (p) iVarG;
        }
        throw F.f(-1, "Unexpected JSON element, expected JsonLiteral, had " + K.b(iVarG.getClass()), iVarG.toString());
    }

    @Override // p069ec.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(p111hc.f encoder, p value) {
        kotlin.jvm.internal.q.g(encoder, "encoder");
        kotlin.jvm.internal.q.g(value, "value");
        l.h(encoder);
        if (value.c()) {
            encoder.F(value.b());
            return;
        }
        if (value.e() != null) {
            encoder.n(value.e()).F(value.b());
            return;
        }
        Long lN = Rb.m.n(value.b());
        if (lN != null) {
            encoder.p(lN.longValue());
            return;
        }
        B bH = D.h(value.b());
        if (bH != null) {
            encoder.n(p083fc.a.C(B.f36848b).getDescriptor()).p(bH.g());
            return;
        }
        Double dI = Rb.m.i(value.b());
        if (dI != null) {
            encoder.g(dI.doubleValue());
            return;
        }
        Boolean boolT0 = Rb.m.T0(value.b());
        if (boolT0 != null) {
            encoder.v(boolT0.booleanValue());
        } else {
            encoder.F(value.b());
        }
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return f30618b;
    }
}
