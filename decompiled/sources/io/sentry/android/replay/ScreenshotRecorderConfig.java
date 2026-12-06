package io.sentry.android.replay;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import io.sentry.SentryReplayOptions;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.w;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
public final class ScreenshotRecorderConfig {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final int bitRate;
    private final int frameRate;
    private final int recordingHeight;
    private final int recordingWidth;
    private final float scaleFactorX;
    private final float scaleFactorY;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int adjustToBlockSize(int i10) {
            int i11 = i10 % 16;
            return i11 <= 8 ? Math.max(16, i10 - i11) : i10 + (16 - i11);
        }

        public final ScreenshotRecorderConfig fromSize(Context context, SentryReplayOptions sessionReplay, int i10, int i11) {
            q.g(context, "context");
            q.g(sessionReplay, "sessionReplay");
            float f10 = i11;
            float f11 = i10;
            p293vb.q qVarA = w.a(Integer.valueOf(adjustToBlockSize(Lb.a.d((f10 / context.getResources().getDisplayMetrics().density) * sessionReplay.getQuality().sizeScale))), Integer.valueOf(adjustToBlockSize(Lb.a.d((f11 / context.getResources().getDisplayMetrics().density) * sessionReplay.getQuality().sizeScale))));
            int iIntValue = ((Number) qVarA.a()).intValue();
            int iIntValue2 = ((Number) qVarA.b()).intValue();
            return new ScreenshotRecorderConfig(iIntValue2, iIntValue, iIntValue2 / f11, iIntValue / f10, sessionReplay.getFrameRate(), sessionReplay.getQuality().bitRate);
        }

        private Companion() {
        }
    }

    public ScreenshotRecorderConfig(int i10, int i11, float f10, float f11, int i12, int i13) {
        this.recordingWidth = i10;
        this.recordingHeight = i11;
        this.scaleFactorX = f10;
        this.scaleFactorY = f11;
        this.frameRate = i12;
        this.bitRate = i13;
    }

    public static /* synthetic */ ScreenshotRecorderConfig copy$default(ScreenshotRecorderConfig screenshotRecorderConfig, int i10, int i11, float f10, float f11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = screenshotRecorderConfig.recordingWidth;
        }
        if ((i14 & 2) != 0) {
            i11 = screenshotRecorderConfig.recordingHeight;
        }
        if ((i14 & 4) != 0) {
            f10 = screenshotRecorderConfig.scaleFactorX;
        }
        if ((i14 & 8) != 0) {
            f11 = screenshotRecorderConfig.scaleFactorY;
        }
        if ((i14 & 16) != 0) {
            i12 = screenshotRecorderConfig.frameRate;
        }
        if ((i14 & 32) != 0) {
            i13 = screenshotRecorderConfig.bitRate;
        }
        int i15 = i12;
        int i16 = i13;
        return screenshotRecorderConfig.copy(i10, i11, f10, f11, i15, i16);
    }

    public final int component1() {
        return this.recordingWidth;
    }

    public final int component2() {
        return this.recordingHeight;
    }

    public final float component3() {
        return this.scaleFactorX;
    }

    public final float component4() {
        return this.scaleFactorY;
    }

    public final int component5() {
        return this.frameRate;
    }

    public final int component6() {
        return this.bitRate;
    }

    public final ScreenshotRecorderConfig copy(int i10, int i11, float f10, float f11, int i12, int i13) {
        return new ScreenshotRecorderConfig(i10, i11, f10, f11, i12, i13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenshotRecorderConfig)) {
            return false;
        }
        ScreenshotRecorderConfig screenshotRecorderConfig = (ScreenshotRecorderConfig) obj;
        return this.recordingWidth == screenshotRecorderConfig.recordingWidth && this.recordingHeight == screenshotRecorderConfig.recordingHeight && Float.compare(this.scaleFactorX, screenshotRecorderConfig.scaleFactorX) == 0 && Float.compare(this.scaleFactorY, screenshotRecorderConfig.scaleFactorY) == 0 && this.frameRate == screenshotRecorderConfig.frameRate && this.bitRate == screenshotRecorderConfig.bitRate;
    }

    public final int getBitRate() {
        return this.bitRate;
    }

    public final int getFrameRate() {
        return this.frameRate;
    }

    public final int getRecordingHeight() {
        return this.recordingHeight;
    }

    public final int getRecordingWidth() {
        return this.recordingWidth;
    }

    public final float getScaleFactorX() {
        return this.scaleFactorX;
    }

    public final float getScaleFactorY() {
        return this.scaleFactorY;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.recordingWidth) * 31) + Integer.hashCode(this.recordingHeight)) * 31) + Float.hashCode(this.scaleFactorX)) * 31) + Float.hashCode(this.scaleFactorY)) * 31) + Integer.hashCode(this.frameRate)) * 31) + Integer.hashCode(this.bitRate);
    }

    public String toString() {
        return "ScreenshotRecorderConfig(recordingWidth=" + this.recordingWidth + ", recordingHeight=" + this.recordingHeight + ", scaleFactorX=" + this.scaleFactorX + ", scaleFactorY=" + this.scaleFactorY + ", frameRate=" + this.frameRate + ", bitRate=" + this.bitRate + ')';
    }

    public ScreenshotRecorderConfig(float f10, float f11) {
        this(0, 0, f10, f11, 0, 0);
    }
}
