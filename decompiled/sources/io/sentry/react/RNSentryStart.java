package io.sentry.react;

import android.app.Activity;
import android.content.Context;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.JavascriptException;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.Integration;
import io.sentry.ProfileChunk;
import io.sentry.ProfileLifecycle;
import io.sentry.ScreenshotStrategyType;
import io.sentry.Sentry;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayOptions;
import io.sentry.SpanContext;
import io.sentry.UncaughtExceptionHandlerIntegration;
import io.sentry.android.core.AnrIntegration;
import io.sentry.android.core.CurrentActivityHolder;
import io.sentry.android.core.NdkIntegration;
import io.sentry.android.core.SentryAndroid;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryStackFrame;
import io.sentry.react.replay.RNSentryReplayMask;
import io.sentry.react.replay.RNSentryReplayUnmask;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes3.dex */
final class RNSentryStart {
    private RNSentryStart() {
        throw new AssertionError("Utility class should not be instantiated");
    }

    public static /* synthetic */ boolean a(Integration integration) {
        return (integration instanceof UncaughtExceptionHandlerIntegration) || (integration instanceof AnrIntegration) || (integration instanceof NdkIntegration);
    }

    public static /* synthetic */ void b(SentryAndroidOptions sentryAndroidOptions) {
    }

    private static void configureAndroidProfiling(SentryAndroidOptions sentryAndroidOptions, ReadableMap readableMap, ILogger iLogger) {
        ReadableMap map;
        ReadableMap map2;
        if (readableMap.hasKey("_experiments") && (map = readableMap.getMap("_experiments")) != null && map.hasKey("profilingOptions") && (map2 = map.getMap("profilingOptions")) != null) {
            if (map2.hasKey("profileSessionSampleRate")) {
                if (map2.getType("profileSessionSampleRate") == ReadableType.Number) {
                    double d10 = map2.getDouble("profileSessionSampleRate");
                    sentryAndroidOptions.setProfileSessionSampleRate(Double.valueOf(d10));
                    iLogger.log(SentryLevel.INFO, String.format("UI Profiling profileSessionSampleRate set to: %.2f", Double.valueOf(d10)), new Object[0]);
                } else {
                    iLogger.log(SentryLevel.WARNING, "UI Profiling profileSessionSampleRate must be a number, ignoring invalid value", new Object[0]);
                }
            }
            if (map2.hasKey("lifecycle")) {
                if (map2.getType("lifecycle") == ReadableType.String) {
                    String string = map2.getString("lifecycle");
                    if (SpanContext.DEFAULT_ORIGIN.equalsIgnoreCase(string)) {
                        sentryAndroidOptions.setProfileLifecycle(ProfileLifecycle.MANUAL);
                        iLogger.log(SentryLevel.INFO, "UI Profile Lifecycle set to MANUAL", new Object[0]);
                    } else if ("trace".equalsIgnoreCase(string)) {
                        sentryAndroidOptions.setProfileLifecycle(ProfileLifecycle.TRACE);
                        iLogger.log(SentryLevel.INFO, "UI Profile Lifecycle set to TRACE", new Object[0]);
                    }
                } else {
                    iLogger.log(SentryLevel.WARNING, "UI Profiling lifecycle must be a string, ignoring invalid value", new Object[0]);
                }
            }
            if (map2.hasKey("startOnAppStart")) {
                if (map2.getType("startOnAppStart") != ReadableType.Boolean) {
                    iLogger.log(SentryLevel.WARNING, "UI Profiling startOnAppStart must be a boolean, ignoring invalid value", new Object[0]);
                    return;
                }
                boolean z10 = map2.getBoolean("startOnAppStart");
                sentryAndroidOptions.setStartProfilerOnAppStart(z10);
                iLogger.log(SentryLevel.INFO, String.format("UI Profiling startOnAppStart set to %b", Boolean.valueOf(z10)), new Object[0]);
            }
        }
    }

