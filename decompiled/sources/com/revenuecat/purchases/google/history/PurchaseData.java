package com.revenuecat.purchases.google.history;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.revenuecat.purchases.common.LogWrapperKt;
import io.sentry.clientreport.DiscardedEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class PurchaseData {
    public static final Companion Companion = new Companion(null);
    private final boolean acknowledged;
    private final boolean autoRenewing;
    private final String orderId;
    private final String packageName;
    private final String productId;
    private final int purchaseState;
    private final long purchaseTime;
    private final String purchaseToken;
    private final int quantity;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PurchaseData fromJson(String json) {
            q.g(json, "json");
            try {
                JSONObject jSONObject = new JSONObject(json);
                String strOptString = jSONObject.optString("orderId", "");
                q.f(strOptString, "jsonObject.optString(\"orderId\", \"\")");
                String strOptString2 = jSONObject.optString("packageName", "");
                q.f(strOptString2, "jsonObject.optString(\"packageName\", \"\")");
                String strOptString3 = jSONObject.optString("productId", "");
                q.f(strOptString3, "jsonObject.optString(\"productId\", \"\")");
                long jOptLong = jSONObject.optLong("purchaseTime", 0L);
                int iOptInt = jSONObject.optInt("purchaseState", 0);
                String strOptString4 = jSONObject.optString("purchaseToken", "");
                q.f(strOptString4, "jsonObject.optString(\"purchaseToken\", \"\")");
                return new PurchaseData(strOptString, strOptString2, strOptString3, jOptLong, iOptInt, strOptString4, jSONObject.optInt(DiscardedEvent.JsonKeys.QUANTITY, 1), jSONObject.optBoolean("acknowledged", false), jSONObject.optBoolean("autoRenewing", false));
            } catch (Throwable th) {
                LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", "Error parsing AIDL purchase data JSON: " + json, th);
                return null;
            }
        }

        private Companion() {
        }
    }

    public PurchaseData(String orderId, String packageName, String productId, long j10, int i10, String purchaseToken, int i11, boolean z10, boolean z11) {
        q.g(orderId, "orderId");
        q.g(packageName, "packageName");
        q.g(productId, "productId");
        q.g(purchaseToken, "purchaseToken");
        this.orderId = orderId;
        this.packageName = packageName;
        this.productId = productId;
        this.purchaseTime = j10;
        this.purchaseState = i10;
        this.purchaseToken = purchaseToken;
        this.quantity = i11;
        this.acknowledged = z10;
        this.autoRenewing = z11;
    }

    public static /* synthetic */ PurchaseData copy$default(PurchaseData purchaseData, String str, String str2, String str3, long j10, int i10, String str4, int i11, boolean z10, boolean z11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = purchaseData.orderId;
        }
        if ((i12 & 2) != 0) {
            str2 = purchaseData.packageName;
        }
        if ((i12 & 4) != 0) {
            str3 = purchaseData.productId;
        }
        if ((i12 & 8) != 0) {
            j10 = purchaseData.purchaseTime;
        }
        if ((i12 & 16) != 0) {
            i10 = purchaseData.purchaseState;
        }
        if ((i12 & 32) != 0) {
            str4 = purchaseData.purchaseToken;
        }
        if ((i12 & 64) != 0) {
            i11 = purchaseData.quantity;
        }
        if ((i12 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0) {
            z10 = purchaseData.acknowledged;
        }
        if ((i12 & 256) != 0) {
            z11 = purchaseData.autoRenewing;
        }
        boolean z12 = z11;
        int i13 = i11;
        int i14 = i10;
        long j11 = j10;
        String str5 = str3;
        return purchaseData.copy(str, str2, str5, j11, i14, str4, i13, z10, z12);
    }

    public final String component1() {
        return this.orderId;
    }

    public final String component2() {
        return this.packageName;
    }

    public final String component3() {
        return this.productId;
    }

    public final long component4() {
        return this.purchaseTime;
    }

    public final int component5() {
        return this.purchaseState;
    }

    public final String component6() {
        return this.purchaseToken;
    }

    public final int component7() {
        return this.quantity;
    }

    public final boolean component8() {
        return this.acknowledged;
    }

    public final boolean component9() {
        return this.autoRenewing;
    }

    public final PurchaseData copy(String orderId, String packageName, String productId, long j10, int i10, String purchaseToken, int i11, boolean z10, boolean z11) {
        q.g(orderId, "orderId");
        q.g(packageName, "packageName");
        q.g(productId, "productId");
        q.g(purchaseToken, "purchaseToken");
        return new PurchaseData(orderId, packageName, productId, j10, i10, purchaseToken, i11, z10, z11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PurchaseData)) {
            return false;
        }
        PurchaseData purchaseData = (PurchaseData) obj;
        return q.b(this.orderId, purchaseData.orderId) && q.b(this.packageName, purchaseData.packageName) && q.b(this.productId, purchaseData.productId) && this.purchaseTime == purchaseData.purchaseTime && this.purchaseState == purchaseData.purchaseState && q.b(this.purchaseToken, purchaseData.purchaseToken) && this.quantity == purchaseData.quantity && this.acknowledged == purchaseData.acknowledged && this.autoRenewing == purchaseData.autoRenewing;
    }

    public final boolean getAcknowledged() {
        return this.acknowledged;
    }

    public final boolean getAutoRenewing() {
        return this.autoRenewing;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final int getPurchaseState() {
        return this.purchaseState;
    }

    public final long getPurchaseTime() {
        return this.purchaseTime;
    }

    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public int hashCode() {
        return (((((((((((((((this.orderId.hashCode() * 31) + this.packageName.hashCode()) * 31) + this.productId.hashCode()) * 31) + Long.hashCode(this.purchaseTime)) * 31) + Integer.hashCode(this.purchaseState)) * 31) + this.purchaseToken.hashCode()) * 31) + Integer.hashCode(this.quantity)) * 31) + Boolean.hashCode(this.acknowledged)) * 31) + Boolean.hashCode(this.autoRenewing);
    }

    public String toString() {
        return "PurchaseData(orderId=" + this.orderId + ", packageName=" + this.packageName + ", productId=" + this.productId + ", purchaseTime=" + this.purchaseTime + ", purchaseState=" + this.purchaseState + ", purchaseToken=" + this.purchaseToken + ", quantity=" + this.quantity + ", acknowledged=" + this.acknowledged + ", autoRenewing=" + this.autoRenewing + ')';
    }
}
