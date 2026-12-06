package com.facebook.react.uimanager.drawable;

import Ob.k;

/* JADX INFO: loaded from: classes2.dex */
public final class BoxShadowBorderRadiusKt {
    public static final float adjustRadiusForSpread(float f10, float f11) {
        float fPow;
        if (f10 < Math.abs(f11)) {
            float f12 = 1;
            fPow = f12 + ((float) Math.pow((f10 / Math.abs(f11)) - f12, 3));
        } else {
            fPow = 1.0f;
        }
        return k.c(f10 + (f11 * fPow), 0.0f);
    }
}
