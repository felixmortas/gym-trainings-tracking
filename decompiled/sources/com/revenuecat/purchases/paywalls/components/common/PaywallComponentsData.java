package com.revenuecat.purchases.paywalls.components.common;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.revenuecat.purchases.InternalRevenueCatAPI;
import com.revenuecat.purchases.utils.serializers.GoogleListSerializer;
import com.revenuecat.purchases.utils.serializers.URLSerializer;
import ic.AbstractC2036a0;
import ic.K;
import ic.k0;
import ic.o0;
import java.net.URL;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p069ec.b;
import p097gc.e;
import p111hc.d;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
@InternalRevenueCatAPI
public final class PaywallComponentsData {
    private final URL assetBaseURL;
    private final ComponentsConfig componentsConfig;
    private final Map<LocaleId, Map<LocalizationKey, LocalizationData>> componentsLocalizations;
    private final String defaultLocaleIdentifier;
    private final ExitOffers exitOffers;
    private final String id;
    private final ProductChangeConfig productChangeConfig;
    private final int revision;
    private final String templateName;
    private final List<String> zeroDecimalPlaceCountries;
    public static final Companion Companion = new Companion(null);
    private static final b[] $childSerializers = {null, null, null, null, new K(LocaleId$$serializer.INSTANCE, new K(LocalizationKey$$serializer.INSTANCE, LocalizationDataSerializer.INSTANCE)), null, null, null, null, null};

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b serializer() {
            return PaywallComponentsData$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ PaywallComponentsData(int i10, String str, String str2, URL url, ComponentsConfig componentsConfig, Map map, String str3, int i11, List list, ExitOffers exitOffers, ProductChangeConfig productChangeConfig, k0 k0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str, str2, url, componentsConfig, (Map<LocaleId, ? extends Map<LocalizationKey, ? extends LocalizationData>>) map, str3, i11, (List<String>) list, exitOffers, productChangeConfig, k0Var);
    }

    public static /* synthetic */ void getAssetBaseURL$annotations() {
    }

    public static /* synthetic */ void getComponentsConfig$annotations() {
    }

    public static /* synthetic */ void getComponentsLocalizations$annotations() {
    }

    /* JADX INFO: renamed from: getDefaultLocaleIdentifier-uqtKvyA$annotations, reason: not valid java name */
    public static /* synthetic */ void m288getDefaultLocaleIdentifieruqtKvyA$annotations() {
    }

    public static /* synthetic */ void getExitOffers$annotations() {
    }

    public static /* synthetic */ void getProductChangeConfig$annotations() {
    }

    public static /* synthetic */ void getTemplateName$annotations() {
    }

    public static /* synthetic */ void getZeroDecimalPlaceCountries$annotations() {
    }

