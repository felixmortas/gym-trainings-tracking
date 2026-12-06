package com.revenuecat.purchases.paywalls;

import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.uimanager.Spacing;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import ic.C;
import ic.C2038b0;
import ic.k0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class PaywallData$Configuration$Colors$$serializer implements C {
    public static final PaywallData$Configuration$Colors$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        PaywallData$Configuration$Colors$$serializer paywallData$Configuration$Colors$$serializer = new PaywallData$Configuration$Colors$$serializer();
        INSTANCE = paywallData$Configuration$Colors$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.paywalls.PaywallData.Configuration.Colors", paywallData$Configuration$Colors$$serializer, 15);
        c2038b0.l(AppStateModule.APP_STATE_BACKGROUND, false);
        c2038b0.l("text_1", false);
        c2038b0.l("text_2", true);
        c2038b0.l("text_3", true);
        c2038b0.l("call_to_action_background", false);
        c2038b0.l("call_to_action_foreground", false);
        c2038b0.l("call_to_action_secondary_background", true);
        c2038b0.l("accent_1", true);
        c2038b0.l("accent_2", true);
        c2038b0.l("accent_3", true);
        c2038b0.l("close_button", true);
        c2038b0.l("tier_control_background", true);
        c2038b0.l("tier_control_foreground", true);
        c2038b0.l("tier_control_selected_background", true);
        c2038b0.l("tier_control_selected_foreground", true);
        descriptor = c2038b0;
    }

    private PaywallData$Configuration$Colors$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        PaywallColor.Serializer serializer = PaywallColor.Serializer.INSTANCE;
        return new b[]{serializer, serializer, a.p(serializer), a.p(serializer), serializer, serializer, a.p(serializer), a.p(serializer), a.p(serializer), a.p(serializer), a.p(serializer), a.p(serializer), a.p(serializer), a.p(serializer), a.p(serializer)};
    }

    @Override // p069ec.a
    public PaywallData.Configuration.Colors deserialize(e decoder) {
        PaywallColor paywallColor;
        PaywallColor paywallColor2;
        PaywallColor paywallColor3;
        PaywallColor paywallColor4;
        PaywallColor paywallColor5;
        PaywallColor paywallColor6;
        PaywallColor paywallColor7;
        PaywallColor paywallColor8;
        PaywallColor paywallColor9;
        PaywallColor paywallColor10;
        PaywallColor paywallColor11;
        PaywallColor paywallColor12;
        PaywallColor paywallColor13;
        PaywallColor paywallColor14;
        PaywallColor paywallColor15;
        int i10;
        PaywallColor paywallColor16;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        PaywallColor paywallColor17 = null;
        if (cVarB.o()) {
            PaywallColor.Serializer serializer = PaywallColor.Serializer.INSTANCE;
            PaywallColor paywallColor18 = (PaywallColor) cVarB.C(descriptor2, 0, serializer, null);
            PaywallColor paywallColor19 = (PaywallColor) cVarB.C(descriptor2, 1, serializer, null);
            PaywallColor paywallColor20 = (PaywallColor) cVarB.j(descriptor2, 2, serializer, null);
            PaywallColor paywallColor21 = (PaywallColor) cVarB.j(descriptor2, 3, serializer, null);
            PaywallColor paywallColor22 = (PaywallColor) cVarB.C(descriptor2, 4, serializer, null);
            PaywallColor paywallColor23 = (PaywallColor) cVarB.C(descriptor2, 5, serializer, null);
            PaywallColor paywallColor24 = (PaywallColor) cVarB.j(descriptor2, 6, serializer, null);
            PaywallColor paywallColor25 = (PaywallColor) cVarB.j(descriptor2, 7, serializer, null);
            PaywallColor paywallColor26 = (PaywallColor) cVarB.j(descriptor2, 8, serializer, null);
            PaywallColor paywallColor27 = (PaywallColor) cVarB.j(descriptor2, 9, serializer, null);
            PaywallColor paywallColor28 = (PaywallColor) cVarB.j(descriptor2, 10, serializer, null);
            PaywallColor paywallColor29 = (PaywallColor) cVarB.j(descriptor2, 11, serializer, null);
            paywallColor = paywallColor19;
            PaywallColor paywallColor30 = (PaywallColor) cVarB.j(descriptor2, 12, serializer, null);
            PaywallColor paywallColor31 = (PaywallColor) cVarB.j(descriptor2, 13, serializer, null);
            paywallColor3 = (PaywallColor) cVarB.j(descriptor2, 14, serializer, null);
            i10 = 32767;
            paywallColor2 = paywallColor18;
            paywallColor6 = paywallColor29;
            paywallColor7 = paywallColor28;
            paywallColor12 = paywallColor27;
            paywallColor9 = paywallColor25;
            paywallColor10 = paywallColor24;
            paywallColor13 = paywallColor23;
            paywallColor15 = paywallColor21;
            paywallColor8 = paywallColor26;
            paywallColor11 = paywallColor22;
            paywallColor14 = paywallColor20;
            paywallColor4 = paywallColor31;
            paywallColor5 = paywallColor30;
        } else {
            boolean z10 = true;
            int i11 = 0;
            PaywallColor paywallColor32 = null;
            PaywallColor paywallColor33 = null;
            PaywallColor paywallColor34 = null;
            PaywallColor paywallColor35 = null;
            PaywallColor paywallColor36 = null;
            PaywallColor paywallColor37 = null;
            PaywallColor paywallColor38 = null;
            PaywallColor paywallColor39 = null;
            PaywallColor paywallColor40 = null;
            PaywallColor paywallColor41 = null;
            PaywallColor paywallColor42 = null;
            PaywallColor paywallColor43 = null;
            PaywallColor paywallColor44 = null;
            PaywallColor paywallColor45 = null;
            while (z10) {
                PaywallColor paywallColor46 = paywallColor32;
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z10 = false;
                        paywallColor32 = paywallColor46;
                        paywallColor43 = paywallColor43;
                        i11 = i11;
                        break;
                    case 0:
                        paywallColor16 = paywallColor46;
                        paywallColor44 = (PaywallColor) cVarB.C(descriptor2, 0, PaywallColor.Serializer.INSTANCE, paywallColor44);
                        i11 |= 1;
                        paywallColor45 = paywallColor45;
                        paywallColor32 = paywallColor16;
                        paywallColor43 = paywallColor43;
                        break;
                    case 1:
                        paywallColor16 = paywallColor46;
                        paywallColor45 = (PaywallColor) cVarB.C(descriptor2, 1, PaywallColor.Serializer.INSTANCE, paywallColor45);
                        i11 |= 2;
                        paywallColor32 = paywallColor16;
                        paywallColor43 = paywallColor43;
                        break;
                    case 2:
                        paywallColor43 = paywallColor43;
                        paywallColor32 = (PaywallColor) cVarB.j(descriptor2, 2, PaywallColor.Serializer.INSTANCE, paywallColor46);
                        i11 |= 4;
                        paywallColor43 = paywallColor43;
                        break;
                    case 3:
                        paywallColor43 = (PaywallColor) cVarB.j(descriptor2, 3, PaywallColor.Serializer.INSTANCE, paywallColor43);
                        i11 |= 8;
                        paywallColor32 = paywallColor46;
                        break;
                    case 4:
                        paywallColor40 = (PaywallColor) cVarB.C(descriptor2, 4, PaywallColor.Serializer.INSTANCE, paywallColor40);
                        i11 |= 16;
                        paywallColor32 = paywallColor46;
                        paywallColor43 = paywallColor43;
                        break;
                    case 5:
                        paywallColor42 = (PaywallColor) cVarB.C(descriptor2, 5, PaywallColor.Serializer.INSTANCE, paywallColor42);
                        i11 |= 32;
                        paywallColor32 = paywallColor46;
                        paywallColor43 = paywallColor43;
                        break;
                    case 6:
                        paywallColor39 = (PaywallColor) cVarB.j(descriptor2, 6, PaywallColor.Serializer.INSTANCE, paywallColor39);
                        i11 |= 64;
                        paywallColor32 = paywallColor46;
                        paywallColor43 = paywallColor43;
                        break;
                    case 7:
                        paywallColor38 = (PaywallColor) cVarB.j(descriptor2, 7, PaywallColor.Serializer.INSTANCE, paywallColor38);
                        i11 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        paywallColor32 = paywallColor46;
                        paywallColor43 = paywallColor43;
                        break;
                    case 8:
                        paywallColor37 = (PaywallColor) cVarB.j(descriptor2, 8, PaywallColor.Serializer.INSTANCE, paywallColor37);
                        i11 |= 256;
                        paywallColor32 = paywallColor46;
                        paywallColor43 = paywallColor43;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        paywallColor41 = (PaywallColor) cVarB.j(descriptor2, 9, PaywallColor.Serializer.INSTANCE, paywallColor41);
                        i11 |= 512;
                        paywallColor32 = paywallColor46;
                        paywallColor43 = paywallColor43;
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        paywallColor36 = (PaywallColor) cVarB.j(descriptor2, 10, PaywallColor.Serializer.INSTANCE, paywallColor36);
                        i11 |= 1024;
                        paywallColor32 = paywallColor46;
                        paywallColor43 = paywallColor43;
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        paywallColor35 = (PaywallColor) cVarB.j(descriptor2, 11, PaywallColor.Serializer.INSTANCE, paywallColor35);
                        i11 |= CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                        paywallColor32 = paywallColor46;
                        paywallColor43 = paywallColor43;
                        break;
                    case 12:
                        paywallColor34 = (PaywallColor) cVarB.j(descriptor2, 12, PaywallColor.Serializer.INSTANCE, paywallColor34);
                        i11 |= 4096;
                        paywallColor32 = paywallColor46;
                        paywallColor43 = paywallColor43;
                        break;
                    case 13:
                        paywallColor17 = (PaywallColor) cVarB.j(descriptor2, 13, PaywallColor.Serializer.INSTANCE, paywallColor17);
                        i11 |= 8192;
                        paywallColor32 = paywallColor46;
                        paywallColor43 = paywallColor43;
                        break;
                    case 14:
                        paywallColor33 = (PaywallColor) cVarB.j(descriptor2, 14, PaywallColor.Serializer.INSTANCE, paywallColor33);
                        i11 |= 16384;
                        paywallColor32 = paywallColor46;
                        paywallColor43 = paywallColor43;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            paywallColor = paywallColor45;
            paywallColor2 = paywallColor44;
            paywallColor3 = paywallColor33;
            paywallColor4 = paywallColor17;
            paywallColor5 = paywallColor34;
            paywallColor6 = paywallColor35;
            paywallColor7 = paywallColor36;
            paywallColor8 = paywallColor37;
            paywallColor9 = paywallColor38;
            paywallColor10 = paywallColor39;
            paywallColor11 = paywallColor40;
            paywallColor12 = paywallColor41;
            paywallColor13 = paywallColor42;
            paywallColor14 = paywallColor32;
            paywallColor15 = paywallColor43;
            i10 = i11;
        }
        PaywallColor paywallColor47 = paywallColor;
        cVarB.c(descriptor2);
        return new PaywallData.Configuration.Colors(i10, paywallColor2, paywallColor47, paywallColor14, paywallColor15, paywallColor11, paywallColor13, paywallColor10, paywallColor9, paywallColor8, paywallColor12, paywallColor7, paywallColor6, paywallColor5, paywallColor4, paywallColor3, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, PaywallData.Configuration.Colors value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        PaywallData.Configuration.Colors.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
