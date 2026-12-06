package io.sentry.android.core;

import io.sentry.SentryMaskingOptions;

/* JADX INFO: loaded from: classes3.dex */
public final class SentryScreenshotOptions extends SentryMaskingOptions {
    private void addSensitiveViewClasses() {
        addMaskViewClass(SentryMaskingOptions.WEB_VIEW_CLASS_NAME);
        addMaskViewClass(SentryMaskingOptions.VIDEO_VIEW_CLASS_NAME);
        addMaskViewClass(SentryMaskingOptions.CAMERAX_PREVIEW_VIEW_CLASS_NAME);
        addMaskViewClass(SentryMaskingOptions.ANDROIDX_MEDIA_VIEW_CLASS_NAME);
        addMaskViewClass(SentryMaskingOptions.EXOPLAYER_CLASS_NAME);
        addMaskViewClass(SentryMaskingOptions.EXOPLAYER_STYLED_CLASS_NAME);
    }

    private void removeSensitiveViewClasses() {
        getMaskViewClasses().remove(SentryMaskingOptions.WEB_VIEW_CLASS_NAME);
        getMaskViewClasses().remove(SentryMaskingOptions.VIDEO_VIEW_CLASS_NAME);
        getMaskViewClasses().remove(SentryMaskingOptions.CAMERAX_PREVIEW_VIEW_CLASS_NAME);
        getMaskViewClasses().remove(SentryMaskingOptions.ANDROIDX_MEDIA_VIEW_CLASS_NAME);
        getMaskViewClasses().remove(SentryMaskingOptions.EXOPLAYER_CLASS_NAME);
        getMaskViewClasses().remove(SentryMaskingOptions.EXOPLAYER_STYLED_CLASS_NAME);
    }

    @Override // io.sentry.SentryMaskingOptions
    public void setMaskAllImages(boolean z10) {
        super.setMaskAllImages(z10);
        if (z10) {
            addSensitiveViewClasses();
        } else {
            removeSensitiveViewClasses();
        }
    }

    @Override // io.sentry.SentryMaskingOptions
    public void trackCustomMasking() {
    }
}
