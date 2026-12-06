package com.facebook.react.views.text.internal.span;

import android.text.SpannableStringBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p298w3.a;

/* JADX INFO: loaded from: classes2.dex */
public final class SetSpanOperation {
    public static final Companion Companion = new Companion(null);
    public static final int SPAN_MAX_PRIORITY = 255;
    private static final String TAG = "SetSpanOperation";
    private final int end;
    private final int start;
    public final ReactSpan what;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public SetSpanOperation(int i10, int i11, ReactSpan what) {
        q.g(what, "what");
        this.start = i10;
        this.end = i11;
        this.what = what;
    }

    public final void execute(SpannableStringBuilder builder, int i10) {
        q.g(builder, "builder");
        if (i10 < 0) {
            throw new IllegalStateException("Check failed.");
        }
        int i11 = this.start == 0 ? 18 : 34;
        int i12 = 255 - i10;
        if (i12 < 0) {
            a.I(TAG, "Text tree size exceeded the limit, styling may become unpredictable");
        }
        builder.setSpan(this.what, this.start, this.end, ((Math.max(i12, 0) << 16) & 16711680) | (i11 & (-16711681)));
    }
}
