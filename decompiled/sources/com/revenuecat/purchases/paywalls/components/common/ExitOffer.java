package com.revenuecat.purchases.paywalls.components.common;

import com.revenuecat.purchases.InternalRevenueCatAPI;
import ic.AbstractC2036a0;
import ic.k0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p069ec.b;

/* JADX INFO: loaded from: classes2.dex */
@InternalRevenueCatAPI
public final class ExitOffer {
    public static final Companion Companion = new Companion(null);
    private final String offeringId;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b serializer() {
            return ExitOffer$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ExitOffer(int i10, String str, k0 k0Var) {
        if (1 != (i10 & 1)) {
            AbstractC2036a0.a(i10, 1, ExitOffer$$serializer.INSTANCE.getDescriptor());
        }
        this.offeringId = str;
    }

    public static /* synthetic */ void getOfferingId$annotations() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ExitOffer) && q.b(this.offeringId, ((ExitOffer) obj).offeringId);
    }

    public final String getOfferingId() {
        return this.offeringId;
    }

    public int hashCode() {
        return this.offeringId.hashCode();
    }

    public String toString() {
        return "ExitOffer(offeringId=" + this.offeringId + ')';
    }

    public ExitOffer(String offeringId) {
        q.g(offeringId, "offeringId");
        this.offeringId = offeringId;
    }
}
