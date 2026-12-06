package com.revenuecat.purchases.common;

import com.facebook.react.uimanager.Spacing;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import com.revenuecat.purchases.PresentedOfferingContext;
import com.revenuecat.purchases.PresentedOfferingContextSerializer;
import com.revenuecat.purchases.ReplacementMode;
import com.revenuecat.purchases.ReplacementModeSerializer;
import com.revenuecat.purchases.models.Period;
import com.revenuecat.purchases.models.PeriodSerializer;
import ic.C;
import ic.C2038b0;
import ic.C2046h;
import ic.C2057t;
import ic.O;
import ic.o0;
import java.util.List;
import kotlin.jvm.internal.q;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class ReceiptInfo$$serializer implements C {
    public static final ReceiptInfo$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        ReceiptInfo$$serializer receiptInfo$$serializer = new ReceiptInfo$$serializer();
        INSTANCE = receiptInfo$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.common.ReceiptInfo", receiptInfo$$serializer, 14);
        c2038b0.l("productIDs", false);
        c2038b0.l("purchaseTime", true);
        c2038b0.l("presentedOfferingContext", true);
        c2038b0.l(com.amazon.a.a.o.b.f17876x, true);
        c2038b0.l("formattedPrice", true);
        c2038b0.l(com.amazon.a.a.o.b.f17850a, true);
        c2038b0.l("period", true);
        c2038b0.l("pricingPhases", true);
        c2038b0.l("replacementMode", true);
        c2038b0.l("platformProductIds", true);
        c2038b0.l("sdkOriginated", true);
        c2038b0.l("storeUserID", true);
        c2038b0.l(com.amazon.a.a.o.b.f17865m, true);
        c2038b0.l("duration", true);
        descriptor = c2038b0;
    }

    private ReceiptInfo$$serializer() {
    }

    @Override // ic.C
    public p069ec.b[] childSerializers() {
        p069ec.b[] bVarArr = ReceiptInfo.$childSerializers;
        p069ec.b bVar = bVarArr[0];
        p069ec.b bVarP = p083fc.a.p(O.f29673a);
        p069ec.b bVarP2 = p083fc.a.p(PresentedOfferingContextSerializer.INSTANCE);
        p069ec.b bVarP3 = p083fc.a.p(C2057t.f29761a);
        o0 o0Var = o0.f29743a;
        return new p069ec.b[]{bVar, bVarP, bVarP2, bVarP3, p083fc.a.p(o0Var), p083fc.a.p(o0Var), p083fc.a.p(PeriodSerializer.INSTANCE), p083fc.a.p(bVarArr[7]), p083fc.a.p(ReplacementModeSerializer.INSTANCE), bVarArr[9], C2046h.f29720a, p083fc.a.p(o0Var), p083fc.a.p(o0Var), p083fc.a.p(o0Var)};
    }

    @Override // p069ec.a
    public ReceiptInfo deserialize(e decoder) {
        int i10;
        PresentedOfferingContext presentedOfferingContext;
        List list;
        Double d10;
        ReplacementMode replacementMode;
        List list2;
        String str;
        String str2;
        Period period;
        String str3;
        String str4;
        List list3;
        Long l10;
        String str5;
        boolean z10;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        p069ec.b[] bVarArr = ReceiptInfo.$childSerializers;
        if (cVarB.o()) {
            List list4 = (List) cVarB.C(descriptor2, 0, bVarArr[0], null);
            Long l11 = (Long) cVarB.j(descriptor2, 1, O.f29673a, null);
            presentedOfferingContext = (PresentedOfferingContext) cVarB.j(descriptor2, 2, PresentedOfferingContextSerializer.INSTANCE, null);
            Double d11 = (Double) cVarB.j(descriptor2, 3, C2057t.f29761a, null);
            o0 o0Var = o0.f29743a;
            String str6 = (String) cVarB.j(descriptor2, 4, o0Var, null);
            String str7 = (String) cVarB.j(descriptor2, 5, o0Var, null);
            Period period2 = (Period) cVarB.j(descriptor2, 6, PeriodSerializer.INSTANCE, null);
            List list5 = (List) cVarB.j(descriptor2, 7, bVarArr[7], null);
            ReplacementMode replacementMode2 = (ReplacementMode) cVarB.j(descriptor2, 8, ReplacementModeSerializer.INSTANCE, null);
            List list6 = (List) cVarB.C(descriptor2, 9, bVarArr[9], null);
            boolean zI = cVarB.i(descriptor2, 10);
            String str8 = (String) cVarB.j(descriptor2, 11, o0Var, null);
            String str9 = (String) cVarB.j(descriptor2, 12, o0Var, null);
            i10 = 16383;
            str5 = (String) cVarB.j(descriptor2, 13, o0Var, null);
            list = list4;
            l10 = l11;
            period = period2;
            list2 = list5;
            str = str7;
            d10 = d11;
            replacementMode = replacementMode2;
            str3 = str6;
            z10 = zI;
            str2 = str8;
            str4 = str9;
            list3 = list6;
        } else {
            int i11 = 1;
            int i12 = 0;
            boolean zI2 = false;
            String str10 = null;
            List list7 = null;
            Double d12 = null;
            Long l12 = null;
            ReplacementMode replacementMode3 = null;
            List list8 = null;
            String str11 = null;
            String str12 = null;
            Period period3 = null;
            String str13 = null;
            int i13 = 9;
            int i14 = 7;
            i10 = 0;
            presentedOfferingContext = null;
            String str14 = null;
            List list9 = null;
            while (i11 != 0) {
                List list10 = list7;
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        list7 = list10;
                        i11 = i12;
                        str10 = str10;
                        i14 = 7;
                        i13 = 9;
                        l12 = l12;
                        i12 = i11;
                        break;
                    case 0:
                        String str15 = str10;
                        Long l13 = l12;
                        int i15 = i12;
                        list7 = (List) cVarB.C(descriptor2, i15, bVarArr[i12], list10);
                        i10 |= 1;
                        i12 = i15;
                        l12 = l13;
                        str10 = str15;
                        i14 = 7;
                        i13 = 9;
                        break;
                    case 1:
                        i10 |= 2;
                        l12 = (Long) cVarB.j(descriptor2, 1, O.f29673a, l12);
                        str10 = str10;
                        list7 = list10;
                        i14 = 7;
                        i13 = 9;
                        break;
                    case 2:
                        presentedOfferingContext = (PresentedOfferingContext) cVarB.j(descriptor2, 2, PresentedOfferingContextSerializer.INSTANCE, presentedOfferingContext);
                        i10 |= 4;
                        list7 = list10;
                        l12 = l12;
                        i14 = 7;
                        i13 = 9;
                        break;
                    case 3:
                        d12 = (Double) cVarB.j(descriptor2, 3, C2057t.f29761a, d12);
                        i10 |= 8;
                        list7 = list10;
                        l12 = l12;
                        i14 = 7;
                        i13 = 9;
                        break;
                    case 4:
                        str13 = (String) cVarB.j(descriptor2, 4, o0.f29743a, str13);
                        i10 |= 16;
                        list7 = list10;
                        l12 = l12;
                        i14 = 7;
                        i13 = 9;
                        break;
                    case 5:
                        str11 = (String) cVarB.j(descriptor2, 5, o0.f29743a, str11);
                        i10 |= 32;
                        list7 = list10;
                        l12 = l12;
                        i14 = 7;
                        i13 = 9;
                        break;
                    case 6:
                        period3 = (Period) cVarB.j(descriptor2, 6, PeriodSerializer.INSTANCE, period3);
                        i10 |= 64;
                        list7 = list10;
                        l12 = l12;
                        i14 = 7;
                        i13 = 9;
                        break;
                    case 7:
                        list8 = (List) cVarB.j(descriptor2, i14, bVarArr[i14], list8);
                        i10 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        list7 = list10;
                        l12 = l12;
                        i13 = 9;
                        break;
                    case 8:
                        replacementMode3 = (ReplacementMode) cVarB.j(descriptor2, 8, ReplacementModeSerializer.INSTANCE, replacementMode3);
                        i10 |= 256;
                        list7 = list10;
                        l12 = l12;
                        i13 = 9;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        list9 = (List) cVarB.C(descriptor2, i13, bVarArr[i13], list9);
                        i10 |= 512;
                        list7 = list10;
                        l12 = l12;
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        zI2 = cVarB.i(descriptor2, 10);
                        i10 |= 1024;
                        list7 = list10;
                        l12 = l12;
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        str12 = (String) cVarB.j(descriptor2, 11, o0.f29743a, str12);
                        i10 |= CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                        list7 = list10;
                        l12 = l12;
                        break;
                    case 12:
                        str14 = (String) cVarB.j(descriptor2, 12, o0.f29743a, str14);
                        i10 |= 4096;
                        list7 = list10;
                        l12 = l12;
                        break;
                    case 13:
                        str10 = (String) cVarB.j(descriptor2, 13, o0.f29743a, str10);
                        i10 |= 8192;
                        list7 = list10;
                        l12 = l12;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            list = list7;
            d10 = d12;
            replacementMode = replacementMode3;
            list2 = list8;
            str = str11;
            str2 = str12;
            period = period3;
            str3 = str13;
            str4 = str14;
            list3 = list9;
            l10 = l12;
            str5 = str10;
            z10 = zI2;
        }
        PresentedOfferingContext presentedOfferingContext2 = presentedOfferingContext;
        int i16 = i10;
        cVarB.c(descriptor2);
        return new ReceiptInfo(i16, list, l10, presentedOfferingContext2, d10, str3, str, period, list2, replacementMode, list3, z10, str2, str4, str5, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, ReceiptInfo value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        ReceiptInfo.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public p069ec.b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
