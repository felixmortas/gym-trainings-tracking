package com.revenuecat.purchases.common.events;

import Pb.c;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import com.revenuecat.purchases.customercenter.CustomerCenterConfigData;
import com.revenuecat.purchases.customercenter.events.CustomerCenterDisplayMode;
import com.revenuecat.purchases.customercenter.events.CustomerCenterEventType;
import com.revenuecat.purchases.utils.Event;
import ic.AbstractC2036a0;
import ic.H;
import ic.O;
import ic.k0;
import ic.o0;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p069ec.b;
import p097gc.e;
import p111hc.d;
import p293vb.k;
import p293vb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BackendEvent implements Event {
    public static final int AD_EVENT_SCHEMA_VERSION = 1;
    public static final int CUSTOMER_CENTER_EVENT_SCHEMA_VERSION = 1;
    public static final int CUSTOM_PAYWALL_EVENT_SCHEMA_VERSION = 1;
    public static final int PAYWALL_EVENT_SCHEMA_VERSION = 1;
    public static final Companion Companion = new Companion(null);
    private static final Lazy $cachedSerializer$delegate = k.b(n.PUBLICATION, Companion.AnonymousClass1.INSTANCE);

    public static final class Ad extends BackendEvent {
        public static final Companion Companion = new Companion(null);
        private final String adFormat;
        private final String adUnitId;
        private final String appSessionID;
        private final String appUserID;
        private final String currency;
        private final String id;
        private final String impressionId;
        private final Integer mediatorErrorCode;
        private final String mediatorName;
        private final String networkName;
        private final String placement;
        private final String precision;
        private final Long revenueMicros;
        private final long timestamp;
        private final String type;
        private final int version;

        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final b serializer() {
                return BackendEvent$Ad$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Ad(int i10, String str, int i11, String str2, long j10, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Long l10, String str11, String str12, Integer num, k0 k0Var) {
            super(i10, k0Var);
            if (4015 != (i10 & 4015)) {
                AbstractC2036a0.a(i10, 4015, BackendEvent$Ad$$serializer.INSTANCE.getDescriptor());
            }
            this.id = str;
            this.version = i11;
            this.type = str2;
            this.timestamp = j10;
            if ((i10 & 16) == 0) {
                this.networkName = null;
            } else {
                this.networkName = str3;
            }
            this.mediatorName = str4;
            if ((i10 & 64) == 0) {
                this.adFormat = null;
            } else {
                this.adFormat = str5;
            }
            this.placement = str6;
            this.adUnitId = str7;
            this.impressionId = str8;
            this.appUserID = str9;
            this.appSessionID = str10;
            if ((i10 & 4096) == 0) {
                this.revenueMicros = null;
            } else {
                this.revenueMicros = l10;
            }
            if ((i10 & 8192) == 0) {
                this.currency = null;
            } else {
                this.currency = str11;
            }
            if ((i10 & 16384) == 0) {
                this.precision = null;
            } else {
                this.precision = str12;
            }
            if ((i10 & 32768) == 0) {
                this.mediatorErrorCode = null;
            } else {
                this.mediatorErrorCode = num;
            }
        }

        public static /* synthetic */ void getAdFormat$annotations() {
        }

        public static /* synthetic */ void getAdUnitId$annotations() {
        }

        public static /* synthetic */ void getAppSessionID$annotations() {
        }

        public static /* synthetic */ void getAppUserID$annotations() {
        }

        public static /* synthetic */ void getImpressionId$annotations() {
        }

        public static /* synthetic */ void getMediatorErrorCode$annotations() {
        }

        public static /* synthetic */ void getMediatorName$annotations() {
        }

        public static /* synthetic */ void getNetworkName$annotations() {
        }

        public static /* synthetic */ void getRevenueMicros$annotations() {
        }

        public static /* synthetic */ void getTimestamp$annotations() {
        }

        public static final /* synthetic */ void write$Self$purchases_defaultsBc8Release(Ad ad, d dVar, e eVar) {
            BackendEvent.write$Self(ad, dVar, eVar);
            dVar.j(eVar, 0, ad.id);
            dVar.C(eVar, 1, ad.version);
            dVar.j(eVar, 2, ad.type);
            dVar.A(eVar, 3, ad.timestamp);
            if (dVar.s(eVar, 4) || ad.networkName != null) {
                dVar.f(eVar, 4, o0.f29743a, ad.networkName);
            }
            dVar.j(eVar, 5, ad.mediatorName);
            if (dVar.s(eVar, 6) || ad.adFormat != null) {
                dVar.f(eVar, 6, o0.f29743a, ad.adFormat);
            }
            o0 o0Var = o0.f29743a;
            dVar.f(eVar, 7, o0Var, ad.placement);
            dVar.j(eVar, 8, ad.adUnitId);
            dVar.f(eVar, 9, o0Var, ad.impressionId);
            dVar.j(eVar, 10, ad.appUserID);
            dVar.j(eVar, 11, ad.appSessionID);
            if (dVar.s(eVar, 12) || ad.revenueMicros != null) {
                dVar.f(eVar, 12, O.f29673a, ad.revenueMicros);
            }
            if (dVar.s(eVar, 13) || ad.currency != null) {
                dVar.f(eVar, 13, o0Var, ad.currency);
            }
            if (dVar.s(eVar, 14) || ad.precision != null) {
                dVar.f(eVar, 14, o0Var, ad.precision);
            }
            if (!dVar.s(eVar, 15) && ad.mediatorErrorCode == null) {
                return;
            }
            dVar.f(eVar, 15, H.f29665a, ad.mediatorErrorCode);
        }

        public final String component1() {
            return this.id;
        }

        public final String component10() {
            return this.impressionId;
        }

        public final String component11() {
            return this.appUserID;
        }

        public final String component12() {
            return this.appSessionID;
        }

        public final Long component13() {
            return this.revenueMicros;
        }

        public final String component14() {
            return this.currency;
        }

        public final String component15() {
            return this.precision;
        }

        public final Integer component16() {
            return this.mediatorErrorCode;
        }

        public final int component2() {
            return this.version;
        }

        public final String component3() {
            return this.type;
        }

        public final long component4() {
            return this.timestamp;
        }

        public final String component5() {
            return this.networkName;
        }

        public final String component6() {
            return this.mediatorName;
        }

        public final String component7() {
            return this.adFormat;
        }

        public final String component8() {
            return this.placement;
        }

        public final String component9() {
            return this.adUnitId;
        }

        public final Ad copy(String id, int i10, String type, long j10, String str, String mediatorName, String str2, String str3, String adUnitId, String str4, String appUserID, String appSessionID, Long l10, String str5, String str6, Integer num) {
            q.g(id, "id");
            q.g(type, "type");
            q.g(mediatorName, "mediatorName");
            q.g(adUnitId, "adUnitId");
            q.g(appUserID, "appUserID");
            q.g(appSessionID, "appSessionID");
            return new Ad(id, i10, type, j10, str, mediatorName, str2, str3, adUnitId, str4, appUserID, appSessionID, l10, str5, str6, num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Ad)) {
                return false;
            }
            Ad ad = (Ad) obj;
            return q.b(this.id, ad.id) && this.version == ad.version && q.b(this.type, ad.type) && this.timestamp == ad.timestamp && q.b(this.networkName, ad.networkName) && q.b(this.mediatorName, ad.mediatorName) && q.b(this.adFormat, ad.adFormat) && q.b(this.placement, ad.placement) && q.b(this.adUnitId, ad.adUnitId) && q.b(this.impressionId, ad.impressionId) && q.b(this.appUserID, ad.appUserID) && q.b(this.appSessionID, ad.appSessionID) && q.b(this.revenueMicros, ad.revenueMicros) && q.b(this.currency, ad.currency) && q.b(this.precision, ad.precision) && q.b(this.mediatorErrorCode, ad.mediatorErrorCode);
        }

        public final String getAdFormat() {
            return this.adFormat;
        }

        public final String getAdUnitId() {
            return this.adUnitId;
        }

        public final String getAppSessionID() {
            return this.appSessionID;
        }

        public final String getAppUserID() {
            return this.appUserID;
        }

        public final String getCurrency() {
            return this.currency;
        }

        public final String getId() {
            return this.id;
        }

        public final String getImpressionId() {
            return this.impressionId;
        }

        public final Integer getMediatorErrorCode() {
            return this.mediatorErrorCode;
        }

        public final String getMediatorName() {
            return this.mediatorName;
        }

        public final String getNetworkName() {
            return this.networkName;
        }

        public final String getPlacement() {
            return this.placement;
        }

        public final String getPrecision() {
            return this.precision;
        }

        public final Long getRevenueMicros() {
            return this.revenueMicros;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public final String getType() {
            return this.type;
        }

        public final int getVersion() {
            return this.version;
        }

        public int hashCode() {
            int iHashCode = ((((((this.id.hashCode() * 31) + Integer.hashCode(this.version)) * 31) + this.type.hashCode()) * 31) + Long.hashCode(this.timestamp)) * 31;
            String str = this.networkName;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.mediatorName.hashCode()) * 31;
            String str2 = this.adFormat;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.placement;
            int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.adUnitId.hashCode()) * 31;
            String str4 = this.impressionId;
            int iHashCode5 = (((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.appUserID.hashCode()) * 31) + this.appSessionID.hashCode()) * 31;
            Long l10 = this.revenueMicros;
            int iHashCode6 = (iHashCode5 + (l10 == null ? 0 : l10.hashCode())) * 31;
            String str5 = this.currency;
            int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.precision;
            int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
            Integer num = this.mediatorErrorCode;
            return iHashCode8 + (num != null ? num.hashCode() : 0);
        }

        @Override // com.revenuecat.purchases.utils.Event
        public String toString() {
            return "Ad(id=" + this.id + ", version=" + this.version + ", type=" + this.type + ", timestamp=" + this.timestamp + ", networkName=" + this.networkName + ", mediatorName=" + this.mediatorName + ", adFormat=" + this.adFormat + ", placement=" + this.placement + ", adUnitId=" + this.adUnitId + ", impressionId=" + this.impressionId + ", appUserID=" + this.appUserID + ", appSessionID=" + this.appSessionID + ", revenueMicros=" + this.revenueMicros + ", currency=" + this.currency + ", precision=" + this.precision + ", mediatorErrorCode=" + this.mediatorErrorCode + ')';
        }

        public /* synthetic */ Ad(String str, int i10, String str2, long j10, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Long l10, String str11, String str12, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10, str2, j10, (i11 & 16) != 0 ? null : str3, str4, (i11 & 64) != 0 ? null : str5, str6, str7, str8, str9, str10, (i11 & 4096) != 0 ? null : l10, (i11 & 8192) != 0 ? null : str11, (i11 & 16384) != 0 ? null : str12, (i11 & 32768) != 0 ? null : num);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ad(String id, int i10, String type, long j10, String str, String mediatorName, String str2, String str3, String adUnitId, String str4, String appUserID, String appSessionID, Long l10, String str5, String str6, Integer num) {
            super(null);
            q.g(id, "id");
            q.g(type, "type");
            q.g(mediatorName, "mediatorName");
            q.g(adUnitId, "adUnitId");
            q.g(appUserID, "appUserID");
            q.g(appSessionID, "appSessionID");
            this.id = id;
            this.version = i10;
            this.type = type;
            this.timestamp = j10;
            this.networkName = str;
            this.mediatorName = mediatorName;
            this.adFormat = str2;
            this.placement = str3;
            this.adUnitId = adUnitId;
            this.impressionId = str4;
            this.appUserID = appUserID;
            this.appSessionID = appSessionID;
            this.revenueMicros = l10;
            this.currency = str5;
            this.precision = str6;
            this.mediatorErrorCode = num;
        }
    }

    public static final class Companion {

        /* JADX INFO: renamed from: com.revenuecat.purchases.common.events.BackendEvent$Companion$1, reason: invalid class name */
        static final class AnonymousClass1 extends r implements Function0 {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            AnonymousClass1() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final b invoke() {
                return new p069ec.e("com.revenuecat.purchases.common.events.BackendEvent", K.b(BackendEvent.class), new c[]{K.b(Ad.class), K.b(CustomPaywall.class), K.b(CustomerCenter.class), K.b(Paywalls.class)}, new b[]{BackendEvent$Ad$$serializer.INSTANCE, BackendEvent$CustomPaywall$$serializer.INSTANCE, BackendEvent$CustomerCenter$$serializer.INSTANCE, BackendEvent$Paywalls$$serializer.INSTANCE}, new Annotation[0]);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ b get$cachedSerializer() {
            return (b) BackendEvent.$cachedSerializer$delegate.getValue();
        }

        public final b serializer() {
            return get$cachedSerializer();
        }

        private Companion() {
        }
    }

    public static final class CustomPaywall extends BackendEvent {
        public static final Companion Companion = new Companion(null);
        private final String appSessionID;
        private final String appUserID;
        private final String id;
        private final String offeringID;
        private final String paywallID;
        private final long timestamp;
        private final String type;
        private final int version;

        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final b serializer() {
                return BackendEvent$CustomPaywall$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ CustomPaywall(int i10, String str, int i11, String str2, String str3, String str4, long j10, String str5, String str6, k0 k0Var) {
            super(i10, k0Var);
            if (47 != (i10 & 47)) {
                AbstractC2036a0.a(i10, 47, BackendEvent$CustomPaywall$$serializer.INSTANCE.getDescriptor());
            }
            this.id = str;
            this.version = i11;
            this.type = str2;
            this.appUserID = str3;
            if ((i10 & 16) == 0) {
                this.appSessionID = null;
            } else {
                this.appSessionID = str4;
            }
            this.timestamp = j10;
            if ((i10 & 64) == 0) {
                this.paywallID = null;
            } else {
                this.paywallID = str5;
            }
            if ((i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 0) {
                this.offeringID = null;
            } else {
                this.offeringID = str6;
            }
        }

        public static /* synthetic */ CustomPaywall copy$default(CustomPaywall customPaywall, String str, int i10, String str2, String str3, String str4, long j10, String str5, String str6, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = customPaywall.id;
            }
            if ((i11 & 2) != 0) {
                i10 = customPaywall.version;
            }
            if ((i11 & 4) != 0) {
                str2 = customPaywall.type;
            }
            if ((i11 & 8) != 0) {
                str3 = customPaywall.appUserID;
            }
            if ((i11 & 16) != 0) {
                str4 = customPaywall.appSessionID;
            }
            if ((i11 & 32) != 0) {
                j10 = customPaywall.timestamp;
            }
            if ((i11 & 64) != 0) {
                str5 = customPaywall.paywallID;
            }
            if ((i11 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0) {
                str6 = customPaywall.offeringID;
            }
            long j11 = j10;
            String str7 = str3;
            String str8 = str4;
            String str9 = str2;
            return customPaywall.copy(str, i10, str9, str7, str8, j11, str5, str6);
        }

        public static /* synthetic */ void getAppSessionID$annotations() {
        }

        public static /* synthetic */ void getAppUserID$annotations() {
        }

        public static /* synthetic */ void getOfferingID$annotations() {
        }

        public static /* synthetic */ void getPaywallID$annotations() {
        }

        public static final /* synthetic */ void write$Self$purchases_defaultsBc8Release(CustomPaywall customPaywall, d dVar, e eVar) {
            BackendEvent.write$Self(customPaywall, dVar, eVar);
            dVar.j(eVar, 0, customPaywall.id);
            dVar.C(eVar, 1, customPaywall.version);
            dVar.j(eVar, 2, customPaywall.type);
            dVar.j(eVar, 3, customPaywall.appUserID);
            if (dVar.s(eVar, 4) || customPaywall.appSessionID != null) {
                dVar.f(eVar, 4, o0.f29743a, customPaywall.appSessionID);
            }
            dVar.A(eVar, 5, customPaywall.timestamp);
            if (dVar.s(eVar, 6) || customPaywall.paywallID != null) {
                dVar.f(eVar, 6, o0.f29743a, customPaywall.paywallID);
            }
            if (!dVar.s(eVar, 7) && customPaywall.offeringID == null) {
                return;
            }
            dVar.f(eVar, 7, o0.f29743a, customPaywall.offeringID);
        }

        public final String component1() {
            return this.id;
        }

        public final int component2() {
            return this.version;
        }

        public final String component3() {
            return this.type;
        }

        public final String component4() {
            return this.appUserID;
        }

        public final String component5() {
            return this.appSessionID;
        }

        public final long component6() {
            return this.timestamp;
        }

        public final String component7() {
            return this.paywallID;
        }

        public final String component8() {
            return this.offeringID;
        }

        public final CustomPaywall copy(String id, int i10, String type, String appUserID, String str, long j10, String str2, String str3) {
            q.g(id, "id");
            q.g(type, "type");
            q.g(appUserID, "appUserID");
            return new CustomPaywall(id, i10, type, appUserID, str, j10, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CustomPaywall)) {
                return false;
            }
            CustomPaywall customPaywall = (CustomPaywall) obj;
            return q.b(this.id, customPaywall.id) && this.version == customPaywall.version && q.b(this.type, customPaywall.type) && q.b(this.appUserID, customPaywall.appUserID) && q.b(this.appSessionID, customPaywall.appSessionID) && this.timestamp == customPaywall.timestamp && q.b(this.paywallID, customPaywall.paywallID) && q.b(this.offeringID, customPaywall.offeringID);
        }

        public final String getAppSessionID() {
            return this.appSessionID;
        }

        public final String getAppUserID() {
            return this.appUserID;
        }

        public final String getId() {
            return this.id;
        }

        public final String getOfferingID() {
            return this.offeringID;
        }

        public final String getPaywallID() {
            return this.paywallID;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public final String getType() {
            return this.type;
        }

        public final int getVersion() {
            return this.version;
        }

        public int hashCode() {
            int iHashCode = ((((((this.id.hashCode() * 31) + Integer.hashCode(this.version)) * 31) + this.type.hashCode()) * 31) + this.appUserID.hashCode()) * 31;
            String str = this.appSessionID;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.timestamp)) * 31;
            String str2 = this.paywallID;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.offeringID;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        @Override // com.revenuecat.purchases.utils.Event
        public String toString() {
            return "CustomPaywall(id=" + this.id + ", version=" + this.version + ", type=" + this.type + ", appUserID=" + this.appUserID + ", appSessionID=" + this.appSessionID + ", timestamp=" + this.timestamp + ", paywallID=" + this.paywallID + ", offeringID=" + this.offeringID + ')';
        }

        public /* synthetic */ CustomPaywall(String str, int i10, String str2, String str3, String str4, long j10, String str5, String str6, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10, str2, str3, (i11 & 16) != 0 ? null : str4, j10, (i11 & 64) != 0 ? null : str5, (i11 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? null : str6);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomPaywall(String id, int i10, String type, String appUserID, String str, long j10, String str2, String str3) {
            super(null);
            q.g(id, "id");
            q.g(type, "type");
            q.g(appUserID, "appUserID");
            this.id = id;
            this.version = i10;
            this.type = type;
            this.appUserID = appUserID;
            this.appSessionID = str;
            this.timestamp = j10;
            this.paywallID = str2;
            this.offeringID = str3;
        }
    }

    public static final class CustomerCenter extends BackendEvent {
        private final String appSessionID;
        private final String appUserID;
        private final boolean darkMode;
        private final CustomerCenterDisplayMode displayMode;
        private final String id;
        private final String locale;
        private final CustomerCenterConfigData.HelpPath.PathType path;
        private final int revisionID;
        private final String surveyOptionID;
        private final long timestamp;
        private final CustomerCenterEventType type;
        private final String url;
        public static final Companion Companion = new Companion(null);
        private static final b[] $childSerializers = {null, null, CustomerCenterEventType.Companion.serializer(), null, null, null, null, null, CustomerCenterDisplayMode.Companion.serializer(), CustomerCenterConfigData.HelpPath.PathType.Companion.serializer(), null, null};

        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final b serializer() {
                return BackendEvent$CustomerCenter$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ CustomerCenter(int i10, String str, int i11, CustomerCenterEventType customerCenterEventType, String str2, String str3, long j10, boolean z10, String str4, CustomerCenterDisplayMode customerCenterDisplayMode, CustomerCenterConfigData.HelpPath.PathType pathType, String str5, String str6, k0 k0Var) {
            super(i10, k0Var);
            if (4095 != (i10 & 4095)) {
                AbstractC2036a0.a(i10, 4095, BackendEvent$CustomerCenter$$serializer.INSTANCE.getDescriptor());
            }
            this.id = str;
            this.revisionID = i11;
            this.type = customerCenterEventType;
            this.appUserID = str2;
            this.appSessionID = str3;
            this.timestamp = j10;
            this.darkMode = z10;
            this.locale = str4;
            this.displayMode = customerCenterDisplayMode;
            this.path = pathType;
            this.url = str5;
            this.surveyOptionID = str6;
        }

        public static /* synthetic */ CustomerCenter copy$default(CustomerCenter customerCenter, String str, int i10, CustomerCenterEventType customerCenterEventType, String str2, String str3, long j10, boolean z10, String str4, CustomerCenterDisplayMode customerCenterDisplayMode, CustomerCenterConfigData.HelpPath.PathType pathType, String str5, String str6, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = customerCenter.id;
            }
            return customerCenter.copy(str, (i11 & 2) != 0 ? customerCenter.revisionID : i10, (i11 & 4) != 0 ? customerCenter.type : customerCenterEventType, (i11 & 8) != 0 ? customerCenter.appUserID : str2, (i11 & 16) != 0 ? customerCenter.appSessionID : str3, (i11 & 32) != 0 ? customerCenter.timestamp : j10, (i11 & 64) != 0 ? customerCenter.darkMode : z10, (i11 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? customerCenter.locale : str4, (i11 & 256) != 0 ? customerCenter.displayMode : customerCenterDisplayMode, (i11 & 512) != 0 ? customerCenter.path : pathType, (i11 & 1024) != 0 ? customerCenter.url : str5, (i11 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) != 0 ? customerCenter.surveyOptionID : str6);
        }

        public static /* synthetic */ void getAppSessionID$annotations() {
        }

        public static /* synthetic */ void getAppUserID$annotations() {
        }

        public static /* synthetic */ void getDarkMode$annotations() {
        }

        public static /* synthetic */ void getDisplayMode$annotations() {
        }

        public static /* synthetic */ void getRevisionID$annotations() {
        }

        public static /* synthetic */ void getSurveyOptionID$annotations() {
        }

        public static final /* synthetic */ void write$Self$purchases_defaultsBc8Release(CustomerCenter customerCenter, d dVar, e eVar) {
            BackendEvent.write$Self(customerCenter, dVar, eVar);
            b[] bVarArr = $childSerializers;
            dVar.j(eVar, 0, customerCenter.id);
            dVar.C(eVar, 1, customerCenter.revisionID);
            dVar.e(eVar, 2, bVarArr[2], customerCenter.type);
            dVar.j(eVar, 3, customerCenter.appUserID);
            dVar.j(eVar, 4, customerCenter.appSessionID);
            dVar.A(eVar, 5, customerCenter.timestamp);
            dVar.o(eVar, 6, customerCenter.darkMode);
            dVar.j(eVar, 7, customerCenter.locale);
            dVar.e(eVar, 8, bVarArr[8], customerCenter.displayMode);
            dVar.f(eVar, 9, bVarArr[9], customerCenter.path);
            o0 o0Var = o0.f29743a;
            dVar.f(eVar, 10, o0Var, customerCenter.url);
            dVar.f(eVar, 11, o0Var, customerCenter.surveyOptionID);
        }

        public final String component1() {
            return this.id;
        }

        public final CustomerCenterConfigData.HelpPath.PathType component10() {
            return this.path;
        }

        public final String component11() {
            return this.url;
        }

        public final String component12() {
            return this.surveyOptionID;
        }

        public final int component2() {
            return this.revisionID;
        }

        public final CustomerCenterEventType component3() {
            return this.type;
        }

        public final String component4() {
            return this.appUserID;
        }

        public final String component5() {
            return this.appSessionID;
        }

        public final long component6() {
            return this.timestamp;
        }

        public final boolean component7() {
            return this.darkMode;
        }

        public final String component8() {
            return this.locale;
        }

        public final CustomerCenterDisplayMode component9() {
            return this.displayMode;
        }

        public final CustomerCenter copy(String id, int i10, CustomerCenterEventType type, String appUserID, String appSessionID, long j10, boolean z10, String locale, CustomerCenterDisplayMode displayMode, CustomerCenterConfigData.HelpPath.PathType pathType, String str, String str2) {
            q.g(id, "id");
            q.g(type, "type");
            q.g(appUserID, "appUserID");
            q.g(appSessionID, "appSessionID");
            q.g(locale, "locale");
            q.g(displayMode, "displayMode");
            return new CustomerCenter(id, i10, type, appUserID, appSessionID, j10, z10, locale, displayMode, pathType, str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CustomerCenter)) {
                return false;
            }
            CustomerCenter customerCenter = (CustomerCenter) obj;
            return q.b(this.id, customerCenter.id) && this.revisionID == customerCenter.revisionID && this.type == customerCenter.type && q.b(this.appUserID, customerCenter.appUserID) && q.b(this.appSessionID, customerCenter.appSessionID) && this.timestamp == customerCenter.timestamp && this.darkMode == customerCenter.darkMode && q.b(this.locale, customerCenter.locale) && this.displayMode == customerCenter.displayMode && this.path == customerCenter.path && q.b(this.url, customerCenter.url) && q.b(this.surveyOptionID, customerCenter.surveyOptionID);
        }

        public final String getAppSessionID() {
            return this.appSessionID;
        }

        public final String getAppUserID() {
            return this.appUserID;
        }

        public final boolean getDarkMode() {
            return this.darkMode;
        }

        public final CustomerCenterDisplayMode getDisplayMode() {
            return this.displayMode;
        }

        public final String getId() {
            return this.id;
        }

        public final String getLocale() {
            return this.locale;
        }

        public final CustomerCenterConfigData.HelpPath.PathType getPath() {
            return this.path;
        }

        public final int getRevisionID() {
            return this.revisionID;
        }

        public final String getSurveyOptionID() {
            return this.surveyOptionID;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public final CustomerCenterEventType getType() {
            return this.type;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.id.hashCode() * 31) + Integer.hashCode(this.revisionID)) * 31) + this.type.hashCode()) * 31) + this.appUserID.hashCode()) * 31) + this.appSessionID.hashCode()) * 31) + Long.hashCode(this.timestamp)) * 31) + Boolean.hashCode(this.darkMode)) * 31) + this.locale.hashCode()) * 31) + this.displayMode.hashCode()) * 31;
            CustomerCenterConfigData.HelpPath.PathType pathType = this.path;
            int iHashCode2 = (iHashCode + (pathType == null ? 0 : pathType.hashCode())) * 31;
            String str = this.url;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.surveyOptionID;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        @Override // com.revenuecat.purchases.utils.Event
        public String toString() {
            return "CustomerCenter(id=" + this.id + ", revisionID=" + this.revisionID + ", type=" + this.type + ", appUserID=" + this.appUserID + ", appSessionID=" + this.appSessionID + ", timestamp=" + this.timestamp + ", darkMode=" + this.darkMode + ", locale=" + this.locale + ", displayMode=" + this.displayMode + ", path=" + this.path + ", url=" + this.url + ", surveyOptionID=" + this.surveyOptionID + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomerCenter(String id, int i10, CustomerCenterEventType type, String appUserID, String appSessionID, long j10, boolean z10, String locale, CustomerCenterDisplayMode displayMode, CustomerCenterConfigData.HelpPath.PathType pathType, String str, String str2) {
            super(null);
            q.g(id, "id");
            q.g(type, "type");
            q.g(appUserID, "appUserID");
            q.g(appSessionID, "appSessionID");
            q.g(locale, "locale");
            q.g(displayMode, "displayMode");
            this.id = id;
            this.revisionID = i10;
            this.type = type;
            this.appUserID = appUserID;
            this.appSessionID = appSessionID;
            this.timestamp = j10;
            this.darkMode = z10;
            this.locale = locale;
            this.displayMode = displayMode;
            this.path = pathType;
            this.url = str;
            this.surveyOptionID = str2;
        }
    }

    public static final class Paywalls extends BackendEvent {
        public static final Companion Companion = new Companion(null);
        private final String appUserID;
        private final boolean darkMode;
        private final String displayMode;
        private final Integer errorCode;
        private final String errorMessage;
        private final String exitOfferType;
        private final String exitOfferingID;
        private final String id;
        private final String localeIdentifier;
        private final String offeringID;
        private final String packageID;
        private final String paywallID;
        private final int paywallRevision;
        private final String productID;
        private final String sessionID;
        private final long timestamp;
        private final String type;
        private final int version;

        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final b serializer() {
                return BackendEvent$Paywalls$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Paywalls(int i10, String str, int i11, String str2, String str3, String str4, String str5, String str6, int i12, long j10, String str7, boolean z10, String str8, String str9, String str10, String str11, String str12, Integer num, String str13, k0 k0Var) {
            super(i10, k0Var);
            if (4095 != (i10 & 4095)) {
                AbstractC2036a0.a(i10, 4095, BackendEvent$Paywalls$$serializer.INSTANCE.getDescriptor());
            }
            this.id = str;
            this.version = i11;
            this.type = str2;
            this.appUserID = str3;
            this.sessionID = str4;
            this.offeringID = str5;
            this.paywallID = str6;
            this.paywallRevision = i12;
            this.timestamp = j10;
            this.displayMode = str7;
            this.darkMode = z10;
            this.localeIdentifier = str8;
            if ((i10 & 4096) == 0) {
                this.exitOfferType = null;
            } else {
                this.exitOfferType = str9;
            }
            if ((i10 & 8192) == 0) {
                this.exitOfferingID = null;
            } else {
                this.exitOfferingID = str10;
            }
            if ((i10 & 16384) == 0) {
                this.packageID = null;
            } else {
                this.packageID = str11;
            }
            if ((32768 & i10) == 0) {
                this.productID = null;
            } else {
                this.productID = str12;
            }
            if ((65536 & i10) == 0) {
                this.errorCode = null;
            } else {
                this.errorCode = num;
            }
            if ((i10 & 131072) == 0) {
                this.errorMessage = null;
            } else {
                this.errorMessage = str13;
            }
        }

        public static /* synthetic */ Paywalls copy$default(Paywalls paywalls, String str, int i10, String str2, String str3, String str4, String str5, String str6, int i11, long j10, String str7, boolean z10, String str8, String str9, String str10, String str11, String str12, Integer num, String str13, int i12, Object obj) {
            String str14;
            Integer num2;
            String str15 = (i12 & 1) != 0 ? paywalls.id : str;
            int i13 = (i12 & 2) != 0 ? paywalls.version : i10;
            String str16 = (i12 & 4) != 0 ? paywalls.type : str2;
            String str17 = (i12 & 8) != 0 ? paywalls.appUserID : str3;
            String str18 = (i12 & 16) != 0 ? paywalls.sessionID : str4;
            String str19 = (i12 & 32) != 0 ? paywalls.offeringID : str5;
            String str20 = (i12 & 64) != 0 ? paywalls.paywallID : str6;
            int i14 = (i12 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? paywalls.paywallRevision : i11;
            long j11 = (i12 & 256) != 0 ? paywalls.timestamp : j10;
            String str21 = (i12 & 512) != 0 ? paywalls.displayMode : str7;
            boolean z11 = (i12 & 1024) != 0 ? paywalls.darkMode : z10;
            String str22 = (i12 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) != 0 ? paywalls.localeIdentifier : str8;
            String str23 = (i12 & 4096) != 0 ? paywalls.exitOfferType : str9;
            String str24 = str15;
            String str25 = (i12 & 8192) != 0 ? paywalls.exitOfferingID : str10;
            String str26 = (i12 & 16384) != 0 ? paywalls.packageID : str11;
            String str27 = (i12 & 32768) != 0 ? paywalls.productID : str12;
            Integer num3 = (i12 & 65536) != 0 ? paywalls.errorCode : num;
            if ((i12 & 131072) != 0) {
                num2 = num3;
                str14 = paywalls.errorMessage;
            } else {
                str14 = str13;
                num2 = num3;
            }
            return paywalls.copy(str24, i13, str16, str17, str18, str19, str20, i14, j11, str21, z11, str22, str23, str25, str26, str27, num2, str14);
        }

        public static /* synthetic */ void getAppUserID$annotations() {
        }

        public static /* synthetic */ void getDarkMode$annotations() {
        }

        public static /* synthetic */ void getDisplayMode$annotations() {
        }

        public static /* synthetic */ void getErrorCode$annotations() {
        }

        public static /* synthetic */ void getErrorMessage$annotations() {
        }

        public static /* synthetic */ void getExitOfferType$annotations() {
        }

        public static /* synthetic */ void getExitOfferingID$annotations() {
        }

        public static /* synthetic */ void getLocaleIdentifier$annotations() {
        }

        public static /* synthetic */ void getOfferingID$annotations() {
        }

        public static /* synthetic */ void getPackageID$annotations() {
        }

        public static /* synthetic */ void getPaywallID$annotations() {
        }

        public static /* synthetic */ void getPaywallRevision$annotations() {
        }

        public static /* synthetic */ void getProductID$annotations() {
        }

        public static /* synthetic */ void getSessionID$annotations() {
        }

        public static final /* synthetic */ void write$Self$purchases_defaultsBc8Release(Paywalls paywalls, d dVar, e eVar) {
            BackendEvent.write$Self(paywalls, dVar, eVar);
            dVar.j(eVar, 0, paywalls.id);
            dVar.C(eVar, 1, paywalls.version);
            dVar.j(eVar, 2, paywalls.type);
            dVar.j(eVar, 3, paywalls.appUserID);
            dVar.j(eVar, 4, paywalls.sessionID);
            dVar.j(eVar, 5, paywalls.offeringID);
            o0 o0Var = o0.f29743a;
            dVar.f(eVar, 6, o0Var, paywalls.paywallID);
            dVar.C(eVar, 7, paywalls.paywallRevision);
            dVar.A(eVar, 8, paywalls.timestamp);
            dVar.j(eVar, 9, paywalls.displayMode);
            dVar.o(eVar, 10, paywalls.darkMode);
            dVar.j(eVar, 11, paywalls.localeIdentifier);
            if (dVar.s(eVar, 12) || paywalls.exitOfferType != null) {
                dVar.f(eVar, 12, o0Var, paywalls.exitOfferType);
            }
            if (dVar.s(eVar, 13) || paywalls.exitOfferingID != null) {
                dVar.f(eVar, 13, o0Var, paywalls.exitOfferingID);
            }
            if (dVar.s(eVar, 14) || paywalls.packageID != null) {
                dVar.f(eVar, 14, o0Var, paywalls.packageID);
            }
            if (dVar.s(eVar, 15) || paywalls.productID != null) {
                dVar.f(eVar, 15, o0Var, paywalls.productID);
            }
            if (dVar.s(eVar, 16) || paywalls.errorCode != null) {
                dVar.f(eVar, 16, H.f29665a, paywalls.errorCode);
            }
            if (!dVar.s(eVar, 17) && paywalls.errorMessage == null) {
                return;
            }
            dVar.f(eVar, 17, o0Var, paywalls.errorMessage);
        }

        public final String component1() {
            return this.id;
        }

        public final String component10() {
            return this.displayMode;
        }

        public final boolean component11() {
            return this.darkMode;
        }

        public final String component12() {
            return this.localeIdentifier;
        }

        public final String component13() {
            return this.exitOfferType;
        }

        public final String component14() {
            return this.exitOfferingID;
        }

        public final String component15() {
            return this.packageID;
        }

        public final String component16() {
            return this.productID;
        }

        public final Integer component17() {
            return this.errorCode;
        }

        public final String component18() {
            return this.errorMessage;
        }

        public final int component2() {
            return this.version;
        }

        public final String component3() {
            return this.type;
        }

        public final String component4() {
            return this.appUserID;
        }

        public final String component5() {
            return this.sessionID;
        }

        public final String component6() {
            return this.offeringID;
        }

        public final String component7() {
            return this.paywallID;
        }

        public final int component8() {
            return this.paywallRevision;
        }

        public final long component9() {
            return this.timestamp;
        }

        public final Paywalls copy(String id, int i10, String type, String appUserID, String sessionID, String offeringID, String str, int i11, long j10, String displayMode, boolean z10, String localeIdentifier, String str2, String str3, String str4, String str5, Integer num, String str6) {
            q.g(id, "id");
            q.g(type, "type");
            q.g(appUserID, "appUserID");
            q.g(sessionID, "sessionID");
            q.g(offeringID, "offeringID");
            q.g(displayMode, "displayMode");
            q.g(localeIdentifier, "localeIdentifier");
            return new Paywalls(id, i10, type, appUserID, sessionID, offeringID, str, i11, j10, displayMode, z10, localeIdentifier, str2, str3, str4, str5, num, str6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Paywalls)) {
                return false;
            }
            Paywalls paywalls = (Paywalls) obj;
            return q.b(this.id, paywalls.id) && this.version == paywalls.version && q.b(this.type, paywalls.type) && q.b(this.appUserID, paywalls.appUserID) && q.b(this.sessionID, paywalls.sessionID) && q.b(this.offeringID, paywalls.offeringID) && q.b(this.paywallID, paywalls.paywallID) && this.paywallRevision == paywalls.paywallRevision && this.timestamp == paywalls.timestamp && q.b(this.displayMode, paywalls.displayMode) && this.darkMode == paywalls.darkMode && q.b(this.localeIdentifier, paywalls.localeIdentifier) && q.b(this.exitOfferType, paywalls.exitOfferType) && q.b(this.exitOfferingID, paywalls.exitOfferingID) && q.b(this.packageID, paywalls.packageID) && q.b(this.productID, paywalls.productID) && q.b(this.errorCode, paywalls.errorCode) && q.b(this.errorMessage, paywalls.errorMessage);
        }

        public final String getAppUserID() {
            return this.appUserID;
        }

        public final boolean getDarkMode() {
            return this.darkMode;
        }

        public final String getDisplayMode() {
            return this.displayMode;
        }

        public final Integer getErrorCode() {
            return this.errorCode;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final String getExitOfferType() {
            return this.exitOfferType;
        }

        public final String getExitOfferingID() {
            return this.exitOfferingID;
        }

        public final String getId() {
            return this.id;
        }

        public final String getLocaleIdentifier() {
            return this.localeIdentifier;
        }

        public final String getOfferingID() {
            return this.offeringID;
        }

        public final String getPackageID() {
            return this.packageID;
        }

        public final String getPaywallID() {
            return this.paywallID;
        }

        public final int getPaywallRevision() {
            return this.paywallRevision;
        }

        public final String getProductID() {
            return this.productID;
        }

        public final String getSessionID() {
            return this.sessionID;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public final String getType() {
            return this.type;
        }

        public final int getVersion() {
            return this.version;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.id.hashCode() * 31) + Integer.hashCode(this.version)) * 31) + this.type.hashCode()) * 31) + this.appUserID.hashCode()) * 31) + this.sessionID.hashCode()) * 31) + this.offeringID.hashCode()) * 31;
            String str = this.paywallID;
            int iHashCode2 = (((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.paywallRevision)) * 31) + Long.hashCode(this.timestamp)) * 31) + this.displayMode.hashCode()) * 31) + Boolean.hashCode(this.darkMode)) * 31) + this.localeIdentifier.hashCode()) * 31;
            String str2 = this.exitOfferType;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.exitOfferingID;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.packageID;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.productID;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Integer num = this.errorCode;
            int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
            String str6 = this.errorMessage;
            return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
        }

        @Override // com.revenuecat.purchases.utils.Event
        public String toString() {
            return "Paywalls(id=" + this.id + ", version=" + this.version + ", type=" + this.type + ", appUserID=" + this.appUserID + ", sessionID=" + this.sessionID + ", offeringID=" + this.offeringID + ", paywallID=" + this.paywallID + ", paywallRevision=" + this.paywallRevision + ", timestamp=" + this.timestamp + ", displayMode=" + this.displayMode + ", darkMode=" + this.darkMode + ", localeIdentifier=" + this.localeIdentifier + ", exitOfferType=" + this.exitOfferType + ", exitOfferingID=" + this.exitOfferingID + ", packageID=" + this.packageID + ", productID=" + this.productID + ", errorCode=" + this.errorCode + ", errorMessage=" + this.errorMessage + ')';
        }

        public /* synthetic */ Paywalls(String str, int i10, String str2, String str3, String str4, String str5, String str6, int i11, long j10, String str7, boolean z10, String str8, String str9, String str10, String str11, String str12, Integer num, String str13, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10, str2, str3, str4, str5, str6, i11, j10, str7, z10, str8, (i12 & 4096) != 0 ? null : str9, (i12 & 8192) != 0 ? null : str10, (i12 & 16384) != 0 ? null : str11, (32768 & i12) != 0 ? null : str12, (65536 & i12) != 0 ? null : num, (i12 & 131072) != 0 ? null : str13);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Paywalls(String id, int i10, String type, String appUserID, String sessionID, String offeringID, String str, int i11, long j10, String displayMode, boolean z10, String localeIdentifier, String str2, String str3, String str4, String str5, Integer num, String str6) {
            super(null);
            q.g(id, "id");
            q.g(type, "type");
            q.g(appUserID, "appUserID");
            q.g(sessionID, "sessionID");
            q.g(offeringID, "offeringID");
            q.g(displayMode, "displayMode");
            q.g(localeIdentifier, "localeIdentifier");
            this.id = id;
            this.version = i10;
            this.type = type;
            this.appUserID = appUserID;
            this.sessionID = sessionID;
            this.offeringID = offeringID;
            this.paywallID = str;
            this.paywallRevision = i11;
            this.timestamp = j10;
            this.displayMode = displayMode;
            this.darkMode = z10;
            this.localeIdentifier = localeIdentifier;
            this.exitOfferType = str2;
            this.exitOfferingID = str3;
            this.packageID = str4;
            this.productID = str5;
            this.errorCode = num;
            this.errorMessage = str6;
        }
    }

    public /* synthetic */ BackendEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private BackendEvent() {
    }

    public /* synthetic */ BackendEvent(int i10, k0 k0Var) {
    }

    public static final /* synthetic */ void write$Self(BackendEvent backendEvent, d dVar, e eVar) {
    }
}
