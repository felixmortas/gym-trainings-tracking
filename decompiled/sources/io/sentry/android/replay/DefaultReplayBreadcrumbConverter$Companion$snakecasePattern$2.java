package io.sentry.android.replay;

import Rb.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
final class DefaultReplayBreadcrumbConverter$Companion$snakecasePattern$2 extends r implements Function0 {
    public static final DefaultReplayBreadcrumbConverter$Companion$snakecasePattern$2 INSTANCE = new DefaultReplayBreadcrumbConverter$Companion$snakecasePattern$2();

    DefaultReplayBreadcrumbConverter$Companion$snakecasePattern$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final j invoke() {
        return new j("_[a-z]");
    }
}
