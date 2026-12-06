package com.revenuecat.purchases.ads.events;

import com.revenuecat.purchases.ExperimentalPreviewRevenueCatPurchasesAPI;
import com.revenuecat.purchases.ads.events.types.AdDisplayedData;
import com.revenuecat.purchases.ads.events.types.AdFailedToLoadData;
import com.revenuecat.purchases.ads.events.types.AdLoadedData;
import com.revenuecat.purchases.ads.events.types.AdOpenedData;
import com.revenuecat.purchases.ads.events.types.AdRevenueData;
import com.revenuecat.purchases.common.events.EventsManager;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
@ExperimentalPreviewRevenueCatPurchasesAPI
public final class AdTracker {
    private final EventsManager eventsManager;

    public AdTracker(EventsManager eventsManager) {
        q.g(eventsManager, "eventsManager");
        this.eventsManager = eventsManager;
    }

    public final void trackAdDisplayed(AdDisplayedData data) {
        q.g(data, "data");
        this.eventsManager.track(new AdEvent.Displayed(null, 0, null, 0L, data.getNetworkName(), data.m109getMediatorNameGyoM_N4(), data.m108getAdFormaty0COY5Q(), data.getPlacement(), data.getAdUnitId(), data.getImpressionId(), 15, null));
    }

    public final void trackAdFailedToLoad(AdFailedToLoadData data) {
        q.g(data, "data");
        this.eventsManager.track(new AdEvent.FailedToLoad(null, 0, null, 0L, data.m111getMediatorNameGyoM_N4(), data.m110getAdFormaty0COY5Q(), data.getPlacement(), data.getAdUnitId(), null, data.getMediatorErrorCode(), 15, null));
    }

    public final void trackAdLoaded(AdLoadedData data) {
        q.g(data, "data");
        this.eventsManager.track(new AdEvent.Loaded(null, 0, null, 0L, data.getNetworkName(), data.m128getMediatorNameGyoM_N4(), data.m127getAdFormaty0COY5Q(), data.getPlacement(), data.getAdUnitId(), data.getImpressionId(), 15, null));
    }

    public final void trackAdOpened(AdOpenedData data) {
        q.g(data, "data");
        this.eventsManager.track(new AdEvent.Open(null, 0, null, 0L, data.getNetworkName(), data.m140getMediatorNameGyoM_N4(), data.m139getAdFormaty0COY5Q(), data.getPlacement(), data.getAdUnitId(), data.getImpressionId(), 15, null));
    }

    public final void trackAdRevenue(AdRevenueData data) {
        q.g(data, "data");
        this.eventsManager.track(new AdEvent.Revenue(null, 0, null, 0L, data.getNetworkName(), data.m142getMediatorNameGyoM_N4(), data.m141getAdFormaty0COY5Q(), data.getPlacement(), data.getAdUnitId(), data.getImpressionId(), data.getRevenueMicros(), data.getCurrency(), data.m143getPrecisionrAcPn4k(), 15, null));
    }
}
