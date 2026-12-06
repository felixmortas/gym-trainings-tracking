package com.revenuecat.purchases;

import com.revenuecat.purchases.paywalls.components.properties.FontStyle;
import com.revenuecat.purchases.paywalls.components.properties.FontStyleDeserializer;
import ic.C;
import ic.C2038b0;
import ic.H;
import ic.k0;
import ic.o0;
import io.sentry.protocol.Device;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class UiConfig$AppConfig$FontsConfig$FontInfo$Name$$serializer implements C {
    public static final UiConfig$AppConfig$FontsConfig$FontInfo$Name$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        UiConfig$AppConfig$FontsConfig$FontInfo$Name$$serializer uiConfig$AppConfig$FontsConfig$FontInfo$Name$$serializer = new UiConfig$AppConfig$FontsConfig$FontInfo$Name$$serializer();
        INSTANCE = uiConfig$AppConfig$FontsConfig$FontInfo$Name$$serializer;
        C2038b0 c2038b0 = new C2038b0("name", uiConfig$AppConfig$FontsConfig$FontInfo$Name$$serializer, 6);
        c2038b0.l("value", false);
        c2038b0.l("url", true);
        c2038b0.l("hash", true);
        c2038b0.l(Device.JsonKeys.FAMILY, true);
        c2038b0.l("weight", true);
        c2038b0.l("style", true);
        descriptor = c2038b0;
    }

    private UiConfig$AppConfig$FontsConfig$FontInfo$Name$$serializer() {
    }

    @Override // ic.C
    public p069ec.b[] childSerializers() {
        o0 o0Var = o0.f29743a;
        return new p069ec.b[]{o0Var, p083fc.a.p(o0Var), p083fc.a.p(o0Var), p083fc.a.p(o0Var), p083fc.a.p(H.f29665a), p083fc.a.p(FontStyleDeserializer.INSTANCE)};
    }

    @Override // p069ec.a
    public UiConfig.AppConfig.FontsConfig.FontInfo.Name deserialize(p111hc.e decoder) {
        int i10;
        String str;
        String str2;
        String str3;
        String str4;
        Integer num;
        FontStyle fontStyle;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        p111hc.c cVarB = decoder.b(descriptor2);
        String strP = null;
        if (cVarB.o()) {
            String strP2 = cVarB.p(descriptor2, 0);
            o0 o0Var = o0.f29743a;
            String str5 = (String) cVarB.j(descriptor2, 1, o0Var, null);
            String str6 = (String) cVarB.j(descriptor2, 2, o0Var, null);
            String str7 = (String) cVarB.j(descriptor2, 3, o0Var, null);
            Integer num2 = (Integer) cVarB.j(descriptor2, 4, H.f29665a, null);
            str = strP2;
            fontStyle = (FontStyle) cVarB.j(descriptor2, 5, FontStyleDeserializer.INSTANCE, null);
            str4 = str7;
            num = num2;
            str3 = str6;
            str2 = str5;
            i10 = 63;
        } else {
            boolean z10 = true;
            int i11 = 0;
            String str8 = null;
            String str9 = null;
            String str10 = null;
            Integer num3 = null;
            FontStyle fontStyle2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z10 = false;
                        continue;
                    case 0:
                        strP = cVarB.p(descriptor2, 0);
                        i11 |= 1;
                        continue;
                    case 1:
                        str8 = (String) cVarB.j(descriptor2, 1, o0.f29743a, str8);
                        i11 |= 2;
                        break;
                    case 2:
                        str9 = (String) cVarB.j(descriptor2, 2, o0.f29743a, str9);
                        i11 |= 4;
                        break;
                    case 3:
                        str10 = (String) cVarB.j(descriptor2, 3, o0.f29743a, str10);
                        i11 |= 8;
                        break;
                    case 4:
                        num3 = (Integer) cVarB.j(descriptor2, 4, H.f29665a, num3);
                        i11 |= 16;
                        break;
                    case 5:
                        fontStyle2 = (FontStyle) cVarB.j(descriptor2, 5, FontStyleDeserializer.INSTANCE, fontStyle2);
                        i11 |= 32;
                        break;
                    default:
                        throw new p069ec.j(iQ);
                }
            }
            i10 = i11;
            str = strP;
            str2 = str8;
            str3 = str9;
            str4 = str10;
            num = num3;
            fontStyle = fontStyle2;
        }
        cVarB.c(descriptor2);
        return new UiConfig.AppConfig.FontsConfig.FontInfo.Name(i10, str, str2, str3, str4, num, fontStyle, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(p111hc.f encoder, UiConfig.AppConfig.FontsConfig.FontInfo.Name value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        p111hc.d dVarB = encoder.b(descriptor2);
        UiConfig.AppConfig.FontsConfig.FontInfo.Name.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public p069ec.b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
