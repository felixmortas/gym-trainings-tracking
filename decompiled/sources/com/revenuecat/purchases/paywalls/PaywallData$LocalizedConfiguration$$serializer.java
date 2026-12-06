package com.revenuecat.purchases.paywalls;

import com.facebook.react.uimanager.Spacing;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import ic.C;
import ic.C2038b0;
import ic.k0;
import ic.o0;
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
public final class PaywallData$LocalizedConfiguration$$serializer implements C {
    public static final PaywallData$LocalizedConfiguration$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PaywallData$LocalizedConfiguration$$serializer paywallData$LocalizedConfiguration$$serializer = new PaywallData$LocalizedConfiguration$$serializer();
        INSTANCE = paywallData$LocalizedConfiguration$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.PaywallData.LocalizedConfiguration", paywallData$LocalizedConfiguration$$serializer, 12);
        c2038b0.l("title", false);
        c2038b0.l("subtitle", true);
        c2038b0.l("call_to_action", false);
        c2038b0.l("call_to_action_with_intro_offer", true);
        c2038b0.l("call_to_action_with_multiple_intro_offers", true);
        c2038b0.l("offer_details", true);
        c2038b0.l("offer_details_with_intro_offer", true);
        c2038b0.l("offer_details_with_multiple_intro_offers", true);
        c2038b0.l("offer_name", true);
        c2038b0.l("features", true);
        c2038b0.l("tier_name", true);
        c2038b0.l("offer_overrides", true);
        descriptor = c2038b0;
    }

    private PaywallData$LocalizedConfiguration$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b[] bVarArr = PaywallData.LocalizedConfiguration.$childSerializers;
        EmptyStringToNullSerializer emptyStringToNullSerializer = EmptyStringToNullSerializer.INSTANCE;
        b bVarP = a.p(emptyStringToNullSerializer);
        b bVarP2 = a.p(emptyStringToNullSerializer);
        b bVarP3 = a.p(emptyStringToNullSerializer);
        b bVarP4 = a.p(emptyStringToNullSerializer);
        b bVarP5 = a.p(emptyStringToNullSerializer);
        b bVarP6 = a.p(emptyStringToNullSerializer);
        b bVarP7 = a.p(emptyStringToNullSerializer);
        b bVar = bVarArr[9];
        b bVarP8 = a.p(emptyStringToNullSerializer);
        b bVar2 = bVarArr[11];
        o0 o0Var = o0.f29743a;
        return new b[]{o0Var, bVarP, o0Var, bVarP2, bVarP3, bVarP4, bVarP5, bVarP6, bVarP7, bVar, bVarP8, bVar2};
    }

    @Override // p069ec.a
    public PaywallData.LocalizedConfiguration deserialize(e decoder) {
        int i10;
        String str;
        List list;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Map map;
        String str8;
        String str9;
        String str10;
        b[] bVarArr;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr2 = PaywallData.LocalizedConfiguration.$childSerializers;
        if (cVarB.o()) {
            String strP = cVarB.p(descriptor2, 0);
            EmptyStringToNullSerializer emptyStringToNullSerializer = EmptyStringToNullSerializer.INSTANCE;
            String str11 = (String) cVarB.j(descriptor2, 1, emptyStringToNullSerializer, null);
            String strP2 = cVarB.p(descriptor2, 2);
            String str12 = (String) cVarB.j(descriptor2, 3, emptyStringToNullSerializer, null);
            String str13 = (String) cVarB.j(descriptor2, 4, emptyStringToNullSerializer, null);
            String str14 = (String) cVarB.j(descriptor2, 5, emptyStringToNullSerializer, null);
            String str15 = (String) cVarB.j(descriptor2, 6, emptyStringToNullSerializer, null);
            String str16 = (String) cVarB.j(descriptor2, 7, emptyStringToNullSerializer, null);
            String str17 = (String) cVarB.j(descriptor2, 8, emptyStringToNullSerializer, null);
            List list2 = (List) cVarB.C(descriptor2, 9, bVarArr2[9], null);
            String str18 = (String) cVarB.j(descriptor2, 10, emptyStringToNullSerializer, null);
            i10 = 4095;
            map = (Map) cVarB.C(descriptor2, 11, bVarArr2[11], null);
            str = strP;
            list = list2;
            str3 = str16;
            str6 = str15;
            str4 = str14;
            str8 = str12;
            str2 = str17;
            str7 = str13;
            str10 = strP2;
            str5 = str18;
            str9 = str11;
        } else {
            int i11 = 11;
            String strP3 = null;
            List list3 = null;
            String str19 = null;
            String str20 = null;
            String str21 = null;
            String str22 = null;
            String str23 = null;
            String str24 = null;
            String strP4 = null;
            int i12 = 9;
            boolean z10 = true;
            Map map2 = null;
            String str25 = null;
            i10 = 0;
            String str26 = null;
            while (z10) {
                int i13 = i11;
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z10 = false;
                        bVarArr2 = bVarArr2;
                        i11 = 11;
                        i12 = 9;
                        break;
                    case 0:
                        strP3 = cVarB.p(descriptor2, 0);
                        i10 |= 1;
                        bVarArr2 = bVarArr2;
                        i11 = 11;
                        i12 = 9;
                        break;
                    case 1:
                        str26 = (String) cVarB.j(descriptor2, 1, EmptyStringToNullSerializer.INSTANCE, str26);
                        i10 |= 2;
                        bVarArr2 = bVarArr2;
                        i11 = 11;
                        i12 = 9;
                        break;
                    case 2:
                        strP4 = cVarB.p(descriptor2, 2);
                        i10 |= 4;
                        bVarArr2 = bVarArr2;
                        i11 = 11;
                        i12 = 9;
                        break;
                    case 3:
                        str25 = (String) cVarB.j(descriptor2, 3, EmptyStringToNullSerializer.INSTANCE, str25);
                        i10 |= 8;
                        bVarArr2 = bVarArr2;
                        i11 = 11;
                        i12 = 9;
                        break;
                    case 4:
                        str24 = (String) cVarB.j(descriptor2, 4, EmptyStringToNullSerializer.INSTANCE, str24);
                        i10 |= 16;
                        bVarArr2 = bVarArr2;
                        i11 = 11;
                        i12 = 9;
                        break;
                    case 5:
                        str21 = (String) cVarB.j(descriptor2, 5, EmptyStringToNullSerializer.INSTANCE, str21);
                        i10 |= 32;
                        bVarArr2 = bVarArr2;
                        i11 = 11;
                        i12 = 9;
                        break;
                    case 6:
                        str23 = (String) cVarB.j(descriptor2, 6, EmptyStringToNullSerializer.INSTANCE, str23);
                        i10 |= 64;
                        bVarArr2 = bVarArr2;
                        i11 = 11;
                        i12 = 9;
                        break;
                    case 7:
                        str20 = (String) cVarB.j(descriptor2, 7, EmptyStringToNullSerializer.INSTANCE, str20);
                        i10 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        bVarArr2 = bVarArr2;
                        i11 = 11;
                        i12 = 9;
                        break;
                    case 8:
                        str19 = (String) cVarB.j(descriptor2, 8, EmptyStringToNullSerializer.INSTANCE, str19);
                        i10 |= 256;
                        bVarArr2 = bVarArr2;
                        i11 = 11;
                        i12 = 9;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        bVarArr = bVarArr2;
                        list3 = (List) cVarB.C(descriptor2, i12, bVarArr[i12], list3);
                        i10 |= 512;
                        bVarArr2 = bVarArr;
                        i11 = 11;
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        bVarArr = bVarArr2;
                        str22 = (String) cVarB.j(descriptor2, 10, EmptyStringToNullSerializer.INSTANCE, str22);
                        i10 |= 1024;
                        bVarArr2 = bVarArr;
                        i11 = 11;
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        map2 = (Map) cVarB.C(descriptor2, i13, bVarArr2[i13], map2);
                        i10 |= CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                        i11 = i13;
                        bVarArr2 = bVarArr2;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            str = strP3;
            list = list3;
            str2 = str19;
            str3 = str20;
            str4 = str21;
            str5 = str22;
            str6 = str23;
            str7 = str24;
            map = map2;
            str8 = str25;
            str9 = str26;
            str10 = strP4;
        }
        int i14 = i10;
        cVarB.c(descriptor2);
        return new PaywallData.LocalizedConfiguration(i14, str, str9, str10, str8, str7, str4, str6, str3, str2, list, str5, map, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PaywallData.LocalizedConfiguration value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PaywallData.LocalizedConfiguration.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
