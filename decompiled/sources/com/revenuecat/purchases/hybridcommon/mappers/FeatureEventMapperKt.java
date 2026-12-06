package com.revenuecat.purchases.hybridcommon.mappers;

import com.revenuecat.purchases.common.events.FeatureEvent;
import com.revenuecat.purchases.customercenter.events.CustomerCenterImpressionEvent;
import com.revenuecat.purchases.customercenter.events.CustomerCenterSurveyOptionChosenEvent;
import com.revenuecat.purchases.paywalls.events.PaywallEvent;
import io.sentry.SentryLockReason;
import java.util.Map;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.q;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class FeatureEventMapperKt {
    public static final Map<String, Object> toMap(FeatureEvent featureEvent) {
        q.g(featureEvent, "<this>");
        if (featureEvent instanceof PaywallEvent) {
            PaywallEvent paywallEvent = (PaywallEvent) featureEvent;
            return L.k(w.a("discriminator", "paywalls"), w.a("type", paywallEvent.getType().getValue()), w.a("id", paywallEvent.getCreationData().getId().toString()), w.a("timestamp", Long.valueOf(paywallEvent.getCreationData().getDate().getTime())), w.a("offering_id", paywallEvent.getData().getPresentedOfferingContext().getOfferingIdentifier()), w.a("paywall_revision", Integer.valueOf(paywallEvent.getData().getPaywallRevision())), w.a("session_id", paywallEvent.getData().getSessionIdentifier().toString()), w.a("display_mode", paywallEvent.getData().getDisplayMode()), w.a("locale", paywallEvent.getData().getLocaleIdentifier()), w.a("dark_mode", Boolean.valueOf(paywallEvent.getData().getDarkMode())));
        }
        if (featureEvent instanceof CustomerCenterImpressionEvent) {
            CustomerCenterImpressionEvent customerCenterImpressionEvent = (CustomerCenterImpressionEvent) featureEvent;
            return L.k(w.a("discriminator", "customer_center"), w.a("type", "customer_center_impression"), w.a("id", customerCenterImpressionEvent.getCreationData().getId().toString()), w.a("timestamp", Long.valueOf(customerCenterImpressionEvent.getCreationData().getDate().getTime())), w.a("dark_mode", Boolean.valueOf(customerCenterImpressionEvent.getData().getDarkMode())), w.a("locale", customerCenterImpressionEvent.getData().getLocale()), w.a("display_mode", customerCenterImpressionEvent.getData().getDisplayMode().name()), w.a("revision_id", Integer.valueOf(customerCenterImpressionEvent.getData().getRevisionID())));
        }
        if (!(featureEvent instanceof CustomerCenterSurveyOptionChosenEvent)) {
            return L.k(w.a("discriminator", "unknown"), w.a("type", "unknown"), w.a(SentryLockReason.JsonKeys.CLASS_NAME, K.b(featureEvent.getClass()).d()));
        }
        CustomerCenterSurveyOptionChosenEvent customerCenterSurveyOptionChosenEvent = (CustomerCenterSurveyOptionChosenEvent) featureEvent;
        return L.k(w.a("discriminator", "customer_center"), w.a("type", "customer_center_survey_option_chosen"), w.a("id", customerCenterSurveyOptionChosenEvent.getCreationData().getId().toString()), w.a("timestamp", Long.valueOf(customerCenterSurveyOptionChosenEvent.getCreationData().getDate().getTime())), w.a("dark_mode", Boolean.valueOf(customerCenterSurveyOptionChosenEvent.getData().getDarkMode())), w.a("locale", customerCenterSurveyOptionChosenEvent.getData().getLocale()), w.a("display_mode", customerCenterSurveyOptionChosenEvent.getData().getDisplayMode().name()), w.a("survey_option_id", customerCenterSurveyOptionChosenEvent.getData().getSurveyOptionID()), w.a("path", customerCenterSurveyOptionChosenEvent.getData().getPath().name()), w.a("url", customerCenterSurveyOptionChosenEvent.getData().getUrl()), w.a("revision_id", Integer.valueOf(customerCenterSurveyOptionChosenEvent.getData().getRevisionID())));
    }
}
