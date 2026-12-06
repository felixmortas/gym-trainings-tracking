package com.revenuecat.purchases.paywalls;

import com.BV.LinearGradient.LinearGradientManager;
import com.facebook.react.uimanager.Spacing;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import com.revenuecat.purchases.utils.serializers.OptionalURLSerializer;
import ic.C;
import ic.C2038b0;
import ic.C2046h;
import ic.k0;
import ic.o0;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.SdkVersion;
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
public final class PaywallData$Configuration$$serializer implements C {
    public static final PaywallData$Configuration$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PaywallData$Configuration$$serializer paywallData$Configuration$$serializer = new PaywallData$Configuration$$serializer();
        INSTANCE = paywallData$Configuration$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.PaywallData.Configuration", paywallData$Configuration$$serializer, 13);
        c2038b0.l(SdkVersion.JsonKeys.PACKAGES, true);
        c2038b0.l("default_package", true);
        c2038b0.l("images_webp", true);
        c2038b0.l(DebugMeta.JsonKeys.IMAGES, true);
        c2038b0.l("images_by_tier", true);
        c2038b0.l("blurred_background_image", true);
        c2038b0.l("display_restore_purchases", true);
        c2038b0.l("tos_url", true);
        c2038b0.l("privacy_url", true);
        c2038b0.l(LinearGradientManager.PROP_COLORS, false);
        c2038b0.l("colors_by_tier", true);
        c2038b0.l("tiers", true);
        c2038b0.l("default_tier", true);
        descriptor = c2038b0;
    }

    private PaywallData$Configuration$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b[] bVarArr = PaywallData.Configuration.$childSerializers;
        b bVar = bVarArr[0];
        o0 o0Var = o0.f29743a;
        b bVarP = a.p(o0Var);
        PaywallData$Configuration$Images$$serializer paywallData$Configuration$Images$$serializer = PaywallData$Configuration$Images$$serializer.INSTANCE;
        b bVarP2 = a.p(paywallData$Configuration$Images$$serializer);
        b bVarP3 = a.p(paywallData$Configuration$Images$$serializer);
        b bVarP4 = a.p(bVarArr[4]);
        OptionalURLSerializer optionalURLSerializer = OptionalURLSerializer.INSTANCE;
        b bVarP5 = a.p(optionalURLSerializer);
        b bVarP6 = a.p(optionalURLSerializer);
        b bVarP7 = a.p(bVarArr[10]);
        b bVarP8 = a.p(bVarArr[11]);
        b bVarP9 = a.p(o0Var);
        C2046h c2046h = C2046h.f29720a;
        return new b[]{bVar, bVarP, bVarP2, bVarP3, bVarP4, c2046h, c2046h, bVarP5, bVarP6, PaywallData$Configuration$ColorInformation$$serializer.INSTANCE, bVarP7, bVarP8, bVarP9};
    }

    @Override // p069ec.a
    public PaywallData.Configuration deserialize(e decoder) {
        int i10;
        String str;
        String str2;
        Map map;
        PaywallData.Configuration.ColorInformation colorInformation;
        URL url;
        Map map2;
        List list;
        PaywallData.Configuration.Images images;
        List list2;
        URL url2;
        PaywallData.Configuration.Images images2;
        boolean z10;
        boolean z11;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = PaywallData.Configuration.$childSerializers;
        if (cVarB.o()) {
            List list3 = (List) cVarB.C(descriptor2, 0, bVarArr[0], null);
            o0 o0Var = o0.f29743a;
            String str3 = (String) cVarB.j(descriptor2, 1, o0Var, null);
            PaywallData$Configuration$Images$$serializer paywallData$Configuration$Images$$serializer = PaywallData$Configuration$Images$$serializer.INSTANCE;
            PaywallData.Configuration.Images images3 = (PaywallData.Configuration.Images) cVarB.j(descriptor2, 2, paywallData$Configuration$Images$$serializer, null);
            PaywallData.Configuration.Images images4 = (PaywallData.Configuration.Images) cVarB.j(descriptor2, 3, paywallData$Configuration$Images$$serializer, null);
            Map map3 = (Map) cVarB.j(descriptor2, 4, bVarArr[4], null);
            boolean zI = cVarB.i(descriptor2, 5);
            boolean zI2 = cVarB.i(descriptor2, 6);
            OptionalURLSerializer optionalURLSerializer = OptionalURLSerializer.INSTANCE;
            URL url3 = (URL) cVarB.j(descriptor2, 7, optionalURLSerializer, null);
            URL url4 = (URL) cVarB.j(descriptor2, 8, optionalURLSerializer, null);
            PaywallData.Configuration.ColorInformation colorInformation2 = (PaywallData.Configuration.ColorInformation) cVarB.C(descriptor2, 9, PaywallData$Configuration$ColorInformation$$serializer.INSTANCE, null);
            Map map4 = (Map) cVarB.j(descriptor2, 10, bVarArr[10], null);
            i10 = 8191;
            list = (List) cVarB.j(descriptor2, 11, bVarArr[11], null);
            list2 = list3;
            str2 = (String) cVarB.j(descriptor2, 12, o0Var, null);
            colorInformation = colorInformation2;
            url2 = url3;
            z10 = zI2;
            z11 = zI;
            images = images4;
            url = url4;
            images2 = images3;
            map2 = map3;
            str = str3;
            map = map4;
        } else {
            boolean zI3 = false;
            boolean zI4 = false;
            String str4 = null;
            Map map5 = null;
            PaywallData.Configuration.ColorInformation colorInformation3 = null;
            URL url5 = null;
            Map map6 = null;
            List list4 = null;
            PaywallData.Configuration.Images images5 = null;
            List list5 = null;
            int i11 = 4;
            boolean z12 = true;
            i10 = 0;
            String str5 = null;
            URL url6 = null;
            PaywallData.Configuration.Images images6 = null;
            while (true) {
                boolean z13 = zI3;
                if (z12) {
                    int iQ = cVarB.q(descriptor2);
                    switch (iQ) {
                        case -1:
                            z12 = false;
                            zI3 = z13;
                            zI4 = zI4;
                            i11 = 4;
                            break;
                        case 0:
                            list5 = (List) cVarB.C(descriptor2, 0, bVarArr[0], list5);
                            i10 |= 1;
                            zI3 = z13;
                            zI4 = zI4;
                            i11 = 4;
                            break;
                        case 1:
                            str5 = (String) cVarB.j(descriptor2, 1, o0.f29743a, str5);
                            i10 |= 2;
                            zI3 = z13;
                            zI4 = zI4;
                            i11 = 4;
                            break;
                        case 2:
                            images6 = (PaywallData.Configuration.Images) cVarB.j(descriptor2, 2, PaywallData$Configuration$Images$$serializer.INSTANCE, images6);
                            i10 |= 4;
                            zI3 = z13;
                            zI4 = zI4;
                            i11 = 4;
                            break;
                        case 3:
                            images5 = (PaywallData.Configuration.Images) cVarB.j(descriptor2, 3, PaywallData$Configuration$Images$$serializer.INSTANCE, images5);
                            i10 |= 8;
                            zI3 = z13;
                            zI4 = zI4;
                            i11 = 4;
                            break;
                        case 4:
                            map6 = (Map) cVarB.j(descriptor2, i11, bVarArr[i11], map6);
                            i10 |= 16;
                            zI3 = z13;
                            zI4 = zI4;
                            break;
                        case 5:
                            i10 |= 32;
                            zI4 = cVarB.i(descriptor2, 5);
                            zI3 = z13;
                            break;
                        case 6:
                            zI4 = zI4;
                            i10 |= 64;
                            zI3 = cVarB.i(descriptor2, 6);
                            zI4 = zI4;
                            break;
                        case 7:
                            url6 = (URL) cVarB.j(descriptor2, 7, OptionalURLSerializer.INSTANCE, url6);
                            i10 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                            zI3 = z13;
                            zI4 = zI4;
                            break;
                        case 8:
                            url5 = (URL) cVarB.j(descriptor2, 8, OptionalURLSerializer.INSTANCE, url5);
                            i10 |= 256;
                            zI3 = z13;
                            zI4 = zI4;
                            break;
                        case Spacing.BLOCK /* 9 */:
                            colorInformation3 = (PaywallData.Configuration.ColorInformation) cVarB.C(descriptor2, 9, PaywallData$Configuration$ColorInformation$$serializer.INSTANCE, colorInformation3);
                            i10 |= 512;
                            zI3 = z13;
                            zI4 = zI4;
                            break;
                        case Spacing.BLOCK_END /* 10 */:
                            map5 = (Map) cVarB.j(descriptor2, 10, bVarArr[10], map5);
                            i10 |= 1024;
                            zI3 = z13;
                            zI4 = zI4;
                            break;
                        case Spacing.BLOCK_START /* 11 */:
                            list4 = (List) cVarB.j(descriptor2, 11, bVarArr[11], list4);
                            i10 |= CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                            zI3 = z13;
                            zI4 = zI4;
                            break;
                        case 12:
                            str4 = (String) cVarB.j(descriptor2, 12, o0.f29743a, str4);
                            i10 |= 4096;
                            zI3 = z13;
                            zI4 = zI4;
                            break;
                        default:
                            throw new j(iQ);
                    }
                } else {
                    str = str5;
                    str2 = str4;
                    map = map5;
                    colorInformation = colorInformation3;
                    url = url5;
                    map2 = map6;
                    list = list4;
                    images = images5;
                    list2 = list5;
                    url2 = url6;
                    images2 = images6;
                    z10 = z13;
                    z11 = zI4;
                }
            }
        }
        int i12 = i10;
        cVarB.c(descriptor2);
        return new PaywallData.Configuration(i12, list2, str, images2, images, map2, z11, z10, url2, url, colorInformation, map, list, str2, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PaywallData.Configuration value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PaywallData.Configuration.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
