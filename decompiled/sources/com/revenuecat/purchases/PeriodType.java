package com.revenuecat.purchases;

import ic.AbstractC2062y;
import io.sentry.ProfilingTraceData;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.r;
import p293vb.n;

/* JADX INFO: loaded from: classes2.dex */
public enum PeriodType {
    NORMAL,
    INTRO,
    TRIAL,
    PREPAID;

    public static final Companion Companion = new Companion(null);
    private static final Lazy $cachedSerializer$delegate = p293vb.k.b(n.PUBLICATION, Companion.AnonymousClass1.INSTANCE);

    public static final class Companion {

        /* JADX INFO: renamed from: com.revenuecat.purchases.PeriodType$Companion$1, reason: invalid class name */
        static final class AnonymousClass1 extends r implements Function0 {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            AnonymousClass1() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final p069ec.b invoke() {
                return AbstractC2062y.a("com.revenuecat.purchases.PeriodType", PeriodType.values(), new String[]{ProfilingTraceData.TRUNCATION_REASON_NORMAL, "intro", "trial", "prepaid"}, new Annotation[][]{null, null, null, null}, null);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ p069ec.b get$cachedSerializer() {
            return (p069ec.b) PeriodType.$cachedSerializer$delegate.getValue();
        }

        public final p069ec.b serializer() {
            return get$cachedSerializer();
        }

        private Companion() {
        }
    }
}
