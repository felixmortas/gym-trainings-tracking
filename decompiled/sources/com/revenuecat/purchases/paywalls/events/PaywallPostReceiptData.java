package com.revenuecat.purchases.paywalls.events;

import com.revenuecat.purchases.utils.JsonElementExtensionsKt;
import com.revenuecat.purchases.utils.MapExtensionsKt;
import ic.AbstractC2036a0;
import ic.k0;
import ic.o0;
import java.util.Map;
import jc.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p097gc.e;
import p111hc.d;

/* JADX INFO: loaded from: classes2.dex */
public final class PaywallPostReceiptData {
    public static final Companion Companion = new Companion(null);
    private static final b.a json = b.f30563d;
    private final boolean darkMode;
    private final String displayMode;
    private final String localeIdentifier;
    private final String offeringId;
    private final String paywallID;
    private final int revision;
    private final String sessionID;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b.a getJson() {
            return PaywallPostReceiptData.json;
        }

        public final p069ec.b serializer() {
            return PaywallPostReceiptData$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ PaywallPostReceiptData(int i10, String str, String str2, int i11, String str3, boolean z10, String str4, String str5, k0 k0Var) {
        if (127 != (i10 & 127)) {
            AbstractC2036a0.a(i10, 127, PaywallPostReceiptData$$serializer.INSTANCE.getDescriptor());
        }
        this.paywallID = str;
        this.sessionID = str2;
        this.revision = i11;
        this.displayMode = str3;
        this.darkMode = z10;
        this.localeIdentifier = str4;
        this.offeringId = str5;
    }

    public static /* synthetic */ PaywallPostReceiptData copy$default(PaywallPostReceiptData paywallPostReceiptData, String str, String str2, int i10, String str3, boolean z10, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = paywallPostReceiptData.paywallID;
        }
        if ((i11 & 2) != 0) {
            str2 = paywallPostReceiptData.sessionID;
        }
        if ((i11 & 4) != 0) {
            i10 = paywallPostReceiptData.revision;
        }
        if ((i11 & 8) != 0) {
            str3 = paywallPostReceiptData.displayMode;
        }
        if ((i11 & 16) != 0) {
            z10 = paywallPostReceiptData.darkMode;
        }
        if ((i11 & 32) != 0) {
            str4 = paywallPostReceiptData.localeIdentifier;
        }
        if ((i11 & 64) != 0) {
            str5 = paywallPostReceiptData.offeringId;
        }
        String str6 = str4;
        String str7 = str5;
        boolean z11 = z10;
        int i12 = i10;
        return paywallPostReceiptData.copy(str, str2, i12, str3, z11, str6, str7);
    }

    public static /* synthetic */ void getDarkMode$annotations() {
    }

    public static /* synthetic */ void getDisplayMode$annotations() {
    }

    public static /* synthetic */ void getLocaleIdentifier$annotations() {
    }

    public static /* synthetic */ void getOfferingId$annotations() {
    }

    public static /* synthetic */ void getPaywallID$annotations() {
    }

    public static /* synthetic */ void getRevision$annotations() {
    }

    public static /* synthetic */ void getSessionID$annotations() {
    }

    public static final /* synthetic */ void write$Self$purchases_defaultsBc8Release(PaywallPostReceiptData paywallPostReceiptData, d dVar, e eVar) {
        dVar.f(eVar, 0, o0.f29743a, paywallPostReceiptData.paywallID);
        dVar.j(eVar, 1, paywallPostReceiptData.sessionID);
        dVar.C(eVar, 2, paywallPostReceiptData.revision);
        dVar.j(eVar, 3, paywallPostReceiptData.displayMode);
        dVar.o(eVar, 4, paywallPostReceiptData.darkMode);
        dVar.j(eVar, 5, paywallPostReceiptData.localeIdentifier);
        dVar.j(eVar, 6, paywallPostReceiptData.offeringId);
    }

    public final String component1() {
        return this.paywallID;
    }

    public final String component2() {
        return this.sessionID;
    }

    public final int component3() {
        return this.revision;
    }

    public final String component4() {
        return this.displayMode;
    }

    public final boolean component5() {
        return this.darkMode;
    }

    public final String component6() {
        return this.localeIdentifier;
    }

    public final String component7() {
        return this.offeringId;
    }

    public final PaywallPostReceiptData copy(String str, String sessionID, int i10, String displayMode, boolean z10, String localeIdentifier, String offeringId) {
        q.g(sessionID, "sessionID");
        q.g(displayMode, "displayMode");
        q.g(localeIdentifier, "localeIdentifier");
        q.g(offeringId, "offeringId");
        return new PaywallPostReceiptData(str, sessionID, i10, displayMode, z10, localeIdentifier, offeringId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaywallPostReceiptData)) {
            return false;
        }
        PaywallPostReceiptData paywallPostReceiptData = (PaywallPostReceiptData) obj;
        return q.b(this.paywallID, paywallPostReceiptData.paywallID) && q.b(this.sessionID, paywallPostReceiptData.sessionID) && this.revision == paywallPostReceiptData.revision && q.b(this.displayMode, paywallPostReceiptData.displayMode) && this.darkMode == paywallPostReceiptData.darkMode && q.b(this.localeIdentifier, paywallPostReceiptData.localeIdentifier) && q.b(this.offeringId, paywallPostReceiptData.offeringId);
    }

    public final boolean getDarkMode() {
        return this.darkMode;
    }

    public final String getDisplayMode() {
        return this.displayMode;
    }

    public final String getLocaleIdentifier() {
        return this.localeIdentifier;
    }

    public final String getOfferingId() {
        return this.offeringId;
    }

    public final String getPaywallID() {
        return this.paywallID;
    }

    public final int getRevision() {
        return this.revision;
    }

    public final String getSessionID() {
        return this.sessionID;
    }

    public int hashCode() {
        String str = this.paywallID;
        return ((((((((((((str == null ? 0 : str.hashCode()) * 31) + this.sessionID.hashCode()) * 31) + Integer.hashCode(this.revision)) * 31) + this.displayMode.hashCode()) * 31) + Boolean.hashCode(this.darkMode)) * 31) + this.localeIdentifier.hashCode()) * 31) + this.offeringId.hashCode();
    }

    public final Map<String, Object> toMap() {
        b.a aVar = json;
        aVar.a();
        Map<String, Object> mapAsMap = JsonElementExtensionsKt.asMap(aVar.e(Companion.serializer(), this));
        if (mapAsMap == null) {
            return null;
        }
        return MapExtensionsKt.filterNotNullValues(mapAsMap);
    }

    public String toString() {
        return "PaywallPostReceiptData(paywallID=" + this.paywallID + ", sessionID=" + this.sessionID + ", revision=" + this.revision + ", displayMode=" + this.displayMode + ", darkMode=" + this.darkMode + ", localeIdentifier=" + this.localeIdentifier + ", offeringId=" + this.offeringId + ')';
    }

    public PaywallPostReceiptData(String str, String sessionID, int i10, String displayMode, boolean z10, String localeIdentifier, String offeringId) {
        q.g(sessionID, "sessionID");
        q.g(displayMode, "displayMode");
        q.g(localeIdentifier, "localeIdentifier");
        q.g(offeringId, "offeringId");
        this.paywallID = str;
        this.sessionID = sessionID;
        this.revision = i10;
        this.displayMode = displayMode;
        this.darkMode = z10;
        this.localeIdentifier = localeIdentifier;
        this.offeringId = offeringId;
    }
}
