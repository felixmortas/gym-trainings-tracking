package com.revenuecat.purchases.paywalls.components.common;

import ic.C;
import ic.D;
import ic.o0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class LocalizationKey$$serializer implements C {
    public static final LocalizationKey$$serializer INSTANCE;
    private static final /* synthetic */ D descriptor;

    static {
        LocalizationKey$$serializer localizationKey$$serializer = new LocalizationKey$$serializer();
        INSTANCE = localizationKey$$serializer;
        D d10 = new D("com.revenuecat.purchases.paywalls.components.common.LocalizationKey", localizationKey$$serializer);
        d10.l("value", false);
        descriptor = d10;
    }

    private LocalizationKey$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{o0.f29743a};
    }

    @Override // p069ec.a
    public /* bridge */ /* synthetic */ Object deserialize(e eVar) {
        return LocalizationKey.m279boximpl(m286deserialize4Zn71J0(eVar));
    }

    /* JADX INFO: renamed from: deserialize-4Zn71J0, reason: not valid java name */
    public String m286deserialize4Zn71J0(e decoder) {
        q.g(decoder, "decoder");
        return LocalizationKey.m280constructorimpl(decoder.r(getDescriptor()).y());
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public /* bridge */ /* synthetic */ void serialize(f fVar, Object obj) {
        m287serialize7v81vok(fVar, ((LocalizationKey) obj).m285unboximpl());
    }

    /* JADX INFO: renamed from: serialize-7v81vok, reason: not valid java name */
    public void m287serialize7v81vok(f encoder, String value) {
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
