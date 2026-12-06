package com.revenuecat.purchases.paywalls.components.common;

import ic.C;
import ic.D;
import ic.o0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class LocaleId$$serializer implements C {
    public static final LocaleId$$serializer INSTANCE;
    private static final /* synthetic */ D descriptor;

    static {
        LocaleId$$serializer localeId$$serializer = new LocaleId$$serializer();
        INSTANCE = localeId$$serializer;
        D d10 = new D("com.revenuecat.purchases.paywalls.components.common.LocaleId", localeId$$serializer);
        d10.l("value", false);
        descriptor = d10;
    }

    private LocaleId$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{o0.f29743a};
    }

    @Override // p069ec.a
    public /* bridge */ /* synthetic */ Object deserialize(e eVar) {
        return LocaleId.m243boximpl(m250deserialize8pYHj4M(eVar));
    }

    /* JADX INFO: renamed from: deserialize-8pYHj4M, reason: not valid java name */
    public String m250deserialize8pYHj4M(e decoder) {
        q.g(decoder, "decoder");
        return LocaleId.m244constructorimpl(decoder.r(getDescriptor()).y());
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public /* bridge */ /* synthetic */ void serialize(f fVar, Object obj) {
        m251serialize64pKzr8(fVar, ((LocaleId) obj).m249unboximpl());
    }

    /* JADX INFO: renamed from: serialize-64pKzr8, reason: not valid java name */
    public void m251serialize64pKzr8(f encoder, String value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        f fVarN = encoder.n(getDescriptor());
        if (fVarN == null) {
            return;
        }
        fVarN.F(value);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