    public static final /* synthetic */ void write$Self$purchases_defaultsBc8Release(PaywallComponentsData paywallComponentsData, d dVar, e eVar) {
        b[] bVarArr = $childSerializers;
        if (dVar.s(eVar, 0) || paywallComponentsData.id != null) {
            dVar.f(eVar, 0, o0.f29743a, paywallComponentsData.id);
        }
        dVar.j(eVar, 1, paywallComponentsData.templateName);
        dVar.e(eVar, 2, URLSerializer.INSTANCE, paywallComponentsData.assetBaseURL);
        dVar.e(eVar, 3, ComponentsConfig$$serializer.INSTANCE, paywallComponentsData.componentsConfig);
        dVar.e(eVar, 4, bVarArr[4], paywallComponentsData.componentsLocalizations);
        dVar.e(eVar, 5, LocaleId$$serializer.INSTANCE, LocaleId.m243boximpl(paywallComponentsData.defaultLocaleIdentifier));
        if (dVar.s(eVar, 6) || paywallComponentsData.revision != 0) {
            dVar.C(eVar, 6, paywallComponentsData.revision);
        }
        if (dVar.s(eVar, 7) || !q.b(paywallComponentsData.zeroDecimalPlaceCountries, AbstractC2399p.k())) {
            dVar.e(eVar, 7, GoogleListSerializer.INSTANCE, paywallComponentsData.zeroDecimalPlaceCountries);
        }
        if (dVar.s(eVar, 8) || paywallComponentsData.exitOffers != null) {
            dVar.f(eVar, 8, ExitOffers$$serializer.INSTANCE, paywallComponentsData.exitOffers);
        }
        if (!dVar.s(eVar, 9) && paywallComponentsData.productChangeConfig == null) {
            return;
        }
        dVar.f(eVar, 9, ProductChangeConfigSerializer.INSTANCE, paywallComponentsData.productChangeConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaywallComponentsData)) {
            return false;
        }
        PaywallComponentsData paywallComponentsData = (PaywallComponentsData) obj;
        return q.b(this.id, paywallComponentsData.id) && q.b(this.templateName, paywallComponentsData.templateName) && q.b(this.assetBaseURL, paywallComponentsData.assetBaseURL) && q.b(this.componentsConfig, paywallComponentsData.componentsConfig) && q.b(this.componentsLocalizations, paywallComponentsData.componentsLocalizations) && LocaleId.m246equalsimpl0(this.defaultLocaleIdentifier, paywallComponentsData.defaultLocaleIdentifier) && this.revision == paywallComponentsData.revision && q.b(this.zeroDecimalPlaceCountries, paywallComponentsData.zeroDecimalPlaceCountries) && q.b(this.exitOffers, paywallComponentsData.exitOffers) && q.b(this.productChangeConfig, paywallComponentsData.productChangeConfig);
    }

    public final /* synthetic */ URL getAssetBaseURL() {
        return this.assetBaseURL;
    }

    public final /* synthetic */ ComponentsConfig getComponentsConfig() {
        return this.componentsConfig;
    }

    public final /* synthetic */ Map getComponentsLocalizations() {
        return this.componentsLocalizations;
    }

    /* JADX INFO: renamed from: getDefaultLocaleIdentifier-uqtKvyA, reason: not valid java name */
    public final /* synthetic */ String m289getDefaultLocaleIdentifieruqtKvyA() {
        return this.defaultLocaleIdentifier;
    }

    public final /* synthetic */ ExitOffers getExitOffers() {
        return this.exitOffers;
    }

    public final /* synthetic */ String getId() {
        return this.id;
    }

    public final /* synthetic */ ProductChangeConfig getProductChangeConfig() {
        return this.productChangeConfig;
    }

    public final /* synthetic */ int getRevision() {
        return this.revision;
    }

    public final /* synthetic */ String getTemplateName() {
        return this.templateName;
    }

    public final /* synthetic */ List getZeroDecimalPlaceCountries() {
        return this.zeroDecimalPlaceCountries;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (((((((((((((((str == null ? 0 : str.hashCode()) * 31) + this.templateName.hashCode()) * 31) + this.assetBaseURL.hashCode()) * 31) + this.componentsConfig.hashCode()) * 31) + this.componentsLocalizations.hashCode()) * 31) + LocaleId.m247hashCodeimpl(this.defaultLocaleIdentifier)) * 31) + this.revision) * 31) + this.zeroDecimalPlaceCountries.hashCode()) * 31;
        ExitOffers exitOffers = this.exitOffers;
        int iHashCode2 = (iHashCode + (exitOffers == null ? 0 : exitOffers.hashCode())) * 31;
        ProductChangeConfig productChangeConfig = this.productChangeConfig;
        return iHashCode2 + (productChangeConfig != null ? productChangeConfig.hashCode() : 0);
    }

    public String toString() {
        return "PaywallComponentsData(id=" + this.id + ", templateName=" + this.templateName + ", assetBaseURL=" + this.assetBaseURL + ", componentsConfig=" + this.componentsConfig + ", componentsLocalizations=" + this.componentsLocalizations + ", defaultLocaleIdentifier=" + ((Object) LocaleId.m248toStringimpl(this.defaultLocaleIdentifier)) + ", revision=" + this.revision + ", zeroDecimalPlaceCountries=" + this.zeroDecimalPlaceCountries + ", exitOffers=" + this.exitOffers + ", productChangeConfig=" + this.productChangeConfig + ')';
    }

    public /* synthetic */ PaywallComponentsData(String str, String str2, URL url, ComponentsConfig componentsConfig, Map map, String str3, int i10, List list, ExitOffers exitOffers, ProductChangeConfig productChangeConfig, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, url, componentsConfig, map, str3, i10, list, exitOffers, productChangeConfig);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private PaywallComponentsData(int i10, String str, String str2, URL url, ComponentsConfig componentsConfig, Map<LocaleId, ? extends Map<LocalizationKey, ? extends LocalizationData>> map, String str3, int i11, List<String> list, ExitOffers exitOffers, ProductChangeConfig productChangeConfig, k0 k0Var) {
        if (62 != (i10 & 62)) {
            AbstractC2036a0.a(i10, 62, PaywallComponentsData$$serializer.INSTANCE.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.id = null;
        } else {
            this.id = str;
        }
        this.templateName = str2;
        this.assetBaseURL = url;
        this.componentsConfig = componentsConfig;
        this.componentsLocalizations = map;
        this.defaultLocaleIdentifier = str3;
        if ((i10 & 64) == 0) {
            this.revision = 0;
        } else {
            this.revision = i11;
        }
        if ((i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 0) {
            this.zeroDecimalPlaceCountries = AbstractC2399p.k();
        } else {
            this.zeroDecimalPlaceCountries = list;
        }
        if ((i10 & 256) == 0) {
            this.exitOffers = null;
        } else {
            this.exitOffers = exitOffers;
        }
        if ((i10 & 512) == 0) {
            this.productChangeConfig = null;
        } else {
            this.productChangeConfig = productChangeConfig;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private PaywallComponentsData(String str, String templateName, URL assetBaseURL, ComponentsConfig componentsConfig, Map<LocaleId, ? extends Map<LocalizationKey, ? extends LocalizationData>> componentsLocalizations, String defaultLocaleIdentifier, int i10, List<String> zeroDecimalPlaceCountries, ExitOffers exitOffers, ProductChangeConfig productChangeConfig) {
        q.g(templateName, "templateName");
        q.g(assetBaseURL, "assetBaseURL");
        q.g(componentsConfig, "componentsConfig");
        q.g(componentsLocalizations, "componentsLocalizations");
        q.g(defaultLocaleIdentifier, "defaultLocaleIdentifier");
        q.g(zeroDecimalPlaceCountries, "zeroDecimalPlaceCountries");
        this.id = str;
        this.templateName = templateName;
        this.assetBaseURL = assetBaseURL;
        this.componentsConfig = componentsConfig;
        this.componentsLocalizations = componentsLocalizations;
        this.defaultLocaleIdentifier = defaultLocaleIdentifier;
        this.revision = i10;
        this.zeroDecimalPlaceCountries = zeroDecimalPlaceCountries;
        this.exitOffers = exitOffers;
        this.productChangeConfig = productChangeConfig;
    }

    public /* synthetic */ PaywallComponentsData(String str, String str2, URL url, ComponentsConfig componentsConfig, Map map, String str3, int i10, List list, ExitOffers exitOffers, ProductChangeConfig productChangeConfig, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, str2, url, componentsConfig, map, str3, (i11 & 64) != 0 ? 0 : i10, (i11 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? AbstractC2399p.k() : list, (i11 & 256) != 0 ? null : exitOffers, (i11 & 512) != 0 ? null : productChangeConfig, null);
    }
}
