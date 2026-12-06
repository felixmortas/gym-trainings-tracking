package io.sentry.android.replay;

import androidx.compose.runtime.internal.StabilityInferred;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
public final class ReplayFrame {
    public static final int $stable = 8;
    private final String screen;
    private final File screenshot;
    private final long timestamp;

    public ReplayFrame(File screenshot, long j10, String str) {
        q.g(screenshot, "screenshot");
        this.screenshot = screenshot;
        this.timestamp = j10;
        this.screen = str;
    }

    public static /* synthetic */ ReplayFrame copy$default(ReplayFrame replayFrame, File file, long j10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            file = replayFrame.screenshot;
        }
        if ((i10 & 2) != 0) {
            j10 = replayFrame.timestamp;
        }
        if ((i10 & 4) != 0) {
            str = replayFrame.screen;
        }
        return replayFrame.copy(file, j10, str);
    }

    public final File component1() {
        return this.screenshot;
    }

    public final long component2() {
        return this.timestamp;
    }

    public final String component3() {
        return this.screen;
    }

    public final ReplayFrame copy(File screenshot, long j10, String str) {
        q.g(screenshot, "screenshot");
        return new ReplayFrame(screenshot, j10, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReplayFrame)) {
            return false;
        }
        ReplayFrame replayFrame = (ReplayFrame) obj;
        return q.b(this.screenshot, replayFrame.screenshot) && this.timestamp == replayFrame.timestamp && q.b(this.screen, replayFrame.screen);
    }

    public final String getScreen() {
        return this.screen;
    }

    public final File getScreenshot() {
        return this.screenshot;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int iHashCode = ((this.screenshot.hashCode() * 31) + Long.hashCode(this.timestamp)) * 31;
        String str = this.screen;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ReplayFrame(screenshot=" + this.screenshot + ", timestamp=" + this.timestamp + ", screen=" + this.screen + ')';
    }

    public /* synthetic */ ReplayFrame(File file, long j10, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, j10, (i10 & 4) != 0 ? null : str);
    }
}
