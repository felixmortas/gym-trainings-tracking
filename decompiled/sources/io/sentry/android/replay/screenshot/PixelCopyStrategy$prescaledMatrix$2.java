package io.sentry.android.replay.screenshot;

import android.graphics.Matrix;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
final class PixelCopyStrategy$prescaledMatrix$2 extends kotlin.jvm.internal.r implements Function0 {
    final /* synthetic */ PixelCopyStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PixelCopyStrategy$prescaledMatrix$2(PixelCopyStrategy pixelCopyStrategy) {
        super(0);
        this.this$0 = pixelCopyStrategy;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Matrix invoke() {
        Matrix matrix = new Matrix();
        PixelCopyStrategy pixelCopyStrategy = this.this$0;
        matrix.preScale(pixelCopyStrategy.config.getScaleFactorX(), pixelCopyStrategy.config.getScaleFactorY());
        return matrix;
    }
}
