package com.revenuecat.purchases.common.events;

import com.facebook.react.uimanager.Spacing;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.revenuecat.purchases.customercenter.CustomerCenterConfigData;
import com.revenuecat.purchases.customercenter.events.CustomerCenterDisplayMode;
import com.revenuecat.purchases.customercenter.events.CustomerCenterEventType;
import ic.C;
import ic.C2038b0;
import ic.C2046h;
import ic.H;
import ic.O;
import ic.o0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class BackendEvent$CustomerCenter$$serializer implements C {
    public static final BackendEvent$CustomerCenter$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        BackendEvent$CustomerCenter$$serializer backendEvent$CustomerCenter$$serializer = new BackendEvent$CustomerCenter$$serializer();
        INSTANCE = backendEvent$CustomerCenter$$serializer;
        C2038b0 c2038b0 = new C2038b0("customer_center", backendEvent$CustomerCenter$$serializer, 12);
        c2038b0.l("id", false);
        c2038b0.l("revision_id", false);
        c2038b0.l("type", false);
        c2038b0.l("app_user_id", false);
        c2038b0.l(DiagnosticsEntry.APP_SESSION_ID_KEY, false);
        c2038b0.l("timestamp", false);
        c2038b0.l("dark_mode", false);
        c2038b0.l("locale", false);
        c2038b0.l("display_mode", false);
        c2038b0.l("path", false);
        c2038b0.l("url", false);
        c2038b0.l("survey_option_id", false);
        descriptor = c2038b0;
    }

    private BackendEvent$CustomerCenter$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        b[] bVarArr = BackendEvent.CustomerCenter.$childSerializers;
        o0 o0Var = o0.f29743a;
        return new b[]{o0Var, H.f29665a, bVarArr[2], o0Var, o0Var, O.f29673a, C2046h.f29720a, o0Var, bVarArr[8], p083fc.a.p(bVarArr[9]), p083fc.a.p(o0Var), p083fc.a.p(o0Var)};
    }

    @Override // p069ec.a
    public BackendEvent.CustomerCenter deserialize(e decoder) {
        CustomerCenterEventType customerCenterEventType;
        String str;
        String str2;
        int i10;
        String str3;
        CustomerCenterConfigData.HelpPath.PathType pathType;
        CustomerCenterDisplayMode customerCenterDisplayMode;
        String str4;
        String str5;
        String str6;
        boolean z10;
        int i11;
        long j10;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = BackendEvent.CustomerCenter.$childSerializers;
        int i12 = 10;
        int i13 = 7;
        int i14 = 6;
        String strP = null;
        if (cVarB.o()) {
            String strP2 = cVarB.p(descriptor2, 0);
            int iF = cVarB.F(descriptor2, 1);
            CustomerCenterEventType customerCenterEventType2 = (CustomerCenterEventType) cVarB.C(descriptor2, 2, bVarArr[2], null);
            String strP3 = cVarB.p(descriptor2, 3);
            String strP4 = cVarB.p(descriptor2, 4);
            long jX = cVarB.x(descriptor2, 5);
            boolean zI = cVarB.i(descriptor2, 6);
            String strP5 = cVarB.p(descriptor2, 7);
            CustomerCenterDisplayMode customerCenterDisplayMode2 = (CustomerCenterDisplayMode) cVarB.C(descriptor2, 8, bVarArr[8], null);
            CustomerCenterConfigData.HelpPath.PathType pathType2 = (CustomerCenterConfigData.HelpPath.PathType) cVarB.j(descriptor2, 9, bVarArr[9], null);
            o0 o0Var = o0.f29743a;
            String str7 = (String) cVarB.j(descriptor2, 10, o0Var, null);
            pathType = pathType2;
            str = strP2;
            str2 = (String) cVarB.j(descriptor2, 11, o0Var, null);
            str3 = str7;
            str6 = strP5;
            z10 = zI;
            customerCenterDisplayMode = customerCenterDisplayMode2;
            str4 = strP3;
            str5 = strP4;
            i10 = 4095;
            customerCenterEventType = customerCenterEventType2;
            i11 = iF;
            j10 = jX;
        } else {
            CustomerCenterEventType customerCenterEventType3 = null;
            String str8 = null;
            String strP6 = null;
            boolean z11 = true;
            int i15 = 0;
            boolean zI2 = false;
            int iF2 = 0;
            long jX2 = 0;
            String str9 = null;
            CustomerCenterConfigData.HelpPath.PathType pathType3 = null;
            CustomerCenterDisplayMode customerCenterDisplayMode3 = null;
            String strP7 = null;
            String strP8 = null;
            while (z11) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z11 = false;
                        break;
                    case 0:
                        i15 |= 1;
                        i14 = i14;
                        strP = cVarB.p(descriptor2, 0);
                        i12 = 10;
                        i13 = 7;
                        break;
                    case 1:
                        iF2 = cVarB.F(descriptor2, 1);
                        i15 |= 2;
                        i14 = i14;
                        i12 = 10;
                        i13 = 7;
                        break;
                    case 2:
                        customerCenterEventType3 = (CustomerCenterEventType) cVarB.C(descriptor2, 2, bVarArr[2], customerCenterEventType3);
                        i15 |= 4;
                        i14 = i14;
                        i12 = 10;
                        i13 = 7;
                        break;
                    case 3:
                        strP7 = cVarB.p(descriptor2, 3);
                        i15 |= 8;
                        i14 = i14;
                        i12 = 10;
                        break;
                    case 4:
                        strP8 = cVarB.p(descriptor2, 4);
                        i15 |= 16;
                        i14 = i14;
                        i12 = 10;
                        break;
                    case 5:
                        jX2 = cVarB.x(descriptor2, 5);
                        i15 |= 32;
                        i14 = i14;
                        i12 = 10;
                        break;
                    case 6:
                        int i16 = i14;
                        zI2 = cVarB.i(descriptor2, i16);
                        i15 |= 64;
                        i14 = i16;
                        break;
                    case 7:
                        strP6 = cVarB.p(descriptor2, i13);
                        i15 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        i14 = 6;
                        break;
                    case 8:
                        customerCenterDisplayMode3 = (CustomerCenterDisplayMode) cVarB.C(descriptor2, 8, bVarArr[8], customerCenterDisplayMode3);
                        i15 |= 256;
                        i14 = 6;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        pathType3 = (CustomerCenterConfigData.HelpPath.PathType) cVarB.j(descriptor2, 9, bVarArr[9], pathType3);
                        i15 |= 512;
                        i14 = 6;
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        str9 = (String) cVarB.j(descriptor2, i12, o0.f29743a, str9);
                        i15 |= 1024;
                        i14 = 6;
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        str8 = (String) cVarB.j(descriptor2, 11, o0.f29743a, str8);
                        i15 |= CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                        i14 = 6;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            customerCenterEventType = customerCenterEventType3;
            str = strP;
            str2 = str8;
            i10 = i15;
            str3 = str9;
            pathType = pathType3;
            customerCenterDisplayMode = customerCenterDisplayMode3;
            str4 = strP7;
            str5 = strP8;
            str6 = strP6;
            z10 = zI2;
            i11 = iF2;
            j10 = jX2;
        }
        cVarB.c(descriptor2);
        return new BackendEvent.CustomerCenter(i10, str, i11, customerCenterEventType, str4, str5, j10, z10, str6, customerCenterDisplayMode, pathType, str3, str2, null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, BackendEvent.CustomerCenter value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        BackendEvent.CustomerCenter.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
