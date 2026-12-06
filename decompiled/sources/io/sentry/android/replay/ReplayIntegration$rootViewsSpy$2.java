package io.sentry.android.replay;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
final class ReplayIntegration$rootViewsSpy$2 extends r implements Function0 {
    public static final ReplayIntegration$rootViewsSpy$2 INSTANCE = new ReplayIntegration$rootViewsSpy$2();

    ReplayIntegration$rootViewsSpy$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final RootViewsSpy invoke() {
        return RootViewsSpy.Companion.install();
    }
}
