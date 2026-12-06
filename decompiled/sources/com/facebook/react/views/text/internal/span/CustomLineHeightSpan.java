package com.facebook.react.views.text.internal.span;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class CustomLineHeightSpan implements LineHeightSpan, ReactSpan {
    private final int lineHeight;

    public CustomLineHeightSpan(float f10) {
        this.lineHeight = (int) Math.ceil(f10);
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence text, int i10, int i11, int i12, int i13, Paint.FontMetricsInt fm) {
        q.g(text, "text");
        q.g(fm, "fm");
        int i14 = this.lineHeight;
        int i15 = fm.ascent;
        double d10 = (i14 - ((-i15) + fm.descent)) / 2.0f;
        fm.ascent = i15 - ((int) Math.ceil(d10));
        fm.descent += (int) Math.floor(d10);
        if (i10 == 0) {
            fm.top = fm.ascent;
        }
        if (i11 == text.length()) {
            fm.bottom = fm.descent;
        }
    }

    public final int getLineHeight() {
        return this.lineHeight;
    }
}
