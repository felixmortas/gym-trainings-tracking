package com.facebook.react.views.text.internal.span;

import Lb.a;
import android.graphics.Color;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class ReactOpacitySpan extends CharacterStyle implements UpdateAppearance, ReactSpan {
    private final float opacity;

    public ReactOpacitySpan(float f10) {
        this.opacity = f10;
    }

    public final float getOpacity() {
        return this.opacity;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint paint) {
        q.g(paint, "paint");
        paint.setAlpha(a.d(Color.alpha(paint.getColor()) * this.opacity));
        int i10 = paint.bgColor;
        if (i10 != 0) {
            paint.bgColor = Color.argb(a.d(Color.alpha(i10) * this.opacity), Color.red(paint.bgColor), Color.green(paint.bgColor), Color.blue(paint.bgColor));
        }
    }
}
