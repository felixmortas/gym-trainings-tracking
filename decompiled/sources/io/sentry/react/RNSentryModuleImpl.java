package io.sentry.react;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import androidx.fragment.app.AbstractActivityC1191u;
import androidx.fragment.app.I;
import app.notifee.core.event.LogEvent;
import com.facebook.hermes.instrumentation.HermesSamplingProfiler;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.uimanager.ReactStage;
import com.revenuecat.purchases.react.RNPurchasesModule;
import io.sentry.ILogger;
import io.sentry.IScope;
import io.sentry.ISentryExecutorService;
import io.sentry.ProfilingTraceData;
import io.sentry.ScopeCallback;
import io.sentry.ScopesAdapter;
import io.sentry.Sentry;
import io.sentry.SentryAttributes;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryDateProvider;
import io.sentry.SentryExecutorService;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.android.core.AndroidProfiler;
import io.sentry.android.core.BuildInfoProvider;
import io.sentry.android.core.InternalSentrySdk;
import io.sentry.android.core.SentryAndroidDateProvider;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.SentryShakeDetector;
import io.sentry.android.core.ViewHierarchyEventProcessor;
import io.sentry.android.core.internal.debugmeta.AssetsDebugMetaLoader;
import io.sentry.android.core.internal.util.ScreenshotUtils;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.android.core.performance.AppStartMetrics;
import io.sentry.protocol.Device;
import io.sentry.protocol.Geo;
import io.sentry.protocol.OperatingSystem;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import io.sentry.protocol.ViewHierarchy;
import io.sentry.util.DebugMetaPropertiesApplier;
import io.sentry.util.FileUtils;
import io.sentry.util.JsonSerializationUtils;
import io.sentry.util.LazyEvaluator;
import io.sentry.util.LoadClass;
import io.sentry.vendor.Base64;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class RNSentryModuleImpl {
    private static final int FROZEN_FRAME_THRESHOLD = 700;
    public static final String NAME = "RNSentry";
    private static final String ON_SHAKE_EVENT = "rn_sentry_on_shake";
    private static final int SCREENSHOT_TIMEOUT_SECONDS = 2;
    private static final int SLOW_FRAME_THRESHOLD = 16;
    private static final Charset UTF_8;
    private static final BuildInfoProvider buildInfo;
    static long lastStartTimestampMs = 0;
    private static final ILogger logger;
    private static final String modulesPath = "modules.json";
    private static final RNSentryLogger rnLogger;
    private boolean androidXAvailable;
    private final PackageInfo packageInfo;
    private final ReactApplicationContext reactApplicationContext;
    private SentryShakeDetector shakeDetector;
    private FrameMetricsAggregator frameMetricsAggregator = null;
    private final RNSentryFrameDelayCollector frameDelayCollector = new RNSentryFrameDelayCollector();
    private int profilingTracesHz = ReactStage.ON_ATTACH_TO_INSTANCE;
    private final AtomicReference<AndroidProfiler> androidProfiler = new AtomicReference<>();
    private final AtomicBoolean isProfiling = new AtomicBoolean(false);
    private boolean isProguardDebugMetaLoaded = false;
    private String proguardUuid = null;
    private String cacheDirPath = null;
    private ISentryExecutorService executorService = null;
    private long maxTraceFileSize = 5242880;
    private final Runnable emitNewFrameEvent = createEmitNewFrameEvent();
    private final SentryDateProvider dateProvider = new SentryAndroidDateProvider();
    private final LoadClass loadClass = new LoadClass();

    static {
        RNSentryLogger rNSentryLogger = new RNSentryLogger();
        rnLogger = rNSentryLogger;
        logger = rNSentryLogger;
        buildInfo = new BuildInfoProvider(rNSentryLogger);
        UTF_8 = Charset.forName("UTF-8");
        lastStartTimestampMs = -1L;
    }

    public RNSentryModuleImpl(ReactApplicationContext reactApplicationContext) {
        this.packageInfo = getPackageInfo(reactApplicationContext);
        this.reactApplicationContext = reactApplicationContext;
    }

    public static /* synthetic */ void a(ReadableMap readableMap, IScope iScope) {
        iScope.addBreadcrumb(RNSentryBreadcrumb.fromMap(readableMap));
        String currentScreenFrom = RNSentryBreadcrumb.getCurrentScreenFrom(readableMap);
        if (currentScreenFrom != null) {
            iScope.setScreen(currentScreenFrom);
        }
    }

    private boolean checkAndroidXAvailability() {
        return true;
    }

    private Runnable createEmitNewFrameEvent() {
        return new Runnable() { // from class: io.sentry.react.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f30253a.lambda$createEmitNewFrameEvent$0();
            }
        };
    }

    public static /* synthetic */ void g(ReadableMap readableMap, String str, IScope iScope) {
        if (readableMap == null) {
            iScope.removeContexts(str);
        } else {
            iScope.setContexts(str, readableMap.toHashMap());
        }
    }

    private Activity getCurrentActivity() {
        return this.reactApplicationContext.getCurrentActivity();
    }

    private static PackageInfo getPackageInfo(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            logger.log(SentryLevel.WARNING, "Error getting package info.", new Object[0]);
            return null;
        }
    }

    private String getProfilingTracesDirPath() {
        if (this.cacheDirPath == null) {
            this.cacheDirPath = new File(getReactApplicationContext().getCacheDir(), "sentry/react").getAbsolutePath();
        }
        File file = new File(this.cacheDirPath, "profiling_trace");
        file.mkdirs();
        return file.getAbsolutePath();
    }

    private String getProguardUuid() {
        if (this.isProguardDebugMetaLoaded) {
            return this.proguardUuid;
        }
        this.isProguardDebugMetaLoaded = true;
        List<Properties> listLoadDebugMeta = new AssetsDebugMetaLoader(getReactApplicationContext(), logger).loadDebugMeta();
        if (listLoadDebugMeta == null) {
            return null;
        }
        Iterator<Properties> it = listLoadDebugMeta.iterator();
        while (it.hasNext()) {
            String proguardUuid = DebugMetaPropertiesApplier.getProguardUuid(it.next());
            this.proguardUuid = proguardUuid;
            if (proguardUuid != null) {
                logger.log(SentryLevel.INFO, "Proguard uuid found: " + this.proguardUuid, new Object[0]);
                return this.proguardUuid;
            }
        }
        logger.log(SentryLevel.WARNING, "No proguard uuid found in debug meta properties file!", new Object[0]);
        return null;
    }

    private ReactApplicationContext getReactApplicationContext() {
        return this.reactApplicationContext;
    }

    public static String getURLFromDSN(String str) {
        if (str == null) {
            return null;
        }
        try {
            URI uri = new URI(str);
            return uri.getScheme() + "://" + uri.getHost();
        } catch (URISyntaxException unused) {
            return null;
        }
    }

    private void initFragmentInitialFrameTracking() {
        I supportFragmentManager;
        RNSentryReactFragmentLifecycleTracer rNSentryReactFragmentLifecycleTracer = new RNSentryReactFragmentLifecycleTracer(buildInfo, this.emitNewFrameEvent, logger);
        AbstractActivityC1191u abstractActivityC1191u = (AbstractActivityC1191u) getCurrentActivity();
        if (abstractActivityC1191u == null || (supportFragmentManager = abstractActivityC1191u.getSupportFragmentManager()) == null) {
            return;
        }
        supportFragmentManager.j1(rNSentryReactFragmentLifecycleTracer, true);
    }

    private void initializeAndroidProfiler() {
        if (this.executorService == null) {
            this.executorService = new SentryExecutorService();
        }
        String profilingTracesDirPath = getProfilingTracesDirPath();
        AtomicReference<AndroidProfiler> atomicReference = this.androidProfiler;
        int micros = ((int) TimeUnit.SECONDS.toMicros(1L)) / this.profilingTracesHz;
        ReactApplicationContext reactApplicationContext = this.reactApplicationContext;
        ILogger iLogger = logger;
        atomicReference.set(new AndroidProfiler(profilingTracesDirPath, micros, new SentryFrameMetricsCollector(reactApplicationContext, iLogger, buildInfo), new LazyEvaluator.Evaluator() { // from class: io.sentry.react.f
            @Override // io.sentry.util.LazyEvaluator.Evaluator
            public final Object evaluate() {
                return this.f30257a.lambda$initializeAndroidProfiler$13();
            }
        }, iLogger));
    }

    static boolean isAllowedContentAuthority(String str, Context context) {
        String packageName;
        if (str == null) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        if ("media".equals(lowerCase)) {
            return true;
        }
        if (context != null && (packageName = context.getPackageName()) != null) {
            if (lowerCase.equals(packageName.toLowerCase(locale) + ".fileprovider")) {
                return true;
            }
        }
        return false;
    }

    static boolean isAllowedUri(Uri uri, Context context) {
        String scheme = uri.getScheme();
        if (scheme == null) {
            return false;
        }
        String lowerCase = scheme.toLowerCase(Locale.ROOT);
        if ("content".equals(lowerCase)) {
            return isAllowedContentAuthority(uri.getAuthority(), context);
        }
        return "file".equals(lowerCase) && isPathUnderAppDirs(uri.getPath(), context);
    }

    private boolean isFrameMetricsAggregatorAvailable() {
        return this.androidXAvailable && this.frameMetricsAggregator != null;
    }

    static boolean isPathUnderAppDirs(String str, Context context) {
        if (str == null || str.isEmpty() || context == null) {
            return false;
        }
        try {
            String canonicalPath = new File(str).getCanonicalPath();
            File[] fileArr = {context.getFilesDir(), context.getCacheDir(), context.getExternalFilesDir(null), context.getExternalCacheDir()};
            for (int i10 = 0; i10 < 4; i10++) {
                File file = fileArr[i10];
                if (file != null) {
                    String canonicalPath2 = file.getCanonicalPath();
                    if (canonicalPath.equals(canonicalPath2)) {
                        return true;
                    }
                    if (canonicalPath.startsWith(canonicalPath2 + File.separator)) {
                        return true;
                    }
                }
            }
        } catch (IOException unused) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createEmitNewFrameEvent$0() {
        RNSentryTimeToDisplay.putTimeToInitialDisplayForActiveSpan(Double.valueOf(this.dateProvider.now().nanoTimestamp() / 1.0E9d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ISentryExecutorService lambda$initializeAndroidProfiler$13() {
        return this.executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startShakeDetection$2() {
        try {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            if (reactApplicationContext.hasActiveReactInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(ON_SHAKE_EVENT, null);
            }
        } catch (Throwable th) {
            logger.log(SentryLevel.WARNING, "Failed to emit shake event.", th);
        }
    }

    public static /* synthetic */ void m(ReadableMap readableMap, ReadableMap readableMap2, IScope iScope) {
        ReadableMap map;
        if (readableMap == null && readableMap2 == null) {
            iScope.setUser(null);
            return;
        }
        User user = new User();
        if (readableMap != null) {
            if (readableMap.hasKey("email")) {
                user.setEmail(readableMap.getString("email"));
            }
            if (readableMap.hasKey("id")) {
                user.setId(readableMap.getString("id"));
            }
            if (readableMap.hasKey("username")) {
                user.setUsername(readableMap.getString("username"));
            }
            if (readableMap.hasKey("ip_address")) {
                user.setIpAddress(readableMap.getString("ip_address"));
            }
            if (readableMap.hasKey(User.JsonKeys.GEO) && (map = readableMap.getMap(User.JsonKeys.GEO)) != null) {
                Geo geo = new Geo();
                if (map.hasKey(Geo.JsonKeys.CITY)) {
                    geo.setCity(map.getString(Geo.JsonKeys.CITY));
                }
                if (map.hasKey(Geo.JsonKeys.COUNTRY_CODE)) {
                    geo.setCountryCode(map.getString(Geo.JsonKeys.COUNTRY_CODE));
                }
                if (map.hasKey(Geo.JsonKeys.REGION)) {
                    geo.setRegion(map.getString(Geo.JsonKeys.REGION));
                }
                user.setGeo(geo);
            }
        }
        if (readableMap2 != null) {
            HashMap map2 = new HashMap();
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap2.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                String string = readableMap2.getString(strNextKey);
                if (string != null) {
                    map2.put(strNextKey, string);
                }
            }
            user.setData(map2);
        }
        iScope.setUser(user);
    }

    public static /* synthetic */ void n(byte[][] bArr, Activity activity, CountDownLatch countDownLatch) {
        bArr[0] = ScreenshotUtils.takeScreenshot(activity, logger, buildInfo);
        countDownLatch.countDown();
    }

    private String readStringFromFile(File file) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        try {
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    String string = sb2.toString();
                    bufferedReader.close();
                    return string;
                }
                sb2.append(line);
                sb2.append('\n');
            }
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private void startShakeDetection() {
        if (this.shakeDetector != null) {
            return;
        }
        try {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            SentryShakeDetector sentryShakeDetector = new SentryShakeDetector(logger);
            this.shakeDetector = sentryShakeDetector;
            sentryShakeDetector.start(reactApplicationContext, new SentryShakeDetector.Listener() { // from class: io.sentry.react.h
                @Override // io.sentry.android.core.SentryShakeDetector.Listener
                public final void onShake() {
                    this.f30260a.lambda$startShakeDetection$2();
                }
            });
        } catch (Throwable th) {
            logger.log(SentryLevel.WARNING, "Failed to start shake detection.", th);
            this.shakeDetector = null;
        }
    }

    private void stopShakeDetection() {
        try {
            SentryShakeDetector sentryShakeDetector = this.shakeDetector;
            if (sentryShakeDetector != null) {
                sentryShakeDetector.stop();
                this.shakeDetector = null;
            }
        } catch (Throwable th) {
            logger.log(SentryLevel.WARNING, "Failed to stop shake detection.", th);
            this.shakeDetector = null;
        }
    }

    private static byte[] takeScreenshotOnUiThread(final Activity activity) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final byte[][] bArr = {new byte[0]};
        Runnable runnable = new Runnable() { // from class: io.sentry.react.b
            @Override // java.lang.Runnable
            public final void run() {
                RNSentryModuleImpl.n(bArr, activity, countDownLatch);
            }
        };
        if (UiThreadUtil.isOnUiThread()) {
            runnable.run();
        } else {
            UiThreadUtil.runOnUiThread(runnable);
        }
        try {
            countDownLatch.await(2L, TimeUnit.SECONDS);
            return bArr[0];
        } catch (InterruptedException unused) {
            logger.log(SentryLevel.ERROR, "Screenshot process was interrupted.", new Object[0]);
            return new byte[0];
        }
    }

    public void addBreadcrumb(final ReadableMap readableMap) {
        Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.e
            @Override // io.sentry.ScopeCallback
            public final void run(IScope iScope) {
                RNSentryModuleImpl.a(readableMap, iScope);
            }
        });
    }

    public void addListener(String str) {
        logger.log(SentryLevel.ERROR, "addListener of NativeEventEmitter can't be used on Android!", new Object[0]);
    }

    public void captureEnvelope(String str, ReadableMap readableMap, Promise promise) {
        try {
            InternalSentrySdk.captureEnvelope(Base64.decode(str, 0), (readableMap.hasKey("hardCrashed") && readableMap.getBoolean("hardCrashed")) ? false : true);
        } catch (Throwable unused) {
            logger.log(SentryLevel.ERROR, "Error while capturing envelope", new Object[0]);
            promise.resolve(Boolean.FALSE);
        }
        promise.resolve(Boolean.TRUE);
    }

    public void captureReplay(boolean z10, Promise promise) {
        Sentry.getCurrentScopes().getOptions().getReplayController().captureReplay(Boolean.valueOf(z10));
        promise.resolve(getCurrentReplayId());
    }

    public void captureScreenshot(Promise promise) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            logger.log(SentryLevel.WARNING, "CurrentActivity is null, can't capture screenshot.", new Object[0]);
            promise.resolve(null);
            return;
        }
        byte[] bArrTakeScreenshotOnUiThread = takeScreenshotOnUiThread(currentActivity);
        if (bArrTakeScreenshotOnUiThread == null || bArrTakeScreenshotOnUiThread.length == 0) {
            logger.log(SentryLevel.WARNING, "Screenshot is null, screen was not captured.", new Object[0]);
            promise.resolve(null);
            return;
        }
        WritableNativeArray writableNativeArray = new WritableNativeArray();
        for (byte b10 : bArrTakeScreenshotOnUiThread) {
            writableNativeArray.pushInt(b10);
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("contentType", "image/png");
        writableNativeMap.putArray("data", writableNativeArray);
        writableNativeMap.putString("filename", "screenshot.png");
        WritableNativeArray writableNativeArray2 = new WritableNativeArray();
        writableNativeArray2.pushMap(writableNativeMap);
        promise.resolve(writableNativeArray2);
    }

    public void clearBreadcrumbs() {
        Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.n
            @Override // io.sentry.ScopeCallback
            public final void run(IScope iScope) {
                iScope.clearBreadcrumbs();
            }
        });
    }

    public void closeNativeSdk(Promise promise) {
        Sentry.close();
        disableNativeFramesTracking();
        promise.resolve(Boolean.TRUE);
    }

    public void crash() {
        throw new RuntimeException("TEST - Sentry Client Crash (only works in release mode)");
    }

    public void crashedLastRun(Promise promise) {
        promise.resolve(Sentry.isCrashedLastRun());
    }

    public void disableNativeFramesTracking() {
        if (isFrameMetricsAggregatorAvailable()) {
            this.frameMetricsAggregator.e();
            this.frameMetricsAggregator = null;
        }
        this.frameDelayCollector.stop();
    }

    public void disableShakeDetection() {
        stopShakeDetection();
    }

    public void enableNativeFramesTracking() {
        boolean zCheckAndroidXAvailability = checkAndroidXAvailability();
        this.androidXAvailable = zCheckAndroidXAvailability;
        if (zCheckAndroidXAvailability) {
            this.frameMetricsAggregator = new FrameMetricsAggregator();
            Activity currentActivity = getCurrentActivity();
            FrameMetricsAggregator frameMetricsAggregator = this.frameMetricsAggregator;
            if (frameMetricsAggregator == null || currentActivity == null) {
                logger.log(SentryLevel.INFO, "currentActivity isn't available.", new Object[0]);
            } else {
                try {
                    frameMetricsAggregator.a(currentActivity);
                    logger.log(SentryLevel.INFO, "FrameMetricsAggregator installed.", new Object[0]);
                } catch (Throwable unused) {
                    logger.log(SentryLevel.ERROR, "Error adding Activity to frameMetricsAggregator.", new Object[0]);
                }
            }
        } else {
            logger.log(SentryLevel.WARNING, "androidx.core' isn't available as a dependency.", new Object[0]);
        }
        try {
            SentryOptions options = Sentry.getCurrentScopes().getOptions();
            if (options instanceof SentryAndroidOptions) {
                if (this.frameDelayCollector.start(((SentryAndroidOptions) options).getFrameMetricsCollector())) {
                    logger.log(SentryLevel.INFO, "RNSentryFrameDelayCollector installed.", new Object[0]);
                }
            }
        } catch (Throwable unused2) {
            logger.log(SentryLevel.WARNING, "Error starting RNSentryFrameDelayCollector.", new Object[0]);
        }
    }

    public void enableShakeDetection() {
        startShakeDetection();
    }

    public void encodeToBase64(ReadableArray readableArray, Promise promise) {
        byte[] bArr = new byte[readableArray.size()];
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            bArr[i10] = (byte) readableArray.getInt(i10);
        }
        promise.resolve(android.util.Base64.encodeToString(bArr, 0));
    }

    public void fetchModules(Promise promise) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(getReactApplicationContext().getResources().getAssets().open(modulesPath));
            try {
                byte[] bArr = new byte[bufferedInputStream.available()];
                bufferedInputStream.read(bArr);
                bufferedInputStream.close();
                promise.resolve(new String(bArr, UTF_8));
                bufferedInputStream.close();
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException unused) {
            promise.resolve(null);
        } catch (Throwable unused2) {
            logger.log(SentryLevel.WARNING, "Fetching JS Modules failed.", new Object[0]);
            promise.resolve(null);
        }
    }

    public void fetchNativeAppStart(Promise promise) {
        fetchNativeAppStart(promise, AppStartMetrics.getInstance(), InternalSentrySdk.getAppStartMeasurement(), logger);
    }

    public void fetchNativeDeviceContexts(Promise promise) {
        fetchNativeDeviceContexts(promise, ScopesAdapter.getInstance().getOptions(), getReactApplicationContext().getApplicationContext(), InternalSentrySdk.getCurrentScope());
    }

    public void fetchNativeFrames(Promise promise) {
        int i10;
        int i11;
        int i12;
        SparseIntArray sparseIntArray;
        if (!isFrameMetricsAggregatorAvailable()) {
            promise.resolve(null);
            return;
        }
        try {
            SparseIntArray[] sparseIntArrayArrB = this.frameMetricsAggregator.b();
            if (sparseIntArrayArrB == null || (sparseIntArray = sparseIntArrayArrB[0]) == null) {
                i10 = 0;
                i11 = 0;
                i12 = 0;
            } else {
                i10 = 0;
                i11 = 0;
                i12 = 0;
                for (int i13 = 0; i13 < sparseIntArray.size(); i13++) {
                    int iKeyAt = sparseIntArray.keyAt(i13);
                    int iValueAt = sparseIntArray.valueAt(i13);
                    i10 += iValueAt;
                    if (iKeyAt > 700) {
                        i12 += iValueAt;
                    } else if (iKeyAt > 16) {
                        i11 += iValueAt;
                    }
                }
            }
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("totalFrames", i10);
            writableMapCreateMap.putInt("slowFrames", i11);
            writableMapCreateMap.putInt("frozenFrames", i12);
            promise.resolve(writableMapCreateMap);
        } catch (Throwable unused) {
            logger.log(SentryLevel.WARNING, "Error fetching native frames.", new Object[0]);
            promise.resolve(null);
        }
    }

    public void fetchNativeFramesDelay(double d10, double d11, Promise promise) {
        try {
            long jNanoTime = System.nanoTime();
            double dCurrentTimeMillis = System.currentTimeMillis() / 1000.0d;
            double d12 = dCurrentTimeMillis - d10;
            double d13 = dCurrentTimeMillis - d11;
            if (d12 >= 0.0d && d13 >= 0.0d) {
                long j10 = (long) (d12 * 1.0E9d);
                if (j10 <= jNanoTime) {
                    long j11 = (long) (d13 * 1.0E9d);
                    if (j11 <= jNanoTime) {
                        double framesDelay = this.frameDelayCollector.getFramesDelay(jNanoTime - j10, jNanoTime - j11);
                        if (framesDelay >= 0.0d) {
                            promise.resolve(Double.valueOf(framesDelay));
                            return;
                        } else {
                            promise.resolve(null);
                            return;
                        }
                    }
                }
            }
            promise.resolve(null);
        } catch (Throwable unused) {
            logger.log(SentryLevel.WARNING, "Error fetching native frames delay.", new Object[0]);
            promise.resolve(null);
        }
    }

    public void fetchNativeLogAttributes(Promise promise) {
        fetchNativeLogContexts(promise, ScopesAdapter.getInstance().getOptions(), getReactApplicationContext().getApplicationContext(), InternalSentrySdk.getCurrentScope());
    }

    protected void fetchNativeLogContexts(Promise promise, SentryOptions sentryOptions, Context context, IScope iScope) {
        if (!(sentryOptions instanceof SentryAndroidOptions) || context == null) {
            promise.resolve(null);
            return;
        }
        Object obj = InternalSentrySdk.serializeScope(context, (SentryAndroidOptions) sentryOptions, iScope).get("contexts");
        if (!(obj instanceof Map)) {
            promise.resolve(null);
            return;
        }
        Map map = (Map) obj;
        HashMap map2 = new HashMap();
        if (map.containsKey(OperatingSystem.TYPE)) {
            map2.put(OperatingSystem.TYPE, map.get(OperatingSystem.TYPE));
        }
        if (map.containsKey(Device.TYPE)) {
            map2.put(Device.TYPE, map.get(Device.TYPE));
        }
        map2.put("release", sentryOptions.getRelease());
        HashMap map3 = new HashMap();
        map3.put("contexts", map2);
        promise.resolve(RNSentryMapConverter.convertToWritable(map3));
    }

    public String fetchNativePackageName() {
        return this.packageInfo.packageName;
    }

    public void fetchNativeRelease(Promise promise) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("id", this.packageInfo.packageName);
        writableMapCreateMap.putString("version", this.packageInfo.versionName);
        writableMapCreateMap.putString(OperatingSystem.JsonKeys.BUILD, String.valueOf(this.packageInfo.versionCode));
        promise.resolve(writableMapCreateMap);
    }

    public void fetchNativeSdkInfo(Promise promise) {
        SdkVersion sdkVersion = ScopesAdapter.getInstance().getOptions().getSdkVersion();
        if (sdkVersion == null) {
            promise.resolve(null);
            return;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("name", sdkVersion.getName());
        writableNativeMap.putString("version", sdkVersion.getVersion());
        promise.resolve(writableNativeMap);
    }

    public void fetchViewHierarchy(Promise promise) {
        Activity currentActivity = getCurrentActivity();
        ILogger iLogger = logger;
        ViewHierarchy viewHierarchySnapshotViewHierarchy = ViewHierarchyEventProcessor.snapshotViewHierarchy(currentActivity, iLogger);
        if (viewHierarchySnapshotViewHierarchy == null) {
            iLogger.log(SentryLevel.ERROR, "Could not get ViewHierarchy.", new Object[0]);
            promise.resolve(null);
            return;
        }
        byte[] bArrBytesFrom = JsonSerializationUtils.bytesFrom(ScopesAdapter.getInstance().getOptions().getSerializer(), iLogger, viewHierarchySnapshotViewHierarchy);
        if (bArrBytesFrom == null) {
            iLogger.log(SentryLevel.ERROR, "Could not serialize ViewHierarchy.", new Object[0]);
            promise.resolve(null);
        } else {
            if (bArrBytesFrom.length < 1) {
                iLogger.log(SentryLevel.ERROR, "Got empty bytes array after serializing ViewHierarchy.", new Object[0]);
                promise.resolve(null);
                return;
            }
            WritableNativeArray writableNativeArray = new WritableNativeArray();
            for (byte b10 : bArrBytesFrom) {
                writableNativeArray.pushInt(b10);
            }
            promise.resolve(writableNativeArray);
        }
    }

    protected Context getApplicationContext() {
        Context applicationContext = getReactApplicationContext().getApplicationContext();
        if (applicationContext != null) {
            return applicationContext;
        }
        logger.log(SentryLevel.ERROR, "ApplicationContext is null, using ReactApplicationContext fallback.", new Object[0]);
        return getReactApplicationContext();
    }

    public String getCurrentReplayId() {
        SentryId replayId;
        IScope currentScope = InternalSentrySdk.getCurrentScope();
        if (currentScope == null || (replayId = currentScope.getReplayId()) == SentryId.EMPTY_ID) {
            return null;
        }
        return replayId.toString();
    }

    public void getDataFromUri(String str, Promise promise) {
        try {
            Uri uri = Uri.parse(str);
            if (!isAllowedUri(uri, getReactApplicationContext())) {
                String str2 = "Unsupported uri scheme or location: " + str;
                logger.log(SentryLevel.ERROR, str2, new Object[0]);
                promise.reject(new Exception(str2));
                return;
            }
            try {
                InputStream inputStreamOpenInputStream = getReactApplicationContext().getContentResolver().openInputStream(uri);
                try {
                    if (inputStreamOpenInputStream == null) {
                        String str3 = "File not found for uri: " + str;
                        logger.log(SentryLevel.ERROR, str3, new Object[0]);
                        promise.reject(new Exception(str3));
                        if (inputStreamOpenInputStream == null) {
                            return;
                        }
                    } else {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i10 = inputStreamOpenInputStream.read(bArr);
                            if (i10 == -1) {
                                break;
                            } else {
                                byteArrayOutputStream.write(bArr, 0, i10);
                            }
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        WritableArray writableArrayCreateArray = Arguments.createArray();
                        for (byte b10 : byteArray) {
                            writableArrayCreateArray.pushInt(b10 & 255);
                        }
                        promise.resolve(writableArrayCreateArray);
                    }
                    inputStreamOpenInputStream.close();
                } catch (Throwable th) {
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (IOException e10) {
                String str4 = "Error reading uri: " + str + ": " + e10.getMessage();
                logger.log(SentryLevel.ERROR, str4, new Object[0]);
                promise.reject(new Exception(str4));
            }
        } catch (Exception unused) {
            String str5 = "Invalid uri: " + str;
            logger.log(SentryLevel.ERROR, str5, new Object[0]);
            promise.reject(new Exception(str5));
        }
    }

    public void getNewScreenTimeToDisplay(Promise promise) {
        RNSentryTimeToDisplay.getTimeToDisplay(promise, this.dateProvider);
    }

    public void initNativeReactNavigationNewFrameTracking(Promise promise) {
        initFragmentInitialFrameTracking();
    }

    public void initNativeSdk(ReadableMap readableMap, Promise promise) {
        rnLogger.setReactContext(this.reactApplicationContext);
        RNSentryStart.startWithOptions(getApplicationContext(), readableMap, getCurrentActivity(), new Sentry.OptionsConfiguration() { // from class: io.sentry.react.j
            @Override // io.sentry.Sentry.OptionsConfiguration
            public final void configure(SentryOptions sentryOptions) {
                ((SentryAndroidOptions) sentryOptions).setLogger(RNSentryModuleImpl.rnLogger);
            }
        }, logger);
        promise.resolve(Boolean.TRUE);
    }

    public void invalidate() {
        File file;
        if (this.isProfiling.getAndSet(false)) {
            AndroidProfiler andSet = this.androidProfiler.getAndSet(null);
            try {
                HermesSamplingProfiler.disable();
                logger.log(SentryLevel.INFO, "Stopped Hermes sampling profiler on React instance destroy.", new Object[0]);
            } catch (Throwable th) {
                logger.log(SentryLevel.WARNING, "Failed to stop Hermes sampling profiler on teardown: " + th, new Object[0]);
            }
            if (andSet != null) {
                try {
                    AndroidProfiler.ProfileEndData profileEndDataEndAndCollect = andSet.endAndCollect(false, null);
                    if (profileEndDataEndAndCollect == null || (file = profileEndDataEndAndCollect.traceFile) == null) {
                        return;
                    }
                    try {
                        file.delete();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable th2) {
                    logger.log(SentryLevel.WARNING, "AndroidProfiler cleanup failed during invalidate: " + th2, new Object[0]);
                }
            }
        }
    }

    public void popTimeToDisplayFor(String str, Promise promise) {
        if (str != null) {
            promise.resolve(RNSentryTimeToDisplay.popTimeToDisplayFor(str));
        } else {
            promise.resolve(null);
        }
    }

    public void removeAttribute(final String str) {
        Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.m
            @Override // io.sentry.ScopeCallback
            public final void run(IScope iScope) {
                iScope.removeAttribute(str);
            }
        });
    }

    public void removeListeners(double d10) {
    }

    public boolean setActiveSpanId(String str) {
        RNSentryTimeToDisplay.setActiveSpanId(str);
        return true;
    }

    public void setAttribute(final String str, final String str2) {
        Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.k
            @Override // io.sentry.ScopeCallback
            public final void run(IScope iScope) {
                iScope.setAttribute(str, str2);
            }
        });
    }

    public void setAttributes(final ReadableMap readableMap) {
        Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.i
            @Override // io.sentry.ScopeCallback
            public final void run(IScope iScope) {
                iScope.setAttributes(SentryAttributes.fromMap(readableMap.toHashMap()));
            }
        });
    }

    public void setContext(final String str, final ReadableMap readableMap) {
        if (str == null) {
            logger.log(SentryLevel.ERROR, "RNSentry.setContext called with null key, can't change context.", new Object[0]);
        } else {
            Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.d
                @Override // io.sentry.ScopeCallback
                public final void run(IScope iScope) {
                    RNSentryModuleImpl.g(readableMap, str, iScope);
                }
            });
        }
    }

    public void setExtra(final String str, final String str2) {
        if (str == null || str2 == null) {
            logger.log(SentryLevel.ERROR, "RNSentry.setExtra called with null key or value, can't change extra.", new Object[0]);
        } else {
            Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.g
                @Override // io.sentry.ScopeCallback
                public final void run(IScope iScope) {
                    iScope.setExtra(str, str2);
                }
            });
        }
    }

    public void setTag(final String str, final String str2) {
        Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.l
            @Override // io.sentry.ScopeCallback
            public final void run(IScope iScope) {
                iScope.setTag(str, str2);
            }
        });
    }

    public void setUser(final ReadableMap readableMap, final ReadableMap readableMap2) {
        Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.a
            @Override // io.sentry.ScopeCallback
            public final void run(IScope iScope) {
                RNSentryModuleImpl.m(readableMap, readableMap2, iScope);
            }
        });
    }

    public WritableMap startProfiling(boolean z10) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        if (this.androidProfiler.get() == null && z10) {
            initializeAndroidProfiler();
        }
        try {
            HermesSamplingProfiler.disable();
            HermesSamplingProfiler.enable();
            this.isProfiling.set(true);
            AndroidProfiler androidProfiler = this.androidProfiler.get();
            if (androidProfiler != null) {
                androidProfiler.start();
            }
            writableNativeMap.putBoolean(Session.JsonKeys.STARTED, true);
            return writableNativeMap;
        } catch (Throwable th) {
            if (this.isProfiling.getAndSet(false)) {
                try {
                    HermesSamplingProfiler.disable();
                } catch (Throwable unused) {
                }
            }
            writableNativeMap.putBoolean(Session.JsonKeys.STARTED, false);
            writableNativeMap.putString(LogEvent.LEVEL_ERROR, th.toString());
            return writableNativeMap;
        }
    }

    public WritableMap stopProfiling() {
        AndroidProfiler.ProfileEndData profileEndDataEndAndCollect;
        boolean zDelete;
        boolean zIsDebug = ScopesAdapter.getInstance().getOptions().isDebug();
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        if (!this.isProfiling.compareAndSet(true, false)) {
            writableNativeMap.putString(LogEvent.LEVEL_ERROR, "Profiling not active");
            return writableNativeMap;
        }
        File fileCreateTempFile = null;
        AndroidProfiler andSet = this.androidProfiler.getAndSet(null);
        if (andSet != null) {
            try {
                profileEndDataEndAndCollect = andSet.endAndCollect(false, null);
            } catch (Throwable th) {
                try {
                    writableNativeMap.putString(LogEvent.LEVEL_ERROR, th.toString());
                    if (fileCreateTempFile != null) {
                        try {
                            if (!zDelete) {
                                logger.log(SentryLevel.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
                            }
                        } catch (Throwable unused) {
                            logger.log(SentryLevel.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
                        }
                    }
                } finally {
                    if (fileCreateTempFile != null) {
                        try {
                            if (!fileCreateTempFile.delete()) {
                                logger.log(SentryLevel.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
                            }
                        } catch (Throwable unused2) {
                            logger.log(SentryLevel.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
                        }
                    }
                }
            }
        } else {
            profileEndDataEndAndCollect = null;
        }
        HermesSamplingProfiler.disable();
        fileCreateTempFile = File.createTempFile("sampling-profiler-trace", ".cpuprofile", this.reactApplicationContext.getCacheDir());
        if (zIsDebug) {
            logger.log(SentryLevel.INFO, "Profile saved to: " + fileCreateTempFile.getAbsolutePath(), new Object[0]);
        }
        HermesSamplingProfiler.dumpSampledTraceToFile(fileCreateTempFile.getPath());
        writableNativeMap.putString("profile", readStringFromFile(fileCreateTempFile));
        if (profileEndDataEndAndCollect != null) {
            WritableNativeMap writableNativeMap2 = new WritableNativeMap();
            writableNativeMap2.putString("sampled_profile", Base64.encodeToString(FileUtils.readBytesFromFile(profileEndDataEndAndCollect.traceFile.getPath(), this.maxTraceFileSize), 3));
            writableNativeMap2.putInt(ProfilingTraceData.JsonKeys.ANDROID_API_LEVEL, buildInfo.getSdkInfoVersion());
            writableNativeMap2.putString(ProfilingTraceData.JsonKeys.BUILD_ID, getProguardUuid());
            writableNativeMap.putMap("androidProfile", writableNativeMap2);
        }
        try {
            if (!fileCreateTempFile.delete()) {
                logger.log(SentryLevel.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
                return writableNativeMap;
            }
        } catch (Throwable unused3) {
            logger.log(SentryLevel.WARNING, "Profile not deleted from:" + fileCreateTempFile.getAbsolutePath(), new Object[0]);
        }
        return writableNativeMap;
    }

    protected void trySetIgnoreErrors(SentryAndroidOptions sentryAndroidOptions, ReadableMap readableMap) {
        ReadableArray array = readableMap.hasKey("ignoreErrorsRegex") ? readableMap.getArray("ignoreErrorsRegex") : null;
        ReadableArray array2 = readableMap.hasKey("ignoreErrorsStr") ? readableMap.getArray("ignoreErrorsStr") : null;
        if (array == null && array2 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList((array != null ? array.size() : 0) + (array2 != null ? array2.size() : 0));
        if (array != null) {
            for (int i10 = 0; i10 < array.size(); i10++) {
                arrayList.add(array.getString(i10));
            }
        }
        if (array2 != null) {
            for (int i11 = 0; i11 < array2.size(); i11++) {
                arrayList.add(SentryOptions.DEFAULT_PROPAGATION_TARGETS + Pattern.quote(array2.getString(i11)) + SentryOptions.DEFAULT_PROPAGATION_TARGETS);
            }
        }
        sentryAndroidOptions.setIgnoredErrors(arrayList);
    }

    protected void fetchNativeAppStart(Promise promise, AppStartMetrics appStartMetrics, Map<String, Object> map, ILogger iLogger) {
        if (!appStartMetrics.isAppLaunchedInForeground()) {
            iLogger.log(SentryLevel.WARNING, "Invalid app start data: app not launched in foreground.", new Object[0]);
            promise.resolve(null);
            return;
        }
        WritableMap writableMap = (WritableMap) RNSentryMapConverter.convertToWritable(map);
        long startTimestampMs = appStartMetrics.getAppStartTimeSpan().getStartTimestampMs();
        long j10 = lastStartTimestampMs;
        boolean z10 = j10 > 0 && j10 == startTimestampMs;
        writableMap.putBoolean("has_fetched", z10);
        if (lastStartTimestampMs < 0) {
            iLogger.log(SentryLevel.DEBUG, "App Start data reported to the RN layer for the first time.", new Object[0]);
        } else if (z10) {
            iLogger.log(SentryLevel.DEBUG, "App Start data already fetched from native before.", new Object[0]);
        } else {
            iLogger.log(SentryLevel.DEBUG, "App Start data updated, reporting to the RN layer again.", new Object[0]);
        }
        lastStartTimestampMs = startTimestampMs;
        appStartMetrics.onAppStartSpansSent();
        promise.resolve(writableMap);
    }

    protected void fetchNativeDeviceContexts(Promise promise, SentryOptions sentryOptions, Context context, IScope iScope) {
        if (!(sentryOptions instanceof SentryAndroidOptions)) {
            promise.resolve(null);
            return;
        }
        if (context == null) {
            promise.resolve(null);
            return;
        }
        Map<String, Object> mapSerializeScope = InternalSentrySdk.serializeScope(context, (SentryAndroidOptions) sentryOptions, iScope);
        Object obj = mapSerializeScope.get(SentryBaseEvent.JsonKeys.BREADCRUMBS);
        if (obj instanceof List) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (List) obj) {
                if (obj2 instanceof Map) {
                    Map map = (Map) obj2;
                    if (!RNPurchasesModule.PLATFORM_NAME.equals(map.get("origin"))) {
                        arrayList.add(map);
                    }
                }
            }
            mapSerializeScope.put(SentryBaseEvent.JsonKeys.BREADCRUMBS, arrayList);
        }
        promise.resolve(RNSentryMapConverter.convertToWritable(mapSerializeScope));
    }
}
