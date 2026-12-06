package io.sentry.android.replay;

import Gb.j;
import Ob.h;
import Qb.g;
import Rb.C0867d;
import Rb.m;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.a.a.o.b.f;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import io.sentry.DateUtils;
import io.sentry.ISentryLifecycleToken;
import io.sentry.ReplayRecording;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.video.MuxerConfig;
import io.sentry.android.replay.video.SimpleVideoEncoder;
import io.sentry.protocol.SentryId;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.FileUtils;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.k;
import p293vb.w;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
public final class ReplayCache implements Closeable {
    public static final String ONGOING_SEGMENT = ".ongoing_segment";
    public static final String SEGMENT_KEY_BIT_RATE = "config.bit-rate";
    public static final String SEGMENT_KEY_FRAME_RATE = "config.frame-rate";
    public static final String SEGMENT_KEY_HEIGHT = "config.height";
    public static final String SEGMENT_KEY_ID = "segment.id";
    public static final String SEGMENT_KEY_REPLAY_ID = "replay.id";
    public static final String SEGMENT_KEY_REPLAY_RECORDING = "replay.recording";
    public static final String SEGMENT_KEY_REPLAY_SCREEN_AT_START = "replay.screen-at-start";
    public static final String SEGMENT_KEY_REPLAY_TYPE = "replay.type";
    public static final String SEGMENT_KEY_TIMESTAMP = "segment.timestamp";
    public static final String SEGMENT_KEY_WIDTH = "config.width";
    private SimpleVideoEncoder encoder;
    private final AutoClosableReentrantLock encoderLock;
    private final List<ReplayFrame> frames;
    private final AutoClosableReentrantLock framesLock;
    private final AtomicBoolean isClosed;
    private final AutoClosableReentrantLock lock;
    private final LinkedHashMap<String, String> ongoingSegment;
    private final Lazy ongoingSegmentFile$delegate;
    private final SentryOptions options;
    private final Lazy replayCacheDir$delegate;
    private final SentryId replayId;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean fromDisk$lambda$3(ReplayCache replayCache, File file, String str) throws Exception {
            q.d(str);
            if (m.w(str, ".jpg", false, 2, null)) {
                File file2 = new File(file, str);
                Long lN = m.n(j.q(file2));
                if (lN != null) {
                    ReplayCache.addFrame$default(replayCache, file2, lN.longValue(), null, 4, null);
                }
            }
            return false;
        }

