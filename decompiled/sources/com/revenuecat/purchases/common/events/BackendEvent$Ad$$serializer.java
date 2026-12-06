package com.revenuecat.purchases.common.events;

import com.amazon.a.a.o.b;
import com.facebook.react.uimanager.Spacing;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import ic.C;
import ic.C2038b0;
import ic.H;
import ic.O;
import ic.k0;
import ic.o0;
import io.sentry.SentryLockReason;
import kotlin.jvm.internal.q;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class BackendEvent$Ad$$serializer implements C {
    public static final BackendEvent$Ad$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        BackendEvent$Ad$$serializer backendEvent$Ad$$serializer = new BackendEvent$Ad$$serializer();
        INSTANCE = backendEvent$Ad$$serializer;
        C2038b0 c2038b0 = new C2038b0("ad", backendEvent$Ad$$serializer, 16);
        c2038b0.l("id", false);
        c2038b0.l("version", false);
        c2038b0.l("type", false);
        c2038b0.l("timestamp_ms", false);
        c2038b0.l("network_name", true);
        c2038b0.l("mediator_name", false);
        c2038b0.l("ad_format", true);
        c2038b0.l("placement", false);
        c2038b0.l("ad_unit_id", false);
        c2038b0.l("impression_id", false);
        c2038b0.l("app_user_id", false);
        c2038b0.l(DiagnosticsEntry.APP_SESSION_ID_KEY, false);
        c2038b0.l("revenue_micros", true);
        c2038b0.l(b.f17850a, true);
        c2038b0.l("precision", true);
        c2038b0.l("mediator_error_code", true);
        descriptor = c2038b0;
    }

    private BackendEvent$Ad$$serializer() {
    }

    @Override // ic.C
    public p069ec.b[] childSerializers() {
        o0 o0Var = o0.f29743a;
        H h10 = H.f29665a;
        O o10 = O.f29673a;
        return new p069ec.b[]{o0Var, h10, o0Var, o10, p083fc.a.p(o0Var), o0Var, p083fc.a.p(o0Var), p083fc.a.p(o0Var), o0Var, p083fc.a.p(o0Var), o0Var, o0Var, p083fc.a.p(o10), p083fc.a.p(o0Var), p083fc.a.p(o0Var), p083fc.a.p(h10)};
    }

    @Override // p069ec.a
    public BackendEvent.Ad deserialize(e decoder) {
        int i10;
        String str;
        String str2;
        String str3;
        int i11;
        Integer num;
        String str4;
        String str5;
        String str6;
        Long l10;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        long j10;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        int i12 = 11;
        int i13 = 10;
        char c10 = '\t';
        if (cVarB.o()) {
            String strP = cVarB.p(descriptor2, 0);
            int iF = cVarB.F(descriptor2, 1);
            String strP2 = cVarB.p(descriptor2, 2);
            long jX = cVarB.x(descriptor2, 3);
            o0 o0Var = o0.f29743a;
            String str13 = (String) cVarB.j(descriptor2, 4, o0Var, null);
            String strP3 = cVarB.p(descriptor2, 5);
            String str14 = (String) cVarB.j(descriptor2, 6, o0Var, null);
            String str15 = (String) cVarB.j(descriptor2, 7, o0Var, null);
            String strP4 = cVarB.p(descriptor2, 8);
            String str16 = (String) cVarB.j(descriptor2, 9, o0Var, null);
            String strP5 = cVarB.p(descriptor2, 10);
            String strP6 = cVarB.p(descriptor2, 11);
            Long l11 = (Long) cVarB.j(descriptor2, 12, O.f29673a, null);
            String str17 = (String) cVarB.j(descriptor2, 13, o0Var, null);
            String str18 = (String) cVarB.j(descriptor2, 14, o0Var, null);
            num = (Integer) cVarB.j(descriptor2, 15, H.f29665a, null);
            str8 = strP2;
            i10 = iF;
            i11 = 65535;
            str12 = strP6;
            str11 = strP5;
            str6 = str16;
            str = str15;
            str2 = str14;
            str9 = strP3;
            str3 = str13;
            str10 = strP4;
            str5 = str17;
            str4 = str18;
            l10 = l11;
            j10 = jX;
            str7 = strP;
        } else {
            boolean z10 = true;
            int iF2 = 0;
            String str19 = null;
            String str20 = null;
            Integer num2 = null;
            String str21 = null;
            String str22 = null;
            String str23 = null;
            Long l12 = null;
            String strP7 = null;
            String strP8 = null;
            String strP9 = null;
            String strP10 = null;
            long jX2 = 0;
            int i14 = 0;
            String str24 = null;
            String strP11 = null;
            String strP12 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z10 = false;
                        i12 = 11;
                        c10 = '\t';
                        break;
                    case 0:
                        strP11 = cVarB.p(descriptor2, 0);
                        i14 |= 1;
                        i12 = 11;
                        i13 = 10;
                        c10 = '\t';
                        break;
                    case 1:
                        i14 |= 2;
                        iF2 = cVarB.F(descriptor2, 1);
                        i12 = 11;
                        i13 = 10;
                        c10 = '\t';
                        break;
                    case 2:
                        strP12 = cVarB.p(descriptor2, 2);
                        i14 |= 4;
                        i12 = 11;
                        i13 = 10;
                        c10 = '\t';
                        break;
                    case 3:
                        jX2 = cVarB.x(descriptor2, 3);
                        i14 |= 8;
                        i12 = 11;
                        i13 = 10;
                        c10 = '\t';
                        break;
                    case 4:
                        str24 = (String) cVarB.j(descriptor2, 4, o0.f29743a, str24);
                        i14 |= 16;
                        i12 = 11;
                        i13 = 10;
                        c10 = '\t';
                        break;
                    case 5:
                        strP7 = cVarB.p(descriptor2, 5);
                        i14 |= 32;
                        i12 = 11;
                        i13 = 10;
                        c10 = '\t';
                        break;
                    case 6:
                        str20 = (String) cVarB.j(descriptor2, 6, o0.f29743a, str20);
                        i14 |= 64;
                        i12 = 11;
                        i13 = 10;
                        c10 = '\t';
                        break;
                    case 7:
                        str19 = (String) cVarB.j(descriptor2, 7, o0.f29743a, str19);
                        i14 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        i12 = 11;
                        i13 = 10;
                        c10 = '\t';
                        break;
                    case 8:
                        strP8 = cVarB.p(descriptor2, 8);
                        i14 |= 256;
                        c10 = c10;
                        i12 = 11;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        str23 = (String) cVarB.j(descriptor2, 9, o0.f29743a, str23);
                        i14 |= 512;
                        c10 = '\t';
                        i12 = 11;
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        strP9 = cVarB.p(descriptor2, i13);
                        i14 |= 1024;
                        c10 = '\t';
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        strP10 = cVarB.p(descriptor2, i12);
                        i14 |= CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                        c10 = '\t';
                        break;
                    case 12:
                        l12 = (Long) cVarB.j(descriptor2, 12, O.f29673a, l12);
                        i14 |= 4096;
                        c10 = '\t';
                        break;
                    case 13:
                        str22 = (String) cVarB.j(descriptor2, 13, o0.f29743a, str22);
                        i14 |= 8192;
                        c10 = '\t';
                        break;
                    case 14:
                        str21 = (String) cVarB.j(descriptor2, 14, o0.f29743a, str21);
                        i14 |= 16384;
                        c10 = '\t';
                        break;
                    case SentryLockReason.ANY /* 15 */:
                        num2 = (Integer) cVarB.j(descriptor2, 15, H.f29665a, num2);
                        i14 |= 32768;
                        c10 = '\t';
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            i10 = iF2;
            str = str19;
            str2 = str20;
            str3 = str24;
            i11 = i14;
            num = num2;
            str4 = str21;
            str5 = str22;
            str6 = str23;
            l10 = l12;
            str7 = strP11;
            str8 = strP12;
            str9 = strP7;
            str10 = strP8;
            str11 = strP9;
            str12 = strP10;
            j10 = jX2;
        }
        cVarB.c(descriptor2);
        return new BackendEvent.Ad(i11, str7, i10, str8, j10, str3, str9, str2, str, str10, str6, str11, str12, l10, str5, str4, num, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, BackendEvent.Ad value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        BackendEvent.Ad.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public p069ec.b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
