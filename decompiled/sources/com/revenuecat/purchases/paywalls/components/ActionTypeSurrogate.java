package com.revenuecat.purchases.paywalls.components;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p069ec.b;

/* JADX INFO: loaded from: classes2.dex */
enum ActionTypeSurrogate {
    restore_purchases,
    navigate_back,
    navigate_to,
    unknown;

    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b serializer() {
            return ActionTypeSurrogateDeserializer.INSTANCE;
        }

        private Companion() {
        }
    }
}
