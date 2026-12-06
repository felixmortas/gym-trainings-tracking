package com.revenuecat.purchases.google.history;

import com.revenuecat.purchases.PresentedOfferingContext;
import com.revenuecat.purchases.ProductType;
import com.revenuecat.purchases.ReplacementMode;
import com.revenuecat.purchases.models.PurchaseState;
import com.revenuecat.purchases.models.PurchaseType;
import com.revenuecat.purchases.models.StoreTransaction;
import java.util.List;
import kotlin.jvm.internal.q;
import org.json.JSONObject;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class PurchaseHistoryRecord {
    private final PurchaseData purchaseData;
    private final String rawJson;
    private final String signature;

    public PurchaseHistoryRecord(PurchaseData purchaseData, String signature, String rawJson) {
        q.g(purchaseData, "purchaseData");
        q.g(signature, "signature");
        q.g(rawJson, "rawJson");
        this.purchaseData = purchaseData;
        this.signature = signature;
        this.rawJson = rawJson;
    }

    public static /* synthetic */ PurchaseHistoryRecord copy$default(PurchaseHistoryRecord purchaseHistoryRecord, PurchaseData purchaseData, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            purchaseData = purchaseHistoryRecord.purchaseData;
        }
        if ((i10 & 2) != 0) {
            str = purchaseHistoryRecord.signature;
        }
        if ((i10 & 4) != 0) {
            str2 = purchaseHistoryRecord.rawJson;
        }
        return purchaseHistoryRecord.copy(purchaseData, str, str2);
    }

    public final PurchaseData component1() {
        return this.purchaseData;
    }

    public final String component2() {
        return this.signature;
    }

    public final String component3() {
        return this.rawJson;
    }

    public final PurchaseHistoryRecord copy(PurchaseData purchaseData, String signature, String rawJson) {
        q.g(purchaseData, "purchaseData");
        q.g(signature, "signature");
        q.g(rawJson, "rawJson");
        return new PurchaseHistoryRecord(purchaseData, signature, rawJson);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PurchaseHistoryRecord)) {
            return false;
        }
        PurchaseHistoryRecord purchaseHistoryRecord = (PurchaseHistoryRecord) obj;
        return q.b(this.purchaseData, purchaseHistoryRecord.purchaseData) && q.b(this.signature, purchaseHistoryRecord.signature) && q.b(this.rawJson, purchaseHistoryRecord.rawJson);
    }

    public final PurchaseData getPurchaseData() {
        return this.purchaseData;
    }

    public final String getRawJson() {
        return this.rawJson;
    }

    public final String getSignature() {
        return this.signature;
    }

    public int hashCode() {
        return (((this.purchaseData.hashCode() * 31) + this.signature.hashCode()) * 31) + this.rawJson.hashCode();
    }

    public final StoreTransaction toStoreTransaction(ProductType type) {
        q.g(type, "type");
        return new StoreTransaction(this.purchaseData.getOrderId(), (List<String>) AbstractC2399p.e(this.purchaseData.getProductId()), type, this.purchaseData.getPurchaseTime(), this.purchaseData.getPurchaseToken(), PurchaseState.UNSPECIFIED_STATE, (Boolean) null, this.signature, new JSONObject(this.rawJson), (PresentedOfferingContext) null, (String) null, PurchaseType.GOOGLE_RESTORED_PURCHASE, (String) null, (String) null, (ReplacementMode) null);
    }

    public String toString() {
        return "PurchaseHistoryRecord(purchaseData=" + this.purchaseData + ", signature=" + this.signature + ", rawJson=" + this.rawJson + ')';
    }
}
