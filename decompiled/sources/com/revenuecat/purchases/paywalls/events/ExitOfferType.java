package com.revenuecat.purchases.paywalls.events;

import com.revenuecat.purchases.InternalRevenueCatAPI;
import ic.AbstractC2062y;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.r;
import p069ec.b;
import p293vb.k;
import p293vb.n;

/* JADX INFO: loaded from: classes2.dex */
@InternalRevenueCatAPI
public enum ExitOfferType {
    DISMISS("dismiss");

    private final String value;
    public static final Companion Companion = new Companion(null);
    private static final Lazy $cachedSerializer$delegate = k.b(n.PUBLICATION, Companion.AnonymousClass1.INSTANCE);

    public static final class Companion {

        /* JADX INFO: renamed from: com.revenuecat.purchases.paywalls.events.ExitOfferType$Companion$1, reason: invalid class name */
        static final class AnonymousClass1 extends r implements Function0 {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            AnonymousClass1() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final b invoke() {
                return AbstractC2062y.b("com.revenuecat.purchases.paywalls.events.ExitOfferType", ExitOfferType.values());
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ b get$cachedSerializer() {
            return (b) ExitOfferType.$cachedSerializer$delegate.getValue();
        }

        public final b serializer() {
            return get$cachedSerializer();
        }

        private Companion() {
        }
    }

    ExitOfferType(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }
}
