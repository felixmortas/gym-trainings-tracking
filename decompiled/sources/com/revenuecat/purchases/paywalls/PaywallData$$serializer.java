package com.revenuecat.purchases.paywalls;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.revenuecat.purchases.utils.serializers.GoogleListSerializer;
import com.revenuecat.purchases.utils.serializers.URLSerializer;
import ic.C;
import ic.C2038b0;
import ic.H;
import ic.k0;
import ic.o0;
import java.net.URL;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class PaywallData$$serializer implements C {
    public static final PaywallData$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PaywallData$$serializer paywallData$$serializer = new PaywallData$$serializer();
        INSTANCE = paywallData$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.PaywallData", paywallData$$serializer, 9);
        c2038b0.l("id", true);
        c2038b0.l("template_name", false);
        c2038b0.l("config", false);
        c2038b0.l("asset_base_url", false);
        c2038b0.l("revision", true);
        c2038b0.l("localized_strings", false);
        c2038b0.l("localized_strings_by_tier", true);
        c2038b0.l("zero_decimal_place_countries", true);
        c2038b0.l("default_locale", true);
        descriptor = c2038b0;
    }

    private PaywallData$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b[] bVarArr = PaywallData.$childSerializers;
        o0 o0Var = o0.f29743a;
        return new b[]{a.p(o0Var), o0Var, PaywallData$Configuration$$serializer.INSTANCE, URLSerializer.INSTANCE, H.f29665a, bVarArr[5], bVarArr[6], GoogleListSerializer.INSTANCE, a.p(o0Var)};
    }

    @Override // p069ec.a
    public PaywallData deserialize(e decoder) {
        int i10;
        Map map;
        List list;
        Map map2;
        String str;
        URL url;
        PaywallData.Configuration configuration;
        int i11;
        String str2;
        String str3;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = PaywallData.$childSerializers;
        int i12 = 7;
        int i13 = 8;
        int i14 = 6;
        if (cVarB.o()) {
            o0 o0Var = o0.f29743a;
            String str4 = (String) cVarB.j(descriptor2, 0, o0Var, null);
            String strP = cVarB.p(descriptor2, 1);
            PaywallData.Configuration configuration2 = (PaywallData.Configuration) cVarB.C(descriptor2, 2, PaywallData$Configuration$$serializer.INSTANCE, null);
            URL url2 = (URL) cVarB.C(descriptor2, 3, URLSerializer.INSTANCE, null);
            int iF = cVarB.F(descriptor2, 4);
            Map map3 = (Map) cVarB.C(descriptor2, 5, bVarArr[5], null);
            Map map4 = (Map) cVarB.C(descriptor2, 6, bVarArr[6], null);
            List list2 = (List) cVarB.C(descriptor2, 7, GoogleListSerializer.INSTANCE, null);
            map = map4;
            str = (String) cVarB.j(descriptor2, 8, o0Var, null);
            list = list2;
            url = url2;
            i10 = 511;
            i11 = iF;
            configuration = configuration2;
            map2 = map3;
            str3 = strP;
            str2 = str4;
        } else {
            int i15 = 5;
            boolean z10 = true;
            int i16 = 0;
            Map map5 = null;
            List list3 = null;
            Map map6 = null;
            String str5 = null;
            URL url3 = null;
            String str6 = null;
            String strP2 = null;
            int iF2 = 0;
            PaywallData.Configuration configuration3 = null;
            while (z10) {
                int i17 = i14;
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z10 = false;
                        i13 = 8;
                        i14 = 6;
                        i15 = 5;
                        break;
                    case 0:
                        str6 = (String) cVarB.j(descriptor2, 0, o0.f29743a, str6);
                        i16 |= 1;
                        i12 = 7;
                        i13 = 8;
                        i14 = 6;
                        i15 = 5;
                        break;
                    case 1:
                        strP2 = cVarB.p(descriptor2, 1);
                        i16 |= 2;
                        i12 = 7;
                        i13 = 8;
                        i14 = 6;
                        i15 = 5;
                        break;
                    case 2:
                        configuration3 = (PaywallData.Configuration) cVarB.C(descriptor2, 2, PaywallData$Configuration$$serializer.INSTANCE, configuration3);
                        i16 |= 4;
                        i12 = 7;
                        i13 = 8;
                        i14 = 6;
                        i15 = 5;
                        break;
                    case 3:
                        url3 = (URL) cVarB.C(descriptor2, 3, URLSerializer.INSTANCE, url3);
                        i16 |= 8;
                        i12 = 7;
                        i13 = 8;
                        i14 = 6;
                        i15 = 5;
                        break;
                    case 4:
                        iF2 = cVarB.F(descriptor2, 4);
                        i16 |= 16;
                        i12 = 7;
                        i14 = 6;
                        break;
                    case 5:
                        map6 = (Map) cVarB.C(descriptor2, i15, bVarArr[i15], map6);
                        i16 |= 32;
                        i12 = 7;
                        i14 = 6;
                        break;
                    case 6:
                        map5 = (Map) cVarB.C(descriptor2, i17, bVarArr[i17], map5);
                        i16 |= 64;
                        i14 = i17;
                        i12 = 7;
                        break;
                    case 7:
                        list3 = (List) cVarB.C(descriptor2, i12, GoogleListSerializer.INSTANCE, list3);
                        i16 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        i14 = i17;
                        break;
                    case 8:
                        str5 = (String) cVarB.j(descriptor2, i13, o0.f29743a, str5);
                        i16 |= 256;
                        i14 = i17;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            i10 = i16;
            map = map5;
            list = list3;
            map2 = map6;
            str = str5;
            url = url3;
            configuration = configuration3;
            i11 = iF2;
            str2 = str6;
            str3 = strP2;
        }
        cVarB.c(descriptor2);
        return new PaywallData(i10, str2, str3, configuration, url, i11, map2, map, list, str, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PaywallData value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PaywallData.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
