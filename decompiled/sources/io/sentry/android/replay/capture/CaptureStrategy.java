package io.sentry.android.replay.capture;

import android.graphics.Bitmap;
import android.view.MotionEvent;
import androidx.compose.runtime.internal.StabilityInferred;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import io.sentry.Breadcrumb;
import io.sentry.DateUtils;
import io.sentry.Hint;
import io.sentry.IScope;
import io.sentry.IScopes;
import io.sentry.ReplayRecording;
import io.sentry.ScopeCallback;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.GeneratedVideo;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.protocol.SentryId;
import io.sentry.rrweb.RRWebBreadcrumbEvent;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebMetaEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.q;
import p293vb.H;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public interface CaptureStrategy {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final long MAX_SEGMENT_DURATION = 300000;
        private static final long NETWORK_BREADCRUMB_START_OFFSET = 5000;

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:14:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:35:0x0124  */
        private final ReplaySegment buildReplay(SentryOptions sentryOptions, File file, SentryId sentryId, Date date, int i10, int i11, int i12, int i13, int i14, long j10, SentryReplayEvent.ReplayType replayType, String str, List<Breadcrumb> list, Deque<RRWebEvent> deque) {
            boolean z10;
            RRWebEvent rRWebEventConvert;
            Object obj;
            Date dateTime = DateUtils.getDateTime(date.getTime() + j10);
            q.f(dateTime, "getDateTime(...)");
            SentryReplayEvent sentryReplayEvent = new SentryReplayEvent();
            sentryReplayEvent.setEventId(sentryId);
            sentryReplayEvent.setReplayId(sentryId);
            sentryReplayEvent.setSegmentId(i10);
            sentryReplayEvent.setTimestamp(dateTime);
            sentryReplayEvent.setReplayStartTimestamp(date);
            sentryReplayEvent.setReplayType(replayType);
            sentryReplayEvent.setVideoFile(file);
            ArrayList arrayList = new ArrayList();
            RRWebMetaEvent rRWebMetaEvent = new RRWebMetaEvent();
            rRWebMetaEvent.setTimestamp(date.getTime());
            rRWebMetaEvent.setHeight(i11);
            rRWebMetaEvent.setWidth(i12);
            arrayList.add(rRWebMetaEvent);
            RRWebVideoEvent rRWebVideoEvent = new RRWebVideoEvent();
            rRWebVideoEvent.setTimestamp(date.getTime());
            rRWebVideoEvent.setSegmentId(i10);
            rRWebVideoEvent.setDurationMs(j10);
            rRWebVideoEvent.setFrameCount(i13);
            rRWebVideoEvent.setSize(file.length());
            rRWebVideoEvent.setFrameRate(i14);
            rRWebVideoEvent.setHeight(i11);
            rRWebVideoEvent.setWidth(i12);
            rRWebVideoEvent.setLeft(0);
            rRWebVideoEvent.setTop(0);
            arrayList.add(rRWebVideoEvent);
            LinkedList linkedList = new LinkedList();
            Breadcrumb breadcrumb = null;
            for (Breadcrumb breadcrumb2 : list) {
                if (breadcrumb != null) {
                    Companion companion = $$INSTANCE;
                    z10 = companion.isNetworkAvailable(breadcrumb) && companion.isNetworkConnectivity(breadcrumb2) && breadcrumb2.getTimestamp().getTime() + 5000 >= date.getTime();
                }
                if ((breadcrumb2.getTimestamp().getTime() >= date.getTime() || z10) && breadcrumb2.getTimestamp().getTime() < dateTime.getTime() && (rRWebEventConvert = sentryOptions.getReplayController().getBreadcrumbConverter().convert(breadcrumb2)) != null) {
                    arrayList.add(rRWebEventConvert);
                    RRWebBreadcrumbEvent rRWebBreadcrumbEvent = rRWebEventConvert instanceof RRWebBreadcrumbEvent ? (RRWebBreadcrumbEvent) rRWebEventConvert : null;
                    if (q.b(rRWebBreadcrumbEvent != null ? rRWebBreadcrumbEvent.getCategory() : null, "navigation")) {
                        RRWebBreadcrumbEvent rRWebBreadcrumbEvent2 = (RRWebBreadcrumbEvent) rRWebEventConvert;
                        Map<String, Object> data = rRWebBreadcrumbEvent2.getData();
                        if (data != null) {
                            q.d(data);
                            obj = data.get("to");
                            if (obj == null) {
                                obj = null;
                            }
                        } else {
                            obj = null;
                        }
                        if (obj instanceof String) {
                            Map<String, Object> data2 = rRWebBreadcrumbEvent2.getData();
                            q.d(data2);
                            Object obj2 = data2.get("to");
                            q.e(obj2, "null cannot be cast to non-null type kotlin.String");
                            linkedList.add((String) obj2);
                        }
                    }
                }
                breadcrumb = breadcrumb2;
            }
            if (str != null && !q.b(AbstractC2399p.e0(linkedList), str)) {
                linkedList.addFirst(str);
            }
            rotateEvents$sentry_android_replay_release(deque, dateTime.getTime(), new CaptureStrategy$Companion$buildReplay$4(date, arrayList));
            if (i10 == 0) {
                arrayList.add(new RRWebOptionsEvent(sentryOptions));
            }
            ReplayRecording replayRecording = new ReplayRecording();
            replayRecording.setSegmentId(Integer.valueOf(i10));
            replayRecording.setPayload(AbstractC2399p.y0(arrayList, new Comparator() { // from class: io.sentry.android.replay.capture.CaptureStrategy$Companion$buildReplay$lambda$8$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return p345zb.a.a(Long.valueOf(((RRWebEvent) t10).getTimestamp()), Long.valueOf(((RRWebEvent) t11).getTimestamp()));
                }
            }));
            sentryReplayEvent.setUrls(linkedList);
            return new ReplaySegment.Created(sentryReplayEvent, replayRecording);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void createSegment$lambda$1(J j10, IScope scope) {
            q.g(scope, "scope");
            j10.f30994a = new ArrayList(scope.getBreadcrumbs());
        }

        private final boolean isNetworkAvailable(Breadcrumb breadcrumb) {
            if (breadcrumb == null || !q.b(breadcrumb.getCategory(), "network.event")) {
                return false;
            }
            Map<String, Object> data = breadcrumb.getData();
            q.f(data, "getData(...)");
            Object obj = data.get("action");
            if (obj == null) {
                obj = null;
            }
            return q.b(obj, "NETWORK_AVAILABLE");
        }

        private final boolean isNetworkConnectivity(Breadcrumb breadcrumb) {
            return q.b(breadcrumb.getCategory(), "network.event") && breadcrumb.getData().containsKey("network_type");
        }

        public static /* synthetic */ void rotateEvents$sentry_android_replay_release$default(Companion companion, Deque deque, long j10, Function1 function1, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                function1 = null;
            }
            companion.rotateEvents$sentry_android_replay_release(deque, j10, function1);
        }

        public final ReplaySegment createSegment(IScopes iScopes, SentryOptions options, long j10, Date currentSegmentTimestamp, SentryId replayId, int i10, int i11, int i12, SentryReplayEvent.ReplayType replayType, ReplayCache replayCache, int i13, int i14, String str, List<Breadcrumb> list, Deque<RRWebEvent> events) {
            GeneratedVideo generatedVideoCreateVideoOf$default;
            List<Breadcrumb> list2;
            q.g(options, "options");
            q.g(currentSegmentTimestamp, "currentSegmentTimestamp");
            q.g(replayId, "replayId");
            q.g(replayType, "replayType");
            q.g(events, "events");
            if (replayCache == null || (generatedVideoCreateVideoOf$default = ReplayCache.createVideoOf$default(replayCache, Math.min(j10, MAX_SEGMENT_DURATION), currentSegmentTimestamp.getTime(), i10, i11, i12, i13, i14, null, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH, null)) == null) {
                return ReplaySegment.Failed.INSTANCE;
            }
            File fileComponent1 = generatedVideoCreateVideoOf$default.component1();
            int iComponent2 = generatedVideoCreateVideoOf$default.component2();
            long jComponent3 = generatedVideoCreateVideoOf$default.component3();
            if (list == null) {
                final J j11 = new J();
                j11.f30994a = AbstractC2399p.k();
                if (iScopes != null) {
                    iScopes.configureScope(new ScopeCallback() { // from class: io.sentry.android.replay.capture.e
                        @Override // io.sentry.ScopeCallback
                        public final void run(IScope iScope) {
                            CaptureStrategy.Companion.createSegment$lambda$1(j11, iScope);
                        }
                    });
                }
                list2 = (List) j11.f30994a;
            } else {
                list2 = list;
            }
            return buildReplay(options, fileComponent1, replayId, currentSegmentTimestamp, i10, i11, i12, iComponent2, i13, jComponent3, replayType, str, list2, events);
        }

        public final void rotateEvents$sentry_android_replay_release(Deque<RRWebEvent> events, long j10, Function1 function1) {
            q.g(events, "events");
            Iterator<RRWebEvent> it = events.iterator();
            q.f(it, "iterator(...)");
            while (it.hasNext()) {
                RRWebEvent next = it.next();
                if (next.getTimestamp() < j10) {
                    if (function1 != null) {
                        q.d(next);
                        function1.invoke(next);
                    }
                    it.remove();
                }
            }
        }
    }

    public static final class DefaultImpls {
        public static void onScreenChanged(CaptureStrategy captureStrategy, String str) {
        }

        public static /* synthetic */ void onScreenshotRecorded$default(CaptureStrategy captureStrategy, Bitmap bitmap, Function2 function2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onScreenshotRecorded");
            }
            if ((i10 & 1) != 0) {
                bitmap = null;
            }
            captureStrategy.onScreenshotRecorded(bitmap, function2);
        }

        public static /* synthetic */ void start$default(CaptureStrategy captureStrategy, int i10, SentryId sentryId, SentryReplayEvent.ReplayType replayType, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
            }
            if ((i11 & 1) != 0) {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                sentryId = new SentryId();
            }
            if ((i11 & 4) != 0) {
                replayType = null;
            }
            captureStrategy.start(i10, sentryId, replayType);
        }
    }

    @StabilityInferred(parameters = 1)
    public static abstract class ReplaySegment {
        public static final int $stable = 0;

        @StabilityInferred(parameters = 0)
        public static final class Created extends ReplaySegment {
            public static final int $stable = 8;
            private final ReplayRecording recording;
            private final SentryReplayEvent replay;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Created(SentryReplayEvent replay, ReplayRecording recording) {
                super(null);
                q.g(replay, "replay");
                q.g(recording, "recording");
                this.replay = replay;
                this.recording = recording;
            }

            public static /* synthetic */ void capture$default(Created created, IScopes iScopes, Hint hint, int i10, Object obj) {
                if ((i10 & 2) != 0) {
                    hint = new Hint();
                }
                created.capture(iScopes, hint);
            }

            public static /* synthetic */ Created copy$default(Created created, SentryReplayEvent sentryReplayEvent, ReplayRecording replayRecording, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    sentryReplayEvent = created.replay;
                }
                if ((i10 & 2) != 0) {
                    replayRecording = created.recording;
                }
                return created.copy(sentryReplayEvent, replayRecording);
            }

            public final void capture(IScopes iScopes, Hint hint) {
                q.g(hint, "hint");
                if (iScopes != null) {
                    SentryReplayEvent sentryReplayEvent = this.replay;
                    hint.setReplayRecording(this.recording);
                    H h10 = H.f36859a;
                    iScopes.captureReplay(sentryReplayEvent, hint);
                }
            }

            public final SentryReplayEvent component1() {
                return this.replay;
            }

            public final ReplayRecording component2() {
                return this.recording;
            }

            public final Created copy(SentryReplayEvent replay, ReplayRecording recording) {
                q.g(replay, "replay");
                q.g(recording, "recording");
                return new Created(replay, recording);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Created)) {
                    return false;
                }
                Created created = (Created) obj;
                return q.b(this.replay, created.replay) && q.b(this.recording, created.recording);
            }

            public final ReplayRecording getRecording() {
                return this.recording;
            }

            public final SentryReplayEvent getReplay() {
                return this.replay;
            }

            public int hashCode() {
                return (this.replay.hashCode() * 31) + this.recording.hashCode();
            }

            public final void setSegmentId(int i10) {
                this.replay.setSegmentId(i10);
                List<? extends RRWebEvent> payload = this.recording.getPayload();
                if (payload != null) {
                    for (RRWebEvent rRWebEvent : payload) {
                        if (rRWebEvent instanceof RRWebVideoEvent) {
                            ((RRWebVideoEvent) rRWebEvent).setSegmentId(i10);
                        }
                    }
                }
            }

            public String toString() {
                return "Created(replay=" + this.replay + ", recording=" + this.recording + ')';
            }
        }

        @StabilityInferred(parameters = 1)
        public static final class Failed extends ReplaySegment {
            public static final int $stable = 0;
            public static final Failed INSTANCE = new Failed();

            private Failed() {
                super(null);
            }
        }

        public /* synthetic */ ReplaySegment(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ReplaySegment() {
        }
    }

    void captureReplay(boolean z10, Function1 function1);

    CaptureStrategy convert();

    SentryId getCurrentReplayId();

    int getCurrentSegment();

    File getReplayCacheDir();

    SentryReplayEvent.ReplayType getReplayType();

    Date getSegmentTimestamp();

    void onConfigurationChanged(ScreenshotRecorderConfig screenshotRecorderConfig);

    void onScreenChanged(String str);

    void onScreenshotRecorded(Bitmap bitmap, Function2 function2);

    void onTouchEvent(MotionEvent motionEvent);

    void pause();

    void resume();

    void setCurrentReplayId(SentryId sentryId);

    void setCurrentSegment(int i10);

    void setReplayType(SentryReplayEvent.ReplayType replayType);

    void setSegmentTimestamp(Date date);

    void start(int i10, SentryId sentryId, SentryReplayEvent.ReplayType replayType);

    void stop();
}
