package com.revenuecat.purchases.common.responses;

import com.amazon.a.a.o.b;
import com.facebook.react.uimanager.Spacing;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import com.revenuecat.purchases.OwnershipType;
import com.revenuecat.purchases.PeriodType;
import com.revenuecat.purchases.Store;
import com.revenuecat.purchases.StoreSerializer;
import com.revenuecat.purchases.utils.serializers.ISO8601DateSerializer;
import ic.C;
import ic.C2038b0;
import ic.C2046h;
import ic.k0;
import ic.o0;
import io.sentry.SentryLockReason;
import java.util.Date;
import kotlin.jvm.internal.q;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class SubscriptionInfoResponse$$serializer implements C {
    public static final SubscriptionInfoResponse$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        SubscriptionInfoResponse$$serializer subscriptionInfoResponse$$serializer = new SubscriptionInfoResponse$$serializer();
        INSTANCE = subscriptionInfoResponse$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.common.responses.SubscriptionInfoResponse", subscriptionInfoResponse$$serializer, 17);
        c2038b0.l("purchase_date", false);
        c2038b0.l("original_purchase_date", true);
        c2038b0.l("expires_date", true);
        c2038b0.l(ProductResponseJsonKeys.STORE, false);
        c2038b0.l(ProductResponseJsonKeys.IS_SANDBOX, false);
        c2038b0.l(ProductResponseJsonKeys.UNSUBSCRIBE_DETECTED_AT, true);
        c2038b0.l(ProductResponseJsonKeys.BILLING_ISSUES_DETECTED_AT, true);
        c2038b0.l("grace_period_expires_date", true);
        c2038b0.l(ProductResponseJsonKeys.OWNERSHIP_TYPE, true);
        c2038b0.l(ProductResponseJsonKeys.PERIOD_TYPE, false);
        c2038b0.l("refunded_at", true);
        c2038b0.l("store_transaction_id", true);
        c2038b0.l("auto_resume_date", true);
        c2038b0.l("display_name", true);
        c2038b0.l(b.f17876x, true);
        c2038b0.l("product_plan_identifier", true);
        c2038b0.l("management_url", true);
        descriptor = c2038b0;
    }

    private SubscriptionInfoResponse$$serializer() {
    }

    @Override // ic.C
    public p069ec.b[] childSerializers() {
        p069ec.b[] bVarArr = SubscriptionInfoResponse.$childSerializers;
        ISO8601DateSerializer iSO8601DateSerializer = ISO8601DateSerializer.INSTANCE;
        p069ec.b bVarP = a.p(iSO8601DateSerializer);
        p069ec.b bVarP2 = a.p(iSO8601DateSerializer);
        p069ec.b bVarP3 = a.p(iSO8601DateSerializer);
        p069ec.b bVarP4 = a.p(iSO8601DateSerializer);
        p069ec.b bVarP5 = a.p(iSO8601DateSerializer);
        p069ec.b bVar = bVarArr[8];
        p069ec.b bVar2 = bVarArr[9];
        p069ec.b bVarP6 = a.p(iSO8601DateSerializer);
        o0 o0Var = o0.f29743a;
        return new p069ec.b[]{iSO8601DateSerializer, bVarP, bVarP2, StoreSerializer.INSTANCE, C2046h.f29720a, bVarP3, bVarP4, bVarP5, bVar, bVar2, bVarP6, a.p(o0Var), a.p(iSO8601DateSerializer), a.p(o0Var), a.p(SubscriptionInfoResponse$PriceResponse$$serializer.INSTANCE), a.p(o0Var), a.p(o0Var)};
    }

    @Override // p069ec.a
    public SubscriptionInfoResponse deserialize(e decoder) {
        int i10;
        Date date;
        SubscriptionInfoResponse.PriceResponse priceResponse;
        Date date2;
        String str;
        String str2;
        String str3;
        Date date3;
        PeriodType periodType;
        OwnershipType ownershipType;
        Date date4;
        Date date5;
        Date date6;
        Date date7;
        Store store;
        Date date8;
        String str4;
        boolean z10;
        int i11;
        Store store2;
        Date date9;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        p069ec.b[] bVarArr = SubscriptionInfoResponse.$childSerializers;
        if (cVarB.o()) {
            ISO8601DateSerializer iSO8601DateSerializer = ISO8601DateSerializer.INSTANCE;
            Date date10 = (Date) cVarB.C(descriptor2, 0, iSO8601DateSerializer, null);
            Date date11 = (Date) cVarB.j(descriptor2, 1, iSO8601DateSerializer, null);
            Date date12 = (Date) cVarB.j(descriptor2, 2, iSO8601DateSerializer, null);
            Store store3 = (Store) cVarB.C(descriptor2, 3, StoreSerializer.INSTANCE, null);
            boolean zI = cVarB.i(descriptor2, 4);
            Date date13 = (Date) cVarB.j(descriptor2, 5, iSO8601DateSerializer, null);
            Date date14 = (Date) cVarB.j(descriptor2, 6, iSO8601DateSerializer, null);
            Date date15 = (Date) cVarB.j(descriptor2, 7, iSO8601DateSerializer, null);
            OwnershipType ownershipType2 = (OwnershipType) cVarB.C(descriptor2, 8, bVarArr[8], null);
            PeriodType periodType2 = (PeriodType) cVarB.C(descriptor2, 9, bVarArr[9], null);
            Date date16 = (Date) cVarB.j(descriptor2, 10, iSO8601DateSerializer, null);
            o0 o0Var = o0.f29743a;
            String str5 = (String) cVarB.j(descriptor2, 11, o0Var, null);
            Date date17 = (Date) cVarB.j(descriptor2, 12, iSO8601DateSerializer, null);
            String str6 = (String) cVarB.j(descriptor2, 13, o0Var, null);
            SubscriptionInfoResponse.PriceResponse priceResponse2 = (SubscriptionInfoResponse.PriceResponse) cVarB.j(descriptor2, 14, SubscriptionInfoResponse$PriceResponse$$serializer.INSTANCE, null);
            String str7 = (String) cVarB.j(descriptor2, 15, o0Var, null);
            i10 = 131071;
            str2 = (String) cVarB.j(descriptor2, 16, o0Var, null);
            str3 = str7;
            date3 = date16;
            ownershipType = ownershipType2;
            date6 = date11;
            date = date10;
            store = store3;
            date5 = date15;
            date4 = date14;
            date8 = date13;
            z10 = zI;
            date7 = date12;
            priceResponse = priceResponse2;
            date2 = date17;
            str4 = str6;
            str = str5;
            periodType = periodType2;
        } else {
            int i12 = 9;
            int i13 = 8;
            boolean z11 = true;
            boolean zI2 = false;
            String str8 = null;
            SubscriptionInfoResponse.PriceResponse priceResponse3 = null;
            Date date18 = null;
            String str9 = null;
            Store store4 = null;
            String str10 = null;
            Date date19 = null;
            PeriodType periodType3 = null;
            OwnershipType ownershipType3 = null;
            Date date20 = null;
            Date date21 = null;
            Date date22 = null;
            Date date23 = null;
            Date date24 = null;
            Date date25 = null;
            i10 = 0;
            String str11 = null;
            while (z11) {
                Store store5 = store4;
                int iQ = cVarB.q(descriptor2);
                switch (iQ) {
                    case -1:
                        store2 = store5;
                        z11 = false;
                        store4 = store2;
                        date21 = date21;
                        str8 = str8;
                        i13 = 8;
                        i12 = 9;
                        break;
                    case 0:
                        store2 = store5;
                        date23 = (Date) cVarB.C(descriptor2, 0, ISO8601DateSerializer.INSTANCE, date23);
                        i10 |= 1;
                        date24 = date24;
                        store4 = store2;
                        date21 = date21;
                        str8 = str8;
                        i13 = 8;
                        i12 = 9;
                        break;
                    case 1:
                        store2 = store5;
                        date24 = (Date) cVarB.j(descriptor2, 1, ISO8601DateSerializer.INSTANCE, date24);
                        i10 |= 2;
                        date25 = date25;
                        store4 = store2;
                        date21 = date21;
                        str8 = str8;
                        i13 = 8;
                        i12 = 9;
                        break;
                    case 2:
                        store2 = store5;
                        date25 = (Date) cVarB.j(descriptor2, 2, ISO8601DateSerializer.INSTANCE, date25);
                        i10 |= 4;
                        store4 = store2;
                        date21 = date21;
                        str8 = str8;
                        i13 = 8;
                        i12 = 9;
                        break;
                    case 3:
                        str8 = str8;
                        date21 = date21;
                        store4 = (Store) cVarB.C(descriptor2, 3, StoreSerializer.INSTANCE, store5);
                        i10 |= 8;
                        date21 = date21;
                        str8 = str8;
                        i13 = 8;
                        i12 = 9;
                        break;
                    case 4:
                        date9 = date21;
                        zI2 = cVarB.i(descriptor2, 4);
                        i10 |= 16;
                        date21 = date9;
                        str8 = str8;
                        store4 = store5;
                        i13 = 8;
                        i12 = 9;
                        break;
                    case 5:
                        date9 = (Date) cVarB.j(descriptor2, 5, ISO8601DateSerializer.INSTANCE, date21);
                        i10 |= 32;
                        date21 = date9;
                        str8 = str8;
                        store4 = store5;
                        i13 = 8;
                        i12 = 9;
                        break;
                    case 6:
                        date20 = (Date) cVarB.j(descriptor2, 6, ISO8601DateSerializer.INSTANCE, date20);
                        i10 |= 64;
                        store4 = store5;
                        date21 = date21;
                        i13 = 8;
                        i12 = 9;
                        break;
                    case 7:
                        date22 = (Date) cVarB.j(descriptor2, 7, ISO8601DateSerializer.INSTANCE, date22);
                        i10 |= CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
                        store4 = store5;
                        date21 = date21;
                        i13 = 8;
                        i12 = 9;
                        break;
                    case 8:
                        ownershipType3 = (OwnershipType) cVarB.C(descriptor2, i13, bVarArr[i13], ownershipType3);
                        i10 |= 256;
                        store4 = store5;
                        date21 = date21;
                        i12 = 9;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        date21 = date21;
                        periodType3 = (PeriodType) cVarB.C(descriptor2, i12, bVarArr[i12], periodType3);
                        i10 |= 512;
                        store4 = store5;
                        date21 = date21;
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        date21 = date21;
                        date19 = (Date) cVarB.j(descriptor2, 10, ISO8601DateSerializer.INSTANCE, date19);
                        i10 |= 1024;
                        store4 = store5;
                        date21 = date21;
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        date21 = date21;
                        str9 = (String) cVarB.j(descriptor2, 11, o0.f29743a, str9);
                        i10 |= CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
                        store4 = store5;
                        date21 = date21;
                        break;
                    case 12:
                        date21 = date21;
                        date18 = (Date) cVarB.j(descriptor2, 12, ISO8601DateSerializer.INSTANCE, date18);
                        i10 |= 4096;
                        store4 = store5;
                        date21 = date21;
                        break;
                    case 13:
                        date21 = date21;
                        str8 = (String) cVarB.j(descriptor2, 13, o0.f29743a, str8);
                        i10 |= 8192;
                        store4 = store5;
                        date21 = date21;
                        break;
                    case 14:
                        date21 = date21;
                        priceResponse3 = (SubscriptionInfoResponse.PriceResponse) cVarB.j(descriptor2, 14, SubscriptionInfoResponse$PriceResponse$$serializer.INSTANCE, priceResponse3);
                        i10 |= 16384;
                        store4 = store5;
                        date21 = date21;
                        break;
                    case SentryLockReason.ANY /* 15 */:
                        str10 = (String) cVarB.j(descriptor2, 15, o0.f29743a, str10);
                        i11 = 32768;
                        i10 |= i11;
                        store4 = store5;
                        date21 = date21;
                        break;
                    case 16:
                        str11 = (String) cVarB.j(descriptor2, 16, o0.f29743a, str11);
                        i11 = 65536;
                        i10 |= i11;
                        store4 = store5;
                        date21 = date21;
                        break;
                    default:
                        throw new j(iQ);
                }
            }
            date = date23;
            priceResponse = priceResponse3;
            date2 = date18;
            str = str9;
            str2 = str11;
            str3 = str10;
            date3 = date19;
            periodType = periodType3;
            ownershipType = ownershipType3;
            date4 = date20;
            date5 = date22;
            date6 = date24;
            date7 = date25;
            store = store4;
            date8 = date21;
            str4 = str8;
            z10 = zI2;
        }
        int i14 = i10;
        cVarB.c(descriptor2);
        return new SubscriptionInfoResponse(i14, date, date6, date7, store, z10, date8, date4, date5, ownershipType, periodType, date3, str, date2, str4, priceResponse, str3, str2, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, SubscriptionInfoResponse value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        SubscriptionInfoResponse.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public p069ec.b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
