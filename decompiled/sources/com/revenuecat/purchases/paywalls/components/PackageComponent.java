package com.revenuecat.purchases.paywalls.components;

import androidx.compose.runtime.Immutable;
import com.revenuecat.purchases.InternalRevenueCatAPI;
import com.revenuecat.purchases.paywalls.components.common.PromoOfferConfig;
import com.revenuecat.purchases.paywalls.components.common.ResilientPromoOfferConfigSerializer;
import ic.AbstractC2036a0;
import ic.k0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p069ec.b;
import p097gc.e;
import p111hc.d;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@InternalRevenueCatAPI
public final class PackageComponent implements PaywallComponent {
    public static final Companion Companion = new Companion(null);
    private final boolean isSelectedByDefault;
    private final String packageId;
    private final PromoOfferConfig playStoreOffer;
    private final StackComponent stack;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b serializer() {
            return PackageComponent$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ PackageComponent(int i10, String str, boolean z10, StackComponent stackComponent, PromoOfferConfig promoOfferConfig, k0 k0Var) {
        if (7 != (i10 & 7)) {
            AbstractC2036a0.a(i10, 7, PackageComponent$$serializer.INSTANCE.getDescriptor());
        }
        this.packageId = str;
        this.isSelectedByDefault = z10;
        this.stack = stackComponent;
        if ((i10 & 8) == 0) {
            this.playStoreOffer = null;
        } else {
            this.playStoreOffer = promoOfferConfig;
        }
    }

    public static /* synthetic */ void getPackageId$annotations() {
    }

    public static /* synthetic */ void getPlayStoreOffer$annotations() {
    }

    public static /* synthetic */ void isSelectedByDefault$annotations() {
    }

    public static final /* synthetic */ void write$Self$purchases_defaultsBc8Release(PackageComponent packageComponent, d dVar, e eVar) {
        dVar.j(eVar, 0, packageComponent.packageId);
        dVar.o(eVar, 1, packageComponent.isSelectedByDefault);
        dVar.e(eVar, 2, StackComponent$$serializer.INSTANCE, packageComponent.stack);
        if (!dVar.s(eVar, 3) && packageComponent.playStoreOffer == null) {
            return;
        }
        dVar.f(eVar, 3, ResilientPromoOfferConfigSerializer.INSTANCE, packageComponent.playStoreOffer);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PackageComponent)) {
            return false;
        }
        PackageComponent packageComponent = (PackageComponent) obj;
        return q.b(this.packageId, packageComponent.packageId) && this.isSelectedByDefault == packageComponent.isSelectedByDefault && q.b(this.stack, packageComponent.stack) && q.b(this.playStoreOffer, packageComponent.playStoreOffer);
    }

    public final /* synthetic */ String getPackageId() {
        return this.packageId;
    }

    public final /* synthetic */ PromoOfferConfig getPlayStoreOffer() {
        return this.playStoreOffer;
    }

    public final /* synthetic */ StackComponent getStack() {
        return this.stack;
    }

    public int hashCode() {
        int iHashCode = ((((this.packageId.hashCode() * 31) + Boolean.hashCode(this.isSelectedByDefault)) * 31) + this.stack.hashCode()) * 31;
        PromoOfferConfig promoOfferConfig = this.playStoreOffer;
        return iHashCode + (promoOfferConfig == null ? 0 : promoOfferConfig.hashCode());
    }

    public final /* synthetic */ boolean isSelectedByDefault() {
        return this.isSelectedByDefault;
    }

    public String toString() {
        return "PackageComponent(packageId=" + this.packageId + ", isSelectedByDefault=" + this.isSelectedByDefault + ", stack=" + this.stack + ", playStoreOffer=" + this.playStoreOffer + ')';
    }

    public PackageComponent(String packageId, boolean z10, StackComponent stack, PromoOfferConfig promoOfferConfig) {
        q.g(packageId, "packageId");
        q.g(stack, "stack");
        this.packageId = packageId;
        this.isSelectedByDefault = z10;
        this.stack = stack;
        this.playStoreOffer = promoOfferConfig;
    }

    public /* synthetic */ PackageComponent(String str, boolean z10, StackComponent stackComponent, PromoOfferConfig promoOfferConfig, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z10, stackComponent, (i10 & 8) != 0 ? null : promoOfferConfig);
    }
}
