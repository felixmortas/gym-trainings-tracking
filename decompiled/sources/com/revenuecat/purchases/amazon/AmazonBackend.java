package com.revenuecat.purchases.amazon;

import com.revenuecat.purchases.common.BackendHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p293vb.H;
import p293vb.q;
import p293vb.w;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class AmazonBackend {
    private final BackendHelper backendHelper;
    private volatile Map<List<String>, List<q>> postAmazonReceiptCallbacks;

    public AmazonBackend(BackendHelper backendHelper) {
        kotlin.jvm.internal.q.g(backendHelper, "backendHelper");
        this.backendHelper = backendHelper;
        this.postAmazonReceiptCallbacks = new LinkedHashMap();
    }

    public final void getAmazonReceiptData(String receiptId, String storeUserID, Function1 onSuccess, Function1 onError) {
        kotlin.jvm.internal.q.g(receiptId, "receiptId");
        kotlin.jvm.internal.q.g(storeUserID, "storeUserID");
        kotlin.jvm.internal.q.g(onSuccess, "onSuccess");
        kotlin.jvm.internal.q.g(onError, "onError");
        List<String> listO = AbstractC2399p.o(receiptId, storeUserID);
        AmazonBackend$getAmazonReceiptData$call$1 amazonBackend$getAmazonReceiptData$call$1 = new AmazonBackend$getAmazonReceiptData$call$1(this, storeUserID, receiptId, listO);
        q qVarA = w.a(onSuccess, onError);
        synchronized (this) {
            try {
                if (this.postAmazonReceiptCallbacks.containsKey(listO)) {
                    List<q> list = this.postAmazonReceiptCallbacks.get(listO);
                    kotlin.jvm.internal.q.d(list);
                    list.add(qVarA);
                } else {
                    this.postAmazonReceiptCallbacks.put(listO, AbstractC2399p.p(qVarA));
                    amazonBackend$getAmazonReceiptData$call$1.invoke();
                    H h10 = H.f36859a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized Map<List<String>, List<q>> getPostAmazonReceiptCallbacks() {
        return this.postAmazonReceiptCallbacks;
    }

    public final synchronized void setPostAmazonReceiptCallbacks(Map<List<String>, List<q>> map) {
        kotlin.jvm.internal.q.g(map, "<set-?>");
        this.postAmazonReceiptCallbacks = map;
    }
}
