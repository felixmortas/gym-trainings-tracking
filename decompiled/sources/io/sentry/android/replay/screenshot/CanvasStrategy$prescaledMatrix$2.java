package io.sentry.android.replay.screenshot;

import android.graphics.Matrix;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
final class CanvasStrategy$prescaledMatrix$2 extends kotlin.jvm.internal.r implements Function0 {
    final /* synthetic */ CanvasStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CanvasStrategy$prescaledMatrix$2(CanvasStrategy canvasStrategy) {
        super(0);
        this.this$0 = canvasStrategy;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Matrix invoke() {
        Matrix matrix = new Matrix();
        CanvasStrategy canvasStrategy = this.this$0;
        matrix.preScale(canvasStrategy.config.getScaleFactorX(), canvasStrategy.config.getScaleFactorY());
        return matrix;
    }
}
