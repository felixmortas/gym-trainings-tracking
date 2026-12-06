package com.revenuecat.purchases.google.history;

import com.revenuecat.purchases.google.ErrorsKt;
import java.util.List;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class PurchaseHistoryResult {
    private final String continuationToken;
    private final List<PurchaseHistoryRecord> records;
    private final int responseCode;

    public PurchaseHistoryResult(int i10, List<PurchaseHistoryRecord> records, String str) {
        q.g(records, "records");
        this.responseCode = i10;
        this.records = records;
        this.continuationToken = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PurchaseHistoryResult copy$default(PurchaseHistoryResult purchaseHistoryResult, int i10, List list, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = purchaseHistoryResult.responseCode;
        }
        if ((i11 & 2) != 0) {
            list = purchaseHistoryResult.records;
        }
        if ((i11 & 4) != 0) {
            str = purchaseHistoryResult.continuationToken;
        }
        return purchaseHistoryResult.copy(i10, list, str);
    }

    public final int component1() {
        return this.responseCode;
    }

    public final List<PurchaseHistoryRecord> component2() {
        return this.records;
    }

    public final String component3() {
        return this.continuationToken;
    }

    public final PurchaseHistoryResult copy(int i10, List<PurchaseHistoryRecord> records, String str) {
        q.g(records, "records");
        return new PurchaseHistoryResult(i10, records, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PurchaseHistoryResult)) {
            return false;
        }
        PurchaseHistoryResult purchaseHistoryResult = (PurchaseHistoryResult) obj;
        return this.responseCode == purchaseHistoryResult.responseCode && q.b(this.records, purchaseHistoryResult.records) && q.b(this.continuationToken, purchaseHistoryResult.continuationToken);
    }

    public final String getContinuationToken() {
        return this.continuationToken;
    }

    public final List<PurchaseHistoryRecord> getRecords() {
        return this.records;
    }

    public final int getResponseCode() {
        return this.responseCode;
    }

    public final String getResponseCodeString() {
        return ErrorsKt.getBillingResponseCodeName(this.responseCode);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.responseCode) * 31) + this.records.hashCode()) * 31;
        String str = this.continuationToken;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isSuccess() {
        return this.responseCode == 0;
    }

    public String toString() {
        return "PurchaseHistoryResult(responseCode=" + this.responseCode + ", records=" + this.records + ", continuationToken=" + this.continuationToken + ')';
    }
}