    public static /* synthetic */ SentryEvent d(SentryOptions.BeforeSendCallback beforeSendCallback, SentryEvent sentryEvent, Hint hint) {
        setEventOriginTag(sentryEvent);
        return beforeSendCallback != null ? beforeSendCallback.execute(sentryEvent, hint) : sentryEvent;
    }

    public static /* synthetic */ Breadcrumb g(String str, String str2, Breadcrumb breadcrumb, Hint hint) {
        Object data = breadcrumb.getData("url");
        String str3 = data instanceof String ? (String) data : "";
        if ("http".equals(breadcrumb.getType())) {
            if (str != null && str3.startsWith(str)) {
                return null;
            }
            if (str2 != null && str3.startsWith(str2)) {
                return null;
            }
        }
        return breadcrumb;
    }

    private static SentryReplayOptions getReplayOptions(ReadableMap readableMap) {
        ReadableMap map;
        SentryReplayOptions sentryReplayOptions = new SentryReplayOptions(false, new SdkVersion("sentry.javascript.react-native", "8.10.0"));
        if (readableMap.hasKey("replaysSessionSampleRate") || readableMap.hasKey("replaysOnErrorSampleRate")) {
            sentryReplayOptions.setSessionSampleRate(readableMap.hasKey("replaysSessionSampleRate") ? Double.valueOf(readableMap.getDouble("replaysSessionSampleRate")) : null);
            sentryReplayOptions.setOnErrorSampleRate(readableMap.hasKey("replaysOnErrorSampleRate") ? Double.valueOf(readableMap.getDouble("replaysOnErrorSampleRate")) : null);
            if (readableMap.hasKey("mobileReplayOptions") && (map = readableMap.getMap("mobileReplayOptions")) != null) {
                sentryReplayOptions.setMaskAllText(!map.hasKey("maskAllText") || map.getBoolean("maskAllText"));
                sentryReplayOptions.setMaskAllImages(!map.hasKey("maskAllImages") || map.getBoolean("maskAllImages"));
                if (!map.hasKey("maskAllVectors") || map.getBoolean("maskAllVectors")) {
                    sentryReplayOptions.addMaskViewClass("com.horcrux.svg.SvgView");
                }
                if (map.hasKey("screenshotStrategy")) {
                    if ("canvas".equals(map.getString("screenshotStrategy"))) {
                        sentryReplayOptions.setScreenshotStrategy(ScreenshotStrategyType.CANVAS);
                    } else {
                        sentryReplayOptions.setScreenshotStrategy(ScreenshotStrategyType.PIXEL_COPY);
                    }
                }
                sentryReplayOptions.setMaskViewContainerClass(RNSentryReplayMask.class.getName());
                sentryReplayOptions.setUnmaskViewContainerClass(RNSentryReplayUnmask.class.getName());
                return sentryReplayOptions;
            }
        }
        return sentryReplayOptions;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void getSentryAndroidOptions(SentryAndroidOptions sentryAndroidOptions, ReadableMap readableMap, ILogger iLogger) {
        ReadableMap map;
        ReadableArray array;
        ReadableArray array2;
        if (readableMap.hasKey("debug") && readableMap.getBoolean("debug")) {
            sentryAndroidOptions.setDebug(true);
        }
        if (!readableMap.hasKey("dsn") || readableMap.getString("dsn") == null) {
            sentryAndroidOptions.setDsn("");
        } else {
            String string = readableMap.getString("dsn");
            iLogger.log(SentryLevel.INFO, String.format("Starting with DSN: '%s'", string), new Object[0]);
            sentryAndroidOptions.setDsn(string);
        }
        if (readableMap.hasKey("sampleRate")) {
            sentryAndroidOptions.setSampleRate(Double.valueOf(readableMap.getDouble("sampleRate")));
        }
        if (readableMap.hasKey("sendClientReports")) {
            sentryAndroidOptions.setSendClientReports(readableMap.getBoolean("sendClientReports"));
        }
        if (readableMap.hasKey("maxBreadcrumbs")) {
            sentryAndroidOptions.setMaxBreadcrumbs(readableMap.getInt("maxBreadcrumbs"));
        }
        if (readableMap.hasKey("maxCacheItems")) {
            sentryAndroidOptions.setMaxCacheItems(readableMap.getInt("maxCacheItems"));
        }
        if (readableMap.hasKey("environment") && readableMap.getString("environment") != null) {
            sentryAndroidOptions.setEnvironment(readableMap.getString("environment"));
        }
        if (readableMap.hasKey("release") && readableMap.getString("release") != null) {
            sentryAndroidOptions.setRelease(readableMap.getString("release"));
        }
        if (readableMap.hasKey(SentryBaseEvent.JsonKeys.DIST) && readableMap.getString(SentryBaseEvent.JsonKeys.DIST) != null) {
            sentryAndroidOptions.setDist(readableMap.getString(SentryBaseEvent.JsonKeys.DIST));
        }
        if (readableMap.hasKey("enableAutoSessionTracking")) {
            sentryAndroidOptions.setEnableAutoSessionTracking(readableMap.getBoolean("enableAutoSessionTracking"));
        }
        if (readableMap.hasKey("sessionTrackingIntervalMillis")) {
            sentryAndroidOptions.setSessionTrackingIntervalMillis(readableMap.getInt("sessionTrackingIntervalMillis"));
        }
        if (readableMap.hasKey("shutdownTimeout")) {
            sentryAndroidOptions.setShutdownTimeoutMillis(readableMap.getInt("shutdownTimeout"));
        }
        if (readableMap.hasKey("enableNdkScopeSync")) {
            sentryAndroidOptions.setEnableScopeSync(readableMap.getBoolean("enableNdkScopeSync"));
        }
        if (readableMap.hasKey("attachStacktrace")) {
            sentryAndroidOptions.setAttachStacktrace(readableMap.getBoolean("attachStacktrace"));
        }
        if (readableMap.hasKey("attachThreads")) {
            sentryAndroidOptions.setAttachThreads(readableMap.getBoolean("attachThreads"));
        }
        if (readableMap.hasKey("attachScreenshot")) {
            sentryAndroidOptions.setAttachScreenshot(readableMap.getBoolean("attachScreenshot"));
        }
        if (readableMap.hasKey("screenshot") && (map = readableMap.getMap("screenshot")) != null) {
            if (map.hasKey("maskAllText")) {
                sentryAndroidOptions.getScreenshot().setMaskAllText(map.getBoolean("maskAllText"));
            }
            if (map.hasKey("maskAllImages")) {
                sentryAndroidOptions.getScreenshot().setMaskAllImages(map.getBoolean("maskAllImages"));
            }
            if (map.hasKey("maskedViewClasses") && (array2 = map.getArray("maskedViewClasses")) != null) {
                for (int i10 = 0; i10 < array2.size(); i10++) {
                    sentryAndroidOptions.getScreenshot().addMaskViewClass(array2.getString(i10));
                }
            }
            if (map.hasKey("unmaskedViewClasses") && (array = map.getArray("unmaskedViewClasses")) != null) {
                for (int i11 = 0; i11 < array.size(); i11++) {
                    sentryAndroidOptions.getScreenshot().addUnmaskViewClass(array.getString(i11));
                }
            }
        }
        if (readableMap.hasKey("attachViewHierarchy")) {
            sentryAndroidOptions.setAttachViewHierarchy(readableMap.getBoolean("attachViewHierarchy"));
        }
        if (readableMap.hasKey("sendDefaultPii")) {
            sentryAndroidOptions.setSendDefaultPii(readableMap.getBoolean("sendDefaultPii"));
        }
        if (readableMap.hasKey("strictTraceContinuation")) {
            sentryAndroidOptions.setStrictTraceContinuation(readableMap.getBoolean("strictTraceContinuation"));
        }
        if (readableMap.hasKey("orgId")) {
            if (readableMap.getType("orgId") == ReadableType.String) {
                sentryAndroidOptions.setOrgId(readableMap.getString("orgId"));
            } else if (readableMap.getType("orgId") == ReadableType.Number) {
                sentryAndroidOptions.setOrgId(String.valueOf((long) readableMap.getDouble("orgId")));
            }
        }
        if (readableMap.hasKey("maxQueueSize")) {
            sentryAndroidOptions.setMaxQueueSize(readableMap.getInt("maxQueueSize"));
        }
        if (readableMap.hasKey("enableNdk")) {
            sentryAndroidOptions.setEnableNdk(readableMap.getBoolean("enableNdk"));
        }
        if (readableMap.hasKey("enableTombstone")) {
            sentryAndroidOptions.setTombstoneEnabled(readableMap.getBoolean("enableTombstone"));
        }
        if (readableMap.hasKey("enableAnrFingerprinting")) {
            sentryAndroidOptions.setEnableAnrFingerprinting(readableMap.getBoolean("enableAnrFingerprinting"));
        }
        if (readableMap.hasKey("spotlight")) {
            if (readableMap.getType("spotlight") == ReadableType.Boolean) {
                sentryAndroidOptions.setEnableSpotlight(readableMap.getBoolean("spotlight"));
                if (readableMap.hasKey("defaultSidecarUrl")) {
                    sentryAndroidOptions.setSpotlightConnectionUrl(readableMap.getString("defaultSidecarUrl"));
                }
            } else if (readableMap.getType("spotlight") == ReadableType.String) {
                sentryAndroidOptions.setEnableSpotlight(true);
                sentryAndroidOptions.setSpotlightConnectionUrl(readableMap.getString("spotlight"));
            }
        }
        SentryReplayOptions replayOptions = getReplayOptions(readableMap);
        sentryAndroidOptions.setSessionReplay(replayOptions);
        if (isReplayEnabled(replayOptions)) {
            sentryAndroidOptions.getReplayController().setBreadcrumbConverter(new RNSentryReplayBreadcrumbConverter());
        }
        configureAndroidProfiling(sentryAndroidOptions, readableMap, iLogger);
        final String uRLFromDSN = readableMap.hasKey("dsn") ? getURLFromDSN(readableMap.getString("dsn")) : null;
        final String string2 = readableMap.hasKey("devServerUrl") ? readableMap.getString("devServerUrl") : null;
        sentryAndroidOptions.setBeforeBreadcrumb(new SentryOptions.BeforeBreadcrumbCallback() { // from class: io.sentry.react.y
            @Override // io.sentry.SentryOptions.BeforeBreadcrumbCallback
            public final Breadcrumb execute(Breadcrumb breadcrumb, Hint hint) {
                return RNSentryStart.g(uRLFromDSN, string2, breadcrumb, hint);
            }
        });
        if (readableMap.hasKey("enableNativeCrashHandling") && !readableMap.getBoolean("enableNativeCrashHandling")) {
            sentryAndroidOptions.getIntegrations().removeIf(new Predicate() { // from class: io.sentry.react.z
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return RNSentryStart.a((Integration) obj);
                }
            });
        }
        iLogger.log(SentryLevel.INFO, String.format("Native Integrations '%s'", sentryAndroidOptions.getIntegrations()), new Object[0]);
    }

