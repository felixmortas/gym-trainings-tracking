package io.sentry.android.replay.util;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
final class MaskRenderer$lazySinglePixelBitmap$1 extends r implements Function0 {
    public static final MaskRenderer$lazySinglePixelBitmap$1 INSTANCE = new MaskRenderer$lazySinglePixelBitmap$1();

    MaskRenderer$lazySinglePixelBitmap$1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Bitmap invoke() {
        return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
    }
}
