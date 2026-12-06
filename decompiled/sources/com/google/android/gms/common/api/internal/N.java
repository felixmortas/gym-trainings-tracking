package com.google.android.gms.common.api.internal;

import P5.C0840d;
import R5.C0849b;
import S5.AbstractC0903o;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;

/* JADX INFO: loaded from: classes2.dex */
final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0849b f20933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0840d f20934b;

    /* synthetic */ N(C0849b c0849b, C0840d c0840d, R5.v vVar) {
        this.f20933a = c0849b;
        this.f20934b = c0840d;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof N)) {
            N n10 = (N) obj;
            if (AbstractC0903o.a(this.f20933a, n10.f20933a) && AbstractC0903o.a(this.f20934b, n10.f20934b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC0903o.b(this.f20933a, this.f20934b);
    }

    public final String toString() {
        return AbstractC0903o.c(this).a(SubscriberAttributeKt.JSON_NAME_KEY, this.f20933a).a("feature", this.f20934b).toString();
    }
}
