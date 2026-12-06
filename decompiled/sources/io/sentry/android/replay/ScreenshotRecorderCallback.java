package io.sentry.android.replay;

import android.graphics.Bitmap;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public interface ScreenshotRecorderCallback {
    void onScreenshotRecorded(Bitmap bitmap);

    void onScreenshotRecorded(File file, long j10);
}
