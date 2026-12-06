package io.sentry.android.replay.util;

import android.graphics.Canvas;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
final class MaskRenderer$singlePixelBitmapCanvas$2 extends r implements Function0 {
    final /* synthetic */ MaskRenderer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MaskRenderer$singlePixelBitmapCanvas$2(MaskRenderer maskRenderer) {
        super(0);
        this.this$0 = maskRenderer;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Canvas invoke() {
        return new Canvas(this.this$0.getSinglePixelBitmap$sentry_android_replay_release());
    }
}
