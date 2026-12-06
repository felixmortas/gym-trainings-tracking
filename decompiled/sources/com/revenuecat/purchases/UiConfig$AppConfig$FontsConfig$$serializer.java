package com.revenuecat.purchases;

import ic.C;
import ic.C2038b0;
import io.sentry.ProfileChunk;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class UiConfig$AppConfig$FontsConfig$$serializer implements C {
    public static final UiConfig$AppConfig$FontsConfig$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        UiConfig$AppConfig$FontsConfig$$serializer uiConfig$AppConfig$FontsConfig$$serializer = new UiConfig$AppConfig$FontsConfig$$serializer();
        INSTANCE = uiConfig$AppConfig$FontsConfig$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.UiConfig.AppConfig.FontsConfig", uiConfig$AppConfig$FontsConfig$$serializer, 1);
        c2038b0.l(ProfileChunk.PLATFORM_ANDROID, false);
        descriptor = c2038b0;
    }

    private UiConfig$AppConfig$FontsConfig$$serializer() {
    }

    @Override // ic.C
    public p069ec.b[] childSerializers() {
        return new p069ec.b[]{UiConfig.AppConfig.FontsConfig.$childSerializers[0]};
    }

    @Override // p069ec.a
    public UiConfig.AppConfig.FontsConfig deserialize(p111hc.e decoder) {
        UiConfig.AppConfig.FontsConfig.FontInfo fontInfo;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        p111hc.c cVarB = decoder.b(descriptor2);
        p069ec.b[] bVarArr = UiConfig.AppConfig.FontsConfig.$childSerializers;
        int i10 = 1;
        if (cVarB.o()) {
            fontInfo = (UiConfig.AppConfig.FontsConfig.FontInfo) cVarB.C(descriptor2, 0, bVarArr[0], null);
        } else {
            boolean z10 = true;
            int i11 = 0;
            UiConfig.AppConfig.FontsConfig.FontInfo fontInfo2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else {
                    if (iQ != 0) {
                        throw new p069ec.j(iQ);
                    }
                    fontInfo2 = (UiConfig.AppConfig.FontsConfig.FontInfo) cVarB.C(descriptor2, 0, bVarArr[0], fontInfo2);
                    i11 = 1;
                }
            }
            fontInfo = fontInfo2;
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new UiConfig.AppConfig.FontsConfig(i10, fontInfo, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(p111hc.f encoder, UiConfig.AppConfig.FontsConfig value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        p111hc.d dVarB = encoder.b(descriptor2);
        dVarB.e(descriptor2, 0, UiConfig.AppConfig.FontsConfig.$childSerializers[0], value.f26368android);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public p069ec.b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
