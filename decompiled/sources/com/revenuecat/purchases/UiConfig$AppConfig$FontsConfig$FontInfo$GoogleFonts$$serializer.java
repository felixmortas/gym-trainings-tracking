package com.revenuecat.purchases;

import ic.C;
import ic.C2038b0;
import ic.o0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class UiConfig$AppConfig$FontsConfig$FontInfo$GoogleFonts$$serializer implements C {
    public static final UiConfig$AppConfig$FontsConfig$FontInfo$GoogleFonts$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        UiConfig$AppConfig$FontsConfig$FontInfo$GoogleFonts$$serializer uiConfig$AppConfig$FontsConfig$FontInfo$GoogleFonts$$serializer = new UiConfig$AppConfig$FontsConfig$FontInfo$GoogleFonts$$serializer();
        INSTANCE = uiConfig$AppConfig$FontsConfig$FontInfo$GoogleFonts$$serializer;
        C2038b0 c2038b0 = new C2038b0("google_fonts", uiConfig$AppConfig$FontsConfig$FontInfo$GoogleFonts$$serializer, 1);
        c2038b0.l("value", false);
        descriptor = c2038b0;
    }

    private UiConfig$AppConfig$FontsConfig$FontInfo$GoogleFonts$$serializer() {
    }

    @Override // ic.C
    public p069ec.b[] childSerializers() {
        return new p069ec.b[]{o0.f29743a};
    }

    @Override // p069ec.a
    public UiConfig.AppConfig.FontsConfig.FontInfo.GoogleFonts deserialize(p111hc.e decoder) {
        String strP;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        p111hc.c cVarB = decoder.b(descriptor2);
        int i10 = 1;
        if (cVarB.o()) {
            strP = cVarB.p(descriptor2, 0);
        } else {
            boolean z10 = true;
            int i11 = 0;
            strP = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else {
                    if (iQ != 0) {
                        throw new p069ec.j(iQ);
                    }
                    strP = cVarB.p(descriptor2, 0);
                    i11 = 1;
                }
            }
            i10 = i11;
        }
        cVarB.c(descriptor2);
        return new UiConfig.AppConfig.FontsConfig.FontInfo.GoogleFonts(i10, strP, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(p111hc.f encoder, UiConfig.AppConfig.FontsConfig.FontInfo.GoogleFonts value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        p111hc.d dVarB = encoder.b(descriptor2);
        dVarB.j(descriptor2, 0, value.value);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public p069ec.b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
