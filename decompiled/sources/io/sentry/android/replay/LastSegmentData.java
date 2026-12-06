package io.sentry.android.replay;

import androidx.compose.runtime.internal.StabilityInferred;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import io.sentry.SentryReplayEvent;
import io.sentry.rrweb.RRWebEvent;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
public final class LastSegmentData {
    public static final int $stable = 8;
    private final ReplayCache cache;
    private final long duration;
    private final List<RRWebEvent> events;
    private final int id;
    private final ScreenshotRecorderConfig recorderConfig;
    private final SentryReplayEvent.ReplayType replayType;
    private final String screenAtStart;
    private final Date timestamp;

    /* JADX WARN: Multi-variable type inference failed */
    public LastSegmentData(ScreenshotRecorderConfig recorderConfig, ReplayCache cache, Date timestamp, int i10, long j10, SentryReplayEvent.ReplayType replayType, String str, List<? extends RRWebEvent> events) {
        q.g(recorderConfig, "recorderConfig");
        q.g(cache, "cache");
        q.g(timestamp, "timestamp");
        q.g(replayType, "replayType");
        q.g(events, "events");
        this.recorderConfig = recorderConfig;
        this.cache = cache;
        this.timestamp = timestamp;
        this.id = i10;
        this.duration = j10;
        this.replayType = replayType;
        this.screenAtStart = str;
        this.events = events;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LastSegmentData copy$default(LastSegmentData lastSegmentData, ScreenshotRecorderConfig screenshotRecorderConfig, ReplayCache replayCache, Date date, int i10, long j10, SentryReplayEvent.ReplayType replayType, String str, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            screenshotRecorderConfig = lastSegmentData.recorderConfig;
        }
        if ((i11 & 2) != 0) {
            replayCache = lastSegmentData.cache;
        }
        if ((i11 & 4) != 0) {
            date = lastSegmentData.timestamp;
        }
        if ((i11 & 8) != 0) {
            i10 = lastSegmentData.id;
        }
        if ((i11 & 16) != 0) {
            j10 = lastSegmentData.duration;
        }
        if ((i11 & 32) != 0) {
            replayType = lastSegmentData.replayType;
        }
        if ((i11 & 64) != 0) {
            str = lastSegmentData.screenAtStart;
        }
        if ((i11 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0) {
            list = lastSegmentData.events;
        }
        List list2 = list;
        SentryReplayEvent.ReplayType replayType2 = replayType;
        long j11 = j10;
        Date date2 = date;
        int i12 = i10;
        return lastSegmentData.copy(screenshotRecorderConfig, replayCache, date2, i12, j11, replayType2, str, list2);
    }

    public final ScreenshotRecorderConfig component1() {
        return this.recorderConfig;
    }

    public final ReplayCache component2() {
        return this.cache;
    }

    public final Date component3() {
        return this.timestamp;
    }

    public final int component4() {
        return this.id;
    }

    public final long component5() {
        return this.duration;
    }

    public final SentryReplayEvent.ReplayType component6() {
        return this.replayType;
    }

    public final String component7() {
        return this.screenAtStart;
    }

    public final List<RRWebEvent> component8() {
        return this.events;
    }

    public final LastSegmentData copy(ScreenshotRecorderConfig recorderConfig, ReplayCache cache, Date timestamp, int i10, long j10, SentryReplayEvent.ReplayType replayType, String str, List<? extends RRWebEvent> events) {
        q.g(recorderConfig, "recorderConfig");
        q.g(cache, "cache");
        q.g(timestamp, "timestamp");
        q.g(replayType, "replayType");
        q.g(events, "events");
        return new LastSegmentData(recorderConfig, cache, timestamp, i10, j10, replayType, str, events);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LastSegmentData)) {
            return false;
        }
        LastSegmentData lastSegmentData = (LastSegmentData) obj;
        return q.b(this.recorderConfig, lastSegmentData.recorderConfig) && q.b(this.cache, lastSegmentData.cache) && q.b(this.timestamp, lastSegmentData.timestamp) && this.id == lastSegmentData.id && this.duration == lastSegmentData.duration && this.replayType == lastSegmentData.replayType && q.b(this.screenAtStart, lastSegmentData.screenAtStart) && q.b(this.events, lastSegmentData.events);
    }

    public final ReplayCache getCache() {
        return this.cache;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final List<RRWebEvent> getEvents() {
        return this.events;
    }

    public final int getId() {
        return this.id;
    }

    public final ScreenshotRecorderConfig getRecorderConfig() {
        return this.recorderConfig;
    }

    public final SentryReplayEvent.ReplayType getReplayType() {
        return this.replayType;
    }

    public final String getScreenAtStart() {
        return this.screenAtStart;
    }

    public final Date getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.recorderConfig.hashCode() * 31) + this.cache.hashCode()) * 31) + this.timestamp.hashCode()) * 31) + Integer.hashCode(this.id)) * 31) + Long.hashCode(this.duration)) * 31) + this.replayType.hashCode()) * 31;
        String str = this.screenAtStart;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.events.hashCode();
    }

    public String toString() {
        return "LastSegmentData(recorderConfig=" + this.recorderConfig + ", cache=" + this.cache + ", timestamp=" + this.timestamp + ", id=" + this.id + ", duration=" + this.duration + ", replayType=" + this.replayType + ", screenAtStart=" + this.screenAtStart + ", events=" + this.events + ')';
    }
}
