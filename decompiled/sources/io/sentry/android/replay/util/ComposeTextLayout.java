package io.sentry.android.replay.util;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.TextLayoutResult;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
public final class ComposeTextLayout implements TextLayout {
    public static final int $stable = TextLayoutResult.$stable;
    private final TextLayoutResult layout;

    public ComposeTextLayout(TextLayoutResult layout) {
        q.g(layout, "layout");
        this.layout = layout;
    }

    private final boolean getParagraphWidthExceedsNode() {
        return this.layout.getMultiParagraph().getWidth() > ((float) ((int) (this.layout.getSize-YbymL2g() >> 32)));
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public Integer getDominantTextColor() {
        return null;
    }

    public final TextLayoutResult getLayout$sentry_android_replay_release() {
        return this.layout;
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public int getLineBottom(int i10) {
        return Lb.a.d(this.layout.getLineBottom(i10));
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public int getLineCount() {
        return this.layout.getLineCount();
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public float getLineLeft(int i10) {
        if (getParagraphWidthExceedsNode()) {
            return 0.0f;
        }
        return this.layout.getLineLeft(i10);
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public float getLineRight(int i10) {
        return getParagraphWidthExceedsNode() ? this.layout.getMultiParagraph().getLineWidth(i10) : this.layout.getLineRight(i10);
    }

    @Override // io.sentry.android.replay.util.TextLayout
    public int getLineTop(int i10) {
        return Lb.a.d(this.layout.getLineTop(i10));
    }
}
