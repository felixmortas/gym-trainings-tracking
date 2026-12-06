package com.revenuecat.purchases.paywalls.components.common;

import com.facebook.react.uimanager.Spacing;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.revenuecat.purchases.utils.serializers.GoogleListSerializer;
import com.revenuecat.purchases.utils.serializers.URLSerializer;
import ic.C;
import ic.C2038b0;
import ic.H;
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
public final class PaywallComponentsData$$serializer implements C {
    public static final PaywallComponentsData$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PaywallComponentsData$$serializer paywallComponentsData$$serializer = new PaywallComponentsData$$serializer();
        INSTANCE = paywallComponentsData$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.components.common.PaywallComponentsData", paywallComponentsData$$serializer, 10);
        c2038b0.l("id", true);
        c2038b0.l("template_name", false);
        c2038b0.l("asset_base_url", false);
        c2038b0.l("components_config", false);
        c2038b0.l("components_localizations", false);
        c2038b0.l("default_locale", false);
        c2038b0.l("revision", true);
        c2038b0.l("zero_decimal_place_countries", true);
        c2038b0.l("exit_offers", true);
        c2038b0.l("play_store_product_change_mode", true);
        descriptor = c2038b0;
    }

    private PaywallComponentsData$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b[] bVarArr = PaywallComponentsData.$childSerializers;
        o0 o0Var = o0.f29743a;
        return new b[]{a.p(o0Var), o0Var, URLSerializer.INSTANCE, ComponentsConfig$$serializer.INSTANCE, bVarArr[4], LocaleId$$serializer.INSTANCE, H.f29665a, GoogleListSerializer.INSTANCE, a.p(ExitOffers$$serializer.INSTANCE), a.p(ProductChangeConfigSerializer.INSTANCE)};
    }

    @Override // p069ec.a
    public PaywallComponentsData deserialize(e decoder) {
        Map map;
        URL url;
        int i10;
        ExitOffers exitOffers;
        ComponentsConfig componentsConfig;
        List list;
        ProductChangeConfig productChangeConfig;
        String str;
        int i11;
        String str2;
        String str3;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = PaywallComponentsData.$childSerializers;
        int i12 = 9;
        int i13 = 7;
        int i14 = 6;
        int i15 = 4;
        ProductChangeConfig productChangeConfig2 = null;
        if (cVarB.o()) {
            String str4 = (String) cVarB.j(descriptor2, 0, o0.f29743a, null);
            String strP = cVarB.p(descriptor2, 1);
            URL url2 = (URL) cVarB.C(descriptor2, 2, URLSerializer.INSTANCE, null);
            ComponentsConfig componentsConfig2 = (ComponentsConfig) cVarB.C(descriptor2, 3, ComponentsConfig$$serializer.INSTANCE, null);
            Map map2 = (Map) cVarB.C(descriptor2, 4, bVarArr[4], null);
            LocaleId localeId = (LocaleId) cVarB.C(descriptor2, 5, LocaleId$$serializer.INSTANCE, null);
            String strM249unboximpl = localeId != null ? localeId.m249unboximpl() : null;
            int iF = cVarB.F(descriptor2, 6);
            List list2 = (List) cVarB.C(descriptor2, 7, GoogleListSerializer.INSTANCE, null);
            ExitOffers exitOffers2 = (ExitOffers) cVarB.j(descriptor2, 8, ExitOffers$$serializer.INSTANCE, null);
            map = map2;
            str = str4;
            productChangeConfig = (ProductChangeConfig) cVarB.j(descriptor2, 9, ProductChangeConfigSerializer.INSTANCE, null);
            list = list2;
            i11 = iF;
            str2 = strM249unboximpl;
            componentsConfig = componentsConfig2;
            exitOffers = exitOffers2;
            url = url2;
            i10 = 1023;
            str3 = strP;
        } else {
            boolean z10 = true;
            int i16 = 0;
            int iF2 = 0;
            Map map3 = null;
            ExitOffers exitOffers3 = null;
            ComponentsConfig componentsConfig3 = null;
            List list3 = null;
            String str5 = null;
            String strM249unboximpl2 = null;
            URL url3 = null;
            String strP2 = null;
            while (z10) {
                i15 = i15;
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        i15 = i15;
                        z10 = false;
                        i13 = 7;
                        i14 = 6;
                        break;
                    case 0:
                        str5 = (String) cVarB.j(descriptor2, 0, o0.f29743a, str5);
                        i16 |= 1;
                        i12 = 9;
                        i13 = 7;
                        i14 = 6;
                        break;
                    case 1:
                        strP2 = cVarB.p(descriptor2, 1);
                        i16 |= 2;
                        i12 = 9;
                        i13 = 7;
                        i14 = 6;
                        break;
                    case 2:
                        url3 = (URL) cVarB.C(descriptor2, 2, URLSerializer.INSTANCE, url3);
                        i16 |= 4;
                        i12 = 9;
                        i13 = 7;
                        i14 = 6;
                        break;
                    case 3:
                        i15 = i15;
                        componentsConfig3 = (ComponentsConfig) cVarB.C(descriptor2, 3, ComponentsConfig$$serializer.INSTANCE, componentsConfig3);
                        i16 |= 8;
                        i12 = 9;
                        i13 = 7;
                        break;
                    case 4:
                        i15 = i15;
                        map3 = (Map) cVarB.C(descriptor2, i15, bVarArr[i15], map3);
                        i16 |= 16;
                        i12 = 9;
                        break;
                    case 5:
                        LocaleId localeId2 = (LocaleId) cVarB.C(descriptor2, 5, LocaleId$$serializer.INSTANCE, strM249unboximpl2 != null ? LocaleId.m243boximpl(strM249unboximpl2) : null);
                        strM249unboximpl2 = localeId2 != null ? localeId2.m249unboximpl() : null;
                        i16 |= 32;
                        i15 = i15;
                        i12 = 9;
                        break;
                    case 6:
                        iF2 = cVarB.F(descriptor2, i14);
                        i16 |= 64;
                        i15 = i15;
                        break;
                    case 7:
                        list3 = (List) cVarB.C(descriptor2, i13, GoogleListSerializer.INSTANCE, list3);
                        i16 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        i15 = i15;
                        break;
                    case 8:
                        exitOffers3 = (ExitOffers) cVarB.j(descriptor2, 8, ExitOffers$$serializer.INSTANCE, exitOffers3);
                        i16 |= 256;
                        i15 = i15;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        productChangeConfig2 = (ProductChangeConfig) cVarB.j(descriptor2, i12, ProductChangeConfigSerializer.INSTANCE, productChangeConfig2);
                        i16 |= 512;
                        i15 = i15;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            map = map3;
            url = url3;
            i10 = i16;
            exitOffers = exitOffers3;
            componentsConfig = componentsConfig3;
            list = list3;
            productChangeConfig = productChangeConfig2;
            str = str5;
            i11 = iF2;
            str2 = strM249unboximpl2;
            str3 = strP2;
        }
        cVarB.c(descriptor2);
        return new PaywallComponentsData(i10, str, str3, url, componentsConfig, map, str2, i11, list, exitOffers, productChangeConfig, null, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PaywallComponentsData value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PaywallComponentsData.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
