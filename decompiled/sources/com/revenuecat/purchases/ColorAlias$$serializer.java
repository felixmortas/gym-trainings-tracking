package com.revenuecat.purchases;

import ic.C;
import ic.D;
import ic.o0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class ColorAlias$$serializer implements C {
    public static final ColorAlias$$serializer INSTANCE;
    private static final /* synthetic */ D descriptor;

    static {
        ColorAlias$$serializer colorAlias$$serializer = new ColorAlias$$serializer();
        INSTANCE = colorAlias$$serializer;
        D d10 = new D("com.revenuecat.purchases.ColorAlias", colorAlias$$serializer);
        d10.l("value", false);
        descriptor = d10;
    }

    private ColorAlias$$serializer() {
    }

    @Override // ic.C
    public p069ec.b[] childSerializers() {
        return new p069ec.b[]{o0.f29743a};
    }

    @Override // p069ec.a
    public /* bridge */ /* synthetic */ Object deserialize(p111hc.e eVar) {
        return ColorAlias.m50boximpl(m57deserializeQzpnlxU(eVar));
    }

    /* JADX INFO: renamed from: deserialize-QzpnlxU, reason: not valid java name */
    public String m57deserializeQzpnlxU(p111hc.e decoder) {
        q.g(decoder, "decoder");
        return ColorAlias.m51constructorimpl(decoder.r(getDescriptor()).y());
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public /* bridge */ /* synthetic */ void serialize(p111hc.f fVar, Object obj) {
        m58serializevLxeDZI(fVar, ((ColorAlias) obj).m56unboximpl());
    }

    /* JADX INFO: renamed from: serialize-vLxeDZI, reason: not valid java name */
    public void m58serializevLxeDZI(p111hc.f encoder, String value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p111hc.f fVarN = encoder.n(getDescriptor());
        if (fVarN == null) {
            return;
        }
        fVarN.F(value);
    }

    @Override // ic.C
    public p069ec.b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
