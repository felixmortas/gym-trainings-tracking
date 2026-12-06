package com.revenuecat.purchases.ads.events.types;

import com.revenuecat.purchases.ExperimentalPreviewRevenueCatPurchasesAPI;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
@ExperimentalPreviewRevenueCatPurchasesAPI
public final class AdDisplayedData {
    private final String adFormat;
    private final String adUnitId;
    private final String impressionId;
    private final String mediatorName;
    private final String networkName;
    private final String placement;

    public /* synthetic */ AdDisplayedData(String str, String str2, String str3, String str4, String str5, String str6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdDisplayedData)) {
            return false;
        }
        AdDisplayedData adDisplayedData = (AdDisplayedData) obj;
        return q.b(this.networkName, adDisplayedData.networkName) && AdMediatorName.m132equalsimpl0(this.mediatorName, adDisplayedData.mediatorName) && AdFormat.m115equalsimpl0(this.adFormat, adDisplayedData.adFormat) && q.b(this.placement, adDisplayedData.placement) && q.b(this.adUnitId, adDisplayedData.adUnitId) && q.b(this.impressionId, adDisplayedData.impressionId);
    }

    /* JADX INFO: renamed from: getAdFormat-y0COY5Q, reason: not valid java name */
    public final String m108getAdFormaty0COY5Q() {
        return this.adFormat;
    }

    public final String getAdUnitId() {
        return this.adUnitId;
    }

    public final String getImpressionId() {
        return this.impressionId;
    }

    /* JADX INFO: renamed from: getMediatorName-GyoM_N4, reason: not valid java name */
    public final String m109getMediatorNameGyoM_N4() {
        return this.mediatorName;
    }

    public final String getNetworkName() {
        return this.networkName;
    }

    public final String getPlacement() {
        return this.placement;
    }

    public int hashCode() {
        String str = this.networkName;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + AdMediatorName.m133hashCodeimpl(this.mediatorName)) * 31) + AdFormat.m116hashCodeimpl(this.adFormat)) * 31;
        String str2 = this.placement;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.adUnitId.hashCode()) * 31) + this.impressionId.hashCode();
    }

    public String toString() {
        return "AdDisplayedData(networkName=" + this.networkName + ", mediatorName=" + ((Object) AdMediatorName.m134toStringimpl(this.mediatorName)) + ", adFormat=" + ((Object) AdFormat.m117toStringimpl(this.adFormat)) + ", placement=" + this.placement + ", adUnitId=" + this.adUnitId + ", impressionId=" + this.impressionId + ')';
    }

    private AdDisplayedData(String str, String mediatorName, String adFormat, String str2, String adUnitId, String impressionId) {
        q.g(mediatorName, "mediatorName");
        q.g(adFormat, "adFormat");
        q.g(adUnitId, "adUnitId");
        q.g(impressionId, "impressionId");
        this.networkName = str;
        this.mediatorName = mediatorName;
        this.adFormat = adFormat;
        this.placement = str2;
        this.adUnitId = adUnitId;
        this.impressionId = impressionId;
    }
}
