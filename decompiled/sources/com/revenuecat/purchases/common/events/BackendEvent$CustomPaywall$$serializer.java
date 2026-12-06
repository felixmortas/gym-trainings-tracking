package com.revenuecat.purchases.common.events;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import ic.C;
import ic.C2038b0;
import ic.H;
import ic.O;
import ic.k0;
import ic.o0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class BackendEvent$CustomPaywall$$serializer implements C {
    public static final BackendEvent$CustomPaywall$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        BackendEvent$CustomPaywall$$serializer backendEvent$CustomPaywall$$serializer = new BackendEvent$CustomPaywall$$serializer();
        INSTANCE = backendEvent$CustomPaywall$$serializer;
        C2038b0 c2038b0 = new C2038b0("custom_paywall_event", backendEvent$CustomPaywall$$serializer, 8);
        c2038b0.l("id", false);
        c2038b0.l("version", false);
        c2038b0.l("type", false);
        c2038b0.l("app_user_id", false);
        c2038b0.l(DiagnosticsEntry.APP_SESSION_ID_KEY, true);
        c2038b0.l("timestamp", false);
        c2038b0.l("paywall_id", true);
        c2038b0.l("offering_id", true);
        descriptor = c2038b0;
    }

    private BackendEvent$CustomPaywall$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        o0 o0Var = o0.f29743a;
        return new b[]{o0Var, H.f29665a, o0Var, o0Var, p083fc.a.p(o0Var), O.f29673a, p083fc.a.p(o0Var), p083fc.a.p(o0Var)};
    }

    @Override // p069ec.a
    public BackendEvent.CustomPaywall deserialize(e decoder) {
        int i10;
        String str;
        String str2;
        int i11;
        String str3;
        String str4;
        String str5;
        String str6;
        long j10;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        if (cVarB.o()) {
            String strP = cVarB.p(descriptor2, 0);
            int iF = cVarB.F(descriptor2, 1);
            String strP2 = cVarB.p(descriptor2, 2);
            String strP3 = cVarB.p(descriptor2, 3);
            o0 o0Var = o0.f29743a;
            String str7 = (String) cVarB.j(descriptor2, 4, o0Var, null);
            long jX = cVarB.x(descriptor2, 5);
            String str8 = (String) cVarB.j(descriptor2, 6, o0Var, null);
            str3 = strP;
            str = (String) cVarB.j(descriptor2, 7, o0Var, null);
            str2 = str8;
            i10 = 255;
            str5 = strP3;
            str6 = str7;
            str4 = strP2;
            i11 = iF;
            j10 = jX;
        } else {
            boolean z10 = true;
            int i12 = 0;
            String str9 = null;
            String strP4 = null;
            String str10 = null;
            long jX2 = 0;
            int iF2 = 0;
            String str11 = null;
            String strP5 = null;
            String strP6 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        z10 = false;
                        break;
                    case 0:
                        i12 |= 1;
                        strP5 = cVarB.p(descriptor2, 0);
                        continue;
                    case 1:
                        i12 |= 2;
                        iF2 = cVarB.F(descriptor2, 1);
                        continue;
                    case 2:
                        strP6 = cVarB.p(descriptor2, 2);
                        i12 |= 4;
                        continue;
                    case 3:
                        strP4 = cVarB.p(descriptor2, 3);
                        i12 |= 8;
                        break;
                    case 4:
                        str10 = (String) cVarB.j(descriptor2, 4, o0.f29743a, str10);
                        i12 |= 16;
                        break;
                    case 5:
                        jX2 = cVarB.x(descriptor2, 5);
                        i12 |= 32;
                        break;
                    case 6:
                        str11 = (String) cVarB.j(descriptor2, 6, o0.f29743a, str11);
                        i12 |= 64;
                        break;
                    case 7:
                        str9 = (String) cVarB.j(descriptor2, 7, o0.f29743a, str9);
                        i12 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            i10 = i12;
            str = str9;
            str2 = str11;
            i11 = iF2;
            str3 = strP5;
            str4 = strP6;
            str5 = strP4;
            str6 = str10;
            j10 = jX2;
        }
        cVarB.c(descriptor2);
        return new BackendEvent.CustomPaywall(i10, str3, i11, str4, str5, str6, j10, str2, str, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, BackendEvent.CustomPaywall value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        BackendEvent.CustomPaywall.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
