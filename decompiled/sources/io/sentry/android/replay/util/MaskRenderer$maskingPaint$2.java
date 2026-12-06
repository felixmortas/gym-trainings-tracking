package io.sentry.android.replay.util;

import android.graphics.Paint;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
final class MaskRenderer$maskingPaint$2 extends r implements Function0 {
    public static final MaskRenderer$maskingPaint$2 INSTANCE = new MaskRenderer$maskingPaint$2();

    MaskRenderer$maskingPaint$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Paint invoke() {
        return new Paint();
    }
}
