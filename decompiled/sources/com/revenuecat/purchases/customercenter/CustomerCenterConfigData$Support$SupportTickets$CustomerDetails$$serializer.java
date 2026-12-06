package com.revenuecat.purchases.customercenter;

import com.facebook.react.uimanager.Spacing;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import ic.C;
import ic.C2038b0;
import ic.C2046h;
import ic.k0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer implements C {
    public static final CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer customerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer = new CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer();
        INSTANCE = customerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.customercenter.CustomerCenterConfigData.Support.SupportTickets.CustomerDetails", customerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer, 14);
        c2038b0.l("active_entitlements", true);
        c2038b0.l("app_user_id", true);
        c2038b0.l("att_consent", true);
        c2038b0.l("country", true);
        c2038b0.l("device_version", true);
        c2038b0.l("email", true);
        c2038b0.l("facebook_anon_id", true);
        c2038b0.l("idfa", true);
        c2038b0.l("idfv", true);
        c2038b0.l("ip", true);
        c2038b0.l("last_opened", true);
        c2038b0.l("last_seen_app_version", true);
        c2038b0.l("total_spent", true);
        c2038b0.l("user_since", true);
        descriptor = c2038b0;
    }

    private CustomerCenterConfigData$Support$SupportTickets$CustomerDetails$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        C2046h c2046h = C2046h.f29720a;
        return new b[]{c2046h, c2046h, c2046h, c2046h, c2046h, c2046h, c2046h, c2046h, c2046h, c2046h, c2046h, c2046h, c2046h, c2046h};
    }

    @Override // p069ec.a
    public CustomerCenterConfigData.Support.SupportTickets.CustomerDetails deserialize(e decoder) {
        int i10;
        boolean z10;
        boolean z11;
        boolean zI;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean zI2;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        int i11 = 0;
        if (cVarB.o()) {
            boolean zI3 = cVarB.i(descriptor2, 0);
            boolean zI4 = cVarB.i(descriptor2, 1);
            boolean zI5 = cVarB.i(descriptor2, 2);
            boolean zI6 = cVarB.i(descriptor2, 3);
            boolean zI7 = cVarB.i(descriptor2, 4);
            boolean zI8 = cVarB.i(descriptor2, 5);
            boolean zI9 = cVarB.i(descriptor2, 6);
            boolean zI10 = cVarB.i(descriptor2, 7);
            boolean zI11 = cVarB.i(descriptor2, 8);
            boolean zI12 = cVarB.i(descriptor2, 9);
            boolean zI13 = cVarB.i(descriptor2, 10);
            boolean zI14 = cVarB.i(descriptor2, 11);
            z10 = zI3;
            z11 = zI4;
            zI = cVarB.i(descriptor2, 12);
            z12 = zI14;
            z13 = zI13;
            z14 = zI12;
            z15 = zI10;
            z16 = zI9;
            z17 = zI8;
            z18 = zI6;
            z19 = zI11;
            z20 = zI7;
            z21 = zI5;
            zI2 = cVarB.i(descriptor2, 13);
            i10 = 16383;
        } else {
            int i12 = 13;
            boolean zI15 = false;
            boolean zI16 = false;
            boolean zI17 = false;
            boolean zI18 = false;
            boolean zI19 = false;
            boolean zI20 = false;
            boolean zI21 = false;
            boolean zI22 = false;
            boolean zI23 = false;
            boolean zI24 = false;
            boolean zI25 = false;
            boolean zI26 = false;
            boolean zI27 = false;
            boolean zI28 = false;
            boolean z22 = true;
            while (z22) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z22 = false;
                        i12 = 13;
                        break;
                    case 0:
                        zI15 = cVarB.i(descriptor2, 0);
                        i11 |= 1;
                        i12 = 13;
                        break;
                    case 1:
                        zI16 = cVarB.i(descriptor2, 1);
                        i11 |= 2;
                        break;
                    case 2:
                        zI27 = cVarB.i(descriptor2, 2);
                        i11 |= 4;
                        break;
                    case 3:
                        zI24 = cVarB.i(descriptor2, 3);
                        i11 |= 8;
                        break;
                    case 4:
                        zI26 = cVarB.i(descriptor2, 4);
                        i11 |= 16;
                        break;
                    case 5:
                        zI23 = cVarB.i(descriptor2, 5);
                        i11 |= 32;
                        break;
                    case 6:
                        zI22 = cVarB.i(descriptor2, 6);
                        i11 |= 64;
                        break;
                    case 7:
                        zI21 = cVarB.i(descriptor2, 7);
                        i11 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        break;
                    case 8:
                        zI25 = cVarB.i(descriptor2, 8);
                        i11 |= 256;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        zI20 = cVarB.i(descriptor2, 9);
                        i11 |= 512;
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        zI19 = cVarB.i(descriptor2, 10);
                        i11 |= 1024;
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        zI18 = cVarB.i(descriptor2, 11);
                        i11 |= CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                        break;
                    case 12:
                        zI17 = cVarB.i(descriptor2, 12);
                        i11 |= 4096;
                        break;
                    case 13:
                        zI28 = cVarB.i(descriptor2, i12);
                        i11 |= 8192;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            i10 = i11;
            z10 = zI15;
            z11 = zI16;
            zI = zI17;
            z12 = zI18;
            z13 = zI19;
            z14 = zI20;
            z15 = zI21;
            z16 = zI22;
            z17 = zI23;
            z18 = zI24;
            z19 = zI25;
            z20 = zI26;
            z21 = zI27;
            zI2 = zI28;
        }
        cVarB.c(descriptor2);
        return new CustomerCenterConfigData.Support.SupportTickets.CustomerDetails(i10, z10, z11, z21, z18, z20, z17, z16, z15, z19, z14, z13, z12, zI, zI2, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, CustomerCenterConfigData.Support.SupportTickets.CustomerDetails value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        CustomerCenterConfigData.Support.SupportTickets.CustomerDetails.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
