package io.sentry.react;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.facebook.react.bridge.Promise;
import io.sentry.SentryDateProvider;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class RNSentryTimeToDisplay {
    public static final int ENTRIES_MAX_SIZE = 50;
    private static final Map<String, Double> screenIdToRenderDuration = new LinkedHashMap<String, Double>(51, 0.75f, true) { // from class: io.sentry.react.RNSentryTimeToDisplay.1
        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<String, Double> entry) {
            return size() > 50;
        }
    };
    private static String activeSpanId = null;

    private RNSentryTimeToDisplay() {
    }

    public static /* synthetic */ void a(final SentryDateProvider sentryDateProvider, final Promise promise) {
        try {
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: io.sentry.react.A
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j10) {
                    promise.resolve(Double.valueOf(sentryDateProvider.now().nanoTimestamp() / 1.0E9d));
                }
            });
        } catch (Exception e10) {
            promise.reject("Failed to receive the instance of Choreographer", e10);
        }
    }

    public static void getTimeToDisplay(final Promise promise, final SentryDateProvider sentryDateProvider) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null) {
            promise.reject("GetTimeToDisplay is not able to measure the time to display: Main looper not available.");
        } else {
            new Handler(mainLooper).post(new Runnable() { // from class: io.sentry.react.B
                @Override // java.lang.Runnable
                public final void run() {
                    RNSentryTimeToDisplay.a(sentryDateProvider, promise);
                }
            });
        }
    }

    public static Double popTimeToDisplayFor(String str) {
        return screenIdToRenderDuration.remove(str);
    }

    public static void putTimeToDisplayFor(String str, Double d10) {
        screenIdToRenderDuration.put(str, d10);
    }

    public static void putTimeToInitialDisplayForActiveSpan(Double d10) {
        if (activeSpanId != null) {
            putTimeToDisplayFor("ttid-navigation-" + activeSpanId, d10);
        }
    }

    public static void setActiveSpanId(String str) {
        activeSpanId = str;
    }
}
