package com.facebook.react.uimanager;

/* JADX INFO: loaded from: classes2.dex */
public final class FloatUtil {
    private static final float EPSILON = 1.0E-5f;
    public static final FloatUtil INSTANCE = new FloatUtil();

    private FloatUtil() {
    }

    public static final boolean floatsEqual(float f10, float f11) {
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            return Float.isNaN(f10) && Float.isNaN(f11);
        }
        return Math.abs(f11 - f10) < EPSILON;
    }

    public static final boolean floatsEqual(Float f10, Float f11) {
        if (f10 == null) {
            return f11 == null;
        }
        if (f11 == null) {
            return false;
        }
        return floatsEqual(f10.floatValue(), f11.floatValue());
    }
}
