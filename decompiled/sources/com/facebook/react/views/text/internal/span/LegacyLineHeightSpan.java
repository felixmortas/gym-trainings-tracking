package com.facebook.react.views.text.internal.span;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class LegacyLineHeightSpan implements LineHeightSpan, ReactSpan {
    private final int lineHeight;

    public LegacyLineHeightSpan(float f10) {
        this.lineHeight = (int) Math.ceil(f10);
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i10, int i11, int i12, int i13, Paint.FontMetricsInt fm) {
        q.g(fm, "fm");
        int i14 = fm.descent;
        int i15 = this.lineHeight;
        if (i14 > i15) {
            int iMin = (int) Math.min(i15, i14);
            fm.descent = iMin;
            fm.bottom = iMin;
            fm.ascent = 0;
            fm.top = 0;
            return;
        }
        int i16 = fm.ascent;
        if ((-i16) + i14 > i15) {
            fm.bottom = i14;
            int i17 = (-i15) + i14;
            fm.ascent = i17;
            fm.top = i17;
            return;
        }
        int i18 = fm.bottom;
        if ((-i16) + i18 > i15) {
            fm.top = i16;
            fm.bottom = i16 + i15;
            return;
        }
        int i19 = fm.top;
        if ((-i19) + i18 > i15) {
            fm.top = i18 - i15;
            return;
        }
        double d10 = (i15 - ((-i19) + i18)) / 2.0f;
        int iCeil = (int) (i19 - ((float) Math.ceil(d10)));
        int iFloor = (int) (fm.bottom + ((float) Math.floor(d10)));
        fm.top = iCeil;
        fm.ascent = iCeil;
        fm.descent = iFloor;
        fm.bottom = iFloor;
    }

    public final int getLineHeight() {
        return this.lineHeight;
    }
}
