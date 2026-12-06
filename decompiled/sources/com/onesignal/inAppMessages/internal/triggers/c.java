package com.onesignal.inAppMessages.internal.triggers;

import com.onesignal.common.modeling.g;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends g {

    static final class a extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f24771a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "";
        }
    }

    static final class b extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f24772a = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return "";
        }
    }

    public c() {
        super(null, null, 3, null);
    }

    public final void X0(String value) {
        q.g(value, "value");
        g.T0(this, SubscriberAttributeKt.JSON_NAME_KEY, value, null, false, 12, null);
    }

    public final void Y0(Object value) {
        q.g(value, "value");
        g.q0(this, "value", value, null, true, 4, null);
    }

    public final String getKey() {
        return j0(SubscriberAttributeKt.JSON_NAME_KEY, a.f24771a);
    }

    public final Object getValue() {
        return h("value", b.f24772a);
    }
}
