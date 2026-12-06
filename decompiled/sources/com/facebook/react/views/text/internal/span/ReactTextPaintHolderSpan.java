package com.facebook.react.views.text.internal.span;

import android.text.TextPaint;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class ReactTextPaintHolderSpan implements ReactSpan {
    private final TextPaint textPaint;

    public ReactTextPaintHolderSpan(TextPaint textPaint) {
        q.g(textPaint, "textPaint");
        this.textPaint = textPaint;
    }

    public static /* synthetic */ ReactTextPaintHolderSpan copy$default(ReactTextPaintHolderSpan reactTextPaintHolderSpan, TextPaint textPaint, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            textPaint = reactTextPaintHolderSpan.textPaint;
        }
        return reactTextPaintHolderSpan.copy(textPaint);
    }

    public final TextPaint component1() {
        return this.textPaint;
    }

    public final ReactTextPaintHolderSpan copy(TextPaint textPaint) {
        q.g(textPaint, "textPaint");
        return new ReactTextPaintHolderSpan(textPaint);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ReactTextPaintHolderSpan) && q.b(this.textPaint, ((ReactTextPaintHolderSpan) obj).textPaint);
    }

    public final TextPaint getTextPaint() {
        return this.textPaint;
    }

    public int hashCode() {
        return this.textPaint.hashCode();
    }

    public String toString() {
        return "ReactTextPaintHolderSpan(textPaint=" + this.textPaint + ")";
    }
}
