package com.facebook.react.uimanager;

import android.util.DisplayMetrics;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes2.dex */
public final class PixelUtil {
    public static final PixelUtil INSTANCE = new PixelUtil();

    private PixelUtil() {
    }

    public static final float getDisplayMetricDensity() {
        return DisplayMetricsHolder.getWindowDisplayMetrics().density;
    }

    public static final float toDIPFromPixel(float f10) {
        if (Float.isNaN(f10)) {
            return Float.NaN;
        }
        return f10 / DisplayMetricsHolder.getWindowDisplayMetrics().density;
    }

    public static final float toPixelFromDIP(float f10) {
        if (Float.isNaN(f10)) {
            return Float.NaN;
        }
        return TypedValue.applyDimension(1, f10, DisplayMetricsHolder.getWindowDisplayMetrics());
    }

    public static final float toPixelFromSP(float f10) {
        return toPixelFromSP$default(f10, 0.0f, 2, null);
    }

    public static /* synthetic */ float toPixelFromSP$default(float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = Float.NaN;
        }
        return toPixelFromSP(f10, f11);
    }

    public final float dpToPx(int i10) {
        return toPixelFromDIP(i10);
    }

    public final float pxToDp(int i10) {
        return toDIPFromPixel(i10);
    }

    public static final float toPixelFromSP(float f10, float f11) {
        if (Float.isNaN(f10)) {
            return Float.NaN;
        }
        DisplayMetrics windowDisplayMetrics = DisplayMetricsHolder.getWindowDisplayMetrics();
        float fApplyDimension = TypedValue.applyDimension(2, f10, windowDisplayMetrics);
        return f11 >= 1.0f ? Math.min(fApplyDimension, f10 * windowDisplayMetrics.density * f11) : fApplyDimension;
    }

    public final float dpToPx(long j10) {
        return toPixelFromDIP(j10);
    }

    public final float pxToDp(long j10) {
        return toDIPFromPixel(j10);
    }

    public final float dpToPx(float f10) {
        return toPixelFromDIP(f10);
    }

    public final float pxToDp(float f10) {
        return toDIPFromPixel(f10);
    }

    public static final float toPixelFromDIP(double d10) {
        return toPixelFromDIP((float) d10);
    }

    public final float dpToPx(double d10) {
        return toPixelFromDIP((float) d10);
    }

    public final float pxToDp(double d10) {
        return toDIPFromPixel((float) d10);
    }

    public static final float toPixelFromSP(double d10) {
        return toPixelFromSP$default((float) d10, 0.0f, 2, null);
    }
}
