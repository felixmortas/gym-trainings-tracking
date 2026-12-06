package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
enum EnumC1703t {
    RESPONSE_CODE_UNSPECIFIED(-999),
    SERVICE_TIMEOUT(-3),
    FEATURE_NOT_SUPPORTED(-2),
    SERVICE_DISCONNECTED(-1),
    OK(0),
    USER_CANCELED(1),
    SERVICE_UNAVAILABLE(2),
    BILLING_UNAVAILABLE(3),
    ITEM_UNAVAILABLE(4),
    DEVELOPER_ERROR(5),
    ERROR(6),
    ITEM_ALREADY_OWNED(7),
    ITEM_NOT_OWNED(8),
    EXPIRED_OFFER_TOKEN(11),
    NETWORK_ERROR(12);


    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Q f21809q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21811a;

    static {
        P p10 = new P();
        for (EnumC1703t enumC1703t : values()) {
            p10.a(Integer.valueOf(enumC1703t.f21811a), enumC1703t);
        }
        f21809q = p10.b();
    }

    EnumC1703t(int i10) {
        this.f21811a = i10;
    }

    static EnumC1703t a(int i10) {
        Q q10 = f21809q;
        Integer numValueOf = Integer.valueOf(i10);
        return !q10.containsKey(numValueOf) ? RESPONSE_CODE_UNSPECIFIED : (EnumC1703t) q10.get(numValueOf);
    }
}
