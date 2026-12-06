package com.revenuecat.purchases;

import ic.C;
import ic.D;
import ic.o0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class FontAlias$$serializer implements C {
    public static final FontAlias$$serializer INSTANCE;
    private static final /* synthetic */ D descriptor;

    static {
        FontAlias$$serializer fontAlias$$serializer = new FontAlias$$serializer();
        INSTANCE = fontAlias$$serializer;
        D d10 = new D("com.revenuecat.purchases.FontAlias", fontAlias$$serializer);
        d10.l("value", false);
        descriptor = d10;
    }

    private FontAlias$$serializer() {
    }

    @Override // ic.C
    public p069ec.b[] childSerializers() {
        return new p069ec.b[]{o0.f29743a};
    }

    @Override // p069ec.a
    public /* bridge */ /* synthetic */ Object deserialize(p111hc.e eVar) {
        return FontAlias.m69boximpl(m76deserializezxJdh0Q(eVar));
    }

    /* JADX INFO: renamed from: deserialize-zxJdh0Q, reason: not valid java name */
    public String m76deserializezxJdh0Q(p111hc.e decoder) {
        q.g(decoder, "decoder");
        return FontAlias.m70constructorimpl(decoder.r(getDescriptor()).y());
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public /* bridge */ /* synthetic */ void serialize(p111hc.f fVar, Object obj) {
        m77serializepDyximM(fVar, ((FontAlias) obj).m75unboximpl());
    }

    /* JADX INFO: renamed from: serialize-pDyximM, reason: not valid java name */
    public void m77serializepDyximM(p111hc.f encoder, String value) {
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
