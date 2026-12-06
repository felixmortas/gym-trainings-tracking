package io.sentry.android.replay;

import io.sentry.util.Random;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
final class ReplayIntegration$random$2 extends r implements Function0 {
    public static final ReplayIntegration$random$2 INSTANCE = new ReplayIntegration$random$2();

    ReplayIntegration$random$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Random invoke() {
        return new Random();
    }
}
