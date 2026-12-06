package com.revenuecat.purchases.paywalls.components;

import com.revenuecat.purchases.paywalls.components.common.LocalizationKey;
import com.revenuecat.purchases.paywalls.components.common.LocalizationKey$$serializer;
import ic.C;
import ic.C2038b0;
import io.sentry.protocol.Request;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class ButtonComponent$Destination$PrivacyPolicy$$serializer implements C {
    public static final ButtonComponent$Destination$PrivacyPolicy$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        ButtonComponent$Destination$PrivacyPolicy$$serializer buttonComponent$Destination$PrivacyPolicy$$serializer = new ButtonComponent$Destination$PrivacyPolicy$$serializer();
        INSTANCE = buttonComponent$Destination$PrivacyPolicy$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.ButtonComponent.Destination.PrivacyPolicy", buttonComponent$Destination$PrivacyPolicy$$serializer, 2);
        c2038b0.l("urlLid", false);
        c2038b0.l(Request.JsonKeys.METHOD, false);
        descriptor = c2038b0;
    }

    private ButtonComponent$Destination$PrivacyPolicy$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{LocalizationKey$$serializer.INSTANCE, UrlMethodDeserializer.INSTANCE};
    }

    @Override // p069ec.a
    public ButtonComponent.Destination.PrivacyPolicy deserialize(e decoder) {
        String strM285unboximpl;
        ButtonComponent.UrlMethod urlMethod;
        int i10;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            LocalizationKey localizationKey = (LocalizationKey) cVarB.C(descriptor2, 0, LocalizationKey$$serializer.INSTANCE, null);
            strM285unboximpl = localizationKey != null ? localizationKey.m285unboximpl() : null;
            urlMethod = (ButtonComponent.UrlMethod) cVarB.C(descriptor2, 1, UrlMethodDeserializer.INSTANCE, null);
            i10 = 3;
        } else {
            boolean z10 = true;
            int i11 = 0;
            strM285unboximpl = null;
            ButtonComponent.UrlMethod urlMethod2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    LocalizationKey localizationKey2 = (LocalizationKey) cVarB.C(descriptor2, 0, LocalizationKey$$serializer.INSTANCE, strM285unboximpl != null ? LocalizationKey.m279boximpl(strM285unboximpl) : null);
                    strM285unboximpl = localizationKey2 != null ? localizationKey2.m285unboximpl() : null;
                    i11 |= 1;
                } else {
                    if (iQ != 1) {
                        throw new j(iQ);
                    }
                    urlMethod2 = (ButtonComponent.UrlMethod) cVarB.C(descriptor2, 1, UrlMethodDeserializer.INSTANCE, urlMethod2);
                    i11 |= 2;
                }
            }
            urlMethod = urlMethod2;
            i10 = i11;
        }
        String str = strM285unboximpl;
        cVarB.c(descriptor2);
        return new ButtonComponent.Destination.PrivacyPolicy(i10, str, urlMethod, null, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, ButtonComponent.Destination.PrivacyPolicy value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        ButtonComponent.Destination.PrivacyPolicy.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
