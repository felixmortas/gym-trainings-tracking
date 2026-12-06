package com.revenuecat.purchases.common.events;

import com.facebook.react.uimanager.Spacing;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import ic.C;
import ic.C2038b0;
import ic.C2046h;
import ic.H;
import ic.O;
import ic.k0;
import ic.o0;
import io.sentry.SentryLockReason;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class BackendEvent$Paywalls$$serializer implements C {
    public static final BackendEvent$Paywalls$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        BackendEvent$Paywalls$$serializer backendEvent$Paywalls$$serializer = new BackendEvent$Paywalls$$serializer();
        INSTANCE = backendEvent$Paywalls$$serializer;
        C2038b0 c2038b0 = new C2038b0("paywalls", backendEvent$Paywalls$$serializer, 18);
        c2038b0.l("id", false);
        c2038b0.l("version", false);
        c2038b0.l("type", false);
        c2038b0.l("app_user_id", false);
        c2038b0.l("session_id", false);
        c2038b0.l("offering_id", false);
        c2038b0.l("paywall_id", false);
        c2038b0.l("paywall_revision", false);
        c2038b0.l("timestamp", false);
        c2038b0.l("display_mode", false);
        c2038b0.l("dark_mode", false);
        c2038b0.l("locale", false);
        c2038b0.l("exit_offer_type", true);
        c2038b0.l("exit_offering_id", true);
        c2038b0.l("package_id", true);
        c2038b0.l(DiagnosticsTracker.PRODUCT_ID_KEY, true);
        c2038b0.l(DiagnosticsTracker.ERROR_CODE_KEY, true);
        c2038b0.l(DiagnosticsTracker.ERROR_MESSAGE_KEY, true);
        descriptor = c2038b0;
    }

    private BackendEvent$Paywalls$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        o0 o0Var = o0.f29743a;
        H h10 = H.f29665a;
        return new b[]{o0Var, h10, o0Var, o0Var, o0Var, o0Var, p083fc.a.p(o0Var), h10, O.f29673a, o0Var, C2046h.f29720a, o0Var, p083fc.a.p(o0Var), p083fc.a.p(o0Var), p083fc.a.p(o0Var), p083fc.a.p(o0Var), p083fc.a.p(h10), p083fc.a.p(o0Var)};
    }

    @Override // p069ec.a
    public BackendEvent.Paywalls deserialize(e decoder) {
        int i10;
        int i11;
        String str;
        String str2;
        String str3;
        String str4;
        Integer num;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        boolean z10;
        int i12;
        long j10;
        int i13;
        int i14;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        int i15 = 11;
        int i16 = 8;
        if (cVarB.o()) {
            String strP = cVarB.p(descriptor2, 0);
            int iF = cVarB.F(descriptor2, 1);
            String strP2 = cVarB.p(descriptor2, 2);
            String strP3 = cVarB.p(descriptor2, 3);
            String strP4 = cVarB.p(descriptor2, 4);
            String strP5 = cVarB.p(descriptor2, 5);
            o0 o0Var = o0.f29743a;
            String str14 = (String) cVarB.j(descriptor2, 6, o0Var, null);
            int iF2 = cVarB.F(descriptor2, 7);
            long jX = cVarB.x(descriptor2, 8);
            String strP6 = cVarB.p(descriptor2, 9);
            boolean zI = cVarB.i(descriptor2, 10);
            String strP7 = cVarB.p(descriptor2, 11);
            String str15 = (String) cVarB.j(descriptor2, 12, o0Var, null);
            String str16 = (String) cVarB.j(descriptor2, 13, o0Var, null);
            String str17 = (String) cVarB.j(descriptor2, 14, o0Var, null);
            String str18 = (String) cVarB.j(descriptor2, 15, o0Var, null);
            i10 = 262143;
            num = (Integer) cVarB.j(descriptor2, 16, H.f29665a, null);
            str4 = (String) cVarB.j(descriptor2, 17, o0Var, null);
            str8 = strP2;
            i11 = iF;
            str9 = strP3;
            str13 = strP7;
            z10 = zI;
            str2 = str15;
            i12 = iF2;
            str3 = str14;
            str11 = strP5;
            str10 = strP4;
            str6 = str18;
            str5 = str17;
            str = str16;
            str7 = strP;
            j10 = jX;
            str12 = strP6;
        } else {
            boolean z11 = true;
            int iF3 = 0;
            boolean zI2 = false;
            int iF4 = 0;
            String str19 = null;
            String str20 = null;
            String str21 = null;
            Integer num2 = null;
            String str22 = null;
            String str23 = null;
            String strP8 = null;
            String strP9 = null;
            String strP10 = null;
            String strP11 = null;
            String strP12 = null;
            long jX2 = 0;
            i10 = 0;
            String str24 = null;
            String strP13 = null;
            String strP14 = null;
            while (z11) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        i13 = i16;
                        z11 = false;
                        i16 = i13;
                        break;
                    case 0:
                        strP13 = cVarB.p(descriptor2, 0);
                        i10 |= 1;
                        i16 = i16;
                        i15 = 11;
                        break;
                    case 1:
                        i10 |= 2;
                        i16 = i16;
                        iF3 = cVarB.F(descriptor2, 1);
                        i15 = 11;
                        break;
                    case 2:
                        strP14 = cVarB.p(descriptor2, 2);
                        i10 |= 4;
                        i16 = i16;
                        i15 = 11;
                        break;
                    case 3:
                        strP8 = cVarB.p(descriptor2, 3);
                        i10 |= 8;
                        i16 = i16;
                        i15 = 11;
                        break;
                    case 4:
                        strP9 = cVarB.p(descriptor2, 4);
                        i10 |= 16;
                        i16 = i16;
                        i15 = 11;
                        break;
                    case 5:
                        strP10 = cVarB.p(descriptor2, 5);
                        i10 |= 32;
                        i16 = i16;
                        i15 = 11;
                        break;
                    case 6:
                        str24 = (String) cVarB.j(descriptor2, 6, o0.f29743a, str24);
                        i10 |= 64;
                        i16 = i16;
                        i15 = 11;
                        break;
                    case 7:
                        iF4 = cVarB.F(descriptor2, 7);
                        i10 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        i16 = i16;
                        break;
                    case 8:
                        i13 = i16;
                        jX2 = cVarB.x(descriptor2, i13);
                        i10 |= 256;
                        i16 = i13;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        strP11 = cVarB.p(descriptor2, 9);
                        i10 |= 512;
                        i16 = 8;
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        zI2 = cVarB.i(descriptor2, 10);
                        i10 |= 1024;
                        i16 = 8;
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        strP12 = cVarB.p(descriptor2, i15);
                        i10 |= CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                        i16 = 8;
                        break;
                    case 12:
                        str20 = (String) cVarB.j(descriptor2, 12, o0.f29743a, str20);
                        i10 |= 4096;
                        i16 = 8;
                        break;
                    case 13:
                        str19 = (String) cVarB.j(descriptor2, 13, o0.f29743a, str19);
                        i10 |= 8192;
                        i16 = 8;
                        break;
                    case 14:
                        str22 = (String) cVarB.j(descriptor2, 14, o0.f29743a, str22);
                        i10 |= 16384;
                        i16 = 8;
                        break;
                    case SentryLockReason.ANY /* 15 */:
                        str23 = (String) cVarB.j(descriptor2, 15, o0.f29743a, str23);
                        i14 = 32768;
                        i10 |= i14;
                        i16 = 8;
                        break;
                    case 16:
                        num2 = (Integer) cVarB.j(descriptor2, 16, H.f29665a, num2);
                        i14 = 65536;
                        i10 |= i14;
                        i16 = 8;
                        break;
                    case 17:
                        str21 = (String) cVarB.j(descriptor2, 17, o0.f29743a, str21);
                        i14 = 131072;
                        i10 |= i14;
                        i16 = 8;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            i11 = iF3;
            str = str19;
            str2 = str20;
            str3 = str24;
            str4 = str21;
            num = num2;
            str5 = str22;
            str6 = str23;
            str7 = strP13;
            str8 = strP14;
            str9 = strP8;
            str10 = strP9;
            str11 = strP10;
            str12 = strP11;
            str13 = strP12;
            z10 = zI2;
            i12 = iF4;
            j10 = jX2;
        }
        int i17 = i10;
        cVarB.c(descriptor2);
        return new BackendEvent.Paywalls(i17, str7, i11, str8, str9, str10, str11, str3, i12, j10, str12, z10, str13, str2, str, str5, str6, num, str4, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, BackendEvent.Paywalls value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        BackendEvent.Paywalls.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
