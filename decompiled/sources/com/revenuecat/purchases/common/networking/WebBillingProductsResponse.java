package com.revenuecat.purchases.common.networking;

import ic.AbstractC2036a0;
import ic.C2043e;
import ic.k0;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p069ec.b;

/* JADX INFO: loaded from: classes2.dex */
public final class WebBillingProductsResponse {
    private final List<WebBillingProductResponse> productDetails;
    public static final Companion Companion = new Companion(null);
    private static final b[] $childSerializers = {new C2043e(WebBillingProductResponse$$serializer.INSTANCE)};

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b serializer() {
            return WebBillingProductsResponse$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ WebBillingProductsResponse(int i10, List list, k0 k0Var) {
        if (1 != (i10 & 1)) {
            AbstractC2036a0.a(i10, 1, WebBillingProductsResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.productDetails = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WebBillingProductsResponse copy$default(WebBillingProductsResponse webBillingProductsResponse, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = webBillingProductsResponse.productDetails;
        }
        return webBillingProductsResponse.copy(list);
    }

    public static /* synthetic */ void getProductDetails$annotations() {
    }

    public final List<WebBillingProductResponse> component1() {
        return this.productDetails;
    }

    public final WebBillingProductsResponse copy(List<WebBillingProductResponse> productDetails) {
        q.g(productDetails, "productDetails");
        return new WebBillingProductsResponse(productDetails);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WebBillingProductsResponse) && q.b(this.productDetails, ((WebBillingProductsResponse) obj).productDetails);
    }

    public final List<WebBillingProductResponse> getProductDetails() {
        return this.productDetails;
    }

    public int hashCode() {
        return this.productDetails.hashCode();
    }

    public String toString() {
        return "WebBillingProductsResponse(productDetails=" + this.productDetails + ')';
    }

    public WebBillingProductsResponse(List<WebBillingProductResponse> productDetails) {
        q.g(productDetails, "productDetails");
        this.productDetails = productDetails;
    }
}