    private static String getURLFromDSN(String str) {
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

    private static boolean isReplayEnabled(SentryReplayOptions sentryReplayOptions) {
        return (sentryReplayOptions.getSessionSampleRate() == null && sentryReplayOptions.getOnErrorSampleRate() == null) ? false : true;
    }

    private static void setCurrentActivity(Activity activity) {
        CurrentActivityHolder currentActivityHolder = CurrentActivityHolder.getInstance();
        if (activity != null) {
            currentActivityHolder.setActivity(activity);
        }
    }

    private static void setEventEnvironmentTag(SentryEvent sentryEvent, String str) {
        sentryEvent.setTag("event.origin", ProfileChunk.PLATFORM_ANDROID);
        sentryEvent.setTag("event.environment", str);
    }

    private static void setEventOriginTag(SentryEvent sentryEvent) {
        SdkVersion sdk = sentryEvent.getSdk();
        if (sdk != null) {
            String name = sdk.getName();
            name.getClass();
            if (name.equals("sentry.java.android.react-native")) {
                setEventEnvironmentTag(sentryEvent, "java");
            } else if (name.equals("sentry.native.android.react-native")) {
                setEventEnvironmentTag(sentryEvent, SentryStackFrame.JsonKeys.NATIVE);
            }
        }
    }

    static void startWithConfiguration(Context context, Sentry.OptionsConfiguration<SentryAndroidOptions> optionsConfiguration) {
        SentryAndroid.init(context, new RNSentryCompositeOptionsConfiguration(new Sentry.OptionsConfiguration() { // from class: io.sentry.react.u
            @Override // io.sentry.Sentry.OptionsConfiguration
            public final void configure(SentryOptions sentryOptions) {
                RNSentryStart.updateWithReactDefaults((SentryAndroidOptions) sentryOptions, null);
            }
        }, optionsConfiguration, new v()));
    }

    static void startWithOptions(Context context, ReadableMap readableMap, Sentry.OptionsConfiguration<SentryAndroidOptions> optionsConfiguration, ILogger iLogger) {
        startWithOptions(context, readableMap, null, optionsConfiguration, iLogger);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void updateWithReactDefaults(SentryAndroidOptions sentryAndroidOptions, Activity activity) {
        SdkVersion sdkVersion = sentryAndroidOptions.getSdkVersion();
        if (sdkVersion == null) {
            sdkVersion = new SdkVersion("sentry.java.android.react-native", "8.40.0");
        } else {
            sdkVersion.setName("sentry.java.android.react-native");
        }
        sdkVersion.addPackage("npm:@sentry/react-native", "8.10.0");
        sentryAndroidOptions.setSentryClientName(sdkVersion.getName() + "/" + sdkVersion.getVersion());
        sentryAndroidOptions.setNativeSdkName("sentry.native.android.react-native");
        sentryAndroidOptions.setSdkVersion(sdkVersion);
        sentryAndroidOptions.setTracesSampleRate(null);
        sentryAndroidOptions.setTracesSampler(null);
        sentryAndroidOptions.addIgnoredExceptionForType(JavascriptException.class);
        setCurrentActivity(activity);
    }

    static void updateWithReactFinals(SentryAndroidOptions sentryAndroidOptions) {
        final SentryOptions.BeforeSendCallback beforeSend = sentryAndroidOptions.getBeforeSend();
        sentryAndroidOptions.setBeforeSend(new SentryOptions.BeforeSendCallback() { // from class: io.sentry.react.s
            @Override // io.sentry.SentryOptions.BeforeSendCallback
            public final SentryEvent execute(SentryEvent sentryEvent, Hint hint) {
                return RNSentryStart.d(beforeSend, sentryEvent, hint);
            }
        });
    }

    static void startWithOptions(Context context, ReadableMap readableMap, Activity activity, ILogger iLogger) {
        startWithOptions(context, readableMap, activity, new Sentry.OptionsConfiguration() { // from class: io.sentry.react.t
            @Override // io.sentry.Sentry.OptionsConfiguration
            public final void configure(SentryOptions sentryOptions) {
                RNSentryStart.b((SentryAndroidOptions) sentryOptions);
            }
        }, iLogger);
    }

    static void startWithOptions(Context context, final ReadableMap readableMap, final Activity activity, Sentry.OptionsConfiguration<SentryAndroidOptions> optionsConfiguration, final ILogger iLogger) {
        SentryAndroid.init(context, new RNSentryCompositeOptionsConfiguration(new Sentry.OptionsConfiguration() { // from class: io.sentry.react.x
            @Override // io.sentry.Sentry.OptionsConfiguration
            public final void configure(SentryOptions sentryOptions) {
                RNSentryStart.getSentryAndroidOptions((SentryAndroidOptions) sentryOptions, readableMap, iLogger);
            }
        }, new Sentry.OptionsConfiguration() { // from class: io.sentry.react.w
            @Override // io.sentry.Sentry.OptionsConfiguration
            public final void configure(SentryOptions sentryOptions) {
                RNSentryStart.updateWithReactDefaults((SentryAndroidOptions) sentryOptions, activity);
            }
        }, optionsConfiguration, new v()));
    }
}
