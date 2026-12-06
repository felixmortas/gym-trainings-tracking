package com.revenuecat.purchases.paywalls.components.common.serializers;

import com.revenuecat.purchases.models.GoogleReplacementMode;
import com.revenuecat.purchases.utils.serializers.EnumDeserializerWithDefault;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
public final class UpgradeReplacementModeDeserializer extends EnumDeserializerWithDefault<GoogleReplacementMode> {
    public static final UpgradeReplacementModeDeserializer INSTANCE = new UpgradeReplacementModeDeserializer();

    /* JADX INFO: renamed from: com.revenuecat.purchases.paywalls.components.common.serializers.UpgradeReplacementModeDeserializer$1, reason: invalid class name */
    static final class AnonymousClass1 extends r implements Function1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(GoogleReplacementMode value) {
            q.g(value, "value");
            String lowerCase = value.name().toLowerCase(Locale.ROOT);
            q.f(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
    }

    private UpgradeReplacementModeDeserializer() {
        super(GoogleReplacementMode.CHARGE_PRORATED_PRICE, AnonymousClass1.INSTANCE);
    }
}
