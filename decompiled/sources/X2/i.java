package X2;

import io.sentry.SentryEnvelopeItemHeader;

/* JADX INFO: loaded from: classes.dex */
public enum i {
    VALUE_TO_SUM("value"),
    EVENT_TIME("event_time"),
    EVENT_NAME("event_name"),
    CONTENT_IDS("content_ids"),
    CONTENTS("contents"),
    CONTENT_TYPE(SentryEnvelopeItemHeader.JsonKeys.CONTENT_TYPE),
    DESCRIPTION("description"),
    LEVEL("level"),
    MAX_RATING_VALUE("max_rating_value"),
    NUM_ITEMS("num_items"),
    PAYMENT_INFO_AVAILABLE("payment_info_available"),
    REGISTRATION_METHOD("registration_method"),
    SEARCH_STRING("search_string"),
    SUCCESS(com.amazon.device.simplesignin.a.a.a.f18389s),
    ORDER_ID("order_id"),
    AD_TYPE("ad_type"),
    CURRENCY(com.amazon.a.a.o.b.f17850a);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9407a;

    i(String str) {
        this.f9407a = str;
    }

    public final String b() {
        return this.f9407a;
    }
}