        public static /* synthetic */ LastSegmentData fromDisk$sentry_android_replay_release$default(Companion companion, SentryOptions sentryOptions, SentryId sentryId, Function1 function1, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                function1 = null;
            }
            return companion.fromDisk$sentry_android_replay_release(sentryOptions, sentryId, function1);
        }

        /* JADX WARN: Code duplicated, block: B:90:0x0204  */
        public final LastSegmentData fromDisk$sentry_android_replay_release(SentryOptions options, SentryId replayId, Function1 function1) throws IOException {
            Date dateTime;
            SentryReplayEvent.ReplayType replayTypeValueOf;
            LastSegmentData lastSegmentData;
            final ReplayCache replayCache;
            List listK;
            String str = "";
            q.g(options, "options");
            q.g(replayId, "replayId");
            File fileMakeReplayCacheDir = makeReplayCacheDir(options, replayId);
            File file = new File(fileMakeReplayCacheDir, ReplayCache.ONGOING_SEGMENT);
            if (!file.exists()) {
                options.getLogger().log(SentryLevel.DEBUG, "No ongoing segment found for replay: %s", replayId);
                FileUtils.deleteRecursively(fileMakeReplayCacheDir);
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), C0867d.f6524b), 8192);
            try {
                Iterator it = Gb.q.c(bufferedReader).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    List listZ0 = m.z0((String) it.next(), new String[]{f.f17905b}, false, 2, 2, null);
                    p293vb.q qVarA = w.a((String) listZ0.get(0), (String) listZ0.get(1));
                    linkedHashMap.put(qVarA.c(), qVarA.d());
                }
                Gb.c.a(bufferedReader, null);
                String str2 = (String) linkedHashMap.get(ReplayCache.SEGMENT_KEY_HEIGHT);
                Integer numL = str2 != null ? m.l(str2) : null;
                String str3 = (String) linkedHashMap.get(ReplayCache.SEGMENT_KEY_WIDTH);
                Integer numL2 = str3 != null ? m.l(str3) : null;
                String str4 = (String) linkedHashMap.get(ReplayCache.SEGMENT_KEY_FRAME_RATE);
                Integer numL3 = str4 != null ? m.l(str4) : null;
                String str5 = (String) linkedHashMap.get(ReplayCache.SEGMENT_KEY_BIT_RATE);
                Integer numL4 = str5 != null ? m.l(str5) : null;
                String str6 = (String) linkedHashMap.get(ReplayCache.SEGMENT_KEY_ID);
                Integer numL5 = str6 != null ? m.l(str6) : null;
                try {
                    String str7 = (String) linkedHashMap.get(ReplayCache.SEGMENT_KEY_TIMESTAMP);
                    if (str7 == null) {
                        str7 = "";
                    }
                    dateTime = DateUtils.getDateTime(str7);
                } catch (Throwable unused) {
                    dateTime = null;
                }
                try {
                    String str8 = (String) linkedHashMap.get(ReplayCache.SEGMENT_KEY_REPLAY_TYPE);
                    if (str8 != null) {
                        str = str8;
                    }
                    replayTypeValueOf = SentryReplayEvent.ReplayType.valueOf(str);
                } catch (Throwable unused2) {
                    replayTypeValueOf = null;
                }
                if (numL == null || numL2 == null || numL3 == null || numL4 == null || numL5 == null) {
                    lastSegmentData = null;
                } else {
                    lastSegmentData = null;
                    if (numL5.intValue() != -1 && dateTime != null && replayTypeValueOf != null) {
                        ScreenshotRecorderConfig screenshotRecorderConfig = new ScreenshotRecorderConfig(numL2.intValue(), numL.intValue(), 1.0f, 1.0f, numL3.intValue(), numL4.intValue());
                        if (function1 == null || (replayCache = (ReplayCache) function1.invoke(replayId)) == null) {
                            replayCache = new ReplayCache(options, replayId);
                        }
                        File replayCacheDir$sentry_android_replay_release = replayCache.getReplayCacheDir$sentry_android_replay_release();
                        if (replayCacheDir$sentry_android_replay_release != null) {
                            replayCacheDir$sentry_android_replay_release.listFiles(new FilenameFilter() { // from class: io.sentry.android.replay.a
                                @Override // java.io.FilenameFilter
                                public final boolean accept(File file2, String str9) {
                                    return ReplayCache.Companion.fromDisk$lambda$3(replayCache, file2, str9);
                                }
                            });
                        }
                        if (replayCache.getFrames$sentry_android_replay_release().isEmpty()) {
                            options.getLogger().log(SentryLevel.DEBUG, "No frames found for replay: %s, deleting the replay", replayId);
                            FileUtils.deleteRecursively(fileMakeReplayCacheDir);
                            return null;
                        }
                        List<ReplayFrame> frames$sentry_android_replay_release = replayCache.getFrames$sentry_android_replay_release();
                        if (frames$sentry_android_replay_release.size() > 1) {
                            AbstractC2399p.x(frames$sentry_android_replay_release, new Comparator() { // from class: io.sentry.android.replay.ReplayCache$Companion$fromDisk$$inlined$sortBy$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t10, T t11) {
                                    return p345zb.a.a(Long.valueOf(((ReplayFrame) t10).getTimestamp()), Long.valueOf(((ReplayFrame) t11).getTimestamp()));
                                }
                            });
                        }
                        SentryReplayEvent.ReplayType replayType = SentryReplayEvent.ReplayType.SESSION;
                        int iIntValue = replayTypeValueOf == replayType ? numL5.intValue() : 0;
                        if (replayTypeValueOf != replayType) {
                            dateTime = DateUtils.getDateTime(((ReplayFrame) AbstractC2399p.c0(replayCache.getFrames$sentry_android_replay_release())).getTimestamp());
                            q.d(dateTime);
                        }
                        Date date = dateTime;
                        long timestamp = (((ReplayFrame) AbstractC2399p.m0(replayCache.getFrames$sentry_android_replay_release())).getTimestamp() - date.getTime()) + ((long) (1000 / numL3.intValue()));
                        String str9 = (String) linkedHashMap.get(ReplayCache.SEGMENT_KEY_REPLAY_RECORDING);
                        if (str9 != null) {
                            ReplayRecording replayRecording = (ReplayRecording) options.getSerializer().deserialize(new StringReader(str9), ReplayRecording.class);
                            if ((replayRecording != null ? replayRecording.getPayload() : null) != null) {
                                List<? extends RRWebEvent> payload = replayRecording.getPayload();
                                q.d(payload);
                                listK = new LinkedList(payload);
                            } else {
                                listK = null;
                            }
                            if (listK == null) {
                                listK = AbstractC2399p.k();
                            }
                        } else {
                            listK = AbstractC2399p.k();
                        }
                        return new LastSegmentData(screenshotRecorderConfig, replayCache, date, iIntValue, timestamp, replayTypeValueOf, (String) linkedHashMap.get(ReplayCache.SEGMENT_KEY_REPLAY_SCREEN_AT_START), AbstractC2399p.y0(listK, new Comparator() { // from class: io.sentry.android.replay.ReplayCache$Companion$fromDisk$$inlined$sortedBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t10, T t11) {
                                return p345zb.a.a(Long.valueOf(((RRWebEvent) t10).getTimestamp()), Long.valueOf(((RRWebEvent) t11).getTimestamp()));
                            }
                        }));
                    }
                }
                options.getLogger().log(SentryLevel.DEBUG, "Incorrect segment values found for replay: %s, deleting the replay", replayId);
                FileUtils.deleteRecursively(fileMakeReplayCacheDir);
                return lastSegmentData;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Gb.c.a(bufferedReader, th);
                    throw th2;
                }
            }
        }

        public final File makeReplayCacheDir(SentryOptions options, SentryId replayId) {
            q.g(options, "options");
            q.g(replayId, "replayId");
            String cacheDirPath = options.getCacheDirPath();
            if (cacheDirPath == null || cacheDirPath.length() == 0) {
                options.getLogger().log(SentryLevel.WARNING, "SentryOptions.cacheDirPath is not set, session replay is no-op", new Object[0]);
                return null;
            }
            String cacheDirPath2 = options.getCacheDirPath();
            q.d(cacheDirPath2);
            File file = new File(cacheDirPath2, "replay_" + replayId);
            file.mkdirs();
            return file;
        }

        private Companion() {
        }
    }

    public ReplayCache(SentryOptions options, SentryId replayId) {
        q.g(options, "options");
        q.g(replayId, "replayId");
        this.options = options;
        this.replayId = replayId;
        this.isClosed = new AtomicBoolean(false);
        this.encoderLock = new AutoClosableReentrantLock();
        this.lock = new AutoClosableReentrantLock();
        this.framesLock = new AutoClosableReentrantLock();
        this.replayCacheDir$delegate = k.a(new ReplayCache$replayCacheDir$2(this));
        this.frames = new ArrayList();
        this.ongoingSegment = new LinkedHashMap<>();
        this.ongoingSegmentFile$delegate = k.a(new ReplayCache$ongoingSegmentFile$2(this));
    }

    public static /* synthetic */ void addFrame$default(ReplayCache replayCache, File file, long j10, String str, int i10, Object obj) throws Exception {
        if ((i10 & 4) != 0) {
            str = null;
        }
        replayCache.addFrame(file, j10, str);
    }

    public static /* synthetic */ void addFrame$sentry_android_replay_release$default(ReplayCache replayCache, Bitmap bitmap, long j10, String str, int i10, Object obj) throws IOException {
        if ((i10 & 4) != 0) {
            str = null;
        }
        replayCache.addFrame$sentry_android_replay_release(bitmap, j10, str);
    }

    public static /* synthetic */ GeneratedVideo createVideoOf$default(ReplayCache replayCache, long j10, long j11, int i10, int i11, int i12, int i13, int i14, File file, int i15, Object obj) {
        int i16;
        File file2;
        if ((i15 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0) {
            File replayCacheDir$sentry_android_replay_release = replayCache.getReplayCacheDir$sentry_android_replay_release();
            StringBuilder sb2 = new StringBuilder();
            i16 = i10;
            sb2.append(i16);
            sb2.append(".mp4");
            file2 = new File(replayCacheDir$sentry_android_replay_release, sb2.toString());
        } else {
            i16 = i10;
            file2 = file;
        }
        return replayCache.createVideoOf(j10, j11, i16, i11, i12, i13, i14, file2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deleteFile(File file) {
        try {
            if (file.delete()) {
                return;
            }
            this.options.getLogger().log(SentryLevel.ERROR, "Failed to delete replay frame: %s", file.getAbsolutePath());
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, th, "Failed to delete replay frame: %s", file.getAbsolutePath());
        }
    }

    private final boolean encode(ReplayFrame replayFrame) {
        if (replayFrame == null) {
            return false;
        }
        try {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(replayFrame.getScreenshot().getAbsolutePath());
            ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.encoderLock.acquire();
            try {
                SimpleVideoEncoder simpleVideoEncoder = this.encoder;
                if (simpleVideoEncoder != null) {
                    q.d(bitmapDecodeFile);
                    simpleVideoEncoder.encode(bitmapDecodeFile);
                    H h10 = H.f36859a;
                }
                Hb.a.a(iSentryLifecycleTokenAcquire, null);
                bitmapDecodeFile.recycle();
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Hb.a.a(iSentryLifecycleTokenAcquire, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            this.options.getLogger().log(SentryLevel.WARNING, "Unable to decode bitmap and encode it into a video, skipping frame", th3);
            return false;
        }
    }

    public final void addFrame(File screenshot, long j10, String str) throws Exception {
        q.g(screenshot, "screenshot");
        ReplayFrame replayFrame = new ReplayFrame(screenshot, j10, str);
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.framesLock.acquire();
        try {
            this.frames.add(replayFrame);
            H h10 = H.f36859a;
            Hb.a.a(iSentryLifecycleTokenAcquire, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Hb.a.a(iSentryLifecycleTokenAcquire, th);
                throw th2;
            }
        }
    }

    public final void addFrame$sentry_android_replay_release(Bitmap bitmap, long j10, String str) throws IOException {
        q.g(bitmap, "bitmap");
        if (getReplayCacheDir$sentry_android_replay_release() == null || bitmap.isRecycled()) {
            return;
        }
        File replayCacheDir$sentry_android_replay_release = getReplayCacheDir$sentry_android_replay_release();
        if (replayCacheDir$sentry_android_replay_release != null) {
            replayCacheDir$sentry_android_replay_release.mkdirs();
        }
        File file = new File(getReplayCacheDir$sentry_android_replay_release(), j10 + ".jpg");
        file.createNewFile();
        synchronized (bitmap) {
            if (bitmap.isRecycled()) {
                return;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, this.options.getSessionReplay().getQuality().screenshotQuality, fileOutputStream);
                fileOutputStream.flush();
                H h10 = H.f36859a;
                Gb.c.a(fileOutputStream, null);
                addFrame(file, j10, str);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Gb.c.a(fileOutputStream, th);
                    throw th2;
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Exception {
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.encoderLock.acquire();
        try {
            SimpleVideoEncoder simpleVideoEncoder = this.encoder;
            if (simpleVideoEncoder != null) {
                simpleVideoEncoder.release();
            }
            this.encoder = null;
            H h10 = H.f36859a;
            Hb.a.a(iSentryLifecycleTokenAcquire, null);
            this.isClosed.set(true);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Hb.a.a(iSentryLifecycleTokenAcquire, th);
                throw th2;
            }
        }
    }

    public final GeneratedVideo createVideoOf(long j10, long j11, int i10, int i11, int i12, int i13, int i14, File videoFile) throws Exception {
        ISentryLifecycleToken iSentryLifecycleToken;
        int i15;
        q.g(videoFile, "videoFile");
        if (videoFile.exists() && videoFile.length() > 0) {
            videoFile.delete();
        }
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.framesLock.acquire();
        try {
            List<ReplayFrame> arrayList = this.frames.isEmpty() ? new ArrayList() : AbstractC2399p.H0(this.frames);
            Hb.a.a(iSentryLifecycleTokenAcquire, null);
            if (arrayList.isEmpty()) {
                this.options.getLogger().log(SentryLevel.DEBUG, "No captured frames, skipping generating a video segment", new Object[0]);
                return null;
            }
            ISentryLifecycleToken iSentryLifecycleTokenAcquire2 = this.encoderLock.acquire();
            try {
                iSentryLifecycleToken = iSentryLifecycleTokenAcquire2;
                try {
                    SimpleVideoEncoder simpleVideoEncoder = new SimpleVideoEncoder(this.options, new MuxerConfig(videoFile, i12, i11, i13, i14, null, 32, null), null, 4, null);
                    simpleVideoEncoder.start();
                    Hb.a.a(iSentryLifecycleToken, null);
                    this.encoder = simpleVideoEncoder;
                    long j12 = ((long) 1000) / ((long) i13);
                    Object objE0 = AbstractC2399p.e0(arrayList);
                    long j13 = j11 + j10;
                    h hVarP = Ob.k.p(Ob.k.r(j11, j13), j12);
                    long jE = hVarP.e();
                    long jF = hVarP.f();
                    long jG = hVarP.g();
                    if ((jG <= 0 || jE > jF) && (jG >= 0 || jF > jE)) {
                        i15 = 0;
                    } else {
                        long j14 = jE;
                        int i16 = 0;
                        while (true) {
                            for (ReplayFrame replayFrame : arrayList) {
                                long j15 = j14 + j12;
                                long timestamp = replayFrame.getTimestamp();
                                if (j14 <= timestamp && timestamp <= j15) {
                                    objE0 = replayFrame;
                                    break;
                                }
                                if (replayFrame.getTimestamp() > j15) {
                                    break;
                                }
                            }
                            if (encode((ReplayFrame) objE0)) {
                                i16++;
                            } else if (objE0 != null) {
                                deleteFile(((ReplayFrame) objE0).getScreenshot());
                                ISentryLifecycleToken iSentryLifecycleTokenAcquire3 = this.framesLock.acquire();
                                try {
                                    O.a(this.frames).remove(objE0);
                                    Hb.a.a(iSentryLifecycleTokenAcquire3, null);
                                    arrayList.remove(objE0);
                                    objE0 = null;
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        Hb.a.a(iSentryLifecycleTokenAcquire3, th);
                                        throw th2;
                                    }
                                }
                            }
                            if (j14 == jF) {
                                break;
                            }
                            j14 += jG;
                        }
                        i15 = i16;
                    }
                    if (i15 == 0) {
                        this.options.getLogger().log(SentryLevel.DEBUG, "Generated a video with no frames, not capturing a replay segment", new Object[0]);
                        deleteFile(videoFile);
                        return null;
                    }
                    ISentryLifecycleToken iSentryLifecycleTokenAcquire4 = this.encoderLock.acquire();
                    try {
                        SimpleVideoEncoder simpleVideoEncoder2 = this.encoder;
                        if (simpleVideoEncoder2 != null) {
                            simpleVideoEncoder2.release();
                        }
                        SimpleVideoEncoder simpleVideoEncoder3 = this.encoder;
                        long duration = simpleVideoEncoder3 != null ? simpleVideoEncoder3.getDuration() : 0L;
                        this.encoder = null;
                        H h10 = H.f36859a;
                        Hb.a.a(iSentryLifecycleTokenAcquire4, null);
                        rotate$sentry_android_replay_release(j13);
                        return new GeneratedVideo(videoFile, i15, duration);
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            Hb.a.a(iSentryLifecycleTokenAcquire4, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    Throwable th6 = th;
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        Hb.a.a(iSentryLifecycleToken, th6);
                        throw th7;
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                iSentryLifecycleToken = iSentryLifecycleTokenAcquire2;
            }
        } catch (Throwable th9) {
            try {
                throw th9;
            } catch (Throwable th10) {
                Hb.a.a(iSentryLifecycleTokenAcquire, th9);
                throw th10;
            }
        }
    }

    public final Long firstFrameTimestamp$sentry_android_replay_release() throws Exception {
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.framesLock.acquire();
        try {
            ReplayFrame replayFrame = (ReplayFrame) AbstractC2399p.e0(this.frames);
            Long lValueOf = replayFrame != null ? Long.valueOf(replayFrame.getTimestamp()) : null;
            Hb.a.a(iSentryLifecycleTokenAcquire, null);
            return lValueOf;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Hb.a.a(iSentryLifecycleTokenAcquire, th);
                throw th2;
            }
        }
    }

    public final List<ReplayFrame> getFrames$sentry_android_replay_release() {
        return this.frames;
    }

    public final File getOngoingSegmentFile$sentry_android_replay_release() {
        return (File) this.ongoingSegmentFile$delegate.getValue();
    }

    public final File getReplayCacheDir$sentry_android_replay_release() {
        return (File) this.replayCacheDir$delegate.getValue();
    }

    public final void persistSegmentValues$sentry_android_replay_release(String key, String str) throws Exception {
        File ongoingSegmentFile$sentry_android_replay_release;
        File ongoingSegmentFile$sentry_android_replay_release2;
        q.g(key, "key");
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.lock.acquire();
        try {
            if (this.isClosed.get()) {
                Hb.a.a(iSentryLifecycleTokenAcquire, null);
                return;
            }
            File ongoingSegmentFile$sentry_android_replay_release3 = getOngoingSegmentFile$sentry_android_replay_release();
            if ((ongoingSegmentFile$sentry_android_replay_release3 == null || !ongoingSegmentFile$sentry_android_replay_release3.exists()) && (ongoingSegmentFile$sentry_android_replay_release = getOngoingSegmentFile$sentry_android_replay_release()) != null) {
                ongoingSegmentFile$sentry_android_replay_release.createNewFile();
            }
            if (this.ongoingSegment.isEmpty() && (ongoingSegmentFile$sentry_android_replay_release2 = getOngoingSegmentFile$sentry_android_replay_release()) != null) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(ongoingSegmentFile$sentry_android_replay_release2), C0867d.f6524b), 8192);
                try {
                    g gVarC = Gb.q.c(bufferedReader);
                    LinkedHashMap<String, String> linkedHashMap = this.ongoingSegment;
                    Iterator it = gVarC.iterator();
                    while (it.hasNext()) {
                        List listZ0 = m.z0((String) it.next(), new String[]{f.f17905b}, false, 2, 2, null);
                        p293vb.q qVarA = w.a((String) listZ0.get(0), (String) listZ0.get(1));
                        linkedHashMap.put((String) qVarA.c(), (String) qVarA.d());
                    }
                    Gb.c.a(bufferedReader, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Gb.c.a(bufferedReader, th);
                        throw th2;
                    }
                }
            }
            if (str == null) {
                this.ongoingSegment.remove(key);
            } else {
                this.ongoingSegment.put(key, str);
            }
            File ongoingSegmentFile$sentry_android_replay_release4 = getOngoingSegmentFile$sentry_android_replay_release();
            if (ongoingSegmentFile$sentry_android_replay_release4 != null) {
                Set<Map.Entry<String, String>> setEntrySet = this.ongoingSegment.entrySet();
                q.f(setEntrySet, "<get-entries>(...)");
                j.i(ongoingSegmentFile$sentry_android_replay_release4, AbstractC2399p.k0(setEntrySet, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, null, null, 0, null, ReplayCache$persistSegmentValues$1$2.INSTANCE, 30, null), null, 2, null);
                H h10 = H.f36859a;
            }
            Hb.a.a(iSentryLifecycleTokenAcquire, null);
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                Hb.a.a(iSentryLifecycleTokenAcquire, th3);
                throw th4;
            }
        }
    }

    public final String rotate$sentry_android_replay_release(long j10) throws Exception {
        J j11 = new J();
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.framesLock.acquire();
        try {
            AbstractC2399p.E(this.frames, new ReplayCache$rotate$1$1(j10, this, j11));
            Hb.a.a(iSentryLifecycleTokenAcquire, null);
            return (String) j11.f30994a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Hb.a.a(iSentryLifecycleTokenAcquire, th);
                throw th2;
            }
        }
    }
}
