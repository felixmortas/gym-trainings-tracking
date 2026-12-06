package com.revenuecat.purchases.common.caching;

import com.revenuecat.purchases.PurchasesAreCompletedBy;
import com.revenuecat.purchases.common.ReceiptInfo;
import com.revenuecat.purchases.common.ReceiptInfo$$serializer;
import com.revenuecat.purchases.paywalls.events.PaywallPostReceiptData;
import com.revenuecat.purchases.paywalls.events.PaywallPostReceiptData$$serializer;
import ic.C;
import ic.C2038b0;
import ic.k0;
import ic.o0;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.j;
import p083fc.a;
import p111hc.c;
import p111hc.d;
import p111hc.e;
import p111hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class LocalTransactionMetadata$$serializer implements C {
    public static final LocalTransactionMetadata$$serializer INSTANCE;
    private static final /* synthetic */ C2038b0 descriptor;

    static {
        LocalTransactionMetadata$$serializer localTransactionMetadata$$serializer = new LocalTransactionMetadata$$serializer();
        INSTANCE = localTransactionMetadata$$serializer;
        C2038b0 c2038b0 = new C2038b0("com.revenuecat.purchases.common.caching.LocalTransactionMetadata", localTransactionMetadata$$serializer, 4);
        c2038b0.l("token", false);
        c2038b0.l("receipt_info", false);
        c2038b0.l("paywall_data", true);
        c2038b0.l("purchases_are_completed_by", false);
        descriptor = c2038b0;
    }

    private LocalTransactionMetadata$$serializer() {
    }

    @Override // ic.C
    public b[] childSerializers() {
        return new b[]{o0.f29743a, ReceiptInfo$$serializer.INSTANCE, a.p(PaywallPostReceiptData$$serializer.INSTANCE), LocalTransactionMetadata.$childSerializers[3]};
    }

    @Override // p069ec.a
    public LocalTransactionMetadata deserialize(e decoder) {
        int i10;
        String str;
        ReceiptInfo receiptInfo;
        PaywallPostReceiptData paywallPostReceiptData;
        PurchasesAreCompletedBy purchasesAreCompletedBy;
        q.g(decoder, "decoder");
        p097gc.e descriptor2 = getDescriptor();
        c cVarB = decoder.b(descriptor2);
        b[] bVarArr = LocalTransactionMetadata.$childSerializers;
        String strP = null;
        if (cVarB.o()) {
            String strP2 = cVarB.p(descriptor2, 0);
            ReceiptInfo receiptInfo2 = (ReceiptInfo) cVarB.C(descriptor2, 1, ReceiptInfo$$serializer.INSTANCE, null);
            PaywallPostReceiptData paywallPostReceiptData2 = (PaywallPostReceiptData) cVarB.j(descriptor2, 2, PaywallPostReceiptData$$serializer.INSTANCE, null);
            purchasesAreCompletedBy = (PurchasesAreCompletedBy) cVarB.C(descriptor2, 3, bVarArr[3], null);
            str = strP2;
            paywallPostReceiptData = paywallPostReceiptData2;
            i10 = 15;
            receiptInfo = receiptInfo2;
        } else {
            boolean z10 = true;
            int i11 = 0;
            ReceiptInfo receiptInfo3 = null;
            PaywallPostReceiptData paywallPostReceiptData3 = null;
            PurchasesAreCompletedBy purchasesAreCompletedBy2 = null;
            while (z10) {
                int iQ = cVarB.q(descriptor2);
                if (iQ == -1) {
                    z10 = false;
                } else if (iQ == 0) {
                    strP = cVarB.p(descriptor2, 0);
                    i11 |= 1;
                } else if (iQ == 1) {
                    receiptInfo3 = (ReceiptInfo) cVarB.C(descriptor2, 1, ReceiptInfo$$serializer.INSTANCE, receiptInfo3);
                    i11 |= 2;
                } else if (iQ == 2) {
                    paywallPostReceiptData3 = (PaywallPostReceiptData) cVarB.j(descriptor2, 2, PaywallPostReceiptData$$serializer.INSTANCE, paywallPostReceiptData3);
                    i11 |= 4;
                } else {
                    if (iQ != 3) {
                        throw new j(iQ);
                    }
                    purchasesAreCompletedBy2 = (PurchasesAreCompletedBy) cVarB.C(descriptor2, 3, bVarArr[3], purchasesAreCompletedBy2);
                    i11 |= 8;
                }
            }
            i10 = i11;
            str = strP;
            receiptInfo = receiptInfo3;
            paywallPostReceiptData = paywallPostReceiptData3;
            purchasesAreCompletedBy = purchasesAreCompletedBy2;
        }
        cVarB.c(descriptor2);
        return new LocalTransactionMetadata(i10, str, receiptInfo, paywallPostReceiptData, purchasesAreCompletedBy, (k0) null);
    }

    @Override // p069ec.b, p069ec.h, p069ec.a
    public p097gc.e getDescriptor() {
        return descriptor;
    }

    @Override // p069ec.h
    public void serialize(f encoder, LocalTransactionMetadata value) {
        q.g(encoder, "encoder");
        q.g(value, "value");
        p097gc.e descriptor2 = getDescriptor();
        d dVarB = encoder.b(descriptor2);
        LocalTransactionMetadata.write$Self$purchases_defaultsBc8Release(value, dVarB, descriptor2);
        dVarB.c(descriptor2);
    }

    @Override // ic.C
    public b[] typeParametersSerializers() {
        return C.a.a(this);
    }
}
