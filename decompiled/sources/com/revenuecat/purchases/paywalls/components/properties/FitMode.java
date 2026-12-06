package com.revenuecat.purchases.paywalls.components.properties;

import com.revenuecat.purchases.InternalRevenueCatAPI;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p069ec.b;

/* JADX INFO: loaded from: classes2.dex */
@InternalRevenueCatAPI
public enum FitMode {
    FIT,
    FILL;

    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b serializer() {
            return FitModeDeserializer.INSTANCE;
        }

        private Companion() {
        }
    }
}
